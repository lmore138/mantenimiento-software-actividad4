\# Historias de usuario - Sistema de biblioteca (Java)





\## HU-1: Detener el prestamo cuando no hay datos

Como bibliotecario, quiero que el sistema no continue con el prestamo si no hay usuarios o libros, para evitar que pida datos sin sentido.

\- Criterios: si no hay usuarios, muestra el mensaje y vuelve al menu. Igual si no hay libros.

\- Mantenimiento: correctivo

\- Responsable: Luis Moreno



\## HU-2: Eliminar el libro tambien del arbol

Como bibliotecario, quiero que al eliminar un libro tambien desaparezca del arbol, para que la opcion "Mostrar arbol" sea coherente.

\- Criterios: tras eliminar, la opcion 10 no muestra el libro. El arbol conserva su orden.

\- Mantenimiento: correctivo

\- Responsable: Alejandro Martinez



\## HU-3: Buscar libros por titulo o autor

Como usuario, quiero buscar libros por titulo o autor, para encontrarlos sin recorrer toda la lista.

\- Criterios: nueva opcion 12 en el menu. Busqueda parcial sin distinguir mayusculas. Mensaje si no hay resultados.

\- Mantenimiento: perfectivo

\- Responsable: Alejandro Martinez



\## HU-4: Validar mejor el correo

Como bibliotecario, quiero que el correo tenga un formato valido, para evitar datos incorrectos.

\- Criterios: exige texto antes y despues de @, un punto en el dominio y no acepta espacios.

\- Mantenimiento: perfectivo

\- Responsable: Michael Camacho

&#x20;

\## HU-5: Reutilizar la busqueda de usuarios y libros

Como desarrollador, quiero extraer metodos para buscar usuario y libro, para reducir codigo repetido y facilitar el mantenimiento.

\- Criterios: el programa se comporta igual. Se eliminan los bloques repetidos de busqueda.

\- Mantenimiento: preventivo

\- Responsable: Michael Camacho

&#x20;



