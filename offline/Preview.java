package com.rondachealert;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class Preview
{
	public static void main(String[] args)
	{
		SwingUtilities.invokeLater(() ->
		{
			JFrame f = new JFrame("Rondache Bash Alert - OFFLINE PREVIEW");
			f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			JSpinner charges = new JSpinner(new SpinnerNumberModel(10, 0, 20, 1));
			JCheckBox equipped = new JCheckBox("Equipped", true);
			JCheckBox available = new JCheckBox("Charge data available", true);
			JCheckBox pulse = new JCheckBox("Pulse when ready", true);
			JPanel display = new JPanel()
			{
				@Override
				protected void paintComponent(Graphics g)
				{
					super.paintComponent(g);
					Graphics2D copy = (Graphics2D) g.create();
					copy.translate((getWidth() - BashRenderer.WIDTH) / 2, (getHeight() - BashRenderer.HEIGHT) / 2);
					BashState state = BashState.fromCharges(equipped.isSelected(), available.isSelected() ? (Integer) charges.getValue() : null);
					BashRenderer.draw(copy, state, System.nanoTime() / 1_000_000L, pulse.isSelected());
					copy.dispose();
				}
			};
			display.setPreferredSize(new Dimension(620, 140));
			display.setBackground(new Color(47, 43, 36));
			JPanel controls = new JPanel();
			controls.add(new JLabel("Charges:"));
			controls.add(charges);
			controls.add(equipped);
			controls.add(available);
			controls.add(pulse);
			f.add(display, BorderLayout.CENTER);
			f.add(controls, BorderLayout.SOUTH);
			f.pack();
			f.setLocationRelativeTo(null);
			f.setVisible(true);
			new Timer(40, e -> display.repaint()).start();
		});
	}
}
