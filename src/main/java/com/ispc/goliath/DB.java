/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.ispc.goliath;

import java.sql.SQLException;

/**
 *
 * @author edgar
 */
public class DB {
    public static void main(String[] args) throws SQLException {
        //Server.createTcpServer("-tcpAllowOthers").start();
        int x = 2;
        int v = 5;

        int i;
        i = 3 + x / v + 2;
        System.out.println(i);
    }

    public enum tipo {
        EDF, WS;
    }

}
