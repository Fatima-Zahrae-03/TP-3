package tp3;
class Voiture{
	private String marque;
	private float vitesse;
	public Voiture() {
		this.marque = "";
		this.vitesse = 0;
	}
	public Voiture(String marque,float vitesse) {
		this.marque =marque;
		this.vitesse=vitesse;
	}
	public void accelerer(float v) {
		float nv=vitesse+v;
		if(nv>240) {
			System.out.println("Impossible , vous avez depassé la vitesse maximale");
		}
		else {
			vitesse=nv;
			System.out.printf("Acceleration effectué avec succés , la nouvelle vitesse est :%.2f \n",vitesse);
		}
	}
	public void freiner(float vf) {
		if(vitesse == 0) {
			System.out.println("La voiture est en arret ");
		}
		else {
			vitesse -= vf;
			if(vitesse <0) {
				vitesse=0;
			}
			System.out.printf("freinage effectué avec succés , La nouvelle vitesse est %.2f \n",vitesse);
		}
		
	}
}
public class Ex6 {

	public static void main(String[] args) {
		Voiture mav= new Voiture("Mercedes",60);
		mav.accelerer(100);
		mav.freiner(40);

	}
}
