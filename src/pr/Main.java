package org.example;

import org.example.Entidades.DepartamentosClass;
import org.example.Entidades.EmpleadosClass;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.sql.Date;
import java.util.Scanner;

public class Main {

    // Configuración de Hibernate Nativo:
    // 1. Creamos la SessionFactory leyendo el archivo hibernate.cfg.xml.
    // Este objeto se crea una sola vez para toda la aplicación.
    static SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();

    // 2. Abrimos una Session.
    // La Session es nuestro "puente" principal con la base de datos en Hibernate.
    // En aplicaciones reales, se suele abrir y cerrar una sesión por cada operación u "hilo",
    // pero para este ejemplo simple mantendremos una estática abierta.
    static Session session = sessionFactory.openSession();

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int option;

        do {
            System.out.println("--- Menú Hibernate Clásico ---");
            System.out.println("1. Guardar registro (save)");
            System.out.println("2. Modificar registro (update)");
            System.out.println("3. Buscar registro (get)");
            System.out.println("4. Borrar registro (delete)");
            System.out.println("5. Salir");
            System.out.print("Selecciona una opción: ");
            option = scan.nextInt();

            switch (option) {
                case 1:
                    System.out.println("Guardando un registro...");
                    // Al guardar, necesitamos recuperar primero el departamento real
                    // para asignarlo al empleado y mantener la integridad de la FK.
                    DepartamentosClass dept = session.get(DepartamentosClass.class, 10); // Asumimos Dept 10 existe

                    if(dept != null) {
                        guardar(new EmpleadosClass(
                                0, // El ID se autogenera, ponemos 0
                                "ALUMNO",
                                "EJEMPLO",
                                "BECARIO",
                                Date.valueOf("2025-01-09"),
                                1200.0,
                                10, // Número de departamento (campo simple)
                                dept // Objeto departamento (relación)
                        ));
                    } else {
                        System.out.println("Error: El departamento indicado no existe.");
                    }
                    break;
                case 2:
                    System.out.print("Introduce el ID del empleado a modificar: ");
                    int idMod = scan.nextInt();
                    // Primero lo traemos a la memoria
                    EmpleadosClass empMod = session.get(EmpleadosClass.class, idMod);
                    modificar(empMod);
                    break;
                case 3:
                    System.out.print("Introduce el ID a buscar: ");
                    int idBus = scan.nextInt();
                    buscar(idBus);
                    break;
                case 4:
                    System.out.print("Introduce el ID a borrar: ");
                    int idDel = scan.nextInt();
                    // Igual que en modificar, primero obtenemos el objeto
                    EmpleadosClass empDel = session.get(EmpleadosClass.class, idDel);
                    eliminar(empDel);
                    break;
                case 5:
                    System.out.println("Cerrando sesión y saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }

        } while (option != 5);

        // Paso final muy importante: Cerrar recursos para liberar conexiones.
        session.close();
        sessionFactory.close();
    }

    private static void guardar(EmpleadosClass empleado) {
        // En Hibernate nativo, siempre usamos una Transacción para operaciones de escritura.
        Transaction tx = session.beginTransaction();

        try {
            // save(): Guarda el objeto y devuelve su ID generado (Serializable).
            // A diferencia de persist() de JPA, este método garantiza el INSERT inmediato a veces.
            session.save(empleado);

            tx.commit(); // Confirmamos los cambios en la BBDD
            System.out.println("Empleado guardado correctamente con ID: " + empleado.getEmpNo());
        } catch (Exception e) {
            if (tx != null) tx.rollback(); // Deshacemos si hay error
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    private static void modificar(EmpleadosClass empleado) {
        if (empleado != null) {
            Transaction tx = session.beginTransaction();
            try {
                // Modificamos el objeto en Java
                empleado.setNombre("MODIFICADO_HIB");

                // update(): Método nativo de Hibernate.
                // Fuerza la actualización del registro en la BBDD con los datos del objeto.
                // Si el objeto ya estaba conectado a la sesión, a veces no es necesario llamar a update,
                // pero es buena práctica explícita en ejemplos básicos.
                session.update(empleado);

                tx.commit();
                System.out.println("Registro actualizado.");
            } catch (Exception e) {
                if (tx != null) tx.rollback();
                e.printStackTrace();
            }
        } else {
            System.out.println("El empleado no existe, no se puede modificar.");
        }
    }

    private static void buscar(int id) {
        // get(): Método nativo para recuperar por clave primaria.
        // Es similar al find() de JPA. Si no existe, devuelve null.
        // No necesitamos transacción porque es solo lectura.
        EmpleadosClass empleado = session.get(EmpleadosClass.class, id);

        if (empleado != null) {
            System.out.printf("Empleado encontrado: ID %d, Nombre: %s, Salario: %.2f, Dept: %s%n",
                    empleado.getEmpNo(),
                    empleado.getNombre(),
                    empleado.getSalario(),
                    empleado.getDepartamentosByDeptNo().getDnombre());
        } else {
            System.out.println("No se encontró ningún empleado con ese ID.");
        }
    }

    private static void eliminar(EmpleadosClass empleado) {
        if (empleado != null) {
            Transaction tx = session.beginTransaction();
            try {
                // delete(): Método nativo para borrar.
                // Requiere que le pasemos el objeto persistente a eliminar.
                session.delete(empleado);

                tx.commit();
                System.out.println("Empleado eliminado con éxito.");
            } catch (Exception e) {
                if (tx != null) tx.rollback();
                System.out.println("Error al eliminar: " + e.getMessage());
            }
        } else {
            System.out.println("No se puede borrar un empleado que no existe.");
        }
    }
}