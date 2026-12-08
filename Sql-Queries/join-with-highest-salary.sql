select e.emp_name,e.salary,d.dept_name
from Employee e 
left join Department d 
on e.dept_id=d.dept_id
where salary > 45000;
