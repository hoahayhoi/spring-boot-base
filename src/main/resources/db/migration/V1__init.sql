-- ================================
-- Đảm bảo schema forever_learn tồn tại
-- ================================
CREATE SCHEMA IF NOT EXISTS forever_learn;

-- ================================
-- TABLE: role
-- ================================
CREATE TABLE IF NOT EXISTS forever_learn.role (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NULL,
    created_by BIGINT NULL,
    updated_by BIGINT NULL,
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE
);

-- ================================
-- TABLE: user (SỬ DỤNG TRỰC TIẾP TÊN "user")
-- ================================
CREATE TABLE IF NOT EXISTS forever_learn.user (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    email VARCHAR(255) UNIQUE,
    phone VARCHAR(20) UNIQUE,
    password VARCHAR(255) NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    is_locked BOOLEAN NOT NULL DEFAULT FALSE,

    -- BaseEntity fields
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NULL,
    created_by BIGINT NULL,
    updated_by BIGINT NULL,
    is_deleted BOOLEAN NOT NULL DEFAULT FALSE
);

-- ================================
-- TABLE: user_role (join table for ManyToMany)
-- ================================
CREATE TABLE IF NOT EXISTS forever_learn.user_role (
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    
    PRIMARY KEY (user_id, role_id),
    CONSTRAINT fk_user_role_user FOREIGN KEY (user_id) REFERENCES forever_learn.user (id) ON DELETE CASCADE,
    CONSTRAINT fk_user_role_role FOREIGN KEY (role_id) REFERENCES forever_learn.role (id) ON DELETE CASCADE
);

-- ================================
-- TABLE: user_tokens
-- ================================
CREATE TABLE IF NOT EXISTS forever_learn.user_token (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    access_token TEXT NOT NULL,
    refresh_token TEXT NOT NULL,
    refresh_token_expire TIMESTAMP NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    is_reset BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_user_token_user FOREIGN KEY (user_id) REFERENCES forever_learn.user (id) ON DELETE CASCADE
);

-- ================================
-- Insert default roles
-- ================================
INSERT INTO forever_learn.role (name) VALUES 
('ROLE_ADMIN'),
('ROLE_TEACHER'), 
('ROLE_STUDENT'),
('ROLE_USER')
ON CONFLICT (name) DO NOTHING;

-- ================================
-- Indexes for performance
-- ================================
CREATE INDEX IF NOT EXISTS idx_user_email ON forever_learn.user(email);
CREATE INDEX IF NOT EXISTS idx_user_phone ON forever_learn.user(phone);
CREATE INDEX IF NOT EXISTS idx_user_username ON forever_learn.user(username);
CREATE INDEX IF NOT EXISTS idx_user_token_user_id ON forever_learn.user_token(user_id);
CREATE INDEX IF NOT EXISTS idx_user_token_refresh_token ON forever_learn.user_token(refresh_token);
CREATE INDEX IF NOT EXISTS idx_user_token_access_token ON forever_learn.user_token(access_token);
