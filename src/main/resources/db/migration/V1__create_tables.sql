CREATE TABLE accounts (
    id bigint GENERATED  ALWAYS AS IDENTITY PRIMARY KEY ,
    name varchar(100) NOT NULL,
    balance bigint NOT NULL,
    created_at timestamptz NOT NULL,

    CONSTRAINT accounts_balance_not_negative CHECK(balance >= 0)
);

CREATE TABLE transfers(
    id bigint GENERATED ALWAYS  AS IDENTITY  PRIMARY KEY ,
    from_account_id bigint NOT NULL REFERENCES accounts (id),
    to_account_id   bigint NOT NULL REFERENCES accounts (id),

    amount bigint NOT NULL ,
    created_at timestamptz NOT NULL ,

    CONSTRAINT transfers_different_accounts CHECK (from_account_id != to_account_id),
    CONSTRAINT amount_one_or_more CHECK ( amount >= 1 )
);

CREATE TABLE transactions(
    id bigint GENERATED  ALWAYS  AS IDENTITY  PRIMARY KEY ,
    account_id bigint NOT NULL REFERENCES accounts (id),
    transfer_id bigint REFERENCES transfers (id),

    type varchar(20) NOT NULL ,
    amount bigint NOT NULL,
    balance_after bigint NOT NULL ,
    created_at timestamptz NOT NULL ,


    CONSTRAINT type_check CHECK (type IN('DEPOSIT','TRANSFER_OUT','TRANSFER_IN')),
    CONSTRAINT amount_one_or_more CHECK ( amount >= 1 ),
    CONSTRAINT deposit_has_no_transfer CHECK ((type = 'DEPOSIT') = (transfer_id IS NULL))
);