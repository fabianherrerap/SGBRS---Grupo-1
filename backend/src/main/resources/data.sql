-- ========================================================================
-- INSERTS BASADOS EXACTAMENTE EN TU CLASE JAVA (Ejercicio)
-- ========================================================================

-- SEMANA 1 - EJERCICIOS
INSERT INTO Ejercicio (nombre, descripcion, tipo, lesion, series, repeticiones, duracion_minutos, duracion_segundos, equipo_necesario) VALUES 
('Cardio (Cinta o Bicicleta)', 'Trabajo cardiovascular continuo de intensidad moderada', 'Cardio', NULL, NULL, NULL, 30, NULL, 'Cinta o Bicicleta estática'),
('Sentadillas', 'Flexión de rodillas y cadera manteniendo la espalda recta', 'Fuerza', NULL, 3, 12, NULL, NULL, 'Ninguno'),
('Flexiones de pecho', 'Empuje desde el suelo trabajando pectorales y tríceps', 'Fuerza', NULL, 3, 10, NULL, NULL, 'Ninguno'),
('Abdominales', 'Flexión de tronco para trabajo de la zona core', 'Fuerza', NULL, 3, 15, NULL, NULL, 'Ninguno'),
('Cardio (Elíptica o Natación)', 'Ejercicio aeróbico de bajo impacto articular', 'Cardio', NULL, NULL, NULL, 30, NULL, 'Elíptica o Piscina'),
('Peso muerto con mancuernas', 'Bisagra de cadera enfocada en cadena posterior', 'Fuerza', 'Lumbar', 3, 12, NULL, NULL, 'Mancuernas'),
('Remo con mancuerna', 'Tracción unilateral para fortalecimiento de espalda', 'Fuerza', NULL, 3, 10, NULL, NULL, 'Mancuerna y Banco'),
('Plancha', 'Isométrico de abdomen manteniendo alineación corporal', 'Fuerza', NULL, 3, NULL, NULL, 30, 'Ninguno'),
('Caminata rápida o trote ligero', 'Cardio de baja intensidad para resistencia general', 'Cardio', NULL, NULL, NULL, 45, NULL, 'Ninguno'),
('Descanso o estiramientos ligeros', 'Sesión de recuperación activa y flexibilidad', 'Movilidad', NULL, NULL, NULL, NULL, NULL, 'Ninguno');

-- SEMANA 2 - EJERCICIOS
INSERT INTO Ejercicio (nombre, descripcion, tipo, lesion, series, repeticiones, duracion_minutos, duracion_segundos, equipo_necesario) VALUES 
('Cardio HIIT', 'Intervalos de alta intensidad para quema calórica', 'HIIT', NULL, NULL, NULL, 20, NULL, 'Ninguno'),
('Prensa de piernas', 'Empuje en máquina enfocado en cuádriceps y glúteos', 'Fuerza', 'Rodilla', 3, 12, NULL, NULL, 'Máquina de prensa'),
('Press de banca', 'Empuje horizontal con barra para fuerza pectoral', 'Fuerza', 'Hombro', 3, 10, NULL, NULL, 'Barra y Banco'),
('Elevaciones laterales', 'Aislamiento de deltoides lateral con carga ligera', 'Fuerza', NULL, 3, 15, NULL, NULL, 'Mancuernas'),
('Cardio (carrera moderada)', 'Trote continuo a ritmo constante', 'Cardio', NULL, NULL, NULL, 20, NULL, 'Ninguno'),
('Sentadillas con salto', 'Ejercicio pliométrico para potencia de piernas', 'Fuerza', 'Articulaciones', 3, 12, NULL, NULL, 'Ninguno'),
('Fondos en paralelas', 'Empuje vertical enfocado en tríceps y pecho bajo', 'Fuerza', 'Hombro', 3, 10, NULL, NULL, 'Barras paralelas'),
('Abdominales en bicicleta', 'Trabajo abdominal dinámico con rotación de tronco', 'Fuerza', NULL, 3, 20, NULL, NULL, 'Ninguno'),
('Yoga o pilates', 'Control mental, respiración y flexibilidad controlada', 'Movilidad', NULL, NULL, NULL, 60, NULL, 'Mat de yoga'),
('Descanso activo (caminata ligera)', 'Movimiento suave para promover la circulación', 'Cardio', NULL, NULL, NULL, 30, NULL, 'Ninguno');

-- SEMANA 3 - EJERCICIOS
INSERT INTO Ejercicio (nombre, descripcion, tipo, lesion, series, repeticiones, duracion_minutos, duracion_segundos, equipo_necesario) VALUES 
('Zancadas con mancuernas', 'Trabajo unilateral de piernas avanzando el paso', 'Fuerza', 'Rodilla', 3, 12, NULL, NULL, 'Mancuernas'),
('Press militar', 'Empuje vertical sobre la cabeza para hombros', 'Fuerza', 'Lumbar', 3, 10, NULL, NULL, 'Barra o Mancuernas'),
('Elevaciones de talones', 'Fortalecimiento de pantorrillas mediante flexión plantar', 'Fuerza', NULL, 3, 15, NULL, NULL, 'Ninguno'),
('Cardio (remo o escaladora)', 'Cardio exigente que involucra tren superior e inferior', 'Cardio', NULL, NULL, NULL, 20, NULL, 'Máquina de Remo o Escaladora'),
('Burpees', 'Movimiento multiarticular de alta demanda metabólica', 'HIIT', NULL, 3, 15, NULL, NULL, 'Ninguno'),
('Curl de bíceps con barra', 'Flexión de codos aislada para brazos', 'Fuerza', NULL, 3, 12, NULL, NULL, 'Barra'),
('Abdominales con balón medicinal', 'Trabajo de core añadiendo carga e inercia', 'Fuerza', NULL, 3, 20, NULL, NULL, 'Balón medicinal'),
('Circuito de entrenamiento funcional', 'Ejercicios encadenados para agilidad y resistencia', 'Fuerza/HIIT', NULL, NULL, NULL, 60, NULL, 'Varios'),
('Descanso o actividad recreativa ligera', 'Pausa mental y física de la rutina estructurada', 'Movilidad', NULL, NULL, NULL, NULL, NULL, 'Ninguno');

-- SEMANA 4 - EJERCICIOS
INSERT INTO Ejercicio (nombre, descripcion, tipo, lesion, series, repeticiones, duracion_minutos, duracion_segundos, equipo_necesario) VALUES 
('Cardio mixto', 'Combinación de diferentes estímulos aeróbicos', 'Cardio', NULL, NULL, NULL, 30, NULL, 'Varios'),
('Dominadas', 'Tracción vertical con el propio peso corporal para espalda', 'Fuerza', NULL, 3, 10, NULL, NULL, 'Barra de dominadas'),
('Peso muerto convencional', 'Levantamiento de barra desde el suelo, fuerza general', 'Fuerza', 'Espalda', 3, 10, NULL, NULL, 'Barra y Discos'),
('Plancha lateral', 'Sostén isométrico lateral para oblicuos y core', 'Fuerza', NULL, 3, NULL, NULL, 30, 'Ninguno'),
('Flexiones diamante', 'Variante cerrada de flexión orientada al tríceps', 'Fuerza', 'Muñecas', 3, 12, NULL, NULL, 'Ninguno'),
('Sentadillas búlgaras', 'Sentadilla unilateral con una pierna elevada atrás', 'Fuerza', 'Equilibrio', 3, 10, NULL, NULL, 'Banco y Mancuernas'),
('Russian twists', 'Rotaciones de tronco sentados para la zona abdominal', 'Fuerza', NULL, 3, 20, NULL, NULL, 'Ninguno'),
('Actividad física de ocio', 'Deporte recreativo o caminata libre', 'Cardio', NULL, NULL, NULL, 60, NULL, 'Ninguno'),
('Descanso total', 'Día completo enfocado en la reparación muscular', 'Movilidad', NULL, NULL, NULL, NULL, NULL, 'Ninguno');

-- SEMANA ADULTO MAYOR - EJERCICIOS
INSERT INTO Ejercicio (nombre, descripcion, tipo, lesion, series, repeticiones, duracion_minutos, duracion_segundos, equipo_necesario) VALUES 
('Sentarse y levantarse', 'Fortalecimiento de piernas usando apoyo seguro', 'Fuerza', NULL, 2, 10, NULL, NULL, 'Silla estable'),
('Flexiones en la pared', 'Empuje controlado con menor impacto gravitacional', 'Fuerza', 'Hombros', 2, 10, NULL, NULL, 'Pared'),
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


