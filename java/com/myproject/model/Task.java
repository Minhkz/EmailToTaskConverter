package com.myproject.model;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "task")
@Getter
@Setter
@NoArgsConstructor
@RequiredArgsConstructor
public class Task implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 500, nullable = false)
    @NonNull
    private String title;

    @Column(columnDefinition = "MEDIUMTEXT", nullable = false)
    @NonNull
    private String body;

    @Column(length = 500, nullable = false)
    private String sender;

    @Column(name = "received_date")
    private LocalDateTime receivedDate;

    @Column(length = 50, nullable = false)
    private String status;

    @Column(name = "gmail_id", unique = true, length = 100)
    private String gmailId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @PrePersist
    public void defaults(){
        if (this.receivedDate == null) {
            this.receivedDate = LocalDateTime.now();
        }
        if (this.status == null) {
            this.status = "Pending";
        }
    }
}
