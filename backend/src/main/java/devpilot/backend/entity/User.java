package devpilot.backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "avatar_url")
    private String avatarUrl;

    @Column(name = "github_id", unique = true)
    private String githubId;

    @Column(name = "github_username", unique = true)
    private String githubUsername;

    @Column(name = "display_name")
    private String displayName;

    @Column(name = "access_token")
    private String accessToken;

    @Column(name = "token_scope")
    private String tokenScope;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
