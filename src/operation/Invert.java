package operation;
import core.*;
import java.awt.*;
import java.io.File;
public class Invert implements Operation
{
	public String getName()
	{
		return "Invert";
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
		Protokol.write("Invert:operate:start");
		int width = icon.getSize().width;
		int height = icon.getSize().height;
		Icon erg = Factory.getIcon();
		erg.setSize(width,height);
		for (int i=0;i<width;i++)
		{
			for (int j=0;j<height;j++)
			{
				Pixel p = icon.getPixel(i,j);
				Pixel q = Factory.getPixel();
				q.setX(i);
				q.setY(j);
				q.setColor(rescale(p.getColor()));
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
		Invert erg = new Invert();
		return erg;
	}
	private Color rescale(Color c)
	{
		int r = rescale(c.getRed());
		int g = rescale(c.getGreen());
		int b = rescale(c.getBlue());		
		Color erg = new Color(r,g,b);
		return erg;
	}
	private int rescale(int i)
	{
		int erg = 255 - i;
		return erg;
	}
	@Override
	public void save(Icon icon) 
	{
		if (Parameter.os.equals("windows")) icon.writeToFile(new File("C:\\tmp\\IconEditor.png"));
		if (Parameter.os.equals("linux")) icon.writeToFile(new File("/tmp/IconEditor.png"));
	}
}
