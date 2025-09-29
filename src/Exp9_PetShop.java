
public class Exp9_PetShop {

	public static void main(String[] args) {
		Exp9_CatState Cat1 = new Exp9_CatState();
		
		Cat1.CatType = "サイベリアン";
		Cat1.CatAge = 4;
		Cat1.CatWeight = 7.77;
		Cat1.bloodType ='A';
		Cat1.pedigree =false;
		
		System.out.println("猫の種類:" + Cat1.CatType 
				+ "\n猫の年齢:" + Cat1.CatAge + "歳"
				+ "　猫の体重" + Cat1.CatWeight + "kg"
				+ "\n猫の血液型" + Cat1.bloodType
				+ "　猫の血統書" + Cat1.pedigree );
		
		Exp9_CatState Cat2 = new Exp9_CatState();
		
		Cat2.CatType = "スフィンクス";
		Cat2.CatAge = 2;
		Cat2.CatWeight = 4.77;
		Cat2.bloodType ='b';
		Cat2.pedigree =false;
		
		System.out.println("\n猫の種類:" + Cat2.CatType 
				+ "\n猫の年齢:" + Cat2.CatAge + "歳"
				+ "　猫の体重" + Cat2.CatWeight + "kg"
				+ "\n猫の血液型" + Cat2.bloodType
				+ "　猫の血統書" + Cat2.pedigree );

		
	}

}
