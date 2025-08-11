--Table schema for cart_info table
CREATE TABLE cart_info(
  uid UNIQUEIDENTIFIER DEFAULT NEWID() PRIMARY KEY,
  user_ref UNIQUEIDENTIFIER FOREIGN KEY REFERENCES user_info(uid),
  product_ref UNIQUEIDENTIFIER FOREIGN KEY REFERENCES product_info(uid),
  quantity INT NOT NULL,
  created_date DATETIME NULL,
  created_by NVARCHAR(150) NULL,
  updated_date DATETIME,
  updated_by NVARCHAR(150)
);
