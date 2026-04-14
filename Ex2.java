package tp3;
class Rectangle{
	private double largeur;
	private double hauteur;
	public Rectangle(double l,double h) {
		this.largeur=l;
		this.hauteur=h;
	}
	public double surface() {
		double sur;
		sur=largeur*hauteur;
		System.out.println("La surface est :"+sur);
		return sur;
	}
	public double perimetre() {
		double per;
		per=2*(largeur+hauteur);
		System.out.println("Le perimetre est :"+per);
		return per;
	}
	
}

public class Ex2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rectangle re=new Rectangle(4,2);
		re.surface();
		re.perimetre();
	}

}
