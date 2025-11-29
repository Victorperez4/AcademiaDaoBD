/*package com;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import com.ejemplodao.daos.*;
import com.ejemplodao.db.*;
import com.ejemplodao.ifaces.*;
import com.ejemplodao.models.*;
import com.ejemplodao.util.*;


public class Main {
    public static void main(String[] args) {
        // Configuracion de logs
        GlobalLogger.setup();

        // Objeto de prueba para persistir
        //Estudiante estudiante = new Estudiante();
        EstudianteDao<Estudiante, Integer> estudianteDao = DaoFactory.getDao(DaoFactory.DaoType.ESTUDIANTE);
        
        // Lista de players para almacenar registros
        List<Estudiante> estudiantes = new ArrayList<>();
        try (Scanner sc = new Scanner(System.in)) {
            // Variable para elegir una opcion
            int option;
            int idEstudiante;
            boolean runapp = true;

            do { 
                System.out.println("*# GESTIÓN DE ESTUDIANTES #*");
                System.out.println("¿Qué acción quieres realizar?");
                System.out.println("""
                                   [1] Crear registro
                                   [2] Actualizar registro
                                   [3] Eliminar registro
                                   [4] Buscar un registro
                                   [5] Mostrar todos los registros
                                   [0] Salir""");
                option = sc.nextInt();            

                switch (option) {
                    case 0 -> {
                        runapp = false;
                        System.out.println("|CIERRE DE APLICACION|");
                    }
                    case 1 -> {
                        System.out.println("|REGISTRAR ESTUDIANTE|");
                        Estudiante estudiante = new Estudiante();
                        System.out.println("Inserta DNI: ");
                        estudiante.setDni(sc.next());
                        System.out.println("Inserta nombre: ");
                        estudiante.setNombre(sc.next());
                        System.out.println("Inserta apellido: ");
                        estudiante.setApellido(sc.next());
                        System.out.println("Inserta dirección: ");
                        estudiante.setDireccion(sc.next());
                        System.out.println("Inserta fecha de nacimiento: ");
                        estudiante.setFechaNacimiento(sc.next());
                        System.out.println("Inserta codigo postal: ");
                        estudiante.setCp(sc.nextInt());
                        System.out.println("Inserta telefono: ");
                        estudiante.setTelefono(sc.nextInt());
                        estudianteDao.createRecord(estudiante);
                    }
                    case 2 -> {
                        System.out.println("|ACTUALIZAR ESTUDIANTE|");
                        Estudiante estudiante = new Estudiante();
                        System.out.println("Id: ");
                        idEstudiante = sc.nextInt();
                        System.out.println("Inserta nombre: ");
                        estudiante.setNombre(sc.next());
                         System.out.println("Inserta apellido: ");
                        estudiante.setApellido(sc.next());
                        System.out.println("Inserta dirección: ");
                        estudiante.setDireccion(sc.next());
                        System.out.println("Inserta fecha de nacimiento: ");
                        estudiante.setFechaNacimiento(sc.next());
                        System.out.println("Inserta codigo postal: ");
                        estudiante.setCp(sc.nextInt());
                        System.out.println("Inserta telefono: ");
                        estudiante.setTelefono(sc.nextInt());
                        estudianteDao.updateRecord(estudiante, idEstudiante);
                    }
                    case 3 -> {
                        System.out.println("|ELIMINAR ESTUDIANTE|");
                        System.out.println("Id del estudiante: ");
                        idEstudiante = sc.nextInt();
                        System.out.println(estudianteDao.deleteRecord(idEstudiante));
                    }
                    case 4 -> {
                        System.out.println("|BUSCAR ESTUDIANTE|");
                        System.out.println("Id del estudiante: ");
                        idEstudiante = sc.nextInt();
                        Estudiante e = estudianteDao.readRecord(idEstudiante);
                        System.out.println(e != null ? e.toString() : "Estudiante no encontrado");
                    }
                    case 5 -> {
                        System.out.println("|LISTA DE REGISTROS|");
                        estudiantes.clear();
                        estudiantes = estudianteDao.readRecords();
                        for (Estudiante rec : estudiantes) {
                            System.out.println(rec.toString());
                        }
                    }
                    default -> System.out.println("Opción no válida");
                }
                
            } while (runapp);
        }
    }
}*/