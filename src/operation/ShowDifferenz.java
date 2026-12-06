package operation;
import core.*;
import java.awt.*;
import java.io.File;
public class ShowDifferenz implements Operation
{
	public String getName()
	{
		return "ShowDifferenz";
	}
	public String getStatus()
	{
		int ip = 0;
		int ic = 0;
		String erg = ic + ":" + ip;
		return erg;
	}
	public Icon operate(Icon icon) 
	{
		save(icon);
		Protokol.write("ShowDifferenz:operate:start");
		int width = icon.getSize().width;
		int height = icon.getSize().height;
		Icon erg = Factory.getIcon();
		erg.setSize(width,height);
		for (int i=0;i<width;i++)
		{
			for (int j=0;j<height;j++)
			{
				Pixel p = icon.getPixel(i,j);
				Pixel p1 = icon.getPixel(i-1,j);
				Pixel p2 = icon.getPixel(i,j-1);
				Pixel p3 = icon.getPixel(i+1,j);
				Pixel p4 = icon.getPixel(i,j+1);
				Pixel p5 = icon.getPixel(i+1,j-1);
				Pixel p6 = icon.getPixel(i+1,j+1);
				Pixel p7 = icon.getPixel(i-1,j-1);
				Pixel p8 = icon.getPixel(i-1,j+1);
				int deltab1 = 0;
				int deltab2 = 0;
				int deltab3 = 0;
				int deltab4 = 0;
				int deltab5 = 0;
				int deltab6 = 0;
				int deltab7 = 0;
				int deltab8 = 0;
				if (p1 != null) deltab1 = Math.abs(p.getColor().getBlue() - p1.getColor().getBlue());
				if (p2 != null) deltab2 = Math.abs(p.getColor().getBlue() - p2.getColor().getBlue());
				if (p3 != null) deltab3 = Math.abs(p.getColor().getBlue() - p3.getColor().getBlue());
				if (p4 != null) deltab4 = Math.abs(p.getColor().getBlue() - p4.getColor().getBlue());
				if (p5 != null) deltab5 = Math.abs(p.getColor().getBlue() - p5.getColor().getBlue());
				if (p6 != null) deltab6 = Math.abs(p.getColor().getBlue() - p6.getColor().getBlue());
				if (p7 != null) deltab7 = Math.abs(p.getColor().getBlue() - p7.getColor().getBlue());
				if (p8 != null) deltab8 = Math.abs(p.getColor().getBlue() - p8.getColor().getBlue());
				int deltab = (deltab1 + deltab2 + deltab3 +deltab4 + deltab5 + deltab6 + deltab7 + deltab8);
				if (deltab >= Parameter.colorDistance) deltab = 255;
				if (deltab < Parameter.colorDistance) deltab = 0;
				int deltag1 = 0;
				int deltag2 = 0;
				int deltag3 = 0;
				int deltag4 = 0;
				int deltag5 = 0;
				int deltag6 = 0;
				int deltag7 = 0;
				int deltag8 = 0;
				if (p1 != null) deltag1 = Math.abs(p.getColor().getGreen() - p1.getColor().getGreen());
				if (p2 != null) deltag2 = Math.abs(p.getColor().getGreen() - p2.getColor().getGreen());
				if (p3 != null) deltag3 = Math.abs(p.getColor().getGreen() - p3.getColor().getGreen());
				if (p4 != null) deltag4 = Math.abs(p.getColor().getGreen() - p4.getColor().getGreen());
				if (p5 != null) deltag5 = Math.abs(p.getColor().getGreen() - p5.getColor().getGreen());
				if (p6 != null) deltag6 = Math.abs(p.getColor().getGreen() - p6.getColor().getGreen());
				if (p7 != null) deltag7 = Math.abs(p.getColor().getGreen() - p7.getColor().getGreen());
				if (p8 != null) deltag8 = Math.abs(p.getColor().getGreen() - p8.getColor().getGreen());
				int deltag = (deltag1 + deltag2 + deltag3 +deltag4 + deltag5 + deltag6 + deltag7 + deltag8);
				if (deltag >= Parameter.colorDistance) deltag = 255;
				if (deltag < Parameter.colorDistance) deltag = 0;
				int deltar1 = 0;
				int deltar2 = 0;
				int deltar3 = 0;
				int deltar4 = 0;
				int deltar5 = 0;
				int deltar6 = 0;
				int deltar7 = 0;
				int deltar8 = 0;
				if (p1 != null) deltar1 = Math.abs(p.getColor().getRed() - p1.getColor().getRed());
				if (p2 != null) deltar2 = Math.abs(p.getColor().getRed() - p2.getColor().getRed());
				if (p3 != null) deltar3 = Math.abs(p.getColor().getRed() - p3.getColor().getRed());
				if (p4 != null) deltar4 = Math.abs(p.getColor().getRed() - p4.getColor().getRed());
				if (p5 != null) deltar5 = Math.abs(p.getColor().getRed() - p5.getColor().getRed());
				if (p6 != null) deltar6 = Math.abs(p.getColor().getRed() - p6.getColor().getRed());
				if (p7 != null) deltar7 = Math.abs(p.getColor().getRed() - p7.getColor().getRed());
				if (p8 != null) deltar8 = Math.abs(p.getColor().getRed() - p8.getColor().getRed());
				int deltar = (deltar1 + deltar2 + deltar3 +deltar4 + deltar5 + deltar6 + deltar7 + deltar8);
				if (deltar >= Parameter.colorDistance) deltar = 255;
				if (deltar < Parameter.colorDistance) deltar = 0;
				Pixel q = Factory.getPixel();
				q.setX(i);
				q.setY(j);
				q.setColor(new Color(deltar,deltag,deltab));
				erg.setPixel(q);
			}
		}
		return erg;
	}
	public void reset()
	{

	}
	public boolean isReady() 
	{
		boolean erg = true;
		return erg;
	}
	public void pushColor(Color c) 
	{

	}
	public void pushPixel(Pixel p) 
	{
	
	}
	public Operation copy()
	{
		ShowDifferenz erg = new ShowDifferenz();
		return erg;
	}
	@Override
	public void save(Icon icon) 
	{
		if (Parameter.os.equals("windows")) icon.writeToFile(new File("C:\\tmp\\IconEditor.png"));
		if (Parameter.os.equals("linux")) icon.writeToFile(new File("/tmp/IconEditor.png"));
	}
}
