SELECT ename, sal 
FROM employee
WHERE sal >= 2200;

-- A
SELECT ename, sal 
FROM employee
WHERE sal >= 2200;

-- B
SELECT * 
FROM employee
WHERE comm IS NULL OR comm = 0;

-- C
SELECT ename, sal 
FROM employee
WHERE sal NOT BETWEEN 2500 AND 4000;

-- D
SELECT ename, job, sal
FROM employee
WHERE mgr IS NULL;

-- E
SELECT ename
FROM employee
WHERE ename LIKE '__A%';

-- F
SELECT ename
FROM employee
WHERE ename LIKE '%T';
