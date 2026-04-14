package tp3;
class NombreComplexe{
	private float re;
	private float imag;
	
	public NombreComplexe() {
		this.re=0;
		this.imag=0;
	}
	public NombreComplexe(float re,float imag) {
		this.re=re;
		this.imag=imag;
	}
	public void addition(NombreComplexe n1) {
		if(imag+n1.imag<0) {
			System.out.printf("la somme des deux nombres complexes est : %.2f - %.2f i \n"
					,re+n1.re,Math.abs(imag+n1.imag));
		}
		else {
			System.out.printf("la somme des deux nombres complexes est : %.2f + %.2f i \n"
					,re+n1.re,imag+n1.imag);
		}
	}
	public void multiplication(NombreComplexe n1) {
		float nouveauReel=(re*n1.re)-(imag*n1.imag);
		float nouveauimag=(re*n1.re)+(imag*n1.imag);
		if(nouveauimag<0) {
			System.out.printf("la multiplication  des deux nombres complexes vaut  : %.2f - %.2f i \n"
					,nouveauReel,Math.abs(nouveauimag));
		}
		else {
			System.out.printf("la multiplication  des deux nombres complexes vaut  : %.2f + %.2f i \n"
					,nouveauReel,nouveauimag);
		}
	}
	public void afficher() {
		System.out.print(" Le nombre complexe :");	
		if(imag<0) {
			System.out.printf(" %.2f - %.2f i \n",re,Math.abs(imag));	
		}
		else {
		System.out.printf(" %.2f+ %.2f i \n",re,imag);		
		}
	}
}
public class Ex4 {

	public static void main(String[] args) {
		NombreComplexe nb=new NombreComplexe(3,-7);
		NombreComplexe n2=new NombreComplexe(2,1);
		nb.afficher();
		nb.addition(n2);
		nb.multiplication(n2);
	}

}


