--Table schema for user_info table
CREATE TABLE user_info(
  uid UNIQUEIDENTIFIER DEFAULT NEWID() PRIMARY KEY,
  mobile_number CHAR(10) NOT NULL,
  address NVARCHAR(150),
  created_date DATETIME,
  created_by NVARCHAR(150),
  updated_date DATETIME,
  updated_by NVARCHAR(150),
  json_data NVARCHAR(MAX)
);