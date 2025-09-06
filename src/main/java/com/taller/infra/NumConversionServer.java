package com.taller.infra;

import java.io.*;
import java.net.*;
import java.util.StringTokenizer;

public class NumConversionServer {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(12345);
            System.out.println("Servidor iniciado en el puerto 12345. Esperando clientes...");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Cliente conectado: " + clientSocket.getInetAddress().getHostAddress());

                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

                String request = in.readLine();
                System.out.println("Solicitud recibida: " + request);

                String response = processRequest(request);
                out.println(response);
                System.out.println("Respuesta enviada: " + response);

                clientSocket.close();
                System.out.println("Conexión con el cliente cerrada.\n");
            }
        } catch (IOException e) {
            System.err.println("Error en el servidor: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static String processRequest(String request) {
        try {
            StringTokenizer tokenizer = new StringTokenizer(request, ";");
            String operation = tokenizer.nextToken();

            switch (operation) {
                case "DEC_BIN":
                    int decimal = Integer.parseInt(tokenizer.nextToken());
                    int bits = Integer.parseInt(tokenizer.nextToken());
                    return decimalToBinary(decimal, bits);

                case "BIN_DEC":
                    String binary = tokenizer.nextToken();
                    return binaryToDecimal(binary);

                case "DEC_HEX":
                    int dec = Integer.parseInt(tokenizer.nextToken());
                    int width = Integer.parseInt(tokenizer.nextToken());
                    return decimalToHexadecimal(dec, width);

                case "HEX_DEC":
                    String hex = tokenizer.nextToken();
                    return hexadecimalToDecimal(hex);

                case "BIN_HEX":
                    String bin = tokenizer.nextToken();
                    int hexWidth = Integer.parseInt(tokenizer.nextToken());
                    return binaryToHexadecimal(bin, hexWidth);

                case "HEX_BIN":
                    String hexadecimal = tokenizer.nextToken();
                    return hexadecimalToBinary(hexadecimal);

                default:
                    return "ERROR: Operación no válida";
            }
        } catch (Exception e) {
            return "ERROR: Formato de mensaje incorrecto. Use: OPERACION;valor1;valor2";
        }
    }

    private static String decimalToBinary(int decimal, int bits) {
        try {
            String binary = Integer.toBinaryString(decimal);
            if (binary.length() > bits) {
                return "ERROR: El número requiere más de " + bits + " bits.";
            }
            return String.format("%" + bits + "s", binary).replace(' ', '0');
        } catch (Exception e) {
            return "ERROR en conversión Decimal a Binario";
        }
    }

    private static String binaryToDecimal(String binary) {
        try {
            return String.valueOf(Integer.parseInt(binary, 2));
        } catch (NumberFormatException e) {
            return "ERROR: Número binario no válido";
        }
    }

    private static String decimalToHexadecimal(int decimal, int width) {
        try {
            String hex = Integer.toHexString(decimal).toUpperCase();
            if (hex.length() > width) {
                return "ERROR: El número requiere más de " + width + " dígitos hexadecimales.";
            }
            return String.format("%" + width + "s", hex).replace(' ', '0');
        } catch (Exception e) {
            return "ERROR en conversión Decimal a Hexadecimal";
        }
    }

    private static String hexadecimalToDecimal(String hex) {
        try {
            return String.valueOf(Integer.parseInt(hex, 16));
        } catch (NumberFormatException e) {
            return "ERROR: Número hexadecimal no válido";
        }
    }

    private static String binaryToHexadecimal(String binary, int width) {
        try {
            int decimal = Integer.parseInt(binary, 2);
            String hex = Integer.toHexString(decimal).toUpperCase();
            if (hex.length() > width) {
                return "ERROR: El número requiere más de " + width + " dígitos hexadecimales.";
            }
            return String.format("%" + width + "s", hex).replace(' ', '0');
        } catch (NumberFormatException e) {
            return "ERROR: Número binario no válido";
        }
    }

    private static String hexadecimalToBinary(String hex) {
        try {
            int decimal = Integer.parseInt(hex, 16);
            return Integer.toBinaryString(decimal);
        } catch (NumberFormatException e) {
            return "ERROR: Número hexadecimal no válido";
        }
    }
}