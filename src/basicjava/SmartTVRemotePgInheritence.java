package basicjava;

class TVRemote{
	public void buttonsOperation()
	{
		System.out.println("buttons are present and working!");
	}
	
	String colorOfRemote;
	String remoteLogo;
	public void remoteFeature()
	{
		System.out.println("remote color: "+colorOfRemote+", "+"Logo: "+remoteLogo);
	}
}

class SmartTvRemote extends TVRemote{
	public void buttonForOtt()
	{
		System.out.println("Buttons for Ott are present and working!");
	}
}

class Tv extends SmartTvRemote{
	public void volumeController()
	{
		System.out.println("Volume controller present on monitor!");
	}
	public void powerButton()
	{
		System.out.println("Power button is present on screen!");
	}
	String shapeOfTV;
	public void tvShape()
	{
		System.out.println("shape of TV: "+shapeOfTV);
	}
}


public class SmartTVRemotePgInheritence {

	public static void main(String[] args) {
		Tv obj1 = new Tv();
		obj1.colorOfRemote ="Black";
		obj1.remoteLogo="Samsung";
		obj1.shapeOfTV ="Flat LED screen";
		obj1.buttonForOtt();
		obj1.buttonsOperation();
		obj1.powerButton();
		obj1.volumeController();
		obj1.remoteFeature();
		obj1.tvShape();

	}

}
