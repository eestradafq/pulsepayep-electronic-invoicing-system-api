CREATE TABLE company
(
    id                   BIGINT IDENTITY (1,1) PRIMARY KEY,
    trade_name           NVARCHAR(255) NOT NULL,
    business_name        NVARCHAR(255) NULL,
    ruc                  VARCHAR(11)   NOT NULL,
    address_line         NVARCHAR(MAX) NOT NULL,
    ubigeo_code          CHAR(6)       NULL,
    department           NVARCHAR(100) NULL,
    province             NVARCHAR(100) NULL,
    district             NVARCHAR(100) NULL,
    phone_number         VARCHAR(50)   NULL,
    email                NVARCHAR(255) NULL,
    website_url          NVARCHAR(255) NULL,
    sunat_operation_mode CHAR(1)       NOT NULL,
    sunat_sending_type   CHAR(1)       NOT NULL,
    logo                 NVARCHAR(200) NULL,
    logo_mime_type       VARCHAR(50)   NULL,
    created_date         DATETIME      NOT NULL,
    modified_date        DATETIME      NULL,
    created_by           NVARCHAR(128) NOT NULL,
    modified_by          NVARCHAR(128) NULL,
    is_active            BIT           NOT NULL,
);

CREATE TABLE sunat_configuration
(
    id                             BIGINT PRIMARY KEY,
    company_id                     BIGINT        NOT NULL,
    ruc                            VARCHAR(11)   NOT NULL,
    sol_user                       VARCHAR(50)   NOT NULL,
    sol_password_encrypted         NVARCHAR(MAX) NOT NULL,
    certificate_pfx                NVARCHAR(200) NULL,
    certificate_password_encrypted NVARCHAR(MAX) NULL,
    certificate_expiry_date        DATETIME      NULL,
    api_service_url                NVARCHAR(255) NOT NULL,
    api_client_id_encrypted        NVARCHAR(MAX) NULL,
    api_client_secret_encrypted    NVARCHAR(MAX) NULL,
    environment                    CHAR(4)       NOT NULL,
    pse_provider                   NVARCHAR(100) NULL,
    created_date                   DATETIME      NOT NULL,
    modified_date                  DATETIME      NULL,
    created_by                     NVARCHAR(128) NOT NULL,
    modified_by                    NVARCHAR(128) NULL,
    CONSTRAINT FK_sunat_configuration_company FOREIGN KEY (company_id) REFERENCES company (id)
);

CREATE TABLE smtp_configuration
(
    id                      BIGINT IDENTITY (1,1) PRIMARY KEY,
    company_id              BIGINT        NOT NULL,
    smtp_host               NVARCHAR(255) NOT NULL,
    smtp_port               INT           NOT NULL,
    smtp_user               NVARCHAR(255) NOT NULL,
    smtp_password_encrypted NVARCHAR(MAX) NOT NULL,
    encryption_type         VARCHAR(10)   NOT NULL,
    from_email              NVARCHAR(255) NOT NULL,
    from_name               NVARCHAR(100) NULL,
    created_date            DATETIME      NOT NULL,
    modified_date           DATETIME      NULL,
    created_by              NVARCHAR(128) NOT NULL,
    modified_by             NVARCHAR(128) NULL,
    is_active               BIT           NOT NULL,
    CONSTRAINT FK_smtp_configuration_company FOREIGN KEY (company_id) REFERENCES company (id)
);

CREATE TABLE sunat_catalog
(
    id            BIGINT IDENTITY (1,1) PRIMARY KEY,
    catalog_type  VARCHAR(50)   NOT NULL,
    code          VARCHAR(10)   NOT NULL,
    description   NVARCHAR(255) NOT NULL,
    unnece_code   VARCHAR(10)   NULL,
    parent_code   VARCHAR(10)   NULL,
    is_active     BIT           NOT NULL,
    created_date  DATETIME      NOT NULL,
    modified_date DATETIME      NULL,
    created_by    NVARCHAR(128) NOT NULL,
    modified_by   NVARCHAR(128) NULL,
);

CREATE TABLE document_series
(
    id                  BIGINT IDENTITY (1,1) PRIMARY KEY,
    company_id          BIGINT        NOT NULL,
    document_type_code  CHAR(2)       NOT NULL,
    series              VARCHAR(4)    NOT NULL,
    current_correlative INT           NOT NULL,
    max_correlative     INT           NOT NULL,
    is_active           BIT           NOT NULL,
    created_date        DATETIME      NOT NULL,
    modified_date       DATETIME      NULL,
    created_by          NVARCHAR(128) NOT NULL,
    modified_by         NVARCHAR(128) NULL,

    CONSTRAINT FK_document_series_company FOREIGN KEY (company_id) REFERENCES company (id)
);

CREATE TABLE role
(
    id            BIGINT IDENTITY (1,1) PRIMARY KEY,
    name          NVARCHAR(100) NOT NULL,
    description   NVARCHAR(255) NULL,
    is_active     BIT           NOT NULL,
    created_date  DATETIME      NOT NULL,
    modified_date DATETIME      NULL,
    created_by    NVARCHAR(128) NOT NULL,
    modified_by   NVARCHAR(128) NULL,
);

CREATE TABLE permission
(
    id            BIGINT IDENTITY (1,1) PRIMARY KEY,
    name          NVARCHAR(100) NOT NULL,
    description   NVARCHAR(255) NULL,
    module_name   NVARCHAR(100) NOT NULL,
    action_type   NVARCHAR(50)  NOT NULL,
    resource      NVARCHAR(100) NULL,
    created_date  DATETIME      NOT NULL,
    modified_date DATETIME      NULL,
    created_by    NVARCHAR(128) NOT NULL,
    modified_by   NVARCHAR(128) NULL,
);

CREATE TABLE role_permission
(
    id            BIGINT IDENTITY (1,1) PRIMARY KEY,
    role_id       BIGINT        NOT NULL,
    permission_id BIGINT        NOT NULL,
    granted_date  DATETIME      NOT NULL,
    granted_by    NVARCHAR(128) NOT NULL,

    CONSTRAINT FK_role_permission_role FOREIGN KEY (role_id) REFERENCES role (id),
    CONSTRAINT FK_role_permission_permission FOREIGN KEY (permission_id) REFERENCES permission (id)
);

CREATE TABLE [user]
(
    id                         BIGINT IDENTITY (1,1) PRIMARY KEY,
    first_name                 NVARCHAR(100) NOT NULL,
    last_name                  NVARCHAR(100) NOT NULL,
    username                   NVARCHAR(100) NOT NULL,
    email                      NVARCHAR(255) NOT NULL,
    phone_number               NVARCHAR(50)  NULL,
    profile_image              NVARCHAR(100) NULL,
    document_type              VARCHAR(15)   NOT NULL,
    document_number            VARCHAR(15)   NOT NULL,
    password_hash              NVARCHAR(300) NOT NULL,
    is_account_non_expired     BIT           NOT NULL,
    is_account_non_locked      BIT           NOT NULL,
    is_credentials_non_expired BIT           NOT NULL,
    is_enabled                 BIT           NOT NULL,
    is_active                  BIT           NOT NULL,
    created_date               DATETIME      NOT NULL,
    modified_date              DATETIME      NULL,
    created_by                 NVARCHAR(128) NOT NULL,
    modified_by                NVARCHAR(128) NULL,
);

CREATE TABLE user_role
(
    id            BIGINT IDENTITY (1,1) PRIMARY KEY,
    user_id       BIGINT        NOT NULL,
    role_id       BIGINT        NOT NULL,
    assigned_date DATETIME      NOT NULL,
    assigned_by   NVARCHAR(128) NOT NULL,

    CONSTRAINT FK_user_role_user FOREIGN KEY (user_id) REFERENCES [user] (id),
    CONSTRAINT FK_user_role_role FOREIGN KEY (role_id) REFERENCES role (id)
);

CREATE TABLE refresh_token
(
    id           BIGINT IDENTITY (1,1) PRIMARY KEY,
    user_id      BIGINT        NOT NULL,
    token        NVARCHAR(255) NOT NULL UNIQUE,
    expiry_date  DATETIME      NOT NULL,
    created_date DATETIME DEFAULT GETDATE(),
    revoked      BIT      DEFAULT 0,
    CONSTRAINT FK_refresh_token_user FOREIGN KEY (user_id) REFERENCES [user] (id)
);

CREATE TABLE warehouse
(
    id                BIGINT IDENTITY (1,1) PRIMARY KEY,
    company_id        BIGINT        NOT NULL,
    name              NVARCHAR(255) NOT NULL,
    address           NVARCHAR(500) NULL,
    ubigeo_code       CHAR(6)       NULL,
    warehouse_code    VARCHAR(20)   NULL,
    is_main_warehouse BIT           NOT NULL,
    is_active         BIT           NOT NULL,
    created_date      DATETIME      NOT NULL,
    modified_date     DATETIME      NULL,
    created_by        NVARCHAR(128) NOT NULL,
    modified_by       NVARCHAR(128) NULL,

    CONSTRAINT FK_warehouse_company FOREIGN KEY (company_id) REFERENCES company (id)
);

CREATE TABLE category
(
    id                 BIGINT IDENTITY (1,1) PRIMARY KEY,
    company_id         BIGINT        NOT NULL,
    parent_category_id BIGINT        NULL,
    name               NVARCHAR(255) NOT NULL,
    description        NVARCHAR(MAX) NULL,
    category_level     INT           NOT NULL,
    sort_order         INT           NULL,
    is_active          BIT           NOT NULL,
    created_date       DATETIME      NOT NULL,
    modified_date      DATETIME      NULL,
    created_by         NVARCHAR(128) NOT NULL,
    modified_by        NVARCHAR(128) NULL,

    CONSTRAINT FK_category_company FOREIGN KEY (company_id) REFERENCES company (id),
    CONSTRAINT FK_category_parent FOREIGN KEY (parent_category_id) REFERENCES category (id)
);

CREATE TABLE unit_measure
(
    id                   BIGINT IDENTITY (1,1) PRIMARY KEY,
    base_unit_measure_id BIGINT         NULL,
    name                 NVARCHAR(100)  NOT NULL,
    abbreviation         NVARCHAR(10)   NOT NULL,
    sunat_code           VARCHAR(10)    NOT NULL,
    equivalence          DECIMAL(18, 4) NOT NULL,
    is_active            BIT            NOT NULL,
    created_date         DATETIME       NOT NULL,
    modified_date        DATETIME       NULL,
    created_by           NVARCHAR(128)  NOT NULL,
    modified_by          NVARCHAR(128)  NULL,

    CONSTRAINT FK_unit_measure_base FOREIGN KEY (base_unit_measure_id) REFERENCES unit_measure (id)
);

CREATE TABLE customer
(
    id              BIGINT IDENTITY (1,1) PRIMARY KEY,
    company_id      BIGINT         NOT NULL,
    document_type   VARCHAR(15)    NOT NULL,
    document_number VARCHAR(20)    NOT NULL,
    first_name      NVARCHAR(100)  NULL,
    last_name       NVARCHAR(100)  NULL,
    business_name   NVARCHAR(255)  NULL,
    trade_name      NVARCHAR(255)  NULL,
    address         NVARCHAR(MAX)  NULL,
    ubigeo_code     CHAR(6)        NULL,
    department      NVARCHAR(100)  NULL,
    province        NVARCHAR(100)  NULL,
    district        NVARCHAR(100)  NULL,
    email           NVARCHAR(255)  NULL,
    phone_number    NVARCHAR(50)   NULL,
    mobile_number   NVARCHAR(50)   NULL,
    customer_type   CHAR(1)        NOT NULL,
    credit_limit    DECIMAL(18, 2) NULL,
    payment_days    INT            NULL,
    is_active       BIT            NOT NULL,
    created_date    DATETIME       NOT NULL,
    modified_date   DATETIME       NULL,
    created_by      NVARCHAR(128)  NOT NULL,
    modified_by     NVARCHAR(128)  NULL,

    CONSTRAINT FK_customer_company FOREIGN KEY (company_id) REFERENCES company (id)
);

CREATE TABLE supplier
(
    id              BIGINT IDENTITY (1,1) PRIMARY KEY,
    company_id      BIGINT        NOT NULL,
    document_type   VARCHAR(15)   NOT NULL,
    document_number VARCHAR(20)   NOT NULL,
    business_name   NVARCHAR(255) NOT NULL,
    trade_name      NVARCHAR(255) NULL,
    address         NVARCHAR(500) NULL,
    department      NVARCHAR(100) NULL,
    city            NVARCHAR(100) NULL,
    district        NVARCHAR(100) NULL,
    ubigeo_code     CHAR(6)       NULL,
    phone_number    NVARCHAR(50)  NULL,
    mobile_number   NVARCHAR(50)  NULL,
    email           NVARCHAR(255) NULL,
    contact_person  NVARCHAR(255) NULL,
    payment_days    INT           NULL,
    is_active       BIT           NOT NULL,
    created_date    DATETIME      NOT NULL,
    modified_date   DATETIME      NULL,
    created_by      NVARCHAR(128) NOT NULL,
    modified_by     NVARCHAR(128) NULL,

    CONSTRAINT FK_supplier_company FOREIGN KEY (company_id) REFERENCES company (id)
);

CREATE TABLE item
(
    id                    BIGINT IDENTITY (1,1) PRIMARY KEY,
    company_id            BIGINT         NOT NULL,
    warehouse_id          BIGINT         NOT NULL,
    category_id           BIGINT         NOT NULL,
    unit_measure_id       BIGINT         NOT NULL,
    item_type             CHAR(1)        NOT NULL,
    item_code             VARCHAR(50)    NULL,
    barcode               VARCHAR(100)   NULL,
    name                  NVARCHAR(255)  NOT NULL,
    description           NVARCHAR(MAX)  NULL,
    brand                 NVARCHAR(100)  NULL,
    model                 NVARCHAR(100)  NULL,
    image                 NVARCHAR(200)  NULL,
    image_mime_type       VARCHAR(50)    NULL,
    purchase_price        DECIMAL(18, 4) NOT NULL,
    sale_price            DECIMAL(18, 4) NOT NULL,
    wholesale_price       DECIMAL(18, 4) NULL,
    distributor_price     DECIMAL(18, 4) NULL,
    current_stock         DECIMAL(18, 4) NOT NULL,
    minimum_stock         DECIMAL(18, 4) NOT NULL,
    maximum_stock         DECIMAL(18, 4) NULL,
    stock_control_enabled BIT            NOT NULL,
    sunat_product_code    NVARCHAR(50)   NULL,
    igv_tax_type_code     CHAR(4)        NOT NULL,
    igv_affectation_code  CHAR(2)        NOT NULL,
    isc_applicable        BIT            NOT NULL,
    isc_type              VARCHAR(10)    NULL,
    icbper_applicable     BIT            NOT NULL,
    icbper_amount         DECIMAL(18, 4) NOT NULL,
    weight                DECIMAL(18, 4) NULL,
    batch_lot             NVARCHAR(100)  NULL,
    sanitary_registration NVARCHAR(255)  NULL,
    manufacturer          NVARCHAR(255)  NULL,
    origin_country        CHAR(2)        NULL,
    manufacturing_date    DATE           NULL,
    expiry_date           DATE           NULL,
    units_sold            INT            NOT NULL,
    total_sales_amount    DECIMAL(18, 2) NOT NULL,
    last_sale_date        DATE           NULL,
    is_active             BIT            NOT NULL,
    created_date          DATETIME       NOT NULL,
    modified_date         DATETIME       NULL,
    created_by            NVARCHAR(128)  NOT NULL,
    modified_by           NVARCHAR(128)  NULL,

    CONSTRAINT FK_item_company FOREIGN KEY (company_id) REFERENCES company (id),
    CONSTRAINT FK_item_warehouse FOREIGN KEY (warehouse_id) REFERENCES warehouse (id),
    CONSTRAINT FK_item_category FOREIGN KEY (category_id) REFERENCES category (id),
    CONSTRAINT FK_item_unit_measure FOREIGN KEY (unit_measure_id) REFERENCES unit_measure (id)
);

CREATE TABLE item_price_history
(
    id             BIGINT IDENTITY (1,1) PRIMARY KEY,
    item_id        BIGINT         NOT NULL,
    price_type     VARCHAR(20)    NOT NULL,
    previous_price DECIMAL(18, 4) NULL,
    new_price      DECIMAL(18, 4) NOT NULL,
    change_reason  NVARCHAR(500)  NULL,
    changed_date   DATETIME       NOT NULL,
    changed_by     NVARCHAR(128)  NOT NULL,

    CONSTRAINT FK_item_price_history_item FOREIGN KEY (item_id) REFERENCES item (id)
);

CREATE TABLE price_level
(
    id            BIGINT IDENTITY (1,1) PRIMARY KEY,
    item_id       BIGINT         NOT NULL,
    level_name    VARCHAR(50)    NOT NULL,
    price         DECIMAL(18, 4) NOT NULL,
    min_quantity  DECIMAL(18, 4) NOT NULL,
    max_quantity  DECIMAL(18, 4) NULL,
    is_active     BIT            NOT NULL,
    created_date  DATETIME       NOT NULL,
    modified_date DATETIME       NULL,
    created_by    NVARCHAR(128)  NOT NULL,
    modified_by   NVARCHAR(128)  NULL,

    CONSTRAINT FK_price_level_item FOREIGN KEY (item_id) REFERENCES item (id)
);

CREATE TABLE purchase
(
    id                 BIGINT IDENTITY (1,1) PRIMARY KEY,
    user_id            BIGINT         NOT NULL,
    company_id         BIGINT         NOT NULL,
    supplier_id        BIGINT         NOT NULL,
    warehouse_id       BIGINT         NOT NULL,
    document_type      VARCHAR(10)    NOT NULL,
    series             VARCHAR(10)    NOT NULL,
    document_number    VARCHAR(20)    NOT NULL,
    purchase_date      DATE           NOT NULL,
    due_date           DATE           NULL,
    currency_code      CHAR(3)        NOT NULL,
    exchange_rate      DECIMAL(18, 6) NOT NULL,
    subtotal           DECIMAL(18, 2) NOT NULL,
    igv_amount         DECIMAL(18, 2) NOT NULL,
    isc_amount         DECIMAL(18, 2) NOT NULL,
    icbper_amount      DECIMAL(18, 2) NOT NULL,
    other_taxes_amount DECIMAL(18, 2) NOT NULL,
    total_amount       DECIMAL(18, 2) NOT NULL,
    purchase_status    VARCHAR(20)    NOT NULL,
    payment_status     VARCHAR(20)    NOT NULL,
    reception_status   VARCHAR(20)    NOT NULL,
    notes              NVARCHAR(MAX)  NULL,
    received_date      DATETIME       NULL,
    created_date       DATETIME       NOT NULL,
    modified_date      DATETIME       NULL,
    created_by         NVARCHAR(128)  NOT NULL,
    modified_by        NVARCHAR(128)  NULL,

    CONSTRAINT FK_purchase_company FOREIGN KEY (company_id) REFERENCES company (id),
    CONSTRAINT FK_purchase_supplier FOREIGN KEY (supplier_id) REFERENCES supplier (id),
    CONSTRAINT FK_purchase_warehouse FOREIGN KEY (warehouse_id) REFERENCES warehouse (id),
    CONSTRAINT FK_purchase_user FOREIGN KEY (user_id) REFERENCES [user] (id)
);

CREATE TABLE purchase_detail
(
    id                  BIGINT IDENTITY (1,1) PRIMARY KEY,
    purchase_id         BIGINT         NOT NULL,
    item_id             BIGINT         NOT NULL,
    unit_measure_id     BIGINT         NOT NULL,
    line_number         INT            NOT NULL,
    quantity            DECIMAL(18, 4) NOT NULL,
    unit_cost           DECIMAL(18, 4) NOT NULL,
    discount_percentage DECIMAL(5, 2)  NOT NULL,
    discount_amount     DECIMAL(18, 2) NOT NULL,
    line_subtotal       DECIMAL(18, 2) NOT NULL,
    line_igv_amount     DECIMAL(18, 2) NOT NULL,
    line_isc_amount     DECIMAL(18, 2) NOT NULL,
    line_icbper_amount  DECIMAL(18, 2) NOT NULL,
    line_total_amount   DECIMAL(18, 2) NOT NULL,
    received_quantity   DECIMAL(18, 4) NOT NULL,
    pending_quantity    DECIMAL(18, 4) NOT NULL,
    notes               NVARCHAR(500)  NULL,
    created_date        DATETIME       NOT NULL,

    CONSTRAINT FK_purchase_detail_purchase FOREIGN KEY (purchase_id) REFERENCES purchase (id),
    CONSTRAINT FK_purchase_detail_item FOREIGN KEY (item_id) REFERENCES item (id),
    CONSTRAINT FK_purchase_detail_unit_measure FOREIGN KEY (unit_measure_id) REFERENCES unit_measure (id)
);

CREATE TABLE inventory
(
    id                 BIGINT IDENTITY (1,1) PRIMARY KEY,
    user_id            BIGINT         NOT NULL,
    item_id            BIGINT         NOT NULL,
    warehouse_id       BIGINT         NOT NULL,
    current_stock      DECIMAL(18, 4) NOT NULL,
    minimum_stock      DECIMAL(18, 4) NOT NULL,
    maximum_stock      DECIMAL(18, 4) NULL,
    reserved_stock     DECIMAL(18, 4) NOT NULL,
    available_stock    DECIMAL(18, 4) NOT NULL,
    average_cost       DECIMAL(18, 4) NOT NULL,
    last_purchase_cost DECIMAL(18, 4) NOT NULL,
    last_movement_date DATETIME       NULL,
    reorder_point      DECIMAL(18, 4) NULL,
    last_updated_date  DATETIME       NOT NULL,
    created_date       DATETIME       NOT NULL,
    modified_date      DATETIME       NULL,
    created_by         NVARCHAR(128)  NOT NULL,
    modified_by        NVARCHAR(128)  NULL,

    CONSTRAINT FK_inventory_item FOREIGN KEY (item_id) REFERENCES item (id),
    CONSTRAINT FK_inventory_warehouse FOREIGN KEY (warehouse_id) REFERENCES warehouse (id),
    CONSTRAINT FK_inventory_user FOREIGN KEY (user_id) REFERENCES [user] (id)
);

CREATE TABLE inventory_movement
(
    id                        BIGINT IDENTITY (1,1) PRIMARY KEY,
    user_id                   BIGINT         NOT NULL,
    item_id                   BIGINT         NOT NULL,
    warehouse_id              BIGINT         NOT NULL,
    movement_date             DATETIME       NOT NULL,
    movement_type             VARCHAR(20)    NOT NULL,
    transaction_type          VARCHAR(20)    NOT NULL,
    reference_document_type   VARCHAR(50)    NULL,
    reference_document_id     BIGINT         NULL,
    reference_document_number VARCHAR(100)   NULL,
    quantity                  DECIMAL(18, 4) NOT NULL,
    unit_cost                 DECIMAL(18, 4) NOT NULL,
    total_cost                DECIMAL(18, 2) NOT NULL,
    previous_stock            DECIMAL(18, 4) NOT NULL,
    new_stock                 DECIMAL(18, 4) NOT NULL,
    previous_average_cost     DECIMAL(18, 4) NOT NULL,
    new_average_cost          DECIMAL(18, 4) NOT NULL,
    batch_lot                 NVARCHAR(100)  NULL,
    expiry_date               DATE           NULL,
    notes                     NVARCHAR(500)  NULL,
    created_date              DATETIME       NOT NULL,
    created_by                NVARCHAR(128)  NOT NULL,

    CONSTRAINT FK_inventory_movement_item FOREIGN KEY (item_id) REFERENCES item (id),
    CONSTRAINT FK_inventory_movement_warehouse FOREIGN KEY (warehouse_id) REFERENCES warehouse (id),
    CONSTRAINT FK_inventory_movement_user FOREIGN KEY (user_id) REFERENCES [user] (id)
);

CREATE TABLE kardex
(
    id                 BIGINT IDENTITY (1,1) PRIMARY KEY,
    user_id            BIGINT         NOT NULL,
    item_id            BIGINT         NOT NULL,
    warehouse_id       BIGINT         NOT NULL,
    movement_date      DATETIME       NOT NULL,
    movement_type      CHAR(1)        NOT NULL,
    reference_type     VARCHAR(20)    NOT NULL,
    reference_id       BIGINT         NULL,
    reference_document VARCHAR(100)   NULL,
    quantity_in        DECIMAL(18, 4) NOT NULL,
    quantity_out       DECIMAL(18, 4) NOT NULL,
    unit_cost          DECIMAL(18, 4) NOT NULL,
    total_value        DECIMAL(18, 2) NOT NULL,
    balance_quantity   DECIMAL(18, 4) NOT NULL,
    average_cost       DECIMAL(18, 4) NOT NULL,
    balance_value      DECIMAL(18, 2) NOT NULL,
    batch_lot          NVARCHAR(100)  NULL,
    expiry_date        DATE           NULL,
    created_date       DATETIME       NOT NULL,
    created_by         NVARCHAR(128)  NOT NULL,

    CONSTRAINT FK_kardex_item FOREIGN KEY (item_id) REFERENCES item (id),
    CONSTRAINT FK_kardex_warehouse FOREIGN KEY (warehouse_id) REFERENCES warehouse (id),
    CONSTRAINT FK_kardex_user FOREIGN KEY (user_id) REFERENCES [user] (id)
);

CREATE TABLE cash_session
(
    id                       BIGINT IDENTITY (1,1) PRIMARY KEY,
    user_id                  BIGINT         NOT NULL,
    company_id               BIGINT         NOT NULL,
    warehouse_id             BIGINT         NOT NULL,
    session_date             DATE           NOT NULL,
    opening_time             DATETIME       NOT NULL,
    closing_time             DATETIME       NULL,
    session_status           VARCHAR(20)    NOT NULL,
    opening_amount           DECIMAL(18, 2) NOT NULL,
    total_sales              DECIMAL(18, 2) NOT NULL,
    total_payments           DECIMAL(18, 2) NOT NULL,
    total_expenses           DECIMAL(18, 2) NOT NULL,
    total_income             DECIMAL(18, 2) NOT NULL,
    calculated_closing       DECIMAL(18, 2) NOT NULL,
    actual_closing           DECIMAL(18, 2) NULL,
    difference               DECIMAL(18, 2) NULL,
    vouchers_count           INT            NOT NULL,
    first_voucher_number     VARCHAR(20)    NULL,
    last_voucher_number      VARCHAR(20)    NULL,
    cancelled_vouchers_count INT            NOT NULL,
    notes                    NVARCHAR(MAX)  NULL,
    created_date             DATETIME       NOT NULL,
    modified_date            DATETIME       NULL,
    created_by               NVARCHAR(128)  NOT NULL,
    modified_by              NVARCHAR(128)  NULL,

    CONSTRAINT FK_cash_session_company FOREIGN KEY (company_id) REFERENCES company (id),
    CONSTRAINT FK_cash_session_warehouse FOREIGN KEY (warehouse_id) REFERENCES warehouse (id),
    CONSTRAINT FK_cash_session_user FOREIGN KEY (user_id) REFERENCES [user] (id)
);

CREATE TABLE cash_movement
(
    id                      BIGINT IDENTITY (1,1) PRIMARY KEY,
    user_id                 BIGINT         NOT NULL,
    cash_session_id         BIGINT         NOT NULL,
    movement_type           VARCHAR(20)    NOT NULL,
    concept                 VARCHAR(100)   NOT NULL,
    amount                  DECIMAL(18, 2) NOT NULL,
    payment_method          VARCHAR(20)    NOT NULL,
    reference_document_type VARCHAR(20)    NULL,
    reference_document_id   BIGINT         NULL,
    reference_number        VARCHAR(50)    NULL,
    beneficiary_name        NVARCHAR(255)  NULL,
    description             NVARCHAR(500)  NULL,
    receipt_image           NVARCHAR(200)  NULL,
    previous_balance        DECIMAL(18, 2) NOT NULL,
    new_balance             DECIMAL(18, 2) NOT NULL,
    movement_date           DATETIME       NOT NULL,
    created_date            DATETIME       NOT NULL,
    created_by              NVARCHAR(128)  NOT NULL,

    CONSTRAINT FK_cash_movement_session FOREIGN KEY (cash_session_id) REFERENCES cash_session (id),
    CONSTRAINT FK_cash_movement_user FOREIGN KEY (user_id) REFERENCES [user] (id)
);

CREATE TABLE voucher
(
    id                           BIGINT IDENTITY (1,1) PRIMARY KEY,
    user_id                      BIGINT         NOT NULL,
    company_id                   BIGINT         NOT NULL,
    document_series_id           BIGINT         NOT NULL,
    customer_id                  BIGINT         NOT NULL,
    referenced_voucher_id        BIGINT         NULL,
    cash_session_id              BIGINT         NULL,
    document_type_code           CHAR(2)        NOT NULL,
    series                       VARCHAR(4)     NOT NULL,
    correlative                  INT            NOT NULL,
    issue_date                   DATE           NOT NULL,
    due_date                     DATE           NULL,
    customer_document_type       VARCHAR(15)    NOT NULL,
    customer_document_number     VARCHAR(20)    NOT NULL,
    customer_name                NVARCHAR(255)  NOT NULL,
    customer_address             NVARCHAR(500)  NULL,
    reference_document_type_code CHAR(2)        NULL,
    reference_series             VARCHAR(4)     NULL,
    reference_correlative        INT            NULL,
    reference_issue_date         DATE           NULL,
    modification_reason_code     CHAR(2)        NULL,
    modification_reason          NVARCHAR(255)  NULL,
    currency_code                CHAR(3)        NOT NULL,
    exchange_rate                DECIMAL(18, 6) NULL,
    total_taxed_amount           DECIMAL(18, 2) NOT NULL,
    total_unaffected_amount      DECIMAL(18, 2) NOT NULL,
    total_exempt_amount          DECIMAL(18, 2) NOT NULL,
    total_free_amount            DECIMAL(18, 2) NOT NULL,
    total_discount_amount        DECIMAL(18, 2) NOT NULL,
    total_igv_amount             DECIMAL(18, 2) NOT NULL,
    total_isc_amount             DECIMAL(18, 2) NOT NULL,
    total_icbper_amount          DECIMAL(18, 2) NOT NULL,
    total_other_taxes_amount     DECIMAL(18, 2) NOT NULL,
    total_amount                 DECIMAL(18, 2) NOT NULL,
    payment_method               VARCHAR(20)    NOT NULL,
    installments_count           INT            NULL,
    internal_status              VARCHAR(20)    NOT NULL,
    sunat_status                 VARCHAR(20)    NOT NULL,
    xml_hash                     VARCHAR(100)   NULL,
    xml_content                  TEXT           NULL,
    xml_file_path                NVARCHAR(500)  NULL,
    cdr_zip_base64               TEXT           NULL,
    cdr_file_path                NVARCHAR(500)  NULL,
    sunat_ticket                 VARCHAR(50)    NULL,
    sunat_response_code          CHAR(4)        NULL,
    sunat_response_description   TEXT           NULL,
    signed_date                  DATETIME       NULL,
    sent_to_sunat_date           DATETIME       NULL,
    accepted_by_sunat_date       DATETIME       NULL,
    void_date                    DATE           NULL,
    void_reason_code             CHAR(2)        NULL,
    void_reason                  NVARCHAR(255)  NULL,
    qr_code_data                 NVARCHAR(MAX)  NULL,
    pdf_file_path                NVARCHAR(500)  NULL,
    created_date                 DATETIME       NOT NULL,
    modified_date                DATETIME       NULL,
    created_by                   NVARCHAR(128)  NOT NULL,
    modified_by                  NVARCHAR(128)  NULL,

    CONSTRAINT FK_voucher_company FOREIGN KEY (company_id) REFERENCES company (id),
    CONSTRAINT FK_voucher_document_series FOREIGN KEY (document_series_id) REFERENCES document_series (id),
    CONSTRAINT FK_voucher_customer FOREIGN KEY (customer_id) REFERENCES customer (id),
    CONSTRAINT FK_voucher_cash_session FOREIGN KEY (cash_session_id) REFERENCES cash_session (id),
    CONSTRAINT FK_voucher_referenced_voucher FOREIGN KEY (referenced_voucher_id) REFERENCES voucher (id),
    CONSTRAINT FK_voucher_user FOREIGN KEY (user_id) REFERENCES [user] (id)
);

CREATE TABLE voucher_detail
(
    id                     BIGINT IDENTITY (1,1) PRIMARY KEY,
    voucher_id             BIGINT         NOT NULL,
    item_id                BIGINT         NULL,
    line_number            INT            NOT NULL,
    item_code              VARCHAR(50)    NULL,
    item_description       NVARCHAR(255)  NOT NULL,
    sunat_product_code     NVARCHAR(50)   NULL,
    unit_measure_code      VARCHAR(10)    NOT NULL,
    quantity               DECIMAL(18, 4) NOT NULL,
    unit_value             DECIMAL(18, 4) NOT NULL,
    unit_price             DECIMAL(18, 4) NOT NULL,
    discount_percentage    DECIMAL(5, 2)  NOT NULL,
    discount_amount        DECIMAL(18, 2) NOT NULL,
    line_taxed_amount      DECIMAL(18, 2) NOT NULL,
    line_unaffected_amount DECIMAL(18, 2) NOT NULL,
    line_exempt_amount     DECIMAL(18, 2) NOT NULL,
    line_free_amount       DECIMAL(18, 2) NOT NULL,
    igv_affectation_code   CHAR(2)        NOT NULL,
    igv_rate               DECIMAL(5, 2)  NOT NULL,
    igv_amount             DECIMAL(18, 2) NOT NULL,
    isc_type_code          CHAR(2)        NULL,
    isc_rate               DECIMAL(5, 2)  NULL,
    isc_amount             DECIMAL(18, 2) NOT NULL,
    icbper_applicable      BIT            NOT NULL,
    icbper_amount          DECIMAL(18, 2) NOT NULL,
    other_taxes_amount     DECIMAL(18, 2) NOT NULL,
    total_line_amount      DECIMAL(18, 2) NOT NULL,
    batch_lot              NVARCHAR(100)  NULL,
    expiry_date            DATE           NULL,
    created_date           DATETIME       NOT NULL,

    CONSTRAINT FK_voucher_detail_voucher FOREIGN KEY (voucher_id) REFERENCES voucher (id),
    CONSTRAINT FK_voucher_detail_item FOREIGN KEY (item_id) REFERENCES item (id)
);

CREATE TABLE cancellation_summary
(
    id                         BIGINT IDENTITY (1,1) PRIMARY KEY,
    user_id                    BIGINT         NOT NULL,
    company_id                 BIGINT         NOT NULL,
    summary_date               DATE           NOT NULL,
    document_type_code         CHAR(2)        NOT NULL,
    correlative                INT            NOT NULL,
    xml_filename               VARCHAR(255)   NOT NULL,
    xml_content                TEXT           NULL,
    sunat_ticket               VARCHAR(50)    NULL,
    sunat_status               VARCHAR(20)    NOT NULL,
    sunat_response_code        CHAR(4)        NULL,
    sunat_response_description TEXT           NULL,
    cdr_zip_base64             TEXT           NULL,
    vouchers_count             INT            NOT NULL,
    total_cancelled_amount     DECIMAL(18, 2) NOT NULL,
    created_date               DATETIME       NOT NULL,
    modified_date              DATETIME       NULL,
    created_by                 NVARCHAR(128)  NOT NULL,

    CONSTRAINT FK_cancellation_summary_company FOREIGN KEY (company_id) REFERENCES company (id),
    CONSTRAINT FK_cancellation_summary_user FOREIGN KEY (user_id) REFERENCES [user] (id)
);

CREATE TABLE cancellation_summary_detail
(
    id                      BIGINT IDENTITY (1,1) PRIMARY KEY,
    cancellation_summary_id BIGINT         NOT NULL,
    voucher_id              BIGINT         NOT NULL,
    line_number             INT            NOT NULL,
    document_type_code      CHAR(2)        NOT NULL,
    series                  VARCHAR(4)     NOT NULL,
    correlative             INT            NOT NULL,
    issue_date              DATE           NOT NULL,
    total_amount            DECIMAL(18, 2) NOT NULL,
    currency_code           CHAR(3)        NOT NULL,
    void_reason_code        CHAR(2)        NOT NULL,
    void_reason_description NVARCHAR(255)  NOT NULL,
    created_date            DATETIME       NOT NULL,
    CONSTRAINT FK_cancellation_summary_detail_cancellation_summary FOREIGN KEY (cancellation_summary_id) REFERENCES cancellation_summary (id),
    CONSTRAINT FK_cancellation_summary_detail_voucher FOREIGN KEY (voucher_id) REFERENCES voucher (id)
);

CREATE TABLE pending_credit
(
    id                  BIGINT IDENTITY (1,1) PRIMARY KEY,
    user_id             BIGINT         NOT NULL,
    company_id          BIGINT         NOT NULL,
    voucher_id          BIGINT         NOT NULL,
    customer_id         BIGINT         NOT NULL,
    total_credit_amount DECIMAL(18, 2) NOT NULL,
    installments_count  INT            NOT NULL,
    installment_amount  DECIMAL(18, 2) NOT NULL,
    total_paid_amount   DECIMAL(18, 2) NOT NULL,
    remaining_amount    DECIMAL(18, 2) NOT NULL,
    overdue_amount      DECIMAL(18, 2) NOT NULL,
    credit_date         DATE           NOT NULL,
    first_due_date      DATE           NOT NULL,
    final_due_date      DATE           NOT NULL,
    last_payment_date   DATE           NULL,
    credit_status       VARCHAR(20)    NOT NULL,
    days_overdue        DATE           NOT NULL,
    created_date        DATETIME       NOT NULL,
    modified_date       DATETIME       NULL,
    created_by          NVARCHAR(128)  NOT NULL,
    modified_by         NVARCHAR(128)  NULL,

    CONSTRAINT FK_pending_credit_company FOREIGN KEY (company_id) REFERENCES company (id),
    CONSTRAINT FK_pending_credit_voucher FOREIGN KEY (voucher_id) REFERENCES voucher (id),
    CONSTRAINT FK_pending_credit_customer FOREIGN KEY (customer_id) REFERENCES customer (id),
    CONSTRAINT FK_pending_credit_user FOREIGN KEY (user_id) REFERENCES [user] (id)
);

CREATE TABLE credit_payment
(
    id                 BIGINT IDENTITY (1,1) PRIMARY KEY,
    user_id            BIGINT         NOT NULL,
    pending_credit_id  BIGINT         NOT NULL,
    cash_session_id    BIGINT         NULL,
    installment_number INT            NOT NULL,
    payment_amount     DECIMAL(18, 2) NOT NULL,
    payment_date       DATE           NOT NULL,
    due_date           DATE           NOT NULL,
    payment_method     VARCHAR(20)    NOT NULL,
    reference_number   VARCHAR(100)   NULL,
    bank_name          NVARCHAR(100)  NULL,
    account_number     VARCHAR(50)    NULL,
    payment_status     VARCHAR(20)    NOT NULL,
    is_overdue_payment BIT            NOT NULL,
    overdue_days       INT            NOT NULL,
    penalty_amount     DECIMAL(18, 2) NOT NULL,
    receipt_number     VARCHAR(50)    NULL,
    notes              NVARCHAR(500)  NULL,
    created_date       DATETIME       NOT NULL,
    created_by         NVARCHAR(128)  NOT NULL,

    CONSTRAINT FK_credit_payment_pending_credit FOREIGN KEY (pending_credit_id) REFERENCES pending_credit (id),
    CONSTRAINT FK_credit_payment_session FOREIGN KEY (cash_session_id) REFERENCES cash_session (id),
    CONSTRAINT FK_credit_payment_user FOREIGN KEY (user_id) REFERENCES [user] (id)
);

CREATE TABLE employee_insurance_plan
(
    id              BIGINT IDENTITY (1,1) PRIMARY KEY,
    company_id      BIGINT        NOT NULL,
    plan_name       VARCHAR(100)  NOT NULL,
    plan_type       VARCHAR(10)   NOT NULL,
    obligatory_rate DECIMAL(9, 4) NOT NULL,
    commission_rate DECIMAL(9, 4) NOT NULL,
    insurance_rate  DECIMAL(9, 4) NOT NULL,
    is_active       BIT           NOT NULL,
    created_date    DATETIME      NOT NULL,
    modified_date   DATETIME      NULL,
    created_by      NVARCHAR(128) NOT NULL,
    modified_by     NVARCHAR(128) NULL,
    CONSTRAINT FK_employee_insurance_plan_company FOREIGN KEY (company_id) REFERENCES company (id)
);

CREATE TABLE employee
(
    id                BIGINT IDENTITY (1,1) PRIMARY KEY,
    company_id        BIGINT         NOT NULL,
    user_id           BIGINT         NOT NULL,
    boss_employee_id  BIGINT         NULL,
    employee_code     VARCHAR(20)    NOT NULL,
    first_name        NVARCHAR(100)  NOT NULL,
    last_name         NVARCHAR(100)  NOT NULL,
    document_type     VARCHAR(15)    NOT NULL,
    document_number   VARCHAR(15)    NOT NULL,
    birth_date        DATE           NULL,
    marital_status    VARCHAR(15)    NULL,
    hire_date         DATE           NOT NULL,
    termination_date  DATE           NULL,
    job_title         NVARCHAR(100)  NOT NULL,
    department        NVARCHAR(100)  NULL,
    base_salary       DECIMAL(18, 2) NOT NULL,
    salary_type       VARCHAR(20)    NOT NULL,
    bank_account      VARCHAR(20)    NULL,
    bank_name         NVARCHAR(100)  NULL,
    cci               VARCHAR(20)    NULL,
    employment_status VARCHAR(20)    NOT NULL,
    is_active         BIT            NOT NULL,
    created_date      DATETIME       NOT NULL,
    modified_date     DATETIME       NULL,
    created_by        NVARCHAR(128)  NOT NULL,
    modified_by       NVARCHAR(128)  NULL,

    CONSTRAINT FK_employee_company FOREIGN KEY (company_id) REFERENCES company (id),
    CONSTRAINT FK_employee_user FOREIGN KEY (user_id) REFERENCES [user] (id),
    CONSTRAINT FK_employee_boss FOREIGN KEY (boss_employee_id) REFERENCES employee (id)
);

CREATE TABLE employee_insurance_enrollment
(
    id                         BIGINT IDENTITY (1,1) PRIMARY KEY,
    employee_id                BIGINT        NOT NULL,
    employee_insurance_plan_id BIGINT        NOT NULL,
    coverage_type              VARCHAR(20)   NOT NULL,
    effective_date             DATE          NOT NULL,
    end_date                   DATE          NULL,
    is_active                  BIT           NOT NULL,
    created_date               DATETIME      NOT NULL,
    modified_date              DATETIME      NULL,
    created_by                 NVARCHAR(128) NOT NULL,
    modified_by                NVARCHAR(128) NULL,

    CONSTRAINT FK_employee_insurance_enrollment_employee FOREIGN KEY (employee_id) REFERENCES employee (id),
    CONSTRAINT FK_employee_insurance_enrollment_employee_insurance_plan FOREIGN KEY (employee_insurance_plan_id) REFERENCES employee_insurance_plan (id)
);

CREATE TABLE payroll_period
(
    id                 BIGINT IDENTITY (1,1) PRIMARY KEY,
    company_id         BIGINT         NOT NULL,
    period_year        INT            NOT NULL,
    period_month       INT            NOT NULL,
    period_name        NVARCHAR(50)   NOT NULL,
    start_date         DATE           NOT NULL,
    end_date           DATE           NOT NULL,
    payment_date       DATE           NOT NULL,
    period_status      VARCHAR(20)    NOT NULL,
    total_employees    INT            NOT NULL,
    total_gross_amount DECIMAL(18, 2) NOT NULL,
    total_deductions   DECIMAL(18, 2) NOT NULL,
    total_net_amount   DECIMAL(18, 2) NOT NULL,
    created_date       DATETIME       NOT NULL,
    created_by         NVARCHAR(128)  NOT NULL,

    CONSTRAINT FK_payroll_period_company FOREIGN KEY (company_id) REFERENCES company (id)
);

CREATE TABLE dashboard_cache
(
    id                       BIGINT IDENTITY (1,1) PRIMARY KEY,
    company_id               BIGINT         NOT NULL,
    cache_date               DATE           NOT NULL,
    total_sales_amount       DECIMAL(18, 2) NOT NULL,
    total_invoices_amount    DECIMAL(18, 2) NOT NULL,
    total_receipts_amount    DECIMAL(18, 2) NOT NULL,
    total_purchases_amount   DECIMAL(18, 2) NOT NULL,
    vouchers_count_total     INT            NOT NULL,
    vouchers_count_accepted  INT            NOT NULL,
    vouchers_count_rejected  INT            NOT NULL,
    vouchers_count_pending   INT            NOT NULL,
    customers_count          INT            NOT NULL,
    suppliers_count          INT            NOT NULL,
    items_count              INT            NOT NULL,
    active_users_count       INT            NOT NULL,
    low_stock_items_count    INT            NOT NULL,
    out_of_stock_items_count INT            NOT NULL,
    inventory_value          DECIMAL(18, 2) NOT NULL,
    last_updated_date        DATETIME       NOT NULL,

    CONSTRAINT FK_dashboard_cache_company FOREIGN KEY (company_id) REFERENCES company (id)
);

CREATE TABLE notification_template
(
    id                 BIGINT IDENTITY (1,1) PRIMARY KEY,
    company_id         BIGINT        NOT NULL,
    template_name      NVARCHAR(100) NOT NULL,
    subject_template   NVARCHAR(255) NOT NULL,
    body_template      NVARCHAR(MAX) NOT NULL,
    notification_type  VARCHAR(20)   NOT NULL,
    template_variables NVARCHAR(MAX) NULL,
    is_active          BIT           NOT NULL,
    created_date       DATETIME      NOT NULL,
    modified_date      DATETIME      NULL,
    created_by         NVARCHAR(128) NOT NULL,
    modified_by        NVARCHAR(128) NULL,

    CONSTRAINT FK_notification_template_company FOREIGN KEY (company_id) REFERENCES company (id)
);

CREATE TABLE email_log
(
    id               BIGINT IDENTITY (1,1) PRIMARY KEY,
    user_id          BIGINT        NOT NULL,
    company_id       BIGINT        NOT NULL,
    customer_id      BIGINT        NULL,
    voucher_id       BIGINT        NULL,
    recipient_email  NVARCHAR(255) NOT NULL,
    sender_email     NVARCHAR(255) NOT NULL,
    email_subject    NVARCHAR(255) NOT NULL,
    email_body       TEXT          NULL,
    attachments_info TEXT          NULL,
    send_status      VARCHAR(20)   NOT NULL,
    error_message    TEXT          NULL,
    attempts_count   INT           NOT NULL,
    max_attempts     INT           NOT NULL,
    scheduled_date   DATETIME      NOT NULL,
    sent_date        DATETIME      NULL,
    created_date     DATETIME      NOT NULL,

    CONSTRAINT FK_email_log_company FOREIGN KEY (company_id) REFERENCES company (id),
    CONSTRAINT FK_email_log_customer FOREIGN KEY (customer_id) REFERENCES customer (id),
    CONSTRAINT FK_email_log_voucher FOREIGN KEY (voucher_id) REFERENCES voucher (id),
    CONSTRAINT FK_email_log_user FOREIGN KEY (user_id) REFERENCES [user] (id)
);

CREATE TABLE cash_daily_income
(
    id                 BIGINT IDENTITY (1,1) PRIMARY KEY,
    user_id            BIGINT         NOT NULL,
    company_id         BIGINT         NOT NULL,
    cash_session_id    BIGINT         NULL,
    income_date        DATE           NOT NULL,
    income_type        VARCHAR(100)   NOT NULL,
    total_amount       DECIMAL(18, 2) NOT NULL,
    reference_document VARCHAR(50)    NULL,
    notes              NVARCHAR(500)  NULL,
    created_date       DATETIME       NOT NULL,

    CONSTRAINT FK_cash_daily_income_company FOREIGN KEY (company_id) REFERENCES company (id),
    CONSTRAINT FK_cash_daily_income_session FOREIGN KEY (cash_session_id) REFERENCES cash_session (id),
    CONSTRAINT FK_cash_daily_income_user FOREIGN KEY (user_id) REFERENCES [user] (id)
);

CREATE TABLE cash_profit
(
    id              BIGINT IDENTITY (1,1) PRIMARY KEY,
    user_id         BIGINT         NOT NULL,
    company_id      BIGINT         NOT NULL,
    period_start    DATE           NOT NULL,
    period_end      DATE           NOT NULL,
    total_income    DECIMAL(18, 2) NOT NULL,
    total_expenses  DECIMAL(18, 2) NOT NULL,
    gross_profit    DECIMAL(18, 2) NOT NULL,
    profit_margin   DECIMAL(18, 2) NOT NULL,
    approval_status VARCHAR(20)    NOT NULL,
    approved_date   DATETIME       NULL,
    notes           NVARCHAR(500)  NULL,
    created_date    DATETIME       NOT NULL,
    modified_date   DATETIME       NULL,

    CONSTRAINT FK_cash_profit_company FOREIGN KEY (company_id) REFERENCES company (id),
    CONSTRAINT FK_cash_profit_user FOREIGN KEY (user_id) REFERENCES [user] (id)
);

CREATE TABLE pos_sale
(
    id              BIGINT IDENTITY (1,1) PRIMARY KEY,
    user_id         BIGINT      NOT NULL,
    company_id      BIGINT      NOT NULL,
    voucher_id      BIGINT      NOT NULL,
    warehouse_id    BIGINT      NOT NULL,
    customer_id     BIGINT      NULL,
    cash_session_id BIGINT      NULL,
    price_level_id  BIGINT      NULL,
    terminal_code   VARCHAR(30) NULL,
    sale_channel    VARCHAR(20) NOT NULL,
    sale_status     VARCHAR(20) NOT NULL,
    created_date    DATETIME    NOT NULL,

    CONSTRAINT FK_pos_sale_company FOREIGN KEY (company_id) REFERENCES company (id),
    CONSTRAINT FK_pos_sale_voucher FOREIGN KEY (voucher_id) REFERENCES voucher (id),
    CONSTRAINT FK_pos_sale_warehouse FOREIGN KEY (warehouse_id) REFERENCES warehouse (id),
    CONSTRAINT FK_pos_sale_customer FOREIGN KEY (customer_id) REFERENCES customer (id),
    CONSTRAINT FK_pos_sale_session FOREIGN KEY (cash_session_id) REFERENCES cash_session (id),
    CONSTRAINT FK_pos_sale_price_level FOREIGN KEY (price_level_id) REFERENCES price_level (id),
    CONSTRAINT FK_pos_sale_user FOREIGN KEY (user_id) REFERENCES [user] (id)
);

CREATE TABLE pos_sale_detail
(
    id                BIGINT IDENTITY (1,1) PRIMARY KEY,
    pos_sale_id       BIGINT         NOT NULL,
    voucher_detail_id BIGINT         NOT NULL,
    item_id           BIGINT         NULL,
    quantity          DECIMAL(18, 4) NOT NULL,
    unit_price        DECIMAL(18, 4) NOT NULL,
    discount_amount   DECIMAL(18, 2) NOT NULL,
    total_amount      DECIMAL(18, 2) NOT NULL,
    created_date      DATETIME       NOT NULL,
    CONSTRAINT FK_pos_sale_detail_pos_sale FOREIGN KEY (pos_sale_id) REFERENCES pos_sale (id),
    CONSTRAINT FK_pos_sale_detail_voucher_detail FOREIGN KEY (voucher_detail_id) REFERENCES voucher_detail (id),
    CONSTRAINT FK_pos_sale_detail_item FOREIGN KEY (item_id) REFERENCES item (id)
);

CREATE TABLE inventory_valuation
(
    id                   BIGINT IDENTITY (1,1) PRIMARY KEY,
    user_id              BIGINT         NOT NULL,
    company_id           BIGINT         NOT NULL,
    item_id              BIGINT         NOT NULL,
    valuation_year       INT            NOT NULL,
    opening_quantity     DECIMAL(18, 4) NOT NULL,
    opening_unit_cost    DECIMAL(18, 4) NOT NULL,
    opening_value        DECIMAL(18, 4) NOT NULL,
    purchases_quantity   DECIMAL(18, 4) NOT NULL,
    purchases_value      DECIMAL(18, 4) NOT NULL,
    sales_quantity       DECIMAL(18, 4) NOT NULL,
    adjustments_quantity DECIMAL(18, 4) NOT NULL,
    closing_quantity     DECIMAL(18, 4) NOT NULL,
    closing_unit_cost    DECIMAL(18, 4) NOT NULL,
    closing_value        DECIMAL(18, 4) NOT NULL,
    created_date         DATETIME       NOT NULL,
    modified_date        DATETIME       NULL,

    CONSTRAINT FK_inventory_valuation_company FOREIGN KEY (company_id) REFERENCES company (id),
    CONSTRAINT FK_inventory_valuation_item FOREIGN KEY (item_id) REFERENCES item (id),
    CONSTRAINT FK_inventory_valuation_user FOREIGN KEY (user_id) REFERENCES [user] (id)
);

CREATE TABLE ple_generation_log
(
    id                     BIGINT IDENTITY (1,1) PRIMARY KEY,
    user_id                BIGINT        NOT NULL,
    company_id             BIGINT        NOT NULL,
    fiscal_year            INT           NOT NULL,
    fiscal_month           INT           NOT NULL,
    source_system          VARCHAR(10)   NOT NULL,
    ple_type               VARCHAR(20)   NOT NULL,
    file_name              NVARCHAR(255) NOT NULL,
    file_location          NVARCHAR(500) NULL,
    generated_date         DATETIME      NOT NULL,
    status                 VARCHAR(20)   NOT NULL,
    submission_date        DATETIME      NULL,
    submission_ticket      VARCHAR(50)   NULL,
    sunat_response_code    CHAR(4)       NULL,
    sunat_response_message NVARCHAR(500) NULL,
    CONSTRAINT FK_ple_generation_log_company FOREIGN KEY (company_id) REFERENCES company (id),
    CONSTRAINT FK_ple_generation_log_user FOREIGN KEY (user_id) REFERENCES [user] (id)
);

CREATE TABLE payroll_slip
(
    id                     BIGINT IDENTITY (1,1) PRIMARY KEY,
    user_id                BIGINT         NOT NULL,
    company_id             BIGINT         NOT NULL,
    payroll_period_id      BIGINT         NOT NULL,
    employee_id            BIGINT         NOT NULL,
    slip_number            VARCHAR(50)    NOT NULL,
    generated_date         DATETIME       NOT NULL,
    payment_date           DATE           NULL,
    gross_amount           DECIMAL(18, 2) NOT NULL,
    total_allowances       DECIMAL(18, 2) NOT NULL,
    total_deductions       DECIMAL(18, 2) NOT NULL,
    employer_contributions DECIMAL(18, 2) NOT NULL,
    net_pay                DECIMAL(18, 2) NOT NULL,
    payment_status         VARCHAR(20)    NOT NULL,
    notes                  NVARCHAR(500)  NULL,
    approved_date          DATETIME       NULL,

    CONSTRAINT FK_payroll_slip_company FOREIGN KEY (company_id) REFERENCES company (id),
    CONSTRAINT FK_payroll_slip_payroll_period FOREIGN KEY (payroll_period_id) REFERENCES payroll_period (id),
    CONSTRAINT FK_payroll_slip_employee FOREIGN KEY (employee_id) REFERENCES employee (id),
    CONSTRAINT FK_payroll_slip_user FOREIGN KEY (user_id) REFERENCES [user] (id)
);

CREATE TABLE payroll_slip_detail
(
    id              BIGINT IDENTITY (1,1) PRIMARY KEY,
    payroll_slip_id BIGINT         NOT NULL,
    line_number     INT            NOT NULL,
    concept_code    VARCHAR(30)    NOT NULL,
    concept_name    NVARCHAR(255)  NOT NULL,
    concept_type    VARCHAR(30)    NOT NULL,
    amount          DECIMAL(18, 2) NOT NULL,
    taxable         BIT            NOT NULL,
    created_date    DATETIME       NOT NULL,
    CONSTRAINT FK_payroll_slip_detail_payroll_slip FOREIGN KEY (payroll_slip_id) REFERENCES payroll_slip (id)
);