/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pocjavauno.servicios;

import com.mycompany.pocjavauno.gui.GUIPrincipal;
import com.mycompany.pocjavauno.model.Motocicleta;
import com.mycompany.pocjavauno.model.Concesionario;
import com.mycompany.pocjavauno.servicios.ServicioMotocicleta;
import static com.mycompany.pocjavauno.servicios.ServicioMotocicleta.NOM_ARCHIVO_MOTOCICLETA;
import static com.mycompany.pocjavauno.servicios.ServicioMotocicleta.formatString;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author danip
 */
public class ServicioConcesionario {

    public static final String NOM_ARCHIVO_CONCESIONARIO = "data//concesionario.txt";

    public static List getConcesionarios() {

        List<Concesionario> concesionarios = new ArrayList();
        String nit;
        String razonSocial;
        boolean propio;
        int empleados;
        String estado;

        Concesionario concesionario = null;

        try {
            RandomAccessFile file = new RandomAccessFile(NOM_ARCHIVO_CONCESIONARIO, "rw");

            file.seek(0);
            while (file.getFilePointer() < file.length()) {

                nit = file.readUTF();
                razonSocial = file.readUTF();
                propio = file.readBoolean();
                empleados = file.readInt();
                estado = file.readUTF();

                concesionario = new Concesionario(nit.trim(), razonSocial.trim(), propio, empleados, estado.trim());

                concesionarios.add(concesionario);
            }
            file.close();
        } catch (Exception ex) {
            System.out.println("Error! " + ex);
        }

        return concesionarios;
    }

    public static boolean addConcesionario(Concesionario concesionario) {

        try {
            if (buscarConcesionario(concesionario.getNit()) != null) {
                return false;
            }
            RandomAccessFile file = new RandomAccessFile(NOM_ARCHIVO_CONCESIONARIO, "rw");

            file.seek(file.length());
            file.writeUTF(formatString(concesionario.getNit(), Concesionario.TAM_NIT));
            file.writeUTF(formatString(concesionario.getRazonSocial(), Concesionario.TAM_RAZON_SOCIAL));
            file.writeBoolean(concesionario.isPropio());
            file.writeInt(concesionario.getEmpleados());
            file.writeUTF(formatString(concesionario.getEstado(), Concesionario.TAM_ESTADO));

            file.close();

        } catch (Exception ex) {
            Logger.getLogger(GUIPrincipal.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
        return true;
    }

    public static Concesionario buscarConcesionario(String buscarNit) {
        String nit;
        String razonSocial;
        boolean propio;
        int empleados;
        String estado;

        Concesionario concesionario = null;

        try {
            RandomAccessFile file = new RandomAccessFile(NOM_ARCHIVO_CONCESIONARIO, "rw");
            while (file.getFilePointer() < file.length()) {
                nit = file.readUTF();
                razonSocial = file.readUTF();
                propio = file.readBoolean();
                empleados = file.readInt();
                estado = file.readUTF();
                if (buscarNit.trim().equalsIgnoreCase(nit.trim())) {
                    concesionario = new Concesionario(nit.trim(), razonSocial.trim(), propio, empleados, estado.trim());
                    return concesionario;
                }

            }
            file.close();
        } catch (Exception ex) {
            System.out.println("Error! " + ex);
        }
        return null;
    }

    public static boolean actualizarConcesionario(String nitAct, String razonSocialAct, boolean propioAct, int empleadosAct) {
        String nit;
        String razonSocial;
        boolean propio;
        int empleados;
        String estado;

        try {
            RandomAccessFile file = new RandomAccessFile(NOM_ARCHIVO_CONCESIONARIO, "rw");
            while (file.getFilePointer() < file.length()) {
                nit = file.readUTF();
                razonSocial = file.readUTF();
                propio = file.readBoolean();
                empleados = file.readInt();
                estado = file.readUTF();

                if (nitAct.trim().equals(nit.trim())) {
                    file.seek(file.getFilePointer() - 26);
                    file.writeUTF(formatString(razonSocialAct, Concesionario.TAM_RAZON_SOCIAL));
                    file.writeBoolean(propioAct);
                    file.writeInt(empleadosAct);
                    file.writeUTF(formatString(estado, Concesionario.TAM_ESTADO));
                    file.close();
                    return true;

                }

            }
            file.close();
        } catch (Exception ex) {
            System.out.println("Error! " + ex);
        }

        return false;
    }
    
    public static boolean eliminarConcesionario(String eliminarNit) {
        String nit;
        String razonSocial;
        boolean propio;
        int empleados;
        String estado;
        try {
            RandomAccessFile file = new RandomAccessFile(NOM_ARCHIVO_CONCESIONARIO, "rw");
            while (file.getFilePointer() < file.length()) {
                nit = file.readUTF();
                razonSocial = file.readUTF();
                propio = file.readBoolean();
                empleados = file.readInt();
                estado = file.readUTF();
                
                if (eliminarNit.trim().equalsIgnoreCase(nit.trim())) {
                    file.seek(file.getFilePointer() - 4);
                    file.writeUTF("IN");
                    file.close();

                    return true;
                }

            }
            file.close();
        } catch (Exception ex) {
            System.out.println("Error! " + ex);
        }
        return false;
    }

    public static String formatString(String cad, int tam) {
        if (cad.length() < tam) {
            cad = cad + " ".repeat(tam - cad.length());
        } else {
            cad = cad.substring(0, tam);
        }

        return cad;
    }
}
