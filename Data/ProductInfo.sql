--Table schema for product_info table
CREATE TABLE product_info(
     uid UNIQUEIDENTIFIER DEFAULT NEWID() PRIMARY KEY,
     title NVARCHAR(150) NOT NULL,
     description NVARCHAR(450)NULL,
     quantity INT NOT NULL,
     per_unit_cost DECIMAL NOT NULL,
     default_discount DECIMAL NULL,
     created_date DATETIME NULL,
     created_by NVARCHAR(150) NULL,
     updated_date DATETIME,
     updated_by NVARCHAR(150)
);