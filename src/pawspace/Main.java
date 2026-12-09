
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pawspace;

import pawspace.view.PawSpaceView;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 *
 * @author MyBook Hype AMD
 */
public class Main {

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(
                UIManager.getSystemLookAndFeelClassName()
            );
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                PawSpaceView view = new PawSpaceView();
                view.setVisible(true);
            }
        });
    }
}
