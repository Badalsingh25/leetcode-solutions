# Write your MySQL query statement below


/*
SELECT (
    SELECT DISTINCT salary 
    FROM Employee 
    ORDER BY  salary DESC limit 1 Offset 1
) AS SecondHighestSalary;
*/

SELECT MAX(salary) AS SecondHighestSalary 
FROM Employee
WHERE salary < (SELECT MAX(salary) FROM Employee);