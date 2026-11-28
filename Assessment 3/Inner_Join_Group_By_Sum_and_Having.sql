SELECT d.department_name,
       FORMAT(SUM(s.amount), 2) AS total_sales
FROM employees e
INNER JOIN departments d
ON e.department_id = d.department_id
INNER JOIN sales s
ON e.employee_id = s.employee_id
GROUP BY d.department_id, d.department_name
HAVING SUM(s.amount) > 50000;
