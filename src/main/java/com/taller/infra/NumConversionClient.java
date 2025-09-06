package com.taller.infra;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class NumConversionClient {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Ingrese la dirección IP del servidor (localhost para local): ");
            String serverAddress = scanner.nextLine();

            if (serverAddress.isEmpty()) {
                serverAddress = "localhost";
            }

            Socket socket = new Socket(serverAddress, 12345);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            System.out.println("Conectado al servidor: " + serverAddress);

            while (true) {
                showMenu();
                String optionInput = scanner.nextLine();

                if (optionInput.equalsIgnoreCase("0") || optionInput.equalsIgnoreCase("salir")) {
                    break;
                }

                try {
                    int option = Integer.parseInt(optionInput);
                    String request = buildRequest(option, scanner);

                    if (request.equals("ERROR")) {
                        System.out.println("Opción no válida. Intente nuevamente.\n");
                        continue;
                    }

                    out.println(request);
                    System.out.println("Solicitud enviada: " + request);

                    String response = in.readLine();
                    System.out.println("Resultado: " + response + "\n");

                } catch (NumberFormatException e) {
                    System.out.println("Por favor, ingrese un número válido.\n");
                }
            }

            socket.close();
            System.out.println("Conexión cerrada. ¡Hasta pronto!");

        } catch (UnknownHostException e) {
            System.err.println("Error: No se pudo encontrar el servidor. Verifique la dirección IP.");
        } catch (ConnectException e) {
            System.err.println("Error: No se pudo conectar al servidor. Asegúrese de que el servidor esté ejecutándose.");
        } catch (IOException e) {
            System.err.println("Error de conexión: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    private static void showMenu() {
        System.out.println("=== CONVERSOR DE SISTEMAS NUMÉRICOS ===");
        System.out.println("1. Convertir decimal a binario");
        System.out.println("2. Convertir binario a decimal");
        System.out.println("3. Convertir decimal a hexadecimal");
        System.out.println("4. Convertir hexadecimal a decimal");
        System.out.println("5. Convertir binario a hexadecimal");
        System.out.println("6. Convertir hexadecimal a binario");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static String buildRequest(int option, Scanner scanner) {
        switch (option) {
            case 1:
                System.out.print("Ingrese el número decimal: ");
                int decimal = scanner.nextInt();
                System.out.print("Ingrese la longitud en bits: ");
                int bits = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer
                return "DEC_BIN;" + decimal + ";" + bits;

            case 2:
                System.out.print("Ingrese el número binario: ");
                String binary = scanner.next();
                scanner.nextLine(); // Limpiar buffer
                return "BIN_DEC;" + binary;

            case 3:
                System.out.print("Ingrese el número decimal: ");
                int dec = scanner.nextInt();
                System.out.print("Ingrese el ancho en dígitos hexadecimales: ");
                int width = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer
                return "DEC_HEX;" + dec + ";" + width;

            case 4:
                System.out.print("Ingrese el número hexadecimal: ");
                String hex = scanner.next();
                scanner.nextLine(); // Limpiar buffer
                return "HEX_DEC;" + hex;

            case 5:
                System.out.print("Ingrese el número binario: ");
                String bin = scanner.next();
                System.out.print("Ingrese el ancho en dígitos hexadecimales: ");
                int hexWidth = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer
                return "BIN_HEX;" + bin + ";" + hexWidth;

            case 6:
                System.out.print("Ingrese el número hexadecimal: ");
                String hexadecimal = scanner.next();
                scanner.nextLine(); // Limpiar buffer
                return "HEX_BIN;" + hexadecimal;

            default:
                return "ERROR";
        }
    }
}