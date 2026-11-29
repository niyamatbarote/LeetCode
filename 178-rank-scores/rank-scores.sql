/* Write your PL/SQL query statement below */
select SCORE, DENSE_RANK() OVER (ORDER BY SCORE DESC) AS RANK
FROM SCORES;