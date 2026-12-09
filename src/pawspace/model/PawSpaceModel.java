
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pawspace.model;

import pawspace.config.DBConnector;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author MyBook Hype AMD
 */
public class PawSpaceModel {

    public DefaultTableModel getTableData(TableInfo info)
            throws SQLException {

        String sql = "SELECT * FROM " + info.table;

        DefaultTableModel model =
            new DefaultTableModel(info.labels, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

        try (Connection c = DBConnector.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Object[] row = new Object[info.columns.length];

                for (int i = 0; i < info.columns.length; i++) {
                    row[i] = rs.getObject(info.columns[i]);
                }

                model.addRow(row);
            }
        }

        return model;
    }

    public void insert(TableInfo info, String[] values)
            throws SQLException {

        List<String> columns = new ArrayList<String>();

        for (int i = 1; i < info.columns.length; i++) {
            columns.add(info.columns[i]);
        }

        StringBuilder sql = new StringBuilder();

        sql.append("INSERT INTO ");
        sql.append(info.table);
        sql.append(" (");

        for (int i = 0; i < columns.size(); i++) {

            if (i > 0) {
                sql.append(",");
            }

            sql.append(columns.get(i));
        }

        sql.append(") VALUES (");

        for (int i = 0; i < columns.size(); i++) {

            if (i > 0) {
                sql.append(",");
            }

            sql.append("?");
        }

        sql.append(")");

        try (Connection c = DBConnector.getConnection();
             PreparedStatement ps =
                c.prepareStatement(sql.toString())) {

            for (int i = 1; i < values.length; i++) {
                setValue(ps, i, values[i]);
            }

            ps.executeUpdate();
        }
    }

    public void update(TableInfo info, String[] values)
            throws SQLException {

        StringBuilder sql = new StringBuilder();

        sql.append("UPDATE ");
        sql.append(info.table);
        sql.append(" SET ");

        for (int i = 1; i < info.columns.length; i++) {

            if (i > 1) {
                sql.append(",");
            }

            sql.append(info.columns[i]);
            sql.append("=?");
        }

        sql.append(" WHERE ");
        sql.append(info.primaryKey);
        sql.append("=?");

        try (Connection c = DBConnector.getConnection();
             PreparedStatement ps =
                c.prepareStatement(sql.toString())) {

            int p = 1;

            for (int i = 1; i < values.length; i++) {
                setValue(ps, p, values[i]);
                p++;
            }

            setValue(ps, p, values[0]);

            ps.executeUpdate();
        }
    }

    public void delete(TableInfo info, String id)
            throws SQLException {

        String sql = "DELETE FROM " + info.table
                + " WHERE " + info.primaryKey + "=?";

        try (Connection c = DBConnector.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, Integer.parseInt(id));
            ps.executeUpdate();
        }
    }

    private void setValue(PreparedStatement ps,
            int index, String value) throws SQLException {

        if (value == null || value.trim().isEmpty()) {
            ps.setNull(index, Types.NULL);
        } else {
            ps.setString(index, value.trim());
        }
    }
}
