-- Description: Initial schema for the book review application including accounts, books, genres, reviews, and votes.
-- This schema supports user authentication, book management, genre categorization, review posting, and voting on reviews.

/* ACCOUNTS */
CREATE TABLE IF NOT EXISTS accounts (
    id BIGINT UNSIGNED NOT NULL,
    username VARCHAR(50) NOT NULL,
    hashed_password VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    role ENUM('USER', 'MODERATOR', 'ADMIN') DEFAULT 'USER',
    first_name VARCHAR(50) NOT NULL,
    middle_name VARCHAR(50) DEFAULT NULL,
    last_name VARCHAR(50) NOT NULL,
    provider ENUM('LOCAL', 'GOOGLE', 'FACEBOOK') DEFAULT 'LOCAL',
    provider_id VARCHAR(255) DEFAULT NULL,
    avatar_id BIGINT UNSIGNED DEFAULT NULL,
    created_at TIMESTAMP NOT NULL,
    last_login_at TIMESTAMP DEFAULT NULL,
    updated_at TIMESTAMP DEFAULT NULL,
    status ENUM('ACTIVE', 'INACTIVE', 'BANNED') DEFAULT 'ACTIVE',

    -- Primary Key
    CONSTRAINT pk_accounts PRIMARY KEY (id),

    -- Unique Constraints
    CONSTRAINT uq_accounts_username UNIQUE (username),
    CONSTRAINT uq_accounts_email UNIQUE (email),
    CONSTRAINT uq_accounts_provider_provider_id UNIQUE (provider, provider_id),

    -- Foreign Keys
    -- (None in this table)

    -- Check Constraints
    -- (None in this table)

    -- Indexes
    INDEX idx_accounts_created_at (created_at)
);

/* ACCOUNT_AVATARS */
CREATE TABLE IF NOT EXISTS account_avatars (
    id BIGINT UNSIGNED NOT NULL,
    account_id BIGINT UNSIGNED NOT NULL,
    version INT UNSIGNED NOT NULL,
    url VARCHAR(1023) NOT NULL,
    source ENUM('CLOUDINARY', 'DICEBEAR', 'OAUTH2') NOT NULL DEFAULT 'CLOUDINARY',
    uploaded_at TIMESTAMP NOT NULL,
    deleted_at TIMESTAMP DEFAULT NULL,

    -- Primary Key
    CONSTRAINT pk_account_avatars PRIMARY KEY (id),

    -- Unique Constraints
    CONSTRAINT uq_account_version UNIQUE (account_id, version),

    -- Foreign Keys
    CONSTRAINT fk_account_avatars_account_id FOREIGN KEY (account_id) REFERENCES accounts(id) ON DELETE CASCADE,

    -- Check Constraints
    -- (None in this table)

    -- Indexes
    INDEX idx_account_avatars_account_id_uploaded_at (account_id, uploaded_at DESC)
);

/* BOOKS = abstract work */
CREATE TABLE IF NOT EXISTS books (
    id BIGINT UNSIGNED NOT NULL,
    title VARCHAR(255) NOT NULL,
    slug VARCHAR(255),
    description TEXT,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP DEFAULT NULL,
    deleted_at TIMESTAMP DEFAULT NULL,

    -- Primary Key
    CONSTRAINT pk_books PRIMARY KEY (id),

    -- Unique Constraints
    -- (None in this table)

    -- Foreign Keys
    -- (None in this table)

    -- Check Constraints
    -- (None in this table)

    -- Indexes
    INDEX idx_books_created_at (created_at),
    INDEX idx_books_slug (slug),

    FULLTEXT ftx_books_title (title),
    FULLTEXT ftx_books_description (description)
);

/* AUTHORS = persons or organizations */
CREATE TABLE IF NOT EXISTS authors (
    id BIGINT UNSIGNED NOT NULL,
    name VARCHAR(255) NOT NULL,
    slug VARCHAR(255),
    birth_year YEAR DEFAULT NULL,
    death_year YEAR DEFAULT NULL,
    bio TEXT,
    verified BOOLEAN NOT NULL DEFAULT FALSE,
    merged_into BIGINT UNSIGNED DEFAULT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP DEFAULT NULL,
    deleted_at TIMESTAMP DEFAULT NULL,

    -- Primary Key
    CONSTRAINT pk_authors PRIMARY KEY (id),

    -- Unique Constraints
    -- (None in this table)

    -- Foreign Keys
    CONSTRAINT fk_authors_merged_into FOREIGN KEY (merged_into) REFERENCES authors(id) ON DELETE SET NULL,

    -- Check Constraints
    -- (None in this table)

    -- Indexes
    INDEX idx_authors_created_at (created_at),
    INDEX idx_authors_slug (slug),
    INDEX idx_authors_verified (verified),

    FULLTEXT ftx_authors_name (name),
    FULLTEXT ftx_authors_bio (bio)
);

/* BOOK_AUTHORS = N-N (books <-> authors) */
CREATE TABLE IF NOT EXISTS book_authors (
    book_id BIGINT UNSIGNED NOT NULL,
    author_id BIGINT UNSIGNED NOT NULL,
    role ENUM('AUTHOR','COAUTHOR','COMPILER') DEFAULT 'AUTHOR',

    -- Primary Key
    CONSTRAINT pk_book_authors PRIMARY KEY (book_id, author_id),

    -- Unique Constraints
    -- (None in this table)

    -- Foreign Keys
    CONSTRAINT fk_book_authors_book_id FOREIGN KEY (book_id) REFERENCES books(id) ON DELETE CASCADE,
    CONSTRAINT fk_book_authors_author_id FOREIGN KEY (author_id) REFERENCES authors(id) ON DELETE CASCADE

    -- Check Constraints
    -- (None in this table)

    -- Indexes
    INDEX idx_book_authors_book_id (book_id),
    INDEX idx_book_authors_author_id (author_id)
);

/* EDITIONS = specific manifestation of a book */
CREATE TABLE IF NOT EXISTS editions (
    id BIGINT UNSIGNED NOT NULL,
    book_id BIGINT UNSIGNED NOT NULL,
    isbn VARCHAR(20) DEFAULT NULL,
    avatar_id BIGINT UNSIGNED DEFAULT NULL,
    publisher VARCHAR(255),
    published_year YEAR,
    language VARCHAR(50) DEFAULT NULL,
    format ENUM('PAPERBACK','HARDCOVER','EBOOK','AUDIOBOOK') DEFAULT 'PAPERBACK',

    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP DEFAULT NULL,
    deleted_at TIMESTAMP DEFAULT NULL,

    -- Primary Key
    CONSTRAINT pk_editions PRIMARY KEY (id),

    -- Unique Constraints
    CONSTRAINT uq_editions_isbn UNIQUE (isbn),

    -- Foreign Keys
    CONSTRAINT fk_editions_book_id FOREIGN KEY (book_id) REFERENCES books(id) ON DELETE CASCADE

    -- Check Constraints
    CONSTRAINT chk_editions_isbn_not_empty CHECK (isbn IS NULL OR isbn <> '');

    -- Indexes
    -- (None in this table)
);

/* EDITION_IMAGES = multiple supplementary images per edition */
CREATE TABLE IF NOT EXISTS edition_images (
    id BIGINT UNSIGNED NOT NULL,
    edition_id BIGINT UNSIGNED NOT NULL,
    image_url VARCHAR(1023) NOT NULL,
    type ENUM('PREVIEW','ILLUSTRATION','AUTHOR','OTHER') DEFAULT 'OTHER',

    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP DEFAULT NULL,
    deleted_at TIMESTAMP DEFAULT NULL,

    -- Primary Key
    CONSTRAINT pk_edition_images PRIMARY KEY (id),

    -- Unique Constraints
    -- (None in this table)

    -- Foreign Keys
    CONSTRAINT fk_edition_images_edition_id FOREIGN KEY (edition_id) REFERENCES editions(id) ON DELETE CASCADE,

    -- Check Constraints
    -- (None in this table)

    -- Indexes
    -- (None in this table)
);

/* EDITION_AVATARS = main cover/avatar per edition (1-1 or latest version) */
CREATE TABLE IF NOT EXISTS edition_avatars (
    id BIGINT UNSIGNED NOT NULL,
    edition_id BIGINT UNSIGNED NOT NULL,
    version INT UNSIGNED NOT NULL,
    url VARCHAR(1023) NOT NULL,
    uploaded_at TIMESTAMP NOT NULL,
    deleted_at TIMESTAMP DEFAULT NULL,

    -- Primary Key
    CONSTRAINT pk_edition_avatars PRIMARY KEY (id),

    -- Unique Constraints
    CONSTRAINT uq_edition_avatar_version UNIQUE (edition_id, version),

    -- Foreign Keys
    CONSTRAINT fk_edition_avatars_edition_id FOREIGN KEY (edition_id) REFERENCES editions(id) ON DELETE CASCADE

    -- Check Constraints
    -- (None in this table)

    -- Indexes
    -- (None in this table)
);

/* EDITION_AUTHORS = contributors tied to a specific edition */
CREATE TABLE IF NOT EXISTS edition_authors (
    edition_id BIGINT UNSIGNED NOT NULL,
    author_id BIGINT UNSIGNED NOT NULL,
    role ENUM('EDITOR','TRANSLATOR','ILLUSTRATOR') DEFAULT 'EDITOR',

    -- Primary Key
    CONSTRAINT pk_edition_authors PRIMARY KEY (edition_id, author_id, role),

    -- Unique Constraints
    -- (None in this table)

    -- Foreign Keys
    CONSTRAINT fk_edition_authors_edition_id FOREIGN KEY (edition_id) REFERENCES editions(id) ON DELETE CASCADE,
    CONSTRAINT fk_edition_authors_author_id FOREIGN KEY (author_id) REFERENCES authors(id) ON DELETE CASCADE

    -- Check Constraints
    -- (None in this table)

    -- Indexes
    -- (None in this table)
);

/* GENRES */
CREATE TABLE IF NOT EXISTS genres (
    id BIGINT UNSIGNED NOT NULL,
    name VARCHAR(255) NOT NULL,
    added_by_account_id BIGINT UNSIGNED,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP DEFAULT NULL,
    deleted_at TIMESTAMP DEFAULT NULL,

    -- Primary Key
    CONSTRAINT pk_genres PRIMARY KEY (id),

    -- Unique Constraints
    CONSTRAINT uq_genre_name UNIQUE (name),

    -- Foreign Keys
    CONSTRAINT fk_genres_added_by_account_id FOREIGN KEY (added_by_account_id) REFERENCES accounts(id) ON DELETE SET NULL,

    -- Check Constraints
    ADD CONSTRAINT chk_genres_name_lower CHECK (name = LOWER(name));

    -- Indexes
    INDEX idx_genres_created_at (created_at),
    INDEX idx_genres_added_by_account_id (added_by_account_id)
);

/* EDITION_GENRES (N-N relationship)*/
CREATE TABLE IF NOT EXISTS edition_genres (
    edition_id BIGINT UNSIGNED,
    genre_id BIGINT UNSIGNED,

    -- Primary Key
    CONSTRAINT pk_edition_genres PRIMARY KEY (edition_id, genre_id),

    -- Unique Constraints
    -- (None in this table)

    -- Foreign Keys
    CONSTRAINT fk_edition_genres_edition_id FOREIGN KEY (edition_id) REFERENCES editions(id) ON DELETE CASCADE,
    CONSTRAINT fk_edition_genres_genre_id FOREIGN KEY (genre_id) REFERENCES genres(id) ON DELETE CASCADE,

    -- Check Constraints
    -- (None in this table)

    -- Indexes
    INDEX idx_edition_genres_edition_id (edition_id),
    INDEX idx_edition_genres_genre_id (genre_id)
);

/* REVIEWS */
CREATE TABLE IF NOT EXISTS reviews (
    id BIGINT UNSIGNED NOT NULL,
    content TEXT,
    rating TINYINT UNSIGNED CHECK (rating BETWEEN 1 AND 5) NOT NULL,
    reviewer_id BIGINT UNSIGNED NOT NULL,
    edition_id BIGINT UNSIGNED NOT NULL,
    previous_review_id BIGINT UNSIGNED DEFAULT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP DEFAULT NULL,
    deleted_at TIMESTAMP DEFAULT NULL,

    -- Primary Key
    CONSTRAINT pk_reviews PRIMARY KEY (id),

    -- Unique Constraints
    -- (None in this table)

    -- Foreign Keys
    CONSTRAINT fk_reviews_reviewer_id FOREIGN KEY (reviewer_id) REFERENCES accounts(id) ON DELETE CASCADE,
    CONSTRAINT fk_reviews_edition_id FOREIGN KEY (edition_id) REFERENCES editions(id) ON DELETE CASCADE,
    CONSTRAINT fk_reviews_previous_review_id FOREIGN KEY (previous_review_id) REFERENCES reviews(id) ON DELETE SET NULL,

    -- Check Constraints
    -- (None in this table)

    -- Indexes
    INDEX idx_reviews_reviewer_id_edition_id_created_at (reviewer_id, edition_id, created_at DESC),
    INDEX idx_reviews_edition_id (edition_id),
    INDEX idx_reviews_reviewer_id (reviewer_id),

    FULLTEXT ftx_reviews_content (content)
);

/* REVIEW_VOTES (N-N relationship) */
CREATE TABLE IF NOT EXISTS review_votes (
    review_id BIGINT UNSIGNED,
    account_id BIGINT UNSIGNED,
    vote_type ENUM('UPVOTE', 'DOWNVOTE'),
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP DEFAULT NULL,

    -- Primary Key
    CONSTRAINT pk_review_votes PRIMARY KEY (review_id, account_id),

    -- Unique Constraints
    -- (None in this table)

    -- Foreign Keys
    CONSTRAINT fk_review_votes_review_id FOREIGN KEY (review_id) REFERENCES reviews(id) ON DELETE CASCADE,
    CONSTRAINT fk_review_votes_account_id FOREIGN KEY (account_id) REFERENCES accounts(id) ON DELETE CASCADE,

    -- Check Constraints
    -- (None in this table)

    -- Indexes
    INDEX idx_review_votes_review_id_created_at (review_id, created_at DESC),
    INDEX idx_review_votes_account_id (account_id)
);
