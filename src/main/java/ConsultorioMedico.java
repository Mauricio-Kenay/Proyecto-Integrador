import java.util.Scanner;

public class ConsultorioMedico {

    static Scanner sc = new Scanner(System.in);

    // Usuario y contraseña
    static final String USUARIO_CORRECTO = "admin";
    static final String CONTRASENA_CORRECTA = "1234";

    // Variables y arreglos de Pacientes
    static int contador = 0;
    static String[] nombresPacientes = new String[100];
    static int[] edadPacientes = new int[100];
    static String[] numeroPacientes = new String[100];
    static String[] idPacientes = new String[100];
    static int[] consultasPacientes = new int[100];

    // Variables y arreglos de Citas y agenda

    static String[] expedientes = new String[100];
    static String[] fechas = new String[100];
    static int[] horas = new int[100];
    static String[] estadosCitas = new String[100];
    static double[] pagosCitas = new double[100];
    static int totalCitas = 0;

    public static void main(String[] args) {
        int intentos = 0;
        boolean acceso = false;

        System.out.println("===== CLINICA GENERAL DE MEDICINA =====");

        while (intentos < 3) {
            System.out.print("Usuario: ");
            String usuario = sc.nextLine();
            System.out.print("Contrasena: ");
            String contrasena = sc.nextLine();

            if (usuario.equals(USUARIO_CORRECTO) && contrasena.equals(CONTRASENA_CORRECTA)) {
                acceso = true;
                break;
            } else {
                intentos++;
                if (intentos < 3) {
                    System.out.println("Usuario o contrasena incorrectos. Intentos restantes: " + (3 - intentos));
                }
            }
        }

        if (!acceso) {
            System.out.println("Se superaron los 3 intentos. Cerrando el sistema...");
            sc.close();
            return;
        }

        int opcionPrincipal;
        boolean salirSistema = false;

        do {
            System.out.println("\n===== CLINICA GENERAL DE MEDICINA =====");
            System.out.println("1. Modulo de Pacientes");
            System.out.println("2. Modulo de Citas y Agenda");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");
            opcionPrincipal = sc.nextInt();
            sc.nextLine();

            switch (opcionPrincipal) {
                case 1:
                    menuPacientes();
                    break;
                case 2:
                    menuCitas();
                    break;
                case 3:
                    System.out.print("¿Esta seguro que desea salir del sistema? (1=SI, 2=NO): ");
                    int confirmarSalida = sc.nextInt();
                    sc.nextLine();

                    if (confirmarSalida == 1) {
                        mostrarEstadisticasFinales();
                        salirSistema = true;
                    } else if (confirmarSalida == 2) {
                        System.out.println("Regresando al menu principal...");
                    } else {
                        System.out.println("Opcion no valida. Regresando al menu principal...");
                    }
                    break;
                default:
                    System.out.println("Opcion no valida. Intenta de nuevo.");
            }
        } while (!salirSistema);

        System.out.println("Saliendo del sistema...");
        sc.close();
    }

    public static void mostrarEstadisticasFinales() {
        int citasPendientesAgendadas = 0;
        int citasCanceladas = 0;
        int citasAtendidas = 0;
        double totalDineroGenerado = 0.0;

        for (int i = 0; i < totalCitas; i++) {
            if (estadosCitas[i].equals("Agendada")) {
                citasPendientesAgendadas++;
            } else if (estadosCitas[i].equals("Cancelada")) {
                citasCanceladas++;
            } else if (estadosCitas[i].equals("Atendida")) {
                citasAtendidas++;
                totalDineroGenerado += pagosCitas[i];
            }
        }

        System.out.println("\n==========================================");
        System.out.println("     ESTADISTICAS FINALES DE LA CLINICA");
        System.out.println("==========================================");
        System.out.println("Total de citas registradas en el dia: " + totalCitas);
        System.out.println("Citas agendadas (pendientes):         " + citasPendientesAgendadas);
        System.out.println("Citas atendidas:                      " + citasAtendidas);
        System.out.println("Citas canceladas:                     " + citasCanceladas);
        System.out.println("Total de dinero generado:             $" + totalDineroGenerado + " MXN");
        System.out.println("==========================================");
    }

    // codigo pacientes

    public static void menuPacientes() {
        int opcion;

        do {
            System.out.println("\n--- MENÚ DE PACIENTES ---");
            System.out.println("1. Registrar paciente");
            System.out.println("2. Mostrar pacientes");
            System.out.println("3. Buscar paciente");
            System.out.println("4. Actualizar paciente");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    registrarPaciente();
                    break;
                case 2:
                    mostrarPacientes();
                    break;
                case 3:
                    buscarPaciente();
                    break;
                case 4:
                    actualizarPaciente();
                    break;
                case 5:
                    System.out.println("Volviendo al menu principal...");
                    break;
                default:
                    System.out.println("Opción no válida. Intenta de nuevo.");
            }
        } while (opcion != 5);
    }

    public static void registrarPaciente() {
        if (contador < nombresPacientes.length) {
            System.out.print("Expediente del paciente: ");
            String expediente = sc.nextLine();

            for (int i = 0; i < contador; i++) {
                if (expediente.equalsIgnoreCase(idPacientes[i])) {
                    System.out.println("El numero de expediente ya fue registrado.");
                    return;
                }
            }

            System.out.print("Nombre del paciente: ");
            String nombre = sc.nextLine();

            for (int i = 0; i < contador; i++) {
                if (nombre.equalsIgnoreCase(nombresPacientes[i])) {
                    System.out.println("El nombre del paciente ya fue registrado.");
                    return;
                }
            }

            idPacientes[contador] = expediente;
            nombresPacientes[contador] = nombre;

            System.out.print("Edad del paciente: ");
            edadPacientes[contador] = sc.nextInt();
            sc.nextLine();

            System.out.print("Telefono del paciente: ");
            numeroPacientes[contador] = sc.nextLine();

            consultasPacientes[contador] = 0;

            contador++;
            System.out.println("Paciente registrado con éxito.");

        } else {
            System.out.println("No hay espacio para más pacientes.");
        }
    }

    public static void mostrarPacientes() {
        if (contador == 0) {
            System.out.println("No hay pacientes registrados aún.");
            return;
        }
        System.out.println("# | Expediente | Nombre | Edad | Telefono | Consultas");
        for (int i = 0; i < contador; i++) {
            System.out.println((i + 1) + " | " + idPacientes[i] + " | " + nombresPacientes[i] + " | " + edadPacientes[i] + " | " + numeroPacientes[i] + " | " + consultasPacientes[i]);
        }
    }

    public static void buscarPaciente() {
        System.out.print("Ingresa el expediente del paciente: ");
        String expedienteBuscar = sc.nextLine();

        for (int i = 0; i < contador; i++) {
            if (expedienteBuscar.equalsIgnoreCase(idPacientes[i])) {
                System.out.println((i + 1) + " | " + idPacientes[i] + " | " + nombresPacientes[i] + " | " + edadPacientes[i] + " | " + numeroPacientes[i] + " | Consultas: " + consultasPacientes[i]);
                return;
            }
        }
        System.out.println("No se encontró ningún paciente con ese expediente.");
    }

    public static void actualizarPaciente() {
        System.out.print("Ingresa el expediente para actualizar: ");
        String expedienteActualizar = sc.nextLine();

        for (int i = 0; i < contador; i++) {
            if (expedienteActualizar.equalsIgnoreCase(idPacientes[i])) {
                System.out.println("Paciente: " + nombresPacientes[i]);
                System.out.print("¿Qué deseas actualizar? (1: Edad, 2: Numero, 3: Ambos): ");
                int opcion = sc.nextInt();
                sc.nextLine();

                if (opcion == 1 || opcion == 3) {
                    System.out.print("Nueva edad: ");
                    edadPacientes[i] = sc.nextInt();
                    sc.nextLine();
                }

                if (opcion == 2 || opcion == 3) {
                    System.out.print("Nuevo telefono: ");
                    numeroPacientes[i] = sc.nextLine();
                }

                if (opcion >= 1 && opcion <= 3) {
                    System.out.println("Datos actualizados.");
                } else {
                    System.out.println("Opción no valida.");
                }
                return;
            }
        }

        System.out.println("No se encontró ningún paciente con ese expediente.");
    }

    // Codigo de sistema de citas y agenda


    public static void menuCitas() {
        int opcion = 0;

        System.out.println("\n===== CLINICA GENERAL DE MEDICINA - CITAS =====");
        System.out.println("1. Agendar cita");
        System.out.println("2. Mostrar agenda y citas");
        System.out.println("3. Cancelar cita");
        System.out.println("4. Buscar citas por expediente");
        System.out.println("5. Atender cita y registrar pago");
        System.out.println("6. Consultar horarios disponibles por dia");
        System.out.println("7. Salir");
        System.out.print("Seleccione una opcion: ");
        opcion = sc.nextInt();
        sc.nextLine();

        while (opcion != 7) {

            switch (opcion) {

                case 1:
                    System.out.println("\n===== AGENDAR CITA =====");

                    if (totalCitas >= 100) {
                        System.out.println("No hay espacio para mas citas.");
                        break;
                    }

                    System.out.print("Numero de expediente: ");
                    String expediente = sc.nextLine();

                    if (expediente.length() == 0) {
                        System.err.println("El expediente no puede estar vacio.");
                        break;
                    }

                    int posicionPaciente = -1;
                    for (int i = 0; i < contador; i++) {
                        if (idPacientes[i].equalsIgnoreCase(expediente)) {
                            posicionPaciente = i;
                            break;
                        }
                    }

                    if (posicionPaciente == -1) {
                        System.err.println("El expediente no existe. Registre primero al paciente.");
                        break;
                    }

                    System.out.print("Día de la cita (Lunes a Viernes): ");
                    String fecha = sc.nextLine();

                    if (fecha.length() == 0) {
                        System.err.println("La fecha no puede estar vacia.");
                        break;
                    }

                    if (!fecha.equalsIgnoreCase("Lunes") && !fecha.equalsIgnoreCase("Martes") &&
                            !fecha.equalsIgnoreCase("Miercoles") && !fecha.equalsIgnoreCase("Miércoles") &&
                            !fecha.equalsIgnoreCase("Jueves") && !fecha.equalsIgnoreCase("Viernes")) {
                        System.err.println("NO DISPONIBLE. Solo se atiende de Lunes a Viernes.");
                        break;
                    }

                    System.out.println("Horarios disponibles de 9:00 a 16:00 (última cita a las 15:00)");
                    System.out.print("Hora de inicio de la cita (9 a 15): ");
                    int hora = sc.nextInt();
                    sc.nextLine();

                    if (hora < 9 || hora > 15) {
                        System.err.println("NO DISPONIBLE. Horario fuera de servicio.");
                        break;
                    }

                    int ocupado = 0;
                    for (int i = 0; i < totalCitas; i++) {
                        if (fechas[i].equalsIgnoreCase(fecha) && horas[i] == hora && !estadosCitas[i].equals("Cancelada")) {
                            ocupado = 1;
                        }
                    }

                    if (ocupado == 1) {
                        System.err.println("NO DISPONIBLE. Ya existe una cita en ese dia y hora.");
                    } else {
                        expedientes[totalCitas] = expediente;
                        fechas[totalCitas] = fecha;
                        horas[totalCitas] = hora;
                        estadosCitas[totalCitas] = "Agendada";
                        pagosCitas[totalCitas] = 0;
                        totalCitas++;

                        System.out.println("\nCITA AGENDADA CORRECTAMENTE");
                        System.out.println("Paciente: " + nombresPacientes[posicionPaciente]);
                        System.out.println("Expediente: " + expediente);
                        System.out.println("Fecha: " + fecha);
                        System.out.println("Horario: " + hora + ":00 a " + (hora + 1) + ":00");
                        System.out.println("Duracion: 1 hora");
                        System.out.println("Estado: Agendada");
                    }
                    break;

                case 2:
                    System.out.println("\n===== AGENDA DE LA CLINICA =====");

                    if (totalCitas == 0) {
                        System.out.println("No hay citas registradas.");
                    } else {
                        int totalAgendadas = 0;
                        int totalAtendidas = 0;
                        int totalCanceladas = 0;

                        for (int i = 0; i < totalCitas; i++) {
                            System.out.println("----------------------");
                            System.out.println("Cita #" + (i + 1));
                            System.out.println("Expediente: " + expedientes[i]);
                            System.out.println("Fecha: " + fechas[i]);
                            System.out.println("Horario: " + horas[i] + ":00 a " + (horas[i] + 1) + ":00");
                            System.out.println("Estado: " + estadosCitas[i]);
                            if (estadosCitas[i].equals("Atendida")) {
                                System.out.println("Monto pagado: $" + pagosCitas[i] + " MXN");
                                totalAtendidas++;
                            } else if (estadosCitas[i].equals("Cancelada")) {
                                totalCanceladas++;
                            } else {
                                totalAgendadas++;
                            }
                        }

                        System.out.println("\n--- ESTADISTICAS DE CITAS ---");
                        System.out.println("Agendadas: " + totalAgendadas + " | Atendidas: " + totalAtendidas + " | Canceladas: " + totalCanceladas);
                    }
                    break;

                case 3:
                    System.out.println("\n===== CANCELAR CITA =====");

                    if (totalCitas == 0) {
                        System.out.println("No hay citas registradas.");
                        break;
                    }

                    System.out.print("Numero de expediente: ");
                    String expedienteBuscar = sc.nextLine();

                    int posicion = -1;
                    for (int i = 0; i < totalCitas; i++) {
                        if (expedientes[i].equalsIgnoreCase(expedienteBuscar) && estadosCitas[i].equals("Agendada")) {
                            posicion = i;
                            break;
                        }
                    }

                    if (posicion == -1) {
                        System.err.println("No se encontro ninguna cita agendada con ese numero de expediente.");
                    } else {
                        System.out.println("Cita encontrada -> Dia: " + fechas[posicion] +
                                " | Horario: " + horas[posicion] + ":00 a " + (horas[posicion] + 1) + ":00");
                        System.out.print("Confirmar cancelacion (1=SI, 2=NO): ");
                        int confirmar = sc.nextInt();
                        sc.nextLine();

                        if (confirmar == 1) {
                            estadosCitas[posicion] = "Cancelada";
                            System.out.println("CITA CANCELADA CORRECTAMENTE. El horario quedo libre y registrado en estadisticas.");
                        } else if (confirmar == 2) {
                            System.out.println("Cancelacion no realizada.");
                        } else {
                            System.out.println("Opcion no valida.");
                        }
                    }
                    break;

                case 4:
                    System.out.println("\n===== BUSCAR CITAS POR EXPEDIENTE =====");

                    if (totalCitas == 0) {
                        System.out.println("No hay citas registradas.");
                        break;
                    }

                    System.out.print("Numero de expediente: ");
                    String expedientePaciente = sc.nextLine();

                    boolean encontrado = false;
                    for (int i = 0; i < totalCitas; i++) {
                        if (expedientes[i].equalsIgnoreCase(expedientePaciente)) {
                            System.out.println("----------------------");
                            System.out.println("Expediente: " + expedientes[i]);
                            System.out.println("Fecha: " + fechas[i]);
                            System.out.println("Horario: " + horas[i] + ":00 a " + (horas[i] + 1) + ":00");
                            System.out.println("Estado: " + estadosCitas[i]);
                            encontrado = true;
                        }
                    }

                    if (!encontrado) {
                        System.err.println("No se encontro ninguna cita con ese numero de expediente.");
                    }
                    break;

                case 5:
                    System.out.println("\n===== ATENDER CITA Y REGISTRAR PAGO =====");

                    if (totalCitas == 0) {
                        System.out.println("No hay citas registradas.");
                        break;
                    }

                    System.out.print("Numero de expediente: ");
                    String expedienteAtender = sc.nextLine();

                    int posicionCitaAtender = -1;
                    for (int i = 0; i < totalCitas; i++) {
                        if (expedientes[i].equalsIgnoreCase(expedienteAtender) && estadosCitas[i].equals("Agendada")) {
                            posicionCitaAtender = i;
                            break;
                        }
                    }

                    if (posicionCitaAtender == -1) {
                        System.err.println("No hay citas disponibles (agendadas) para ese expediente.");
                        break;
                    }

                    int posicionPacienteAtendido = -1;
                    for (int i = 0; i < contador; i++) {
                        if (idPacientes[i].equalsIgnoreCase(expedienteAtender)) {
                            posicionPacienteAtendido = i;
                            break;
                        }
                    }

                    double costoBase = 500.0;
                    double descuento = 0.0;

                    if (posicionPacienteAtendido != -1 && edadPacientes[posicionPacienteAtendido] > 60) {
                        descuento = costoBase * 0.20;
                    }

                    double totalPagar = costoBase - descuento;

                    System.out.println("Cita -> Dia: " + fechas[posicionCitaAtender] + " | Horario: " + horas[posicionCitaAtender] + ":00 a " + (horas[posicionCitaAtender] + 1) + ":00");
                    if (posicionPacienteAtendido != -1) {
                        System.out.println("Paciente: " + nombresPacientes[posicionPacienteAtendido] + " | Edad: " + edadPacientes[posicionPacienteAtendido] + " años");
                    }
                    System.out.println("Costo consulta: $" + costoBase + " MXN");
                    System.out.println("Descuento (20% > 60 años): $" + descuento + " MXN");
                    System.out.println("Total a pagar: $" + totalPagar + " MXN");
                    System.out.print("Confirmar atencion y pago (1=SI, 2=NO): ");
                    int confirmarPago = sc.nextInt();
                    sc.nextLine();

                    if (confirmarPago == 1) {
                        estadosCitas[posicionCitaAtender] = "Atendida";
                        pagosCitas[posicionCitaAtender] = totalPagar;
                        if (posicionPacienteAtendido != -1) {
                            consultasPacientes[posicionPacienteAtendido]++;
                        }
                        System.out.println("CITA ATENDIDA Y PAGO REGISTRADO CORRECTAMENTE.");
                    } else {
                        System.out.println("Operacion cancelada.");
                    }
                    break;

                case 6:
                    System.out.println("\n===== HORARIOS DISPONIBLES Y OCUPADOS =====");
                    System.out.print("Ingrese el dia a consultar (Lunes a Viernes): ");
                    String diaConsulta = sc.nextLine();

                    if (!diaConsulta.equalsIgnoreCase("Lunes") && !diaConsulta.equalsIgnoreCase("Martes") &&
                            !diaConsulta.equalsIgnoreCase("Miercoles") && !diaConsulta.equalsIgnoreCase("Miércoles") &&
                            !diaConsulta.equalsIgnoreCase("Jueves") && !diaConsulta.equalsIgnoreCase("Viernes")) {
                        System.err.println("Dia no valido. La clinica abre de Lunes a Viernes.");
                        break;
                    }

                    System.out.println("Agenda para el dia " + diaConsulta + ":");
                    for (int horaActual = 9; horaActual <= 15; horaActual++) {
                        boolean horaOcupada = false;
                        for (int i = 0; i < totalCitas; i++) {
                            if (fechas[i].equalsIgnoreCase(diaConsulta) && horas[i] == horaActual && !estadosCitas[i].equals("Cancelada")) {
                                horaOcupada = true;
                                System.out.println(horaActual + ":00 a " + (horaActual + 1) + ":00 -> OCUPADO (Exp: " + expedientes[i] + " - " + estadosCitas[i] + ")");
                                break;
                            }
                        }
                        if (!horaOcupada) {
                            System.out.println(horaActual + ":00 a " + (horaActual + 1) + ":00 -> DISPONIBLE");
                        }
                    }
                    break;

                default:
                    System.err.println("Opcion no valida.");
            }

            System.out.println("\n===== CLINICA GENERAL DE MEDICINA - CITAS =====");
            System.out.println("1. Agendar cita");
            System.out.println("2. Mostrar agenda y citas");
            System.out.println("3. Cancelar cita");
            System.out.println("4. Buscar citas por expediente");
            System.out.println("5. Atender cita y registrar pago");
            System.out.println("6. Consultar horarios disponibles por dia");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();
        }

        System.out.println("Volviendo al menu principal...");
    }
}