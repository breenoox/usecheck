package br.com.usecheck.base.domain;

import java.time.LocalDateTime;

public class BaseEntity {
    protected long id;
    protected LocalDateTime createdAt;
    protected LocalDateTime updatedAt;
}
