package grinberga;

import java.awt.*;
import java.io.File;
import javax.swing.*;

public class Metodes {
	static ImageIcon iestatitBildi(String gif) {
		String cels = "atteli"+File.separator+gif;
		if (!cels.endsWith(".gif"))
			cels += ".png";
		
		return new ImageIcon(cels);

	}
	
	static String pieslegsanas() {
		boolean atcelts = false;
		String p, lvards;
		// Lauks lietotājvārda un paroles ievadei
		JPanel panel = new JPanel(new BorderLayout(5, 5));
	    JPanel label = new JPanel(new GridLayout(0, 1, 2, 2));
	    label.add(new JLabel("Lietotājvārds:", SwingConstants.RIGHT));
	    label.add(new JLabel("Parole:", SwingConstants.RIGHT));
	    panel.add(label, BorderLayout.WEST);

	    JPanel controls = new JPanel(new GridLayout(0, 1, 2, 2));
	    JTextField lietotajvards = new JTextField();
	    controls.add(lietotajvards);
	    JPasswordField parole = new JPasswordField();
	    controls.add(parole);
	    panel.add(controls, BorderLayout.CENTER);

		int r = JOptionPane.showConfirmDialog(null, panel, "Pokemonu akadēmija - pieslēgšanās",
				JOptionPane.OK_CANCEL_OPTION);

			if(r != JOptionPane.OK_OPTION) {
				atcelts = true;
			}
	    
		if(atcelts == false) {
			p = new String(parole.getPassword());
	    	lvards = new String(lietotajvards.getText());
	    	String v = p+"#"+lvards;
	    
	    	return v;
		} else
			return "-1";
	}
}
