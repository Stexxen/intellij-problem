package com.example.hibtest.db.entity;

import org.hibernate.type.descriptor.jdbc.ArrayJdbcType;
import com.example.hibtest.db.type.InteractionStatus;
import jakarta.persistence.*;

import java.util.Objects;

@Entity
@NamedQuery(name = "test_query", query = "SELECT i FROM TestEntity i where i.status = com.example.hibtest.db.type.InteractionStatus.WAITING")
public class TestEntity {

    private Long id;
    private InteractionStatus interactionStatus;

    @Id
    @Column(name = "id", nullable = false)
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    public InteractionStatus getStatus() {
        return interactionStatus;
    }
    public void setStatus(InteractionStatus interactionStatus) {
        this.interactionStatus = interactionStatus;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TestEntity that = (TestEntity) o;
        return Objects.equals(id, that.id) && interactionStatus == that.interactionStatus;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, interactionStatus);
    }
}
