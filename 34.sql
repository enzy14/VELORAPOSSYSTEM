SELECT Product_Name AS Item,Price AS Selling_Price FROM Product;

SELECT Product_Name,Price FROM Product ORDER BY Price ASC;

SELECT Product_Name,Price FROM Product ORDER BY Price DESC LIMIT 5;

SELECT Product_Name,Price FROM Product WHERE Price = 25;

SELECT Product_Name,Price FROM Product WHERE Price BETWEEN 20 AND 75;

SELECT Product_Name,Price,Stock_Quantity FROM Product WHERE Status = 'Active' AND Price<50 AND Stock_Quantity >20;

SELECT Product_Name,Price,Stock_Quantity FROM Product WHERE Price>=100 OR Stock_Quantity = 0;

SELECT Product_Name,Price, Category_ID FROM Product WHERE NOT Category_ID=1;

SELECT Product_Name, Category_ID FROM Product WHERE Category_ID IN (2,3,9);

SELECT Product_Name FROM Product WHERE Product_Name LIKE 'B%';

SELECT Product_Name FROM Product WHERE Product_Name LIKE '%Liquid%';

SELECT Product_Name FROM Product WHERE Barcode IS NULL;

SELECT DISTINCT Category_ID FROM Product ORDER BY Category_ID;