package com.myproject.controller;

import com.myproject.model.Task;
import com.myproject.service.GmailService;
import com.myproject.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;

@Controller
@RequestMapping("/")
public class IndexController {

    @Autowired
    private GmailService gmailService;

    @Autowired
    private TaskService taskService;


    @GetMapping
    public String index(Model model, OAuth2AuthenticationToken authentication) throws GeneralSecurityException, IOException {
        List<Task> tasks = gmailService.getTasks(authentication);
        model.addAttribute("tasks", tasks);
        return "client/index";
    }
    @GetMapping("/login")
    public String login() {
        return "client/login";
    }

    @GetMapping("/edit-page/{id}")
    public String editPage(@PathVariable("id") String id, Model model) {
        Task task = taskService.findByGmailId(id).get();
        model.addAttribute("update", task);
        return "client/update";
    }

    @PostMapping("/edit")
    public String update(@ModelAttribute("update") Task task) {
        Task subtask =  taskService.findByGmailId(task.getGmailId()).get();
        subtask.setStatus(task.getStatus());
        taskService.save(subtask);
        return "redirect:/";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable("id") String id, OAuth2AuthenticationToken authentication) throws GeneralSecurityException, IOException {
        this.gmailService.deleteStarredEmails(authentication, id);
        this.taskService.delete(id);
        return "redirect:/";
    }
}
