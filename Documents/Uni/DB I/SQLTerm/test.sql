SELECT *
FROM miembroclub;

-- PROBLEMA 1

SELECT carrera
FROM estudiante E JOIN miembroclub M ON M.persona_gid = E.gid
WHERE M.club_nombre = 'SWE'

UNION

SELECT facultad AS carrera
FROM asesor A JOIN miembroclub M ON M.persona_gid = A.gid
WHERE M.club_nombre = 'CSC';

-- PROBLEMA 2

SELECT club_nombre, fecha, descripcion
FROM evento
WHERE EXTRACT(YEAR FROM fecha) BETWEEN 2015 AND 2020
ORDER BY fecha DESC;

-- PROBLEMA 3
SELECT M.club_nombre
FROM miembroclub M
WHERE M.persona_gid = (SELECT P.gid FROM persona P JOIN estudiante E ON P.gid = E.gid ORDER BY fechanacimiento ASC LIMIT 1);
