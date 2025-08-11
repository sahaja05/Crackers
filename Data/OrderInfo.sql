--Table schema for order_info table
CREATE TABLE order_info(
    uid UNIQUEIDENTIFIER DEFAULT NEWID()PRIMARY KEY,
    user_ref UNIQUEIDENTIFIER FOREIGN KEY REFERENCES user_info(uid),
    product_ref UNIQUEIDENTIFIER FOREIGN KEY REFERENCES product_info(uid),
    quantity INT NOT NULL,
    cost DECIMAL NOT NULL,
    created_date DATETIME NULL,
    created_by NVARCHAR(150) NULL,
    updated_date DATETIME,
    updated_by NVARCHAR(150)
);