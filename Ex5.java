package tp3;
class CompteBancaire{
	private int numero;
	private double solde;
	public CompteBancaire() {
		this.numero = 0;
		this.solde = 0.0;
	}
	public CompteBancaire(int numero,double solde) {
		this.numero = numero;
		this.solde = solde;
	}
	public void deposer(double montantdep) {
		if (montantdep <= 0) {
            System.out.println(" Montant invalide ");
        } else {
            solde += montantdep;
            System.out.printf(" Dépôt de %.2f effectué avec succés \n ",montantdep);
        }
	}
	public void retirer(double montantretire) {
		if (montantretire <=0) {
			System.out.println("Montant invalide");
		}
		else if(montantretire > solde) {
			System.out.println("Solide insuffisant");
		}
		else {
			solde -= montantretire;
			System.out.printf("Retrait de %.3f effectué avec succés \n", montantretire);
		}
	}
	public void transferer(CompteBancaire Cmp1,double transfere) {
		if(transfere< 0) {
			System.out.println(" Montant invalide ");
		}
		else if(transfere> solde) {
			System.out.println(" Votre solde est insuffisant ");
		}
		else {
			solde -= transfere;
			Cmp1.solde += transfere;
			System.out.printf("Transfert  de %.3f au compte numero %d effectué avec succés \n"
					, transfere ,Cmp1.numero);
		}
	}
	public void afficherSolde(CompteBancaire Cmp1) {
		System.out.printf("Le solde du compte numéro %d est :%.2f \n", Cmp1.numero ,Cmp1.solde);
	}
	
}

public class Ex5 {

	public static void main(String[] args) {
		CompteBancaire Cmp = new CompteBancaire(12,10000);
		CompteBancaire Cmp1 = new CompteBancaire(3,20000);
		Cmp.deposer(2500);
		Cmp.afficherSolde(Cmp);
		Cmp.retirer(300);
		Cmp.afficherSolde(Cmp1);
		Cmp.transferer(Cmp1, 5000);
		Cmp.afficherSolde(Cmp1);
	}

}
