package practica_9;

import controlador.InvestigadorJpaController;
import controlador.ProyectoJpaController;
import java.util.List;
import java.util.Scanner;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import modelo.Investigador;
import modelo.Proyecto;

public class Practica_9 {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("Practica_9PU");
        ProyectoJpaController proyectoCtrl = new ProyectoJpaController(emf);
        InvestigadorJpaController invCtrl = new InvestigadorJpaController(emf);
        Scanner sc = new Scanner(System.in);

        int opcion = 0;

        while (opcion != 5) {
            System.out.println("\n=== GESTION DE PROYECTOS ===");
            System.out.println("1. Listar proyectos");
            System.out.println("2. Registrar nuevo proyecto");
            System.out.println("3. Actualizar proyecto");
            System.out.println("4. Eliminar proyecto");
            System.out.println("5. Salir");
            System.out.print("Selecciona una opcion: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());

                switch (opcion) {
                    case 1:
                        listarProyectos(proyectoCtrl);
                        break;

                    case 2:
                        registrarProyecto(sc, proyectoCtrl, invCtrl);
                        break;

                    case 3:
                        actualizarProyecto(sc, proyectoCtrl, invCtrl);
                        break;

                    case 4:
                        eliminarProyecto(sc, proyectoCtrl);
                        break;

                    case 5:
                        System.out.println("Cerrando aplicacion...");
                        break;

                    default:
                        System.out.println("Opcion no valida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingresa un numero valido.");
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        }

        sc.close();
        emf.close();
    }

    private static void listarProyectos(ProyectoJpaController proyectoCtrl) {
        System.out.println("\n--- PROYECTOS REGISTRADOS ---");
        List<Proyecto> lista = proyectoCtrl.findProyectoEntities();
        if (lista.isEmpty()) {
            System.out.println("No hay proyectos registrados.");
            return;
        }
        for (Proyecto p : lista) {
            System.out.println("ID: " + p.getIdProyecto()
                    + " | Nombre: " + p.getNombre()
                    + " | Estado: " + p.getEstado()
                    + " | Director: " + p.getIdInvestigador().getNombre()
                    + " " + p.getIdInvestigador().getApellidos());
        }
    }

    private static void registrarProyecto(Scanner sc, ProyectoJpaController proyectoCtrl, InvestigadorJpaController invCtrl) {
        System.out.print("Nombre del nuevo proyecto: ");
        String nombre = sc.nextLine();

        // Muestra investigadores disponibles para elegir director
        System.out.println("\nInvestigadores disponibles:");
        for (Investigador inv : invCtrl.findInvestigadorEntities()) {
            System.out.println("ID: " + inv.getIdInvestigador() + " - " + inv.getNombre() + " " + inv.getApellidos());
        }

        System.out.print("ID del investigador director: ");
        int idDirector = Integer.parseInt(sc.nextLine());
        Investigador director = invCtrl.findInvestigador(idDirector);

        if (director == null) {
            System.out.println("No existe un investigador con ese ID.");
            return;
        }

        Proyecto nuevo = new Proyecto();
        nuevo.setNombre(nombre);
        nuevo.setEstado("activo");
        nuevo.setIdInvestigador(director);

        proyectoCtrl.create(nuevo);
        System.out.println("Proyecto guardado con ID: " + nuevo.getIdProyecto());
    }

    private static void actualizarProyecto(Scanner sc, ProyectoJpaController proyectoCtrl, InvestigadorJpaController invCtrl) throws Exception {
        listarProyectos(proyectoCtrl);
        System.out.print("\nID del proyecto a modificar: ");
        int id = Integer.parseInt(sc.nextLine());

        Proyecto p = proyectoCtrl.findProyecto(id);
        if (p == null) {
            System.out.println("Proyecto no encontrado.");
            return;
        }

        System.out.print("Nuevo nombre (actual: " + p.getNombre() + "): ");
        String nuevoNombre = sc.nextLine();
        if (!nuevoNombre.trim().isEmpty()) {
            p.setNombre(nuevoNombre);
        }

        System.out.print("Nuevo estado [activo / terminado / cancelado] (actual: " + p.getEstado() + "): ");
String nuevoEstado = sc.nextLine().trim().toLowerCase();
if (!nuevoEstado.isEmpty()) {
    if (nuevoEstado.equals("activo") || nuevoEstado.equals("terminado") || nuevoEstado.equals("cancelado")) {
        p.setEstado(nuevoEstado);
    } else {
        System.out.println("Estado no valido, se mantendra el actual.");
    }
}

        System.out.print("Nuevo ID de director (actual: " + p.getIdInvestigador().getIdInvestigador() + ", Enter para mantener): ");
        String idDirStr = sc.nextLine();
        if (!idDirStr.trim().isEmpty()) {
            Investigador nuevoDirector = invCtrl.findInvestigador(Integer.parseInt(idDirStr));
            if (nuevoDirector != null) {
                p.setIdInvestigador(nuevoDirector);
            } else {
                System.out.println("Director no encontrado, se mantendra el actual.");
            }
        }

        proyectoCtrl.edit(p);
        System.out.println("Proyecto actualizado correctamente.");
    }

    private static void eliminarProyecto(Scanner sc, ProyectoJpaController proyectoCtrl) throws Exception {
    listarProyectos(proyectoCtrl);
    System.out.print("\nID del proyecto a eliminar: ");
    int id = Integer.parseInt(sc.nextLine());

    System.out.print("¿Seguro que deseas eliminarlo? (s/n): ");
    String respuesta = sc.nextLine();

    if (respuesta.equalsIgnoreCase("s")) {
        proyectoCtrl.destroy(id);
        System.out.println("Proyecto eliminado correctamente.");
    } else {
        System.out.println("Eliminacion cancelada.");
    }
}
}