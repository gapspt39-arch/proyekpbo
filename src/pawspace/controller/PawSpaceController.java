
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pawspace.controller;

import pawspace.model.PawSpaceModel;
import pawspace.model.TableInfo;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author MyBook Hype AMD
 */
public class PawSpaceController {

    private PawSpaceModel model = new PawSpaceModel();

    public DefaultTableModel load(TableInfo info)
            throws SQLException {

        return model.getTableData(info);
    }

    public void add(TableInfo info, String[] values)
            throws SQLException {

        model.insert(info, values);
    }

    public void edit(TableInfo info, String[] values)
            throws SQLException {

        model.update(info, values);
    }

    public void remove(TableInfo info, String id)
            throws SQLException {

        model.delete(info, id);
    }
}
