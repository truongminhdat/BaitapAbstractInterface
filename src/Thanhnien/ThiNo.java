package Thanhnien;
import Phunu.Phunu;
import common.IDocAc;
import common.INongnay;
import common.IThanhThien;

public class ThiNo extends Phunu implements IDocAc,INongnay,IThanhThien{

	@Override
	public void Cuoinguovoinguoila() {
	   System.out.println("Thị nở cười với người lạ");		
	}

	@Override
	public void Cahat() {
		System.out.println("Thi nở ca hát");
	}

	@Override
	public void Nhaymua() {
		System.out.println("Thi nở nhảy múa");		
	}

	@Override
	public void Dapdomotnoiche() {
	  System.out.println("Đạp đổ một nồi chè");		
	}

	@Override
	public void Gietconkien() {
		System.out.println("Giết con kiến");		
	}

}
