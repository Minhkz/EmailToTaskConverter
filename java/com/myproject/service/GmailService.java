package com.myproject.service;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.gmail.Gmail;
import com.google.api.services.gmail.model.ListMessagesResponse;
import com.google.api.services.gmail.model.Message;
import com.google.api.services.gmail.model.ModifyMessageRequest;
import com.myproject.model.Email;
import com.myproject.model.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Service
public class GmailService {
    @Autowired
    private OAuth2AuthorizedClientService authorizedClientService;

    @Autowired
    private TaskService taskService;

    @Autowired
    private UserService userService;


    public List<Email> getStarredEmails(OAuth2AuthenticationToken authentication)
            throws IOException, GeneralSecurityException {

        OAuth2AuthorizedClient client = authorizedClientService.loadAuthorizedClient(
                authentication.getAuthorizedClientRegistrationId(),
                authentication.getName());

        if (client == null) {
            throw new RuntimeException("Không tìm thấy thông tin xác thực Google.");
        }

        String accessToken = client.getAccessToken().getTokenValue();

        Gmail gmail = new Gmail.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                GsonFactory.getDefaultInstance(),
                request -> request.getHeaders().setAuthorization("Bearer " + accessToken)
        ).setApplicationName("EmailToTaskConverter").build();

        List<Email> emails = new ArrayList<>();
        String nextPageToken = null;

        do {
            ListMessagesResponse response = gmail.users().messages()
                    .list("me")
                    .setQ("is:starred")
                    .setPageToken(nextPageToken)
                    .execute();

            if (response.getMessages() != null) {
                for (Message msg : response.getMessages()) {
                    Message fullMsg = gmail.users().messages().get("me", msg.getId()).execute();

                    Email email = new Email();
                    email.setId(fullMsg.getId());
                    email.setThreadId(fullMsg.getThreadId());
                    email.setSnippet(fullMsg.getSnippet());
                    email.setStarred(fullMsg.getLabelIds().contains("STARRED"));

                    fullMsg.getPayload().getHeaders().forEach(h -> {
                        switch (h.getName()) {
                            case "Subject" -> email.setSubject(h.getValue());
                            case "From" -> email.setFrom(h.getValue());
                            case "To" -> email.setTo(List.of(h.getValue().split(",")));
                            case "Date" -> {
                                try {
                                    SimpleDateFormat sdf = new SimpleDateFormat(
                                            "EEE, dd MMM yyyy HH:mm:ss Z", Locale.US);
                                    email.setReceivedDate(sdf.parse(h.getValue()));
                                } catch (Exception ignored) {}
                            }
                        }
                    });

                    emails.add(email);
                }
            }

            nextPageToken = response.getNextPageToken();
        } while (nextPageToken != null);

        return emails;
    }


    @Scheduled(cron = "0 0 8 * * *")
    public void syncStarredEmails() {
        try {

            OAuth2AuthenticationToken authentication = userService.getCurrentAuthentication();

            List<Email> emails = getStarredEmails(authentication);

            for (Email email : emails) {
                Optional<Task> existingTaskOpt = taskService.findByGmailId(email.getId());

                Task task;
                if (existingTaskOpt.isPresent()) {
                    task = existingTaskOpt.get();
                    task.setTitle(email.getSubject() != null ? email.getSubject() : "(No Subject)");
                    task.setBody(email.getSnippet());
                    task.setSender(email.getFrom());
                    if (email.getReceivedDate() != null) {
                        task.setReceivedDate(email.getReceivedDate().toInstant()
                                .atZone(ZoneId.systemDefault())
                                .toLocalDateTime());
                    }
                    task.setStatus("Pending");
                } else {
                    task = new Task();
                    task.setGmailId(email.getId());
                    task.setTitle(email.getSubject() != null ? email.getSubject() : "(No Subject)");
                    task.setBody(email.getSnippet());
                    task.setSender(email.getFrom());
                    if (email.getReceivedDate() != null) {
                        task.setReceivedDate(email.getReceivedDate().toInstant()
                                .atZone(ZoneId.systemDefault())
                                .toLocalDateTime());
                    }
                    task.setStatus("Pending");
                    task.setUser(userService.findByEmail(authentication.getName()));
                }

                taskService.save(task);
            }


        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    public List<Task> getTasks(OAuth2AuthenticationToken authentication) throws GeneralSecurityException, IOException {
        List<Email> emails = getStarredEmails(authentication);
        List<Task> tasks = new ArrayList<>();
        for (Email email : emails) {
            Optional<Task> existingTaskOpt = taskService.findByGmailId(email.getId());
            Task task;
            if(!existingTaskOpt.isPresent()){
                task = new Task();
                task.setTitle(email.getSubject() != null ? email.getSubject() : "(No Subject)");
                task.setBody(email.getSnippet());
                task.setSender(email.getFrom());
                if (email.getReceivedDate() != null) {
                    task.setReceivedDate(email.getReceivedDate().toInstant()
                            .atZone(ZoneId.systemDefault())
                            .toLocalDateTime());
                }
                task.setStatus("Pending");
                task.setGmailId(email.getId());
                task.setUser(userService.findByEmail(authentication.getName()));
                taskService.save(task);

            }
            else {
                task = existingTaskOpt.get();
            }
            tasks.add(task);
        }
        return tasks;
    }

    public void deleteStarredEmails(OAuth2AuthenticationToken authentication, String gmailId)
            throws IOException, GeneralSecurityException {

        OAuth2AuthorizedClient client = authorizedClientService.loadAuthorizedClient(
                authentication.getAuthorizedClientRegistrationId(),
                authentication.getName());

        if (client == null) {
            throw new RuntimeException("Không tìm thấy thông tin xác thực Google.");
        }

        String accessToken = client.getAccessToken().getTokenValue();

        Gmail gmail = new Gmail.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                GsonFactory.getDefaultInstance(),
                request -> request.getHeaders().setAuthorization("Bearer " + accessToken)
        ).setApplicationName("EmailToTaskConverter").build();

        ModifyMessageRequest modifyRequest = new ModifyMessageRequest()
                .setRemoveLabelIds(List.of("STARRED"));

        gmail.users().messages().modify("me", gmailId, modifyRequest).execute();
    }
}

