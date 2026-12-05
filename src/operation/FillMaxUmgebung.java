package operation;
import core.*;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;
public class FillMaxUmgebung implements Operation
{
	private Pixel p1 = null;
	private Color c1 = null;
	private Color c = null;
	private ArrayList<Pixel> exploreList = new ArrayList<Pixel>();
	private boolean[][] mappe = null;
	private int maxlaenge = 0;
	public FillMaxUmgebung(int i)
	{ 
		maxlaenge = i;
	}
	public String getName()
	{
		return "FillMaxUmgebung";
	}
	public String getStatus()
	{
		int ip = 0;
		int ic = 0;
		if (p1 != null) ip++;
		if (c != null) ic++;
		String erg = ic + ":" + ip;
		return erg;
	}
	public Icon operate(Icon icon) 
	{
		save(icon);
		Protokol.write("FillUmgebung:operate:Start");
		c1 = p1.getColor();
		int w = icon.getSize().width;
		int h = icon.getSize().height;
		mappe = new boolean[w][h];
		for (int i=0;i<w;i++)
		{
			for (int j=0;j<h;j++)
			{
				mappe[i][j] = false;
			}
		}
		exploreList.add(p1);	
		Protokol.write("FillUmgebung:operate:vor Explore");
		boolean waechst = explore(icon);
		while (waechst)
		{
			waechst = explore(icon);
		}
		int x = exploreList.size();
		Protokol.write("FillUmgebung:operate:nach Explore: " + x);
		for (int i=0;i<exploreList.size();i++)
		{
			Pixel q = exploreList.get(i);
			q.setColor(c);
			icon.setPixel(q);
		}
		Protokol.write("FillUmgebung:operate:Ende");
		return icon;
	}
	public boolean explore(Icon icon)
	{
		boolean waechst = false;
		for (int i=0;i<exploreList.size();i++)
		{
			Pixel pixel = exploreList.get(i);
			int x = pixel.getX();
			int y = pixel.getY();
			Pixel pix1 = icon.getPixel(x-1,y);
			Pixel pix2 = icon.getPixel(x+1,y);
			Pixel pix3 = icon.getPixel(x,y-1);
			Pixel pix4 = icon.getPixel(x,y+1);
			Pixel pix5 = icon.getPixel(x-1,y-1);
			Pixel pix6 = icon.getPixel(x-1,y+1);
			Pixel pix7 = icon.getPixel(x+1,y-1);
			Pixel pix8 = icon.getPixel(x+1,y+1);
			if (test(pix1,icon))
			{
				exploreList.add(pix1);
				waechst = true;
			}
			if (test(pix2,icon))
			{
				exploreList.add(pix2);
				waechst = true;
			}
			if (test(pix3,icon))
			{
				exploreList.add(pix3);
				waechst = true;
			}
			if (test(pix4,icon)) 
			{
				exploreList.add(pix4);
				waechst = true;
			}
			if (test(pix5,icon))
			{
				exploreList.add(pix5);
				waechst = true;
			}
			if (test(pix6,icon))
			{
				exploreList.add(pix6);
				waechst = true;
			}
			if (test(pix7,icon))
			{
				exploreList.add(pix7);
				waechst = true;
			}
			if (test(pix8,icon))
			{
				exploreList.add(pix8);
				waechst = true;
			}
		}
		return waechst;
	}
	public boolean test(Pixel p,Icon icon)
	{
		boolean ok = true;
		int px = p.getX();
		if (px < 0 | px >= icon.getSize().width) return false;
		int py = p.getY();
		if (py < 0 | py >= icon.getSize().height) return false;
		int distance = Math.abs(px - p1.getX()) + Math.abs(py - p1.getY());
		if (distance > maxlaenge) return false;
		if (mappe[px][py]) return false; 
		Color c2 = p.getColor();
		int colorDistance = Math.abs(c1.getBlue() - c2.getBlue()) + Math.abs(c1.getGreen() - c2.getGreen()) + Math.abs(c1.getRed() - c2.getRed());
		if (colorDistance > Parameter.colorDistance) return false;
		//if (c1.getRGB() != c2.getRGB()) return false;
		mappe[px][py] = true;
		return ok;
	}
	public void reset()
	{
		p1 = null;
	}
	public boolean isReady() 
	{
		boolean erg = true;
		if (p1 == null) erg = false;
		if (c == null) erg = false;
		return erg;
	}
	public void pushColor(Color c) 
	{
		this.c = c;
	}
	public void pushPixel(Pixel p) 
	{
		p1 = p;		
	}
	public Operation copy()
	{
		FillMaxUmgebung erg = new FillMaxUmgebung(maxlaenge);
		erg.p1 = p1.copy();
		erg.c = c;
		return erg;
	}
	@Override
	public void save(Icon icon) 
	{
		if (Parameter.os.equals("windows")) icon.writeToFile(new File("C:\\tmp\\IconEditor.png"));
		if (Parameter.os.equals("linux")) icon.writeToFile(new File("/tmp/IconEditor.png"));
	}
}

