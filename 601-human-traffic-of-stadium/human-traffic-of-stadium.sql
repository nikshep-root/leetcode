# Write your MySQL query statement below

select distinct s1.id,s1.visit_date,s1.people from Stadium s1 join Stadium s2 join Stadium s3 on s1.people >= 100 and s2.people >= 100 and s3.people >= 100 and ((s2.id = s1.id + 1 and s3.id = s1.id + 2) or (s1.id = s2.id + 1 AND s3.id = s1.id + 1) or (s1.id = s2.id + 1 AND s2.id = s3.id + 1)) order by s1.visit_date asc;