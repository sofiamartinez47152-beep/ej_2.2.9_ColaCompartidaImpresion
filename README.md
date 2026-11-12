# Ejercicio 2.2.9 - Cola Compartida de Impresión Administrativa
## Contexto del Problema
- Los sectores de recepción, facturación y archivo de un hospital utilizan una impresora administrativa compartida. Cuando envían documentos simultáneamente, la creación de gestores independientes provoca pérdidas o duplicaciones de trabajos.
## Objetivo
- Diferenciar la creación segura de un Singleton de la sincronización necesaria para operar sobre su estado.
### Requisitos funcionales:
* Encolar documentos con identificador único, nombre, sector y cantidad de páginas.
* Recibir solicitudes desde varios hilos.
* Procesar los documentos en el orden en que fueron incorporados a la cola.
* Emitir un informe de los trabajos procesados.
### Restricciones técnicas:
* Todos los hilos deben obtener la misma instancia del gestor de impresión.
* Tanto la creación de la instancia como las operaciones sobre la cola deben ser seguras ante concurrencia.
* Se deben enviar al menos treinta documentos desde diez hilos.
* Cada documento debe procesarse exactamente una vez.
* La impresión debe simularse mediante mensajes, sin requerir una impresora real.
# Salida por Consola
<img width="1110" height="587" alt="image" src="https://github.com/user-attachments/assets/5d130dff-8374-468a-8ef5-22bc8afcc73f" />
<img width="1072" height="484" alt="image" src="https://github.com/user-attachments/assets/246db5b8-9f32-4963-8bce-1efe421d3e40" />
<img width="1079" height="493" alt="image" src="https://github.com/user-attachments/assets/9e7ab4aa-f565-4c0c-9a54-96cc8abbbca4" />
<img width="1101" height="477" alt="image" src="https://github.com/user-attachments/assets/c1d8d552-a7f0-42f0-abab-b11d1e0ca1bf" />
<img width="1085" height="484" alt="image" src="https://github.com/user-attachments/assets/dd375c12-6d6f-4d94-a8f1-a5f81f4f5658" />
<img width="1085" height="511" alt="image" src="https://github.com/user-attachments/assets/3e80b67f-280b-4342-bc41-9a773fbd03c6" />
