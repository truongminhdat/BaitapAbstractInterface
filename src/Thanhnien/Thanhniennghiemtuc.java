package Thanhnien;

import common.IBan;
import common.IChong;
import common.INhanvien;
import danong.Danong;

public class Thanhniennghiemtuc extends Danong implements IChong,IBan,INhanvien{

	@Override
	public void Chovodicho() {
		System.out.println("Thanh niên nghiêm túc chở vợ đi chợ");		
	}

	@Override
	public void DiNhau() {
		System.out.println("Thanh niên nghiêm túc chở đi bơi");
		
	}

	@Override
	public void Conghien() {
		System.out.println("Thanh niên cống hiến cho công ty");
		
	}
	

}
