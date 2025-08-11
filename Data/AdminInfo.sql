--Table schema for admin_info table
CREATE TABLE admin_info(
    uid UNIQUEIDENTIFIER DEFAULT NEWID() PRIMARY KEY,
    user_name NVARCHAR(150) NOT NULL,
    password NVARCHAR(150) NOT NULL,
    created_date DATETIME NULL,
    created_by NVARCHAR(150) NULL,
    updated_date DATETIME,
    updated_by NVARCHAR(150)
);