
-- ========================================================================
-- 1. EJERCICIOS
-- ========================================================================
INSERT INTO ejercicio
(nombre, descripcion, tipo, lesion, series, repeticiones, duracion_minutos, duracion_segundos, equipo_necesario)
VALUES
('Cardio (Cinta o Bicicleta)', 'Trabajo cardiovascular continuo de intensidad moderada', 'Cardio', NULL, NULL, NULL, 30, NULL, 'Cinta o Bicicleta estática'),
('Sentadillas', 'Flexión de rodillas y cadera manteniendo la espalda recta', 'Fuerza', NULL, 3, 12, 5, NULL, 'Ninguno'),
('Flexiones de pecho', 'Empuje desde el suelo trabajando pectorales y tríceps', 'Fuerza', NULL, 3, 10, 4, NULL, 'Ninguno'),
('Abdominales', 'Flexión de tronco para trabajo de la zona core', 'Fuerza', NULL, 3, 15, 5, NULL, 'Ninguno'),
('Cardio (Elíptica o Natación)', 'Ejercicio aeróbico de bajo impacto articular', 'Cardio', NULL, NULL, NULL, 30, NULL, 'Elíptica o Piscina'),
('Peso muerto con mancuernas', 'Bisagra de cadera enfocada en cadena posterior', 'Fuerza', 'Lumbar', 3, 12, 6, NULL, 'Mancuernas'),
('Remo con mancuerna', 'Tracción unilateral para fortalecimiento de espalda', 'Fuerza', NULL, 3, 10, 5, NULL, 'Mancuerna y Banco'),
('Plancha', 'Isométrico de abdomen manteniendo alineación corporal', 'Fuerza', NULL, 3, NULL, NULL, 30, 'Ninguno'),
('Caminata rápida o trote ligero', 'Cardio de baja intensidad para resistencia general', 'Cardio', NULL, NULL, NULL, 45, NULL, 'Ninguno'),
('Descanso o estiramientos ligeros', 'Sesión de recuperación activa y flexibilidad', 'Movilidad', NULL, NULL, NULL, 10, NULL, 'Ninguno'),
('Cardio HIIT', 'Intervalos de alta intensidad para quema calórica', 'HIIT', NULL, NULL, NULL, 20, NULL, 'Ninguno'),
('Prensa de piernas', 'Empuje en máquina enfocado en cuádriceps y glúteos', 'Fuerza', 'Rodilla', 3, 12, 6, NULL, 'Máquina de prensa'),
('Press de banca', 'Empuje horizontal con barra para fuerza pectoral', 'Fuerza', 'Hombro', 3, 10, 6, NULL, 'Barra y Banco'),
('Elevaciones laterales', 'Aislamiento de deltoides lateral con carga ligera', 'Fuerza', NULL, 3, 15, 5, NULL, 'Mancuernas'),
('Cardio (carrera moderada)', 'Trote continuo a ritmo constante', 'Cardio', NULL, NULL, NULL, 20, NULL, 'Ninguno'),
('Sentadillas con salto', 'Ejercicio pliométrico para potencia de piernas', 'Fuerza', 'Articulaciones', 3, 12, 5, NULL, 'Ninguno'),
('Fondos en paralelas', 'Empuje vertical enfocado en tríceps y pecho bajo', 'Fuerza', 'Hombro', 3, 10, 5, NULL, 'Barras paralelas'),
('Abdominales en bicicleta', 'Trabajo abdominal dinámico con rotación de tronco', 'Fuerza', NULL, 3, 20, 6, NULL, 'Ninguno'),
('Yoga o pilates', 'Control mental, respiración y flexibilidad controlada', 'Movilidad', NULL, NULL, NULL, 60, NULL, 'Mat de yoga'),
('Descanso activo (caminata ligera)', 'Movimiento suave para promover la circulación', 'Cardio', NULL, NULL, NULL, 30, NULL, 'Ninguno'),
('Zancadas con mancuernas', 'Trabajo unilateral de piernas avanzando el paso', 'Fuerza', 'Rodilla', 3, 12, 6, NULL, 'Mancuernas'),
('Press militar', 'Empuje vertical sobre la cabeza para hombros', 'Fuerza', 'Lumbar', 3, 10, 6, NULL, 'Barra o Mancuernas'),
('Elevaciones de talones', 'Fortalecimiento de pantorrillas mediante flexión plantar', 'Fuerza', 'Tobillo', 3, 15, 5, NULL, 'Ninguno'),
('Cardio (remo o escaladora)', 'Cardio exigente que involucra tren superior e inferior', 'Cardio', NULL, NULL, NULL, 20, NULL, 'Máquina de Remo o Escaladora'),
('Burpees', 'Movimiento multiarticular de alta demanda metabólica', 'HIIT', NULL, 3, 15, 7, NULL, 'Ninguno'),
('Curl de bíceps con barra', 'Flexión de codos aislada para brazos', 'Fuerza', NULL, 3, 12, 5, NULL, 'Barra'),
('Abdominales con balón medicinal', 'Trabajo de core añadiendo carga e inercia', 'Fuerza', NULL, 3, 20, 6, NULL, 'Balón medicinal'),
('Circuito de entrenamiento funcional', 'Ejercicios encadenados para agilidad y resistencia', 'Fuerza/HIIT', NULL, NULL, NULL, 60, NULL, 'Varios'),
('Descanso o actividad recreativa ligera', 'Pausa mental y física de la rutina estructurada', 'Movilidad', NULL, NULL, NULL, 30, NULL, 'Ninguno'),
('Cardio mixto', 'Combinación de diferentes estímulos aeróbicos', 'Cardio', NULL, NULL, NULL, 30, NULL, 'Varios'),
('Dominadas', 'Tracción vertical con el propio peso corporal para espalda', 'Fuerza', NULL, 3, 10, 6, NULL, 'Barra de dominadas'),
('Peso muerto convencional', 'Levantamiento de barra desde el suelo, fuerza general', 'Fuerza', 'Espalda', 3, 10, 7, NULL, 'Barra y Discos'),
('Plancha lateral', 'Sostén isométrico lateral para oblicuos y core', 'Fuerza', NULL, 3, NULL, NULL, 30, 'Ninguno'),
('Flexiones diamante', 'Variante cerrada de flexión orientada al tríceps', 'Fuerza', 'Muñecas', 3, 12, 5, NULL, 'Ninguno'),
('Sentadillas búlgaras', 'Sentadilla unilateral con una pierna elevada atrás', 'Fuerza', 'Equilibrio', 3, 10, 6, NULL, 'Banco y Mancuernas'),
('Russian twists', 'Rotaciones de tronco sentados para la zona abdominal', 'Fuerza', NULL, 3, 20, 6, NULL, 'Ninguno'),
('Actividad física de ocio', 'Deporte recreativo o caminata libre', 'Cardio', NULL, NULL, NULL, 60, NULL, 'Ninguno'),
('Descanso total', 'Día completo enfocado en la reparación muscular', 'Movilidad', NULL, NULL, NULL, 30, NULL, 'Ninguno'),
('Sentarse y levantarse', 'Fortalecimiento de piernas usando apoyo seguro', 'Fuerza', NULL, 2, 10, 3, NULL, 'Silla estable'),
('Flexiones en la pared', 'Empuje controlado con menor impacto gravitacional', 'Fuerza', 'Hombro', 2, 10, 3, NULL, 'Pared'),
('Remo con banda elástica', 'Tracción horizontal suave para postura y espalda', 'Fuerza', NULL, 2, 12, 4, NULL, 'Banda elástica suave'),
('Caminata ligera (Adulto mayor)', 'Mantener el movimiento sin sobrecarga cardiovascular', 'Cardio', NULL, NULL, NULL, 15, NULL, 'Ninguno'),
('Estiramientos libres', 'Elongación suave de los principales grupos musculares', 'Movilidad', NULL, NULL, NULL, 20, NULL, 'Ninguno'),
('Sostén en un pie', 'Trabajo estático para mejorar el equilibrio', 'Equilibrio', NULL, 3, NULL, NULL, 15, 'Silla de apoyo'),
('Marcha en línea recta', 'Coordinación dinámica de pasos en eje recto', 'Equilibrio', NULL, 2, NULL, 5, NULL, 'Ninguno'),
('Actividades cotidianas suaves', 'Movimiento natural en tareas del hogar', 'Movilidad', NULL, NULL, NULL, 30, NULL, 'Ninguno'),
('Elevación de talones (Adulto mayor)', 'Activación de gemelos y retorno venoso', 'Fuerza', NULL, 2, 12, 3, NULL, 'Ninguno'),
('Elevación de brazos con botellas ligeras', 'Fuerza funcional de hombros con cargas del entorno', 'Fuerza', NULL, 2, 10, 3, NULL, 'Botellas de 500ml'),
('Marcha estática', 'Pasos simulados en el lugar levantando rodillas', 'Fuerza', NULL, NULL, NULL, 10, NULL, 'Ninguno'),
('Flexibilidad consciente sentado', 'Estiramientos adaptados para movilidad articular', 'Movilidad', NULL, NULL, NULL, 15, NULL, 'Silla');


-- =========================================================
-- EJERCICIOS PARA LESIÓN LUMBAR
-- =========================================================

INSERT INTO ejercicio
(nombre, descripcion, tipo, lesion, series, repeticiones, duracion_minutos, duracion_segundos, equipo_necesario)
VALUES
('Gato-Camello', 'Movimiento controlado en cuatro apoyos arqueando y descendiendo suavemente la espalda sin forzar la zona lumbar', 'Movilidad', 'Lumbar', 2, 10, 5, NULL, 'Mat de ejercicio'),
('Bascula Pelvica', 'Tumbado boca arriba con rodillas flexionadas, aplanar suavemente la zona lumbar contra el suelo contrayendo el abdomen', 'Movilidad', 'Lumbar', 2, 15, 5, NULL, 'Mat de ejercicio'),
('Puente de Gluteos', 'Elevar la pelvis desde posicion tumbada manteniendo alineadas rodillas, cadera y hombros y activando los gluteos', 'Fuerza', 'Lumbar', 3, 12, 5, NULL, 'Mat de ejercicio'),
('Bird-Dog', 'Desde cuatro apoyos extender brazo y pierna contraria manteniendo estable la espalda', 'Fuerza', 'Lumbar', 2, 16, 5, NULL, 'Mat de ejercicio'),
('Rodillas al Pecho', 'Tumbado boca arriba, acercar suavemente ambas rodillas hacia el pecho para estirar la zona lumbar', 'Movilidad', 'Lumbar', 2, NULL, 4, NULL, 'Mat de ejercicio'),
('Rotacion Lumbar Pasiva', 'Tumbado boca arriba con brazos extendidos, desplazar suavemente las rodillas juntas hacia un lado manteniendo los hombros apoyados', 'Movilidad', 'Lumbar', 2, NULL, 4, NULL, 'Mat de ejercicio'),
('Estiramiento de Psoas', 'En posicion de estocada con una rodilla apoyada, desplazar suavemente la cadera hacia adelante para estirar el flexor de cadera', 'Movilidad', 'Lumbar', 2, NULL, 4, NULL, 'Mat de ejercicio'),
('Estiramiento del Piramidal', 'Tumbado boca arriba, cruzar un tobillo sobre la rodilla contraria y acercar suavemente la pierna hacia el pecho', 'Movilidad', 'Lumbar', 2, NULL, 3, NULL, 'Mat de ejercicio'),
('Caminata Suave para Movilidad Lumbar', 'Caminata de baja intensidad utilizada como actividad suave y calentamiento previo a ejercicios de movilidad', 'Movilidad', 'Lumbar', NULL, NULL, 15, NULL, 'Ninguno');


-- =========================================================
-- EJERCICIOS PARA LESIÓN DE RODILLA
-- =========================================================

INSERT INTO ejercicio
(nombre, descripcion, tipo, lesion, series, repeticiones, duracion_minutos, duracion_segundos, equipo_necesario)
VALUES
('Caminata Suave en el Sitio', 'Caminata suave en el sitio sin elevar demasiado las rodillas para realizar un calentamiento sin impacto', 'Movilidad', 'Rodilla', NULL, NULL, 5, NULL, 'Ninguno'),
('Isometrico de Cuadriceps', 'Con la pierna estirada y una toalla debajo de la rodilla, presionar hacia abajo contrayendo el cuadriceps', 'Fuerza', 'Rodilla', 3, 10, 4, NULL, 'Toalla'),
('Elevacion de Pierna Recta', 'Tumbado boca arriba, mantener una pierna estirada y elevarla de forma controlada hasta la altura de la rodilla contraria', 'Fuerza', 'Rodilla', 3, 12, 5, NULL, 'Mat de ejercicio'),
('Puente de Gluteos para Rodilla', 'Tumbado boca arriba con las rodillas flexionadas, elevar la cadera activando los gluteos de forma controlada', 'Fuerza', 'Rodilla', 3, 12, 5, NULL, 'Mat de ejercicio'),
('Abduccion de Cadera de Lado', 'Tumbado de lado, elevar la pierna superior manteniendola recta para fortalecer el gluteo medio', 'Fuerza', 'Rodilla', 3, 12, 5, NULL, 'Mat de ejercicio'),
('Deslizamiento de Rodilla', 'Sentado, deslizar el pie hacia atras flexionando suavemente la rodilla solo hasta donde no genere dolor y volver a extender', 'Movilidad', 'Rodilla', 2, 15, 6, NULL, 'Silla'),
('Estiramiento de Isquiotibiales', 'Sentado en el borde de una silla, extender una pierna y realizar una inclinacion suave manteniendo la espalda recta', 'Estiramiento', 'Rodilla', 2, NULL, 5, NULL, 'Silla'),
('Estiramiento de Gemelos', 'Apoyar las manos en una pared y llevar una pierna hacia atras manteniendo el talon apoyado para estirar la pantorrilla', 'Estiramiento', 'Rodilla', 2, NULL, 5, NULL, 'Ninguno'),
('Estiramiento de Cuadriceps con Toalla', 'Utilizar una toalla para acercar suavemente el pie hacia el gluteo sin forzar la flexion de la rodilla', 'Estiramiento', 'Rodilla', 2, NULL, 5, NULL, 'Toalla'),
('Relajacion con Piernas Elevadas', 'Permanecer tumbado con las piernas elevadas y apoyadas mientras se realiza respiracion lenta y relajada', 'Estiramiento', 'Rodilla', NULL, NULL, 4, NULL, 'Cojines');
-- ========================================================================
-- 2. USUARIOS (PADRE)
-- ========================================================================

-- ========================================================================
-- 3. DEPORTISTAS Y ENTRENADORES (HIJOS)
-- ========================================================================



-- ========================================================================
-- DATOS DE PRUEBA ADMIN
-- Contraseña para todas estas cuentas: Prueba123!
-- El valor almacenado es BCrypt, tal como espera PasswordEncoder.
INSERT INTO usuarios
(id_usuario, nombre_usuario, apellido_usuario, correo_usuario, contrasena, estado) VALUES
(1,  'PruebaDepUno',    'Activo',  'prueba.deportista1@sgbrs.test',    '$2a$10$xVSdQtwHHfZCcanLRDz9VeiaozsKKLPtmGg9rpj5.Tb1jQIYq0zkW', TRUE),
(2,  'PruebaDepDos',    'Activo',  'prueba.deportista2@sgbrs.test',    '$2a$10$xVSdQtwHHfZCcanLRDz9VeiaozsKKLPtmGg9rpj5.Tb1jQIYq0zkW', TRUE),
(3,  'PruebaDepTres',   'Activo',  'prueba.deportista3@sgbrs.test',    '$2a$10$xVSdQtwHHfZCcanLRDz9VeiaozsKKLPtmGg9rpj5.Tb1jQIYq0zkW', TRUE),
(4,  'PruebaEntrUno',   'Activo',  'prueba.entrenador1@sgbrs.test',    '$2a$10$xVSdQtwHHfZCcanLRDz9VeiaozsKKLPtmGg9rpj5.Tb1jQIYq0zkW', TRUE),
(5,  'PruebaNutriUno',  'Activo',  'prueba.nutricionista1@sgbrs.test', '$2a$10$xVSdQtwHHfZCcanLRDz9VeiaozsKKLPtmGg9rpj5.Tb1jQIYq0zkW', TRUE),
(6,  'PruebaDepCuatro', 'Activo',  'prueba.deportista4@sgbrs.test',    '$2a$10$xVSdQtwHHfZCcanLRDz9VeiaozsKKLPtmGg9rpj5.Tb1jQIYq0zkW', TRUE),
(7,  'PruebaDepCinco',  'Activo',  'prueba.deportista5@sgbrs.test',    '$2a$10$xVSdQtwHHfZCcanLRDz9VeiaozsKKLPtmGg9rpj5.Tb1jQIYq0zkW', TRUE),
(8,  'PruebaDepSeis',   'Baneado', 'prueba.deportista6@sgbrs.test',    '$2a$10$xVSdQtwHHfZCcanLRDz9VeiaozsKKLPtmGg9rpj5.Tb1jQIYq0zkW', FALSE),
(9,  'PruebaEntrDos',   'Activo',  'prueba.entrenador2@sgbrs.test',    '$2a$10$xVSdQtwHHfZCcanLRDz9VeiaozsKKLPtmGg9rpj5.Tb1jQIYq0zkW', TRUE),
(10, 'PruebaEntrTres',  'Baneado', 'prueba.entrenador3@sgbrs.test',    '$2a$10$xVSdQtwHHfZCcanLRDz9VeiaozsKKLPtmGg9rpj5.Tb1jQIYq0zkW', FALSE),
(11, 'PruebaNutriDos',  'Activo',  'prueba.nutricionista2@sgbrs.test', '$2a$10$xVSdQtwHHfZCcanLRDz9VeiaozsKKLPtmGg9rpj5.Tb1jQIYq0zkW', TRUE),
(12, 'PruebaNutriTres', 'Baneado', 'prueba.nutricionista3@sgbrs.test', '$2a$10$xVSdQtwHHfZCcanLRDz9VeiaozsKKLPtmGg9rpj5.Tb1jQIYq0zkW', FALSE),
(13, 'PruebaAdmin',     'Activo',  'prueba.admin@sgbrs.test',          '$2a$10$xVSdQtwHHfZCcanLRDz9VeiaozsKKLPtmGg9rpj5.Tb1jQIYq0zkW', TRUE);

INSERT INTO entrenadores (id_usuario, numero_usuarios) VALUES
(4, 3),
(9, 3),
(10, 0);

INSERT INTO nutricionistas (id_usuario, numero_usuarios) VALUES
(5, 3),
(11, 3),
(12, 0);

INSERT INTO administradores (id_usuario) VALUES
(13);

INSERT INTO deportistas
(id_usuario, edad, sexo, altura, peso_kg, nivel_fisico, racha_actual, id_entrenador, id_nutricionista) VALUES
(1, 24, 'Masculino',  1.78, 76.0, 'Intermedio',    8, 4, 5),
(2, 31, 'Femenino',   1.65, 61.5, 'Avanzado',    15, 4, 5),
(3, 20, 'Masculino',  1.82, 84.0, 'Principiante', 2, 4, 11),
(6, 42, 'Femenino',   1.60, 68.0, 'Principiante', 4, 9, 5),
(7, 28, 'No binario', 1.70, 70.0, 'Intermedio',  11, 9, 11),
(8, 36, 'Masculino',  1.75, 89.0, 'Intermedio',   0, 9, 11);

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
--(2, 1); -- Deportista 2: Lumbar
INSERT INTO deportista_limitacion (id_usuario, id_limitacion) VALUES
(6, 5); -- Deportista 1: Rodilla

-- Asociaciones adicionales para probar perfiles con y sin limitaciones.
INSERT INTO deportista_limitacion (id_usuario, id_limitacion) VALUES
(2, 2),
(3, 3),
(7, 1),
(8, 4);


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

-- Valoraciones hechas por un deportista (para visualizarlas en el front)
INSERT INTO valoraciones
(id_valoracion, comentario, id_usuario, fecha, puntuacion, id_rutina) VALUES
(10, 'Rutina adecuada, intensidad correcta', 1, '2026-08-01', 5, NULL),
(21, 'Buen entrenamiento, algunos ejercicios fueron exigentes', 1, '2026-08-05', 4, NULL),
(30, 'Rutina completada sin problemas', 1, '2026-08-10', 5, NULL);



-- 3. Llenar la tabla intermedia (Relación ManyToMany)
INSERT INTO plan_deportista (plan_id, deportista_id) VALUES (1, 1);
INSERT INTO plan_deportista (plan_id, deportista_id) VALUES (1, 2);
INSERT INTO plan_deportista (plan_id, deportista_id) VALUES (2, 3);
