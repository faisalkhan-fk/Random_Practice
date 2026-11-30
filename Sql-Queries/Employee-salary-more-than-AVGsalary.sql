select * from
Employee
where salary > (select AVG(salary) from Employee);
