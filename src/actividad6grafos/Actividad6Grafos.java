package actividad6grafos;

import java.util.*;

public class Actividad6Grafos {
    static class Usuario {
        int ID;
        String Nombre;
        String Correo;
        public Usuario(int ID, String Nombre, String Correo) {
            this.ID = ID;
            this.Nombre = Nombre;
            this.Correo = Correo;
        }
    }
    
    static class Libro {

        int Codigo;
        String Titulo;
        String Autor;
        boolean Disponible;

        public Libro(int Codigo, String Titulo, String Autor) {
            this.Codigo = Codigo;
            this.Titulo = Titulo;
            this.Autor = Autor;
            this.Disponible = true;
        }
    }

    static class NodoLibro {

        Libro Libro;
        NodoLibro Izquierda;
        NodoLibro Derecha;

        NodoLibro(Libro Libro) {
            this.Libro = Libro;
        }
    }

    static NodoLibro EliminarNodo(NodoLibro Nodo, int Codigo) {
        if (Nodo == null) {
            return null;
        }
        if (Codigo < Nodo.Libro.Codigo) {
            Nodo.Izquierda = EliminarNodo(Nodo.Izquierda, Codigo);
        } else if (Codigo > Nodo.Libro.Codigo) {
            Nodo.Derecha = EliminarNodo(Nodo.Derecha, Codigo);
        } else {
            if (Nodo.Izquierda == null) {
                return Nodo.Derecha;
            }
            if (Nodo.Derecha == null) {
                return Nodo.Izquierda;
            }
            NodoLibro Sucesor = Nodo.Derecha;
            while (Sucesor.Izquierda != null) {
                Sucesor = Sucesor.Izquierda;
            }
            Nodo.Libro = Sucesor.Libro;
            Nodo.Derecha = EliminarNodo(Nodo.Derecha, Sucesor.Libro.Codigo);
        }
        return Nodo;
    }

    public static void main(String[] args) {

        Scanner Entrada = new Scanner(System.in);

        ArrayList<Usuario> Usuarios = new ArrayList<>();
        ArrayList<Libro> Libros = new ArrayList<>();
        Map<String, ArrayList<String>> GrafoBiblioteca = new HashMap<>();

        NodoLibro Raiz = null;
        int Opcion = 0;
        
   
        
        
        do {
            System.out.println("\n ===== SISTEMA DE BIBLIOTECA ===== ");
            System.out.println("1.Registrar Usuario");
            System.out.println("2.Mostrar Usuarios");
            System.out.println("3.Eliminar Usuario");
            System.out.println("4.Registrar Libro");
            System.out.println("5.Mostrar Libros ");
            System.out.println("6.Eliminar libro");
            System.out.println("7.Prestar Libro");
            System.out.println("8.Devolver Libro");
            System.out.println("9.Mostrar grafo");
            System.out.println("10.Mostrar arbol");
            System.out.println("11.Salir");
            System.out.println("12.Buscar Libro (titulo o autor)");
            System.out.println("Seleccione una opcion: ");

            try {
                Opcion = Integer.parseInt(Entrada.nextLine());
                switch (Opcion) {
                    case 1:
                        int IdUsuario;
                        while (true) {
                            try {
                                System.out.println("Ingrese Id del usuario: ");
                                IdUsuario = Integer.parseInt(Entrada.nextLine());

                                boolean Existe = false;
                                for (Usuario u : Usuarios) {
                                    if (u.ID == IdUsuario) {
                                        Existe = true;
                                        break;
                                    }
                                }

                                if (IdUsuario <= 0) {
                                    System.out.println("El ID debe ser mayor a cero");
                                } else if (Existe) {
                                    System.out.println("Ese Id Existee");
                                } else {
                                    break;
                                }

                            } catch (NumberFormatException e) {
                                System.out.println("Debe ingresar un numero valido");
                            }
                        }
                        String NombreUsuario;

                        while (true) {
                            System.out.println("Ingrese su Nombre:");
                            NombreUsuario = Entrada.nextLine().trim().toLowerCase();

                            if (NombreUsuario.isEmpty()) {
                                System.out.println("el Nombre no puede estar vacio");
                            } else {
                                break;
                            }
                        }
                        String CorreoUsuario;
                        while (true) {
                            System.out.println("Ingrese su correo:");
                            CorreoUsuario = Entrada.nextLine().trim().toLowerCase();

                            if (CorreoUsuario.isEmpty()) {
                                System.out.println("el correo no puede estar vacio");
                            } else if (!CorreoUsuario.contains("@")) {
                                System.out.println("Correo Invalido!!");
                            } else {
                                break;
                            }
                        }
                        Usuarios.add(new Usuario(IdUsuario, NombreUsuario, CorreoUsuario));
                        GrafoBiblioteca.put("U-" + IdUsuario, new ArrayList<>());
                        System.out.println("Usuario Registrado Correctamente !!!");
                        break;
                    case 2:// Mostrar Los Usuarios
                        if (Usuarios.isEmpty()) {
                            System.out.println("No hay Usuarios Registrados!");
                        } else {
                            for (Usuario u : Usuarios) {
                                System.out.println("ID usuario: " + u.ID);
                                System.out.println("Nombre Usuario: " + u.Nombre);
                                System.out.println("Correo Usuario: " + u.Correo);
                                System.out.println(" =======");
                                System.out.println();
                            }
                        }
                        break;
                    case 3:  // Eliminar Usuario
                        if (Usuarios.isEmpty()) {
                            System.out.println("No hay Usuarios Registrados!");
                            break;
                        }
                        int IdEliminarUsuario;

                        try {
                            System.out.println("Ingrese ID del Usuario a Eliminar: ");
                            IdEliminarUsuario = Integer.parseInt(Entrada.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("ID invalido ");
                            break;
                        }
                        Usuario UsuarioEliminar = null;

                        for (Usuario u : Usuarios) {
                            if (u.ID == IdEliminarUsuario) {
                                UsuarioEliminar = u;
                                break;
                            }
                        }
                        if (UsuarioEliminar == null) {
                            System.out.println("Ese Usuario no Existe");
                            break;
                        }
                        String NodoUsuarioEliminar = "U-" + IdEliminarUsuario;

                        ArrayList<String> LibrosprestadosUsuario = GrafoBiblioteca.get(NodoUsuarioEliminar);

                        if (LibrosprestadosUsuario != null) {
                            for (String NodoLibro : LibrosprestadosUsuario) {
                                ArrayList<String> RelacionesLibro = GrafoBiblioteca.get(NodoLibro);
                                if (RelacionesLibro != null) {
                                    RelacionesLibro.remove(NodoUsuarioEliminar);
                                }
                                int CodigoLibro = Integer.parseInt(NodoLibro.substring(2));
                                for (Libro l : Libros) {
                                    if (l.Codigo == CodigoLibro) {
                                        l.Disponible = true;
                                        break;
                                    }
                                }
                            }
                        }
                        GrafoBiblioteca.remove(NodoUsuarioEliminar);

                        Usuarios.remove(UsuarioEliminar);
                        System.out.println("Usuario Eliminado y sus Prestamos Liberados ");
                        break;
                    case 4://registrar Libro

                        int CodigoLibro;
                        while (true) {
                            try {
                                System.out.println("Ingrese codigo del libro:  ");
                                CodigoLibro = Integer.parseInt(Entrada.nextLine());

                                boolean ExisteLibro = false;
                                for (Libro l : Libros) {
                                    if (l.Codigo == CodigoLibro) {
                                        ExisteLibro = true;
                                        break;
                                    }
                                }
                                if (CodigoLibro <= 0) {
                                    System.out.println("El codigo debe ser positivo");
                                } else if (ExisteLibro) {
                                    System.out.println("Ese codigo ya existe");
                                } else {
                                    break;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Debe ingresar un numero valido");
                            }
                        }
                        String TituloLibro;
                        while (true) {
                            System.out.println("Ingrese el titulo del libro");
                            TituloLibro = Entrada.nextLine().trim();
                            if (TituloLibro.isEmpty()) {
                                System.out.println("El titulo no puede estar vacio");

                            } else {
                                break;
                            }

                        }
                        String AutorLibro;
                        while (true) {
                            System.out.println("Ingrese el Autor del libro");
                            AutorLibro = Entrada.nextLine().trim();
                            if (AutorLibro.isEmpty()) {
                                System.out.println("El Autor no puede estar vacio");

                            } else {
                                break;
                            }

                        }

                        Libro NuevoLibro = new Libro(CodigoLibro, TituloLibro, AutorLibro);
                        Libros.add(NuevoLibro);

                        GrafoBiblioteca.put("L-" + CodigoLibro, new ArrayList<>());

                        NodoLibro NuevoNodo = new NodoLibro(NuevoLibro);

                        if (Raiz == null) {
                            Raiz = NuevoNodo;
                        } else {
                            NodoLibro Actual = Raiz;

                            while (true) {
                                if (CodigoLibro < Actual.Libro.Codigo) {
                                    if (Actual.Izquierda == null) {
                                        Actual.Izquierda = NuevoNodo;
                                        break;
                                    } else {
                                        Actual = Actual.Izquierda;
                                    }
                                } else {
                                    if (Actual.Derecha == null) {
                                        Actual.Derecha = NuevoNodo;
                                        break;
                                    } else {
                                        Actual = Actual.Derecha;
                                    }
                                }
                            }
                        }
                        System.out.println("Libro Registrado Correctamente. ");
                        break;

                    case 5://Mostrar Libros
                        if (Libros.isEmpty()) {
                            System.out.println("No hay Libros Registrados");
                        } else {
                            for (Libro l : Libros) {
                                System.out.println("=======================");
                                System.out.println("Codigo Libro:  " + l.Codigo);
                                System.out.println("Titulo Libro:  " + l.Titulo);
                                System.out.println("Autor Libro:  " + l.Autor);
                                System.out.println("Disposible :  " + (l.Disponible ? "Si" : "No"));
                                System.out.println("=======================");
                            }
                        }
                        break;
                    case 6:// eliminar
                        if (Libros.isEmpty()) {
                            System.out.println("No hay Libros Para Eliminar");
                            break;
                        }
                        int CodigoEliminarLibro;
                        try {
                            System.out.println("Ingrese el codigo del libro a eliminar: ");
                            CodigoEliminarLibro = Integer.parseInt(Entrada.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Debe ingresar un numero valido");
                            break;
                        }

                        Libro LibroEliminar = null;

                        for (Libro l : Libros) {
                            if (l.Codigo == CodigoEliminarLibro) {
                                LibroEliminar = l;
                                break;
                            }
                        }
                        if (LibroEliminar == null) {
                            System.out.println("Libro no existe!!");
                            break;
                        }
                        String NodoLibroEliminar = "L-" + CodigoEliminarLibro;

                        ArrayList<String> UsuariosConLibro = GrafoBiblioteca.get(NodoLibroEliminar);

                        if (UsuariosConLibro != null) {
                            for (String NodoUsuario : UsuariosConLibro) {
                                ArrayList<String> RelacionesUsuario = GrafoBiblioteca.get(NodoUsuario);
                                if (RelacionesUsuario != null) {
                                    RelacionesUsuario.remove(NodoLibroEliminar);
                                }
                            }
                        }
                        GrafoBiblioteca.remove(NodoLibroEliminar);
                        Libros.remove(LibroEliminar);
                        Raiz = EliminarNodo(Raiz, CodigoEliminarLibro);
                        System.out.println("Libro eliminado correctamente");
                        System.out.println("El libro se elimino de la lista, del grafo y del arbol");
                        break;
                    case 7: // Prestar libro
                        if (Usuarios.isEmpty()) {
                            System.out.println("No hay usuarios a quien prestar");
                        }
                        if (Libros.isEmpty()) {
                            System.out.println("No hay libros registrados");
                        }
                        int IdPrestamo;
                        try {
                            System.out.println("Ingrese ID usuario");
                            IdPrestamo = Integer.parseInt(Entrada.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Id invalido");
                            break;
                        }
                        Usuario UsuarioEncontrado = null;
                        for (Usuario u : Usuarios) {
                            if (u.ID == IdPrestamo) {
                                UsuarioEncontrado = u;
                                break;
                            }
                        }
                        if (UsuarioEncontrado == null) {
                            System.out.println("Usuario no existe");
                            break;
                        }
                        int CodigoPrestamo;
                        try {
                            System.out.println("Ingrese codigo del libro: ");
                            CodigoPrestamo = Integer.parseInt(Entrada.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Id invalido");
                            break;
                        }
                        Libro LibroEncontrado = null;

                        for (Libro l : Libros) {
                            if (l.Codigo == CodigoPrestamo) {
                                LibroEncontrado = l;
                                break;
                            }
                        }
                        if (LibroEncontrado == null) {
                            System.out.println("Libro No Existe");
                            break;
                        }
                        if (!LibroEncontrado.Disponible) {
                            System.out.println("Libro no disponible");
                            break;
                        }
                        String NodoUsuario = "U-" + IdPrestamo;
                        String NodoLibro = "L-" + CodigoPrestamo;
                        
                        if (!GrafoBiblioteca.containsKey(NodoUsuario)) {
                            GrafoBiblioteca.put(NodoUsuario, new ArrayList<>());
                        }
                        if(!GrafoBiblioteca.containsKey(NodoLibro)){
                            GrafoBiblioteca.put(NodoLibro,new ArrayList<>());
                        }
                        GrafoBiblioteca.get(NodoUsuario).add(NodoLibro);
                        GrafoBiblioteca.get(NodoLibro).add(NodoUsuario);
                        
                        
                        LibroEncontrado.Disponible = false;
                        System.out.println("Prestamo realizado");
                        break;

                    case 8://Devolver Libro
                        if (Usuarios.isEmpty() || Libros.isEmpty()) {
                            System.out.println("Debe existir al menos un libro y un usuario");
                            break;
                        }
                        int IdDevolucion;
                        try {
                            System.out.println("Ingrese el Id del usuario que devuelve:");
                            IdDevolucion = Integer.parseInt(Entrada.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Id invalido");
                            break;
                        }

                        Usuario UsuarioDevolucion = null;

                        for (Usuario u : Usuarios) {
                            if (u.ID == IdDevolucion) {
                                UsuarioDevolucion = u;
                                break;
                            }
                        }
                        if (UsuarioDevolucion == null) {
                            System.out.println("Usuario no existe!!");
                            break;
                        }
                        int CodigoDevolucion;
                        try {
                            System.out.println("Ingrese el codigo del libro que devuelve: ");
                            CodigoDevolucion = Integer.parseInt(Entrada.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("Codigo invalido");
                            break;
                        }
                        Libro LibroDevolucion = null;

                        for (Libro l : Libros) {
                            if (l.Codigo == CodigoDevolucion) {
                                LibroDevolucion = l;
                                break;
                            }
                        }
                        if (LibroDevolucion == null) {
                            System.out.println("Libro no existe");
                            break;
                        }

                        String NodoUsuarioDevolucion = "U-" + IdDevolucion;
                        String NodoLibroDevolucion = "L-" + CodigoDevolucion;

                        if (!GrafoBiblioteca.containsKey(NodoUsuarioDevolucion)) {
                            System.out.println("Ese usuario no existe en el grafo");
                            break;
                        }
                        if (!GrafoBiblioteca.containsKey(NodoLibroDevolucion)) {
                            System.out.println("El libro no existe en el grafo ");
                            break;
                        }
                        if (!GrafoBiblioteca.get(NodoUsuarioDevolucion).contains(NodoLibroDevolucion)) {
                            System.out.println("El usuario no tiene prestado ese libro ");
                            break;
                        }
                        
                        GrafoBiblioteca.get(NodoUsuarioDevolucion).remove(NodoLibroDevolucion);
                        GrafoBiblioteca.get(NodoLibroDevolucion).remove(NodoUsuarioDevolucion);

                        LibroDevolucion.Disponible = true;
                        System.out.println("Libro devuelto correctamente");

                        break;

                    case 9:// MOSTRAR GRAFO
                        if (GrafoBiblioteca.isEmpty()) {
                            System.out.println("El grafo esta vacio");
                        } else {
                            for (String Nodo : GrafoBiblioteca.keySet()) {
                                System.out.println(Nodo + " -> " + GrafoBiblioteca.get(Nodo));
                            }
                        }
                        break;
                    case 10: // Mostrar Grafo

                        if (Raiz == null) {
                            System.out.println("No hay libros en el árbol");
                        } else {
                            Stack<NodoLibro> Pila = new Stack<>();
                            NodoLibro Actual = Raiz;

                            while (Actual != null || !Pila.isEmpty()) {
                                while (Actual != null) {
                                    Pila.push(Actual);
                                    Actual = Actual.Izquierda;
                                }

                                Actual = Pila.pop();

                                System.out.println(" Código: " + Actual.Libro.Codigo
                                        + " |Titulo: " + Actual.Libro.Titulo
                                        + " |Disponilbe: " + (Actual.Libro.Disponible ? "Si" : "No"));

                                Actual = Actual.Derecha;

                            }
                        }
                        break;

                    case 12: // Buscar libro por titulo o autor (HU-3)
                        if (Libros.isEmpty()) {
                            System.out.println("No hay libros registrados");
                            break;
                        }
                        System.out.println("Ingrese el titulo o autor a buscar: ");
                        String TextoBusqueda = Entrada.nextLine().trim().toLowerCase();
                        if (TextoBusqueda.isEmpty()) {
                            System.out.println("Debe ingresar un texto para buscar");
                            break;
                        }
                        int Coincidencias = 0;
                        for (Libro l : Libros) {
                            if (l.Titulo.toLowerCase().contains(TextoBusqueda)
                                    || l.Autor.toLowerCase().contains(TextoBusqueda)) {
                                System.out.println("=======================");
                                System.out.println("Codigo Libro:  " + l.Codigo);
                                System.out.println("Titulo Libro:  " + l.Titulo);
                                System.out.println("Autor Libro:  " + l.Autor);
                                System.out.println("Disponible :  " + (l.Disponible ? "Si" : "No"));
                                System.out.println("=======================");
                                Coincidencias++;
                            }
                        }
                        if (Coincidencias == 0) {
                            System.out.println("No se encontraron libros con ese titulo o autor");
                        } else {
                            System.out.println("Total de coincidencias: " + Coincidencias);
                        }
                        break;

                    case 11:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opcion Invalida!!!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Debes ingresar una opcion numerica!");
            }
        } while (Opcion
                != 11);

        Entrada.close();
    }
}
