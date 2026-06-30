package com.myproject.model;

import lombok.*;

import java.util.Date;
import java.util.List;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Email {
    private String id;
    private String threadId;
    private String subject;
    private String snippet;
    private String from;
    private List<String> to;
    private Date receivedDate;
    private boolean starred;
}
