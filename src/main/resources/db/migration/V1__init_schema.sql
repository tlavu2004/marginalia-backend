-- Description: Initial schema for the book review application including accounts, books, genres, reviews, and votes.
-- This schema supports user authentication, book management, genre categorization, review posting, and voting on reviews.

/* ACCOUNTS */
CREATE TABLE IF NOT EXISTS accounts (
    id BIGINT UNSIGNED NOT NULL,
    username VARCHAR(20) NOT NULL,
    hashed_password VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    role ENUM('USER', 'MODERATOR', 'ADMIN') DEFAULT 'USER',
    first_name VARCHAR(50) NOT NULL,
    middle_name VARCHAR(50) DEFAULT NULL,
    last_name VARCHAR(50) NOT NULL,
    provider ENUM('LOCAL', 'GOOGLE', 'FACEBOOK') DEFAULT 'LOCAL',
    provider_id VARCHAR(255) DEFAULT NULL,
    avatar_id BIGINT UNSIGNED DEFAULT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_login_at TIMESTAMP DEFAULT NULL,
    updated_at TIMESTAMP DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
    status ENUM('ACTIVE', 'INACTIVE', 'BANNED') DEFAULT 'ACTIVE',

    -- Primary Key
    CONSTRAINT pk_accounts PRIMARY KEY (id),

    -- Unique Constraints
    CONSTRAINT uq_accounts_username UNIQUE (username),
    CONSTRAINT uq_accounts_email UNIQUE (email),
    CONSTRAINT uq_accounts_provider_provider_id UNIQUE (provider, provider_id),

    -- Foreign Keys
    -- (None in this table)
    -- CONSTRAINT fk_accounts_avatar_id FOREIGN KEY (avatar_id) REFERENCES account_avatars(id) ON DELETE SET NULL,

    -- Check Constraints
    -- CONSTRAINT chk_accounts_username_format CHECK (username REGEXP '^[a-zA-Z0-9_]{3,20}$'),
    -- CONSTRAINT chk_accounts_email_format CHECK (email REGEXP '^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$'),
    CONSTRAINT chk_accounts_password_length CHECK (CHAR_LENGTH(hashed_password) >= 6),
    CONSTRAINT chk_accounts_first_name_not_empty CHECK (TRIM(first_name) <> ''),
    CONSTRAINT chk_accounts_last_name_not_empty CHECK (TRIM(last_name) <> ''),
    CONSTRAINT chk_accounts_provider_id_required CHECK (
        (provider = 'LOCAL' AND provider_id IS NULL) OR
        (provider IN ('GOOGLE', 'FACEBOOK') AND provider_id IS NOT NULL)
    ),

    -- Indexes
    INDEX idx_accounts_created_at (created_at),
    INDEX idx_accounts_status (status),
    INDEX idx_accounts_provider (provider),
    INDEX idx_accounts_last_login (last_login_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/* ACCOUNT_AVATARS */
CREATE TABLE IF NOT EXISTS account_avatars (
    id BIGINT UNSIGNED NOT NULL,
    account_id BIGINT UNSIGNED NOT NULL,
    version INT UNSIGNED NOT NULL,
    url VARCHAR(511) NOT NULL,
    source ENUM('CLOUDINARY', 'DICEBEAR', 'OAUTH2') NOT NULL DEFAULT 'CLOUDINARY',
    uploaded_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP DEFAULT NULL,

    -- Primary Key
    CONSTRAINT pk_account_avatars PRIMARY KEY (id),

    -- Unique Constraints
    CONSTRAINT uq_account_version UNIQUE (account_id, version),

    -- Foreign Keys
    CONSTRAINT fk_account_avatars_account_id FOREIGN KEY (account_id) REFERENCES accounts(id) ON DELETE CASCADE,

    -- Check Constraints
    CONSTRAINT chk_account_avatars_url_not_empty CHECK (TRIM(url) <> ''),
    CONSTRAINT chk_account_avatars_version_positive CHECK (version > 0),

    -- Indexes
    INDEX idx_account_avatars_account_id_uploaded_at (account_id, uploaded_at DESC),
    INDEX idx_account_avatars_deleted_at (deleted_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/* CURRENCIES */
CREATE TABLE IF NOT EXISTS currencies (
    code CHAR(3) NOT NULL,                                  -- ISO 4217 code, e.g. USD, VND, EUR
    numeric_code SMALLINT UNSIGNED NOT NULL,                -- ISO 4217 numeric, e.g. 840 for USD
    name VARCHAR(64) NOT NULL,                              -- Full name, e.g. US Dollar
    symbol VARCHAR(8) DEFAULT NULL,                         -- Symbol, e.g. $, ₫, €
    fraction_digits TINYINT UNSIGNED NOT NULL DEFAULT 2,    -- e.g. 2 for USD, 0 for JPY
    is_active BOOLEAN NOT NULL DEFAULT TRUE,                -- allow deactivation

    -- Primary Key
    CONSTRAINT pk_currencies PRIMARY KEY (code),

    -- Unique Constraints
    CONSTRAINT uq_currencies_numeric_code UNIQUE (numeric_code),
    CONSTRAINT uq_currencies_name UNIQUE (name),

    -- Foreign Keys
    -- (None in this table)

    -- Check Constraints
    CONSTRAINT chk_currencies_code_uppercase CHECK (code = UPPER(code)),
    -- CONSTRAINT chk_currencies_numeric_code_digits CHECK (numeric_code REGEXP '^[0-9]{3}$')
    CONSTRAINT chk_currencies_name_not_empty CHECK (TRIM(name) <> ''),
    CONSTRAINT chk_currencies_fraction_digits_range CHECK (fraction_digits BETWEEN 0 AND 3),
    CONSTRAINT chk_currencies_symbol_length CHECK (symbol IS NULL OR CHAR_LENGTH(symbol) <= 8),

    -- Indexes
    INDEX idx_currencies_name (name),
    INDEX idx_currencies_is_active (is_active)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/* BOOKS */
CREATE TABLE IF NOT EXISTS books (
    id BIGINT UNSIGNED NOT NULL,
    title VARCHAR(255) NOT NULL,
    slug VARCHAR(255) NOT NULL,
    description TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP DEFAULT NULL,

    -- Primary Key
    CONSTRAINT pk_books PRIMARY KEY (id),

    -- Unique Constraints
    CONSTRAINT uq_books_slug UNIQUE (slug),

    -- Foreign Keys
    -- (None in this table)

    -- Check Constraints
    CONSTRAINT chk_books_title_not_empty CHECK (TRIM(title) <> ''),
    -- CONSTRAINT chk_books_slug_format CHECK (slug REGEXP '^[a-z0-9-]+$'),

    -- Indexes
    INDEX idx_books_created_at (created_at),
    INDEX idx_books_deleted_at (deleted_at),

    FULLTEXT ftx_books_title (title),
    FULLTEXT ftx_books_description (description)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/* AUTHORS */
CREATE TABLE IF NOT EXISTS authors (
    id BIGINT UNSIGNED NOT NULL,
    name VARCHAR(255) NOT NULL,
    slug VARCHAR(255) NOT NULL,
    birth_year YEAR DEFAULT NULL,
    death_year YEAR DEFAULT NULL,
    bio TEXT,
    verified BOOLEAN NOT NULL DEFAULT FALSE,
    merged_into BIGINT UNSIGNED DEFAULT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP DEFAULT NULL,

    -- Primary Key
    CONSTRAINT pk_authors PRIMARY KEY (id),

    -- Unique Constraints
    CONSTRAINT uq_authors_slug UNIQUE (slug),

    -- Foreign Keys
    CONSTRAINT fk_authors_merged_into FOREIGN KEY (merged_into) REFERENCES authors(id) ON DELETE SET NULL,

    -- Check Constraints
    CONSTRAINT chk_authors_name_not_empty CHECK (TRIM(name) <> ''),
    -- CONSTRAINT chk_authors_slug_format CHECK (slug REGEXP '^[a-z0-9-]+$'),
    CONSTRAINT chk_authors_birth_death_year CHECK (birth_year IS NULL OR death_year IS NULL OR death_year >= birth_year),
    CONSTRAINT chk_authors_no_self_merge CHECK (merged_into IS NULL OR merged_into != id),

    -- Indexes
    INDEX idx_authors_created_at (created_at),
    INDEX idx_authors_verified (verified),
    INDEX idx_authors_deleted_at (deleted_at),
    INDEX idx_authors_birth_year (birth_year),

    FULLTEXT ftx_authors_name (name),
    FULLTEXT ftx_authors_bio (bio)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/* BOOK_AUTHORS */
CREATE TABLE IF NOT EXISTS book_authors (
    book_id BIGINT UNSIGNED NOT NULL,
    author_id BIGINT UNSIGNED NOT NULL,
    role ENUM('AUTHOR','COAUTHOR','COMPILER') DEFAULT 'AUTHOR',
    order_index TINYINT UNSIGNED DEFAULT 1,

    -- Primary Key
    CONSTRAINT pk_book_authors PRIMARY KEY (book_id, author_id),

    -- Unique Constraints
    -- (None in this table)

    -- Foreign Keys
    CONSTRAINT fk_book_authors_book_id FOREIGN KEY (book_id) REFERENCES books(id) ON DELETE CASCADE,
    CONSTRAINT fk_book_authors_author_id FOREIGN KEY (author_id) REFERENCES authors(id) ON DELETE CASCADE,

    -- Check Constraints
    CONSTRAINT chk_book_authors_order_positive CHECK (order_index > 0),

    -- Indexes
    INDEX idx_book_authors_book_id (book_id),
    INDEX idx_book_authors_author_id (author_id),
    INDEX idx_book_authors_role (role)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/* EDITIONS */
CREATE TABLE IF NOT EXISTS editions (
    id BIGINT UNSIGNED NOT NULL,
    book_id BIGINT UNSIGNED NOT NULL,
    isbn VARCHAR(20) DEFAULT NULL,
    avatar_id BIGINT UNSIGNED DEFAULT NULL,
    publisher VARCHAR(255),
    published_year YEAR,
    language VARCHAR(50) DEFAULT 'en',
    format ENUM('PAPERBACK','HARDCOVER','EBOOK','AUDIOBOOK') DEFAULT 'PAPERBACK',
    page_count INT UNSIGNED DEFAULT NULL,
    price DECIMAL(10,2) DEFAULT NULL,
    currency CHAR(3) DEFAULT NULL,

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP DEFAULT NULL,

    -- Primary Key
    CONSTRAINT pk_editions PRIMARY KEY (id),

    -- Unique Constraints
    CONSTRAINT uq_editions_isbn_deleted_at UNIQUE (isbn, deleted_at),

    -- Foreign Keys
    CONSTRAINT fk_editions_book_id FOREIGN KEY (book_id) REFERENCES books(id) ON DELETE CASCADE,
    CONSTRAINT fk_editions_currency FOREIGN KEY (currency) REFERENCES currencies(code) ON DELETE SET NULL,
    -- CONSTRAINT fk_editions_avatar_id FOREIGN KEY (avatar_id) REFERENCES edition_avatars(id) ON DELETE SET NULL,

    -- Check Constraints
    CONSTRAINT chk_editions_publisher_not_empty CHECK (publisher IS NULL OR TRIM(publisher) <> ''),
    CONSTRAINT chk_editions_page_count_positive CHECK (page_count IS NULL OR page_count > 0),
    CONSTRAINT chk_editions_price_positive CHECK (price IS NULL OR price >= 0),
    -- CONSTRAINT chk_editions_isbn_format CHECK (
    --     isbn IS NULL OR
    --     isbn REGEXP '^[0-9]{9}[0-9X]$' OR
    --     isbn REGEXP '^[0-9]{13}$' OR
    --     isbn REGEXP '^[0-9]{1,5}-[0-9]{1,7}-[0-9]{1,6}-[0-9X]$' OR
    --     isbn REGEXP '^(978|979)-[0-9]{1,5}-[0-9]{1,7}-[0-9]{1,6}-[0-9]$'
    -- )
    -- CONSTRAINT chk_editions_language_format CHECK (language REGEXP '^[a-z]{2}(-[A-Z]{2})?$'),
    -- CONSTRAINT chk_editions_currency_format CHECK (currency REGEXP '^[A-Z]{3}$'),

    -- Indexes
    INDEX idx_editions_book_id (book_id),
    INDEX idx_editions_publisher (publisher),
    INDEX idx_editions_published_year (published_year),
    INDEX idx_editions_language (language),
    INDEX idx_editions_format (format),
    INDEX idx_editions_deleted_at (deleted_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/* EDITION_IMAGES */
CREATE TABLE IF NOT EXISTS edition_images (
    id BIGINT UNSIGNED NOT NULL,
    edition_id BIGINT UNSIGNED NOT NULL,
    image_url VARCHAR(511) NOT NULL,
    type ENUM('PREVIEW','ILLUSTRATION','AUTHOR','OTHER') DEFAULT 'OTHER',
    alt_text VARCHAR(200) DEFAULT NULL,
    order_index TINYINT UNSIGNED DEFAULT 1,

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP DEFAULT NULL,

    -- Primary Key
    CONSTRAINT pk_edition_images PRIMARY KEY (id),

    -- Unique Constraints
    CONSTRAINT uq_edition_images_edition_id_order_index UNIQUE (edition_id, order_index),

    -- Foreign Keys
    CONSTRAINT fk_edition_images_edition_id FOREIGN KEY (edition_id) REFERENCES editions(id) ON DELETE CASCADE,

    -- Check Constraints
    CONSTRAINT chk_edition_images_url_not_empty CHECK (TRIM(image_url) <> ''),
    CONSTRAINT chk_edition_images_order_positive CHECK (order_index > 0),

    -- Indexes
    INDEX idx_edition_images_edition_id_type (edition_id, type),
    INDEX idx_edition_images_deleted_at (deleted_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/* EDITION_AVATARS */
CREATE TABLE IF NOT EXISTS edition_avatars (
    id BIGINT UNSIGNED NOT NULL,
    edition_id BIGINT UNSIGNED NOT NULL,
    version INT UNSIGNED NOT NULL,
    url VARCHAR(511) NOT NULL,
    uploaded_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP DEFAULT NULL,

    -- Primary Key
    CONSTRAINT pk_edition_avatars PRIMARY KEY (id),

    -- Unique Constraints
    CONSTRAINT uq_edition_avatar_version UNIQUE (edition_id, version),

    -- Foreign Keys
    CONSTRAINT fk_edition_avatars_edition_id FOREIGN KEY (edition_id) REFERENCES editions(id) ON DELETE CASCADE,

    -- Check Constraints
    CONSTRAINT chk_edition_avatars_url_not_empty CHECK (TRIM(url) <> ''),
    CONSTRAINT chk_edition_avatars_version_positive CHECK (version > 0),

    -- Indexes
    INDEX idx_edition_avatars_edition_id_uploaded (edition_id, uploaded_at DESC),
    INDEX idx_edition_avatars_deleted_at (deleted_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/* EDITION_AUTHORS */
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
    CONSTRAINT fk_edition_authors_author_id FOREIGN KEY (author_id) REFERENCES authors(id) ON DELETE CASCADE,

    -- Check Constraints
    -- (None in this table)

    -- Indexes
    INDEX idx_edition_authors_edition_id (edition_id),
    INDEX idx_edition_authors_author_id (author_id),
    INDEX idx_edition_authors_role (role)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/* GENRES */
CREATE TABLE IF NOT EXISTS genres (
    id BIGINT UNSIGNED NOT NULL,
    name VARCHAR(255) NOT NULL,
    description TEXT DEFAULT NULL,
    added_by_account_id BIGINT UNSIGNED,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP DEFAULT NULL,

    -- Primary Key
    CONSTRAINT pk_genres PRIMARY KEY (id),

    -- Unique Constraints
    CONSTRAINT uq_genre_name UNIQUE (name),

    -- Foreign Keys
    CONSTRAINT fk_genres_added_by_account_id FOREIGN KEY (added_by_account_id) REFERENCES accounts(id) ON DELETE SET NULL,

    -- Check Constraints
    CONSTRAINT chk_genres_name_lower CHECK (name = LOWER(name)),
    CONSTRAINT chk_genres_name_not_empty CHECK (TRIM(name) <> ''),

    -- Indexes
    INDEX idx_genres_created_at (created_at),
    INDEX idx_genres_added_by_account_id (added_by_account_id),
    INDEX idx_genres_deleted_at (deleted_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin;

/* EDITION_GENRES */
CREATE TABLE IF NOT EXISTS edition_genres (
    edition_id BIGINT UNSIGNED NOT NULL,
    genre_id BIGINT UNSIGNED NOT NULL,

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
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/* REVIEWS */
CREATE TABLE IF NOT EXISTS reviews (
    id BIGINT UNSIGNED NOT NULL,
    root_review_id BIGINT UNSIGNED NOT NULL,
    previous_review_id BIGINT UNSIGNED DEFAULT NULL,
    reviewer_id BIGINT UNSIGNED NOT NULL,
    edition_id BIGINT UNSIGNED NOT NULL,
    content TEXT,
    rating TINYINT UNSIGNED NOT NULL,
    is_spoiler BOOLEAN DEFAULT FALSE,
    helpful_count INT DEFAULT 0,
    is_latest BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
    deleted_at TIMESTAMP DEFAULT NULL,

    -- Primary Key
    CONSTRAINT pk_reviews PRIMARY KEY (id),

    -- Unique Constraints
    CONSTRAINT uq_reviews_reviewer_id_edition_id_is_latest UNIQUE (reviewer_id, edition_id, is_latest),

    -- Foreign Keys
    CONSTRAINT fk_reviews_reviewer_id FOREIGN KEY (reviewer_id) REFERENCES accounts(id) ON DELETE CASCADE,
    CONSTRAINT fk_reviews_edition_id FOREIGN KEY (edition_id) REFERENCES editions(id) ON DELETE CASCADE,
    -- CONSTRAINT fk_reviews_previous_review_id FOREIGN KEY (previous_review_id) REFERENCES reviews(id) ON DELETE SET NULL,
    -- CONSTRAINT fk_reviews_root_review_id FOREIGN KEY (root_review_id) REFERENCES reviews(id) ON DELETE CASCADE,

    -- Check Constraints
    CONSTRAINT chk_reviews_rating_range CHECK (rating BETWEEN 1 AND 5),
    CONSTRAINT chk_reviews_helpful_count_not_null CHECK (helpful_count IS NOT NULL),
    CONSTRAINT chk_reviews_no_self_reference CHECK (previous_review_id IS NULL OR previous_review_id != id),

    -- Indexes
    INDEX idx_reviews_root_review_id (root_review_id),
    INDEX idx_reviews_reviewer_id_edition_id (reviewer_id, edition_id),
    INDEX idx_reviews_edition_id_rating (edition_id, rating),
    INDEX idx_reviews_created_at (created_at),
    INDEX idx_reviews_deleted_at (deleted_at),
    INDEX idx_reviews_helpful_count (helpful_count),
    INDEX idx_reviews_is_latest (is_latest),

    FULLTEXT ftx_reviews_content (content)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

/* REVIEW_VOTES */
CREATE TABLE IF NOT EXISTS review_votes (
    root_review_id BIGINT UNSIGNED NOT NULL,
    account_id BIGINT UNSIGNED NOT NULL,
    vote_type ENUM('UPVOTE', 'DOWNVOTE') NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,

    -- Primary Key
    CONSTRAINT pk_review_votes PRIMARY KEY (root_review_id, account_id),

    -- Unique Constraints
    -- (None in this table)

    -- Foreign Keys
    CONSTRAINT fk_review_votes_root_review_id FOREIGN KEY (root_review_id) REFERENCES reviews(id) ON DELETE CASCADE,
    CONSTRAINT fk_review_votes_account_id FOREIGN KEY (account_id) REFERENCES accounts(id) ON DELETE CASCADE,

    -- Check Constraints
    -- (None in this table)

    -- Indexes
    INDEX idx_review_votes_root_review_id_created_at (root_review_id, created_at DESC),
    INDEX idx_review_votes_root_review_id_vote_type (root_review_id, vote_type),
    INDEX idx_review_votes_account_id (account_id),
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
