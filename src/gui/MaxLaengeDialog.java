package gui;
import core.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class MaxLaengeDialog extends JDialog implements ActionListener
{
	public static final long serialVersionUID= 0;
	private JPanel cpan = new JPanel();
	private JPanel apan = new JPanel();
	private JLabel lab1 = new JLabel("maximale Laenge");
	private JTextField tf1 = new JTextField(20);
	private JPanel bpan = new JPanel();
	private JPanel bpanx = new JPanel();
	private JButton buttb1 = new JButton("save");
	private JButton buttb2 = new JButton("cancel");
	private int max = 0;
	public MaxLaengeDialog()
	{
		super(new JFrame("Maximale Laenge"));
		this.setModal(true);
		this.setName("Maximale Laenge");
		this.setTitle("Maximale Laenge");
		tf1.setText("0");
		apan.setLayout(new GridLayout(2,1));
		apan.add(lab1);
		apan.add(tf1);
		bpan.setLayout(new GridLayout(1,2));
		bpan.add(buttb1);
		bpan.add(buttb2);
		bpanx.setLayout(new BorderLayout());
		bpanx.add(bpan,BorderLayout.WEST);
		cpan.setLayout(new BorderLayout());
		cpan.add(apan,BorderLayout.CENTER);
		cpan.add(bpanx,BorderLayout.SOUTH);
		setContentPane(cpan);
		buttb1.addActionListener(this);
		buttb2.addActionListener(this);
		this.pack();
		this.setVisible(true);
	}
	public int getMax()
	{
		return max;
	}
	public void actionPerformed(ActionEvent ae)
	{
		Object quelle = ae.getSource();
		if (quelle == buttb1)
		{
			String s1 = tf1.getText();
			max = getNumber(s1);
			dispose();
		}
		if (quelle == buttb2)
		{
			dispose();
		}
	}
	public int getNumber(String s)
	{
		int erg = 0;
		try
		{
			erg = Integer.parseInt(s);
		}
		catch (Exception e)
		{
			erg = 0;
			Protokol.write("MaxLaengeDialog:getNumber:not a Number:" + s);
		}
		return erg;
	}
}
