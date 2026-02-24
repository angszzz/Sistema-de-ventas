# Proyecto Integrador 1 - Sistema de Ventas en Línea 🛒

  Este repositorio contiene el prototipo inicial y la documentación de un sistema de ventas en linea. 
  

## 📌 Descripción del Sistema

Se trata de un sistema web interactivo, con arquitectura cliente-servidor y fuertemente orientado a eventos. El sistema reacciona dinámicamente a las acciones del usuario, actualizando la interfaz y el estado de las transacciones (carrito, inventario, pedidos) en tiempo real.

### Eventos Principales Procesados
* **Agregar producto al carrito:** Añade el producto y actualiza el subtotal.
* **Aplicar cupón de descuento:** Valida el cupón y recalcula el total.
* **Confirmar compra:** Procesa el pago y genera la orden (evento crítico del sistema).
* **Gestión de Inventario:** Notificación automática de productos sin stock y actualización de disponibilidad.

## 🛠️ Propuesta Técnica

El diseño del sistema contempla el siguiente Stack Tecnológico:

* **Frontend:** React con TypeScript.
* **Backend:** Node.js utilizando NestJS (o Express).
* **Base de Datos:** PostgreSQL.
* **Arquitectura:** Patrón MVC sobre un modelo Cliente-Servidor.

> **Nota sobre el estado actual:** La versión inicial alojada en la carpeta `src/` de este repositorio es un prototipo visual desarrollado en JavaFX para mapear las interacciones básicas y los casos de uso antes de migrar a la arquitectura web propuesta.

## 📊 Diagrama de Flujo
![Flujo del Sistema](docs/diagrama.png)

## 👥 Autores
* Jiménez Olachea Ramiro Montana
* Cenejas Hernández Israel Alejandro 
* Ramirez Solorio Luis Angel 
