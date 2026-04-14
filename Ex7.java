package tp3;
class Produit {
	protected int    id;
	protected String nom;
	protected String description;
	protected double prix;
	protected int    quantite;
    public Produit() {
    	this.id=0;
    	this.nom="";
    	this.description="";
    	this.prix=0;
    	this.quantite=0;
    }
    public Produit(int id,String nom,String description,double prix,int quantite) {
    	this.id=id;
    	this.nom=nom;
    	this.description=description;
    	this.prix=prix;
    	this.quantite=quantite;
    }
}


class GestionProduits {
    private Produit[] produits;  
    private int       nbProduits; 
    private static final int CAPACITE_MAX = 100;
    public GestionProduits() {
        produits   = new Produit[CAPACITE_MAX];
        nbProduits = 0;
    }
    public void ajouterProd(Produit p) {
        if (nbProduits >= CAPACITE_MAX) {
            System.out.println(" Capacité maximale atteinte ");
        }
        
        boolean idExiste = false;
        for (int i = 0; i < nbProduits; i++) {
            if (produits[i].id == p.id) {
                idExiste = true;
                break;
            }
        }
        
        if (idExiste) {
            System.out.println(" Ce produit existe déjà ");
            return;
        }
        produits[nbProduits] = p;
        nbProduits++;
        System.out.println(" Produit ajouté : " + p.nom);
    }
    
    public void modifierProd(int id, String nom, String description,
            double prix, int quantite) {
    	for (int i = 0; i < nbProduits; i++) {
            if (produits[i].id == id) {
            	produits[i].nom=nom;
            	produits[i].description=description;
            	produits[i].prix=prix;
            	produits[i].quantite=quantite;
            	System.out.println(" Produit modifié ");
            	return;
            }
    	}

    	System.out.println(" Produit avec ID=" + id + " non trouvé ");
    }
    
   
    public void supprimerProd(int id) {
        int position = -1;
        for (int i = 0; i < nbProduits; i++) {
            if (produits[i].id == id) {
                position = i;
                break;
            }
        }
        
        if (position == -1) {
            System.out.println(" Produit avec ID=" + id + " non trouvé ");
        } else {
            String nom = produits[position].nom;
            for (int i = position; i < nbProduits - 1; i++) {
                produits[i] = produits[i + 1];
            }
            produits[nbProduits - 1] = null;
            nbProduits--;
            System.out.println("Produit supprimé : " + nom);
        }
    }
    
    public Produit getProduitByID(int id) {
        for (int i = 0; i < nbProduits; i++) {
            if (produits[i].id == id) {
                System.out.printf("Produit trouvé %s \n",produits[i].nom); 
            }
        }
        return null; 
    }
    
   
    public void getAllProduit() {
        if (nbProduits == 0) {
            System.out.println(" Aucun produit disponible ");
        } else {
            System.out.println("Liste des produits");
            for (int i = 0; i < nbProduits; i++) {
                System.out.println(produits[i].nom);
            }
            System.out.printf("Total : %d produits \n", nbProduits);
        }
    }
}
public class Ex7 {

	public static void main(String[] args) {
		 GestionProduits gestion = new GestionProduits();
	        gestion.ajouterProd(new Produit(1, "Laptop",   "PC portable",  8000, 10));
	        gestion.ajouterProd(new Produit(2, "Souris",   "Souris sans fil", 150, 30));
	        gestion.ajouterProd(new Produit(3, "Clavier",  "Clavier mécanique", 300, 20));
	        gestion.getAllProduit();
	        gestion.getProduitByID(2);
	        gestion.modifierProd(2, "Souris Pro", "Souris avancéé", 250, 40);
	        gestion.supprimerProd(3);
	        gestion.getAllProduit();
	}

}