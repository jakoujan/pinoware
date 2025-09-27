/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath.helper;

/**
 *
 * @author edgar
 */
public class HelperPipe {

    public static String transactionTypePipe(Short movementType) {
        switch (movementType) {
            case 1:
                return "Venta";
            case 2:
                return "Compra";
            case 3:
                return "Ajuste";
            case 4:
                return "Transferencia de entrada";
            case 5:
                return "Transferencia de salida";
        }
        return "";
    }

    public static String folio(Integer tid) {
        return String.format("%06d", tid);

    }

}
