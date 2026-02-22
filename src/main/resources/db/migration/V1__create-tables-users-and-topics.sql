CREATE TABLE users (
                       id        BIGSERIAL PRIMARY KEY,
                       name      VARCHAR(120) NOT NULL,
                       email     VARCHAR(180) NOT NULL,
                       password  VARCHAR(255) NOT NULL
);

CREATE UNIQUE INDEX ux_users_email ON users (email);


CREATE TABLE topics (
                        id         BIGSERIAL PRIMARY KEY,
                        title      VARCHAR(120) NOT NULL,
                        message    TEXT NOT NULL,
                        status     VARCHAR(20) NOT NULL DEFAULT 'OPEN',
                        author_id  BIGINT NOT NULL,
                        created_at TIMESTAMP NOT NULL DEFAULT NOW(),
                        updated_at TIMESTAMP NOT NULL DEFAULT NOW(),

                        CONSTRAINT fk_topics_author
                            FOREIGN KEY (author_id) REFERENCES users(id)
);

CREATE UNIQUE INDEX ux_topics_title ON topics (title);
CREATE INDEX ix_topics_author_id ON topics (author_id);