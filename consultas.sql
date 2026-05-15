-- 5.Información de los cursos cuyos estudiantes tengan la nota por encima de 3.1
SELECT 
    CONCAT(d.nombres, ' ', d.apellidos) AS 'Nombre del docente',
    a.descripcion AS 'Nombre del curso',
    CONCAT(e.nombre, ' ', e.apellidos) AS 'Nombre del estudiante',
    ea.nota AS 'Nota del estudiante'
FROM estudiante_asignatura ea
JOIN estudiante e ON ea.id_estudiante = e.id
JOIN asignatura a ON ea.id_asignatura = a.id
JOIN docente d ON a.id_docente = d.id
WHERE ea.nota > 3.1
ORDER BY ea.nota ASC;

-- Información del estudiante que tenga la mayor nota durante el periodo
SELECT 
    CONCAT(d.nombres, ' ', d.apellidos) AS 'Nombre del docente',
    a.descripcion AS 'Nombre del curso',
    CONCAT(e.nombre, ' ', e.apellidos) AS 'Nombre del estudiante',
    ea.nota AS 'Nota del estudiante'
FROM estudiante_asignatura ea
JOIN estudiante e ON ea.id_estudiante = e.id
JOIN asignatura a ON ea.id_asignatura = a.id
JOIN docente d ON a.id_docente = d.id
ORDER BY ea.nota DESC
LIMIT 1;
