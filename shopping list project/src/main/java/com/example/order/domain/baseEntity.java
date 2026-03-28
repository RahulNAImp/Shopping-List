package com.example.order.domain;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DialectOverride;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;


@MappedSuperclass
public abstract class baseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime creaatedAt;

    @UpdateTimestamp
    @Column(name = "updated_at" , nullable = false)
    private LocalDateTime updatedAt;

    @org.springframework.data.annotation.Version   // prevents lost updates
    // everytime hibernate updates this row, it generally increments the version number
    // if in case two requests came at the same time , the second one will get OptimisticLockExcelption as version number won't match
    private long version;


    public Long getId() {
        return id;
    }

    public LocalDateTime getCreaatedAt() {
        return creaatedAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public long getVersion() {
        return version;
    }
    // setters are handeled by hibernate itself
}
