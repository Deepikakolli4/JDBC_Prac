package org.example;

import java.sql.*;

public class Repository {

    JDBCConnection db = new JDBCConnection();

    Connection con = db.getConnection();

    public Alien getAlien(int id) {

        Alien a = new Alien();

        try {

            String sql = "SELECT * FROM alien WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1,id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                a.setId(rs.getInt("id"));
                a.setName(rs.getString("name"));
                a.setAge(rs.getInt("age"));
            }

        } catch(Exception e){

            e.printStackTrace();

        }

        return a;

    }

}