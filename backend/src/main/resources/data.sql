
-- ========================================================================
-- 1. EJERCICIOS
-- ========================================================================
INSERT INTO ejercicio (nombre, descripcion, tipo, lesion, series, repeticiones, duracion_minutos, duracion_segundos, equipo_necesario) VALUES 
('Cardio (Cinta o Bicicleta)', 'Trabajo cardiovascular continuo de intensidad moderada', 'Cardio', NULL, NULL, NULL, 30, NULL, 'Cinta o Bicicleta estática'),
('Sentadillas', 'Flexión de rodillas y cadera manteniendo la espalda recta', 'Fuerza', NULL, 3, 12, NULL, NULL, 'Ninguno'),
('Flexiones de pecho', 'Empuje desde el suelo trabajando pectorales y tríceps', 'Fuerza', NULL, 3, 10, NULL, NULL, 'Ninguno'),
('Abdominales', 'Flexión de tronco para trabajo de la zona core', 'Fuerza', NULL, 3, 15, NULL, NULL, 'Ninguno'),
('Cardio (Elíptica o Natación)', 'Ejercicio aeróbico de bajo impacto articular', 'Cardio', NULL, NULL, NULL, 30, NULL, 'Elíptica o Piscina'),
('Peso muerto con mancuernas', 'Bisagra de cadera enfocada en cadena posterior', 'Fuerza', 'Lumbar', 3, 12, NULL, NULL, 'Mancuernas'),
('Remo con mancuerna', 'Tracción unilateral para fortalecimiento de espalda', 'Fuerza', NULL, 3, 10, NULL, NULL, 'Mancuerna y Banco'),
('Plancha', 'Isométrico de abdomen manteniendo alineación corporal', 'Fuerza', NULL, 3, NULL, NULL, 30, 'Ninguno'),
('Caminata rápida o trote ligero', 'Cardio de baja intensidad para resistencia general', 'Cardio', NULL, NULL, NULL, 45, NULL, 'Ninguno'),
('Descanso o estiramientos ligeros', 'Sesión de recuperación activa y flexibilidad', 'Movilidad', NULL, NULL, NULL, NULL, NULL, 'Ninguno'),
('Cardio HIIT', 'Intervalos de alta intensidad para quema calórica', 'HIIT', NULL, NULL, NULL, 20, NULL, 'Ninguno'),
('Prensa de piernas', 'Empuje en máquina enfocado en cuádriceps y glúteos', 'Fuerza', 'Rodilla', 3, 12, NULL, NULL, 'Máquina de prensa'),
('Press de banca', 'Empuje horizontal con barra para fuerza pectoral', 'Fuerza', 'Hombro', 3, 10, NULL, NULL, 'Barra y Banco'),
('Elevaciones laterales', 'Aislamiento de deltoides lateral con carga ligera', 'Fuerza', NULL, 3, 15, NULL, NULL, 'Mancuernas'),
('Cardio (carrera moderada)', 'Trote continuo a ritmo constante', 'Cardio', NULL, NULL, NULL, 20, NULL, 'Ninguno'),
('Sentadillas con salto', 'Ejercicio pliométrico para potencia de piernas', 'Fuerza', 'Articulaciones', 3, 12, NULL, NULL, 'Ninguno'),
('Fondos en paralelas', 'Empuje vertical enfocado en tríceps y pecho bajo', 'Fuerza', 'Hombro', 3, 10, NULL, NULL, 'Barras paralelas'),
('Abdominales en bicicleta', 'Trabajo abdominal dinámico con rotación de tronco', 'Fuerza', NULL, 3, 20, NULL, NULL, 'Ninguno'),
('Yoga o pilates', 'Control mental, respiración y flexibilidad controlada', 'Movilidad', NULL, NULL, NULL, 60, NULL, 'Mat de yoga'),
('Descanso activo (caminata ligera)', 'Movimiento suave para promover la circulación', 'Cardio', NULL, NULL, NULL, 30, NULL, 'Ninguno'),
('Zancadas con mancuernas', 'Trabajo unilateral de piernas avanzando el paso', 'Fuerza', 'Rodilla', 3, 12, NULL, NULL, 'Mancuernas'),
('Press militar', 'Empuje vertical sobre la cabeza para hombros', 'Fuerza', 'Lumbar', 3, 10, NULL, NULL, 'Barra o Mancuernas'),
('Elevaciones de talones', 'Fortalecimiento de pantorrillas mediante flexión plantar', 'Fuerza', 'Tobillo', 3, 15, NULL, NULL, 'Ninguno'),
('Cardio (remo o escaladora)', 'Cardio exigente que involucra tren superior e inferior', 'Cardio', NULL, NULL, NULL, 20, NULL, 'Máquina de Remo o Escaladora'),
('Burpees', 'Movimiento multiarticular de alta demanda metabólica', 'HIIT', NULL, 3, 15, NULL, NULL, 'Ninguno'),
('Curl de bíceps con barra', 'Flexión de codos aislada para brazos', 'Fuerza', NULL, 3, 12, NULL, NULL, 'Barra'),
('Abdominales con balón medicinal', 'Trabajo de core añadiendo carga e inercia', 'Fuerza', NULL, 3, 20, NULL, NULL, 'Balón medicinal'),
('Circuito de entrenamiento funcional', 'Ejercicios encadenados para agilidad y resistencia', 'Fuerza/HIIT', NULL, NULL, NULL, 60, NULL, 'Varios'),
('Descanso o actividad recreativa ligera', 'Pausa mental y física de la rutina estructurada', 'Movilidad', NULL, NULL, NULL, NULL, NULL, 'Ninguno'),
('Cardio mixto', 'Combinación de diferentes estímulos aeróbicos', 'Cardio', NULL, NULL, NULL, 30, NULL, 'Varios'),
('Dominadas', 'Tracción vertical con el propio peso corporal para espalda', 'Fuerza', NULL, 3, 10, NULL, NULL, 'Barra de dominadas'),
('Peso muerto convencional', 'Levantamiento de barra desde el suelo, fuerza general', 'Fuerza', 'Espalda', 3, 10, NULL, NULL, 'Barra y Discos'),
('Plancha lateral', 'Sostén isométrico lateral para oblicuos y core', 'Fuerza', NULL, 3, NULL, NULL, 30, 'Ninguno'),
('Flexiones diamante', 'Variante cerrada de flexión orientada al tríceps', 'Fuerza', 'Muñecas', 3, 12, NULL, NULL, 'Ninguno'),
('Sentadillas búlgaras', 'Sentadilla unilateral con una pierna elevada atrás', 'Fuerza', 'Equilibrio', 3, 10, NULL, NULL, 'Banco y Mancuernas'),
('Russian twists', 'Rotaciones de tronco sentados para la zona abdominal', 'Fuerza', NULL, 3, 20, NULL, NULL, 'Ninguno'),
('Actividad física de ocio', 'Deporte recreativo o caminata libre', 'Cardio', NULL, NULL, NULL, 60, NULL, 'Ninguno'),
('Descanso total', 'Día completo enfocado en la reparación muscular', 'Movilidad', NULL, NULL, NULL, NULL, NULL, 'Ninguno'),
('Sentarse y levantarse', 'Fortalecimiento de piernas usando apoyo seguro', 'Fuerza', NULL, 2, 10, NULL, NULL, 'Silla estable'),
('Flexiones en la pared', 'Empuje controlado con menor impacto gravitacional', 'Fuerza', 'Hombro', 2, 10, NULL, NULL, 'Pared'),
('Remo con banda elástica', 'Tracción horizontal suave para postura y espalda', 'Fuerza', NULL, 2, 12, NULL, NULL, 'Banda elástica suave'),
('Caminata ligera (Adulto mayor)', 'Mantener el movimiento sin sobrecarga cardiovascular', 'Cardio', NULL, NULL, NULL, 15, NULL, 'Ninguno'),
('Estiramientos libres', 'Elongación suave de los principales grupos musculares', 'Movilidad', NULL, NULL, NULL, 20, NULL, 'Ninguno'),
('Sostén en un pie', 'Trabajo estático para mejorar el equilibrio', 'Equilibrio', NULL, 3, NULL, NULL, 15, 'Silla de apoyo'),
('Marcha en línea recta', 'Coordinación dinámica de pasos en eje recto', 'Equilibrio', NULL, 2, NULL, NULL, NULL, 'Ninguno'),
('Actividades cotidianas suaves', 'Movimiento natural en tareas del hogar', 'Movilidad', NULL, NULL, NULL, 30, NULL, 'Ninguno'),
('Elevación de talones (Adulto mayor)', 'Activación de gemelos y retorno venoso', 'Fuerza', NULL, 2, 12, NULL, NULL, 'Ninguno'),
('Elevación de brazos con botellas ligeras', 'Fuerza funcional de hombros con cargas del entorno', 'Fuerza', NULL, 2, 10, NULL, NULL, 'Botellas de 500ml'),
('Marcha estática', 'Pasos simulados en el lugar levantando rodillas', 'Fuerza', NULL, NULL, NULL, 10, NULL, 'Ninguno'),
('Flexibilidad consciente sentado', 'Estiramientos adaptados para movilidad articular', 'Movilidad', NULL, NULL, NULL, 15, NULL, 'Silla');

-- ========================================================================
-- 2. USUARIOS (PADRE)
-- ========================================================================
INSERT INTO usuarios (nombre_usuario, apellido_usuario, correo_usuario, contrasena, correo) 
VALUES 
('Carlos', 'Mendoza', 'sBsdh8o@easssdxample.com', '123', 'asd.com'), 
('Laura', 'Sanchez', 'lasadurasdasdasdaa@email.com', '123', 'laursa@dsdsemail.com'), 
('Luis', 'Rodriguez', 'luisdas@asdasasdasdemail.com', '123', 'luis@email.com'), 
('Elena', 'Torres', 'elsadena@sasadsaddasdmail.com', '123', 'elenaasdsdsgsgs@email.com'), 
('Pedro', 'Gomez', 'pedasdro@emasdsadaasdsdsaasail.com', '123', 'pedro@asdasdemail.com'), 
('Carlos', 'Lopez', 'aasdsdcarlos.asddsaaslopez@email.com', 'trainer123', 'carlosasdlopez@email.com'), 
('Marta', 'Gomez', 'martdsa.gasdasdasdaasdomez@email.com', 'trainer456', 'marta.gomeasdz@email.com'), 
('Ricardo', 'Perez', 'ricsadardo.asdasadasadasdsdperez@email.com', 'trainer789', 'ricardo.peresadasz@email.com');


-- ========================================================================
-- 3. DEPORTISTAS Y ENTRENADORES (HIJOS)
-- ========================================================================
INSERT INTO deportistas (id_usuario, nombre, edad, sexo, altura, peso_kg, nivel_fisico, racha_actual) VALUES 
(1, 'Carlos Mendoza', 28, 'Masculino', 1.75, 74.5, 'Intermedio', 5),
(2, 'Laura Sanchez', 29, 'Femenino', 1.60, 54.5, 'Avanzado', 15),
(3, 'Luis Rodriguez', 35, 'Masculino', 1.80, 88.2, 'Avanzado', 0),
(4, 'Elena Torres', 40, 'Femenino', 1.65, 67.4, 'Principiante', 4),
(5, 'Pedro Gomez', 31, 'Masculino', 1.72, 79.0, 'Principiante', 3);


-- ========================================================================
-- 4. LIMITACIONES
-- ========================================================================
INSERT INTO limitaciones (tipo, descripcion_limitacion, severidad_limitacion) VALUES 
('Lesion', 'Lumbar', 'Alta'),
('Medica', 'Asma inducida por el ejercicio', 'Moderada'),
('Lesion', 'Tobillo', 'Baja'),
('Cronica', 'Hipertensión arterial controlada', 'Moderada'),
('Lesion', 'Rodilla', 'Baja'),
('Lesion', 'Hombro', 'Moderada'),
('Lesion', 'Espalda', 'Moderada'),
('Lesion', 'Muñecas', 'Baja'),
('Lesion', 'Articulaciones', 'Moderada'),
('Lesion', 'Equilibrio', 'Baja');

INSERT INTO deportista_limitacion (id_usuario, id_limitacion) VALUES
(1, 5), -- Deportista 1: Rodilla
(2, 1); -- Deportista 2: Lumbar

INSERT INTO plan_deportivo (entrenador_id, estado) 
VALUES 
(1, 'Activo'),
(2, 'Pendiente'),
(1, 'Completado');

INSERT INTO rutina (sesion_id, tipo, id_plan_deportivo) VALUES 
(1, 'Cardio y Fuerza Básica', 1), 
(2, 'Cardio y Fuerza Intermedia', 2), 
(3, 'Cardio Resistencia', 2), 
(4, 'Descanso Activo', 1);

-- ========================================================================
-- 6. VALORACIONES Y TABLA PUENTE
-- ========================================================================
INSERT INTO valoraciones (id_valoracion, puntuacion, comentario, fecha) VALUES
(20, 5, 'Excelente rutina de piernas, el estímulo en los cuádriceps fue brutal.', '2026-08-01'),
(23, 4, 'Muy buen entrenamiento de empuje. Duró un poco más de lo esperado.', '2026-08-02'),
(33, 2, 'Demasiado volumen de trabajo para hombros, terminé con molestias.', '2026-08-03'),
(44, 5, 'El circuito de cardio de alta intensidad estuvo perfecto para quemar calorías.', '2026-08-05'),
(55, 3, 'Los ejercicios de tracción son buenos, pero faltaron alternativas sin máquinas.', '2026-08-06'),
(66, 4, 'Sencilla pero efectiva. Ideal para días con poco tiempo para entrenar.', '2026-08-08'),
(77, 1, 'No me gustó. Las transiciones entre biseries son muy incómodas en un gimnasio lleno.', '2026-08-10'),
(88, 5, 'Espectacular enfoque en la fuerza máxima. Subí mis marcas en peso muerto.', '2026-08-12'),
(99, 4, 'Buena rutina de abdomen, aunque cansa mucho la zona lumbar al final.', '2026-08-14'),
(100, 5, '¡La mejor rutina de torso de la aplicación! Muy completa y bien estructurada.', '2026-08-15');



-- 3. Llenar la tabla intermedia (Relación ManyToMany)
INSERT INTO plan_deportista (plan_id, deportista_id) VALUES (1, 1);
INSERT INTO plan_deportista (plan_id, deportista_id) VALUES (1, 2);
INSERT INTO plan_deportista (plan_id, deportista_id) VALUES (2, 3);
