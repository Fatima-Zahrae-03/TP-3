package tp3;
class Etudiant{
	private double note;
	private String cne;
	
	public Etudiant(double N,String Cne) {
		this.note=N;
		this.cne=Cne;
	}
	public void toString(double note,String cne) {
		System.out.println("la note est :"+note);
		System.out.println("cne est :"+cne);
	}
	public boolean estAdmis() {
		if (note<12) {
			return false ;
		}
		else {
			return true;
		}
	}
	
}
public class Ex3 {

	public static void main(String[] args) {
		Etudiant e1 = new Etudiant(18.5,"S138201829");
		e1.toString(18.5, "S138201829");
		if (e1.estAdmis()) {
			System.out.println("l'etudiante est admise");
		}
		else {
			System.out.println("l'etudiante n'est pas admise");
		}
	}
}
