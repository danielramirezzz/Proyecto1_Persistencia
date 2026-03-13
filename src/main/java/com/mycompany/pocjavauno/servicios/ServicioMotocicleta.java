/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pocjavauno.servicios;

import com.mycompany.pocjavauno.gui.GUIPrincipal;
import com.mycompany.pocjavauno.model.Concesionario;
import com.mycompany.pocjavauno.model.Motocicleta;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author Unibague
 */
public class ServicioMotocicleta {

    public static final String NOM_ARCHIVO_MOTOCICLETA = "data//motocicleta.txt";

    public static List getMotos() {

        List<Motocicleta> motocicletas = new ArrayList();
        String placa;
        String referencia;
        String color;
        int cilindraje;
        double precio;
        boolean impuesto;
        String estado;
        String nit;

        Motocicleta moto = null;

        try {
            RandomAccessFile file = new RandomAccessFile(NOM_ARCHIVO_MOTOCICLETA, "rw");

            file.seek(0);
            while (file.getFilePointer() < file.length()) {

                placa = file.readUTF();
                referencia = file.readUTF();
                color = file.readUTF();
                cilindraje = file.readInt();
                precio = file.readDouble();
                impuesto = file.readBoolean();
                estado = file.readUTF();
                nit = file.readUTF();

                moto = new Motocicleta(placa, referencia, color, cilindraje, precio, impuesto, estado, nit);

                motocicletas.add(moto);
            }
            file.close();
        } catch (Exception ex) {
            System.out.println("Error! " + ex);
        }

        return motocicletas;
    }

    public static boolean addMotos(Motocicleta moto) {
        if (ServicioMotocicleta.buscarMoto(moto.getPlaca()) != null) {
            return false;
        }

        Concesionario buscarConcesionario = ServicioConcesionario.buscarConcesionario(moto.getNit());

        if (buscarConcesionario == null) {
            return false;
        }

        try {

            RandomAccessFile file = new RandomAccessFile(NOM_ARCHIVO_MOTOCICLETA, "rw");

            file.seek(file.length());
            file.writeUTF(formatString(moto.getPlaca(), Motocicleta.TAM_PLACA));
            file.writeUTF(formatString(moto.getReferencia(), Motocicleta.TAM_REFERENCIA));
            file.writeUTF(formatString(moto.getColor(), Motocicleta.TAM_COLOR));
            file.writeInt(moto.getCilindraje());
            file.writeDouble(moto.getPrecio());
            file.writeBoolean(moto.isImpuesto());
            file.writeUTF(formatString(moto.getEstado(), Motocicleta.TAM_ESTADO));
            file.writeUTF(formatString(moto.getNit(), Motocicleta.TAM_NIT));
            

            file.close();
            

        } catch (Exception ex) {
            Logger.getLogger(GUIPrincipal.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
        return true;
    }

    public static Motocicleta buscarMoto(String buscarPlaca) {
        String placa;
        String referencia;
        String color;
        int cilindraje;
        double precio;
        boolean impuesto;
        String estado;
        String nit;
        Motocicleta moto = null;
        try {
            RandomAccessFile file = new RandomAccessFile(NOM_ARCHIVO_MOTOCICLETA, "rw");
            while (file.getFilePointer() < file.length()) {
                placa = file.readUTF();
                referencia = file.readUTF();
                color = file.readUTF();
                cilindraje = file.readInt();
                precio = file.readDouble();
                impuesto = file.readBoolean();
                estado = file.readUTF();
                nit = file.readUTF();
                if (buscarPlaca.equals(placa)) {
                    moto = new Motocicleta(placa.trim(), referencia.trim(), color.trim(), cilindraje, precio, impuesto, estado.trim(), nit.trim());
                    return moto;
                }

            }
            file.close();
        } catch (Exception ex) {
            System.out.println("Error! " + ex);
        }
        return null;
    }

    public static boolean actualizarMoto(String placaAct, String referenciaAct, String colorAct, int cilindrajeAct, double precioAct, boolean impuestoAct, String nitAct) {
        String placa;
        String referencia;
        String color;
        int cilindraje;
        double precio;
        boolean impuesto;
        String estado;
        String nit;
        try {
            RandomAccessFile file = new RandomAccessFile(NOM_ARCHIVO_MOTOCICLETA, "rw");
            while (file.getFilePointer() < file.length()) {
                placa = file.readUTF();
                referencia = file.readUTF();
                color = file.readUTF();
                cilindraje = file.readInt();
                precio = file.readDouble();
                impuesto = file.readBoolean();
                estado = file.readUTF();

                if (placaAct.trim().equals(placa.trim())) {
                    file.seek(file.getFilePointer() - 66);
                    file.writeUTF(formatString(referenciaAct, Motocicleta.TAM_REFERENCIA));
                    file.writeUTF(formatString(colorAct, Motocicleta.TAM_COLOR));
                    file.writeInt(cilindrajeAct);
                    file.writeDouble(precioAct);
                    file.writeBoolean(impuestoAct);
                    file.writeUTF(formatString(estado, Motocicleta.TAM_ESTADO));
                    file.writeUTF(formatString(nitAct, Motocicleta.TAM_NIT));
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

    public static boolean eliminarMoto(String eliminarPlaca) {
        String placa;
        String referencia;
        String color;
        int cilindraje;
        double precio;
        boolean impuesto;
        String estado;
        String nit;
        Motocicleta moto = null;
        try {
            RandomAccessFile file = new RandomAccessFile(NOM_ARCHIVO_MOTOCICLETA, "rw");
            while (file.getFilePointer() < file.length()) {
                placa = file.readUTF();
                referencia = file.readUTF();
                color = file.readUTF();
                cilindraje = file.readInt();
                precio = file.readDouble();
                impuesto = file.readBoolean();
                estado = file.readUTF();
                nit = file.readUTF();
                if (eliminarPlaca.equals(placa)) {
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

    public static double sumatoriaPrecios() {
        String placa;
        String referencia;
        String color;
        int cilindraje;
        double precio;
        boolean impuesto;
        String estado;
        String nit;
        double sumatoria = 0;
        try {
            RandomAccessFile file = new RandomAccessFile(NOM_ARCHIVO_MOTOCICLETA, "rw");
            while (file.getFilePointer() < file.length()) {
                placa = file.readUTF();
                referencia = file.readUTF();
                color = file.readUTF();
                cilindraje = file.readInt();
                precio = file.readDouble();
                impuesto = file.readBoolean();
                estado = file.readUTF();
                nit = file.readUTF();
                sumatoria = sumatoria + precio;

            }
            file.close();
        } catch (Exception ex) {
            System.out.println("Error! " + ex);
        }
        return sumatoria;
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
