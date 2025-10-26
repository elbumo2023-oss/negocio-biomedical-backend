-- ================================================
-- PRODUCTOS (Products)
-- ================================================
INSERT INTO products (id, name, brand, category, price, stock, description, image_url) VALUES (1, 'Documentación de Equipos Médicos', 'Negocio', 'Gestión Técnica', 150.00, 10, 'Servicio de recopilación y elaboración de documentación técnica completa para equipos médicos, cumpliendo con normativas vigentes.', 'https://storage.googleapis.com/imagenes-biomedicas-sistema/medical-equipment-documentation-product.png');

INSERT INTO products (id, name, brand, category, price, stock, description, image_url) VALUES (2, 'Matriz de Compras de Equipos Médicos', 'Negocio', 'Gestión de Compras', 220.00, 8, 'Herramienta para análisis y priorización de adquisiciones de equipos médicos según necesidades hospitalarias y presupuesto.', 'https://storage.googleapis.com/imagenes-biomedicas-sistema/medical-matrix.png');

-- ================================================
-- SERVICIOS (Services)
-- ================================================
INSERT INTO services (id, name, description, cost, image_url, service_time) VALUES (1, 'Asesoría en Proceso de Selección de Equipos Médicos', 'Guía técnica y estratégica para la selección de equipos médicos según requerimientos clínicos y normativas hospitalarias.', 450.00, 'https://storage.googleapis.com/imagenes-biomedicas-sistema/asesoria-en-proceso-seleccion.png', CURRENT_DATE());

INSERT INTO services (id, name, description, cost, image_url, service_time) VALUES (2, 'Mantenimiento Preventivo de Equipos Médicos', 'Revisión, calibración y limpieza periódica de equipos biomédicos para garantizar su funcionamiento seguro y continuo.', 300.00, 'https://storage.googleapis.com/imagenes-biomedicas-sistema/mantenimiento-preventivo.png', CURRENT_DATE());

INSERT INTO services (id, name, description, cost, image_url, service_time) VALUES (3, 'Auditoría Técnica de Equipos Hospitalarios', 'Evaluación técnica integral del estado operativo y cumplimiento normativo de equipos médicos instalados.', 380.00, 'https://storage.googleapis.com/imagenes-biomedicas-sistema/auditoria.png', CURRENT_DATE());

INSERT INTO services (id, name, description, cost, image_url, service_time) VALUES (4, 'Implementación de Sistema de Gestión Hospitalaria', 'Instalación, configuración y capacitación en sistemas integrados de gestión hospitalaria.', 1200.00, 'https://storage.googleapis.com/imagenes-biomedicas-sistema/implementacion-sistema.png', CURRENT_DATE());

INSERT INTO services (id, name, description, cost, image_url, service_time) VALUES (5, 'Capacitación Técnica para Personal Biomédico', 'Entrenamiento especializado para el personal biomédico en mantenimiento, operación y gestión de equipos hospitalarios.', 600.00, 'https://storage.googleapis.com/imagenes-biomedicas-sistema/capacitacion-tecnica.png', CURRENT_DATE());