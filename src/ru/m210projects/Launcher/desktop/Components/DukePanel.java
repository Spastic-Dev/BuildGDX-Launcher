package ru.m210projects.Launcher.desktop.Components;

import javax.swing.AbstractListModel;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.ScrollPaneConstants;

import net.miginfocom.swing.MigLayout;

public class DukePanel extends FramePanel {

	private static final long serialVersionUID = 1L;
	
	public DukePanel() {
		super(false);
	}

	public void init()
	{
		this.setLayout(new MigLayout("", "[grow][]", "[][grow][]"));

		JTextField pathDuke = new JTextField();
		pathDuke.setEditable(false);
		pathDuke.setToolTipText("Path to Duke Nukem 3D files");
		this.add(pathDuke, "cell 0 0,grow");
		pathDuke.setColumns(10);

		JButton browseDuke = new JButton("...");
		this.add(browseDuke, "cell 1 0,grow");

		JScrollPane listgrpDuke = new JScrollPane();
		this.add(listgrpDuke, "cell 0 1 2 1,grow");
		listgrpDuke.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

		JList list = new JList();
		list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		list.setModel(new AbstractListModel() {
			String[] values = new String[] { "Duke Nukem 3D: Atomic Edition (duke32.grp)",
					"Duke Nukem 3D 1.3D (duke13d.grp)", "Duke Nukem 3D Shareware (dukeshare.grp)",
					"Duke it out in DC (dukedc.grp)", "NAM (nam.grp)", "World War II GI (wwii.grp)", "1", "2", "3", "4",
					"5", "6", "7", "8", "9", "10" };

			public Object getElementAt(int index) {
				return values[index];
			}

			public int getSize() {
				return values.length;
			}
		});
		listgrpDuke.setViewportView(list);

		JButton launchDuke = new JButton("Launch");
		this.add(launchDuke, "cell 0 2 2 1,grow");
	}
	
	@Override
	public void update() {
		
	}
}
