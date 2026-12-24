SELECT * FROM public.students WHERE age BETWEEN 10 AND 20;

SELECT name FROM public.students;

SELECT * FROM public.students WHERE name ILIKE '%o%';

-- 4. Студенты, у которых возраст меньше ID
SELECT * FROM students WHERE age < id;

-- 5. Все студенты, отсортированные по возрасту
SELECT * FROM students ORDER BY age;
