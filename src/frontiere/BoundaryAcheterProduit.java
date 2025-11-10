package frontiere;

import controleur.ControlAcheterProduit;
import personnages.Gaulois;
import villagegaulois.Village;

public class BoundaryAcheterProduit {
	private ControlAcheterProduit controlAcheterProduit;
	private Village village;

	public BoundaryAcheterProduit(ControlAcheterProduit controlAcheterProduit, Village village) {
		this.controlAcheterProduit = controlAcheterProduit;
		this.village = village;
	}

	public void acheterProduit(String nomAcheteur) {
		if (!controlAcheterProduit.controlerIdentite(nomAcheteur)) {
			System.out.println("Je suis désolée " + nomAcheteur + ", mais il faut être un habitant de notre village pour commercer ici");
		}
		else {
			String nomProduit = Clavier.entrerChaine("Quel produit voulez-vous acheter ?");
			Gaulois[] vendeursAvecProduit = village.rechercherVendeursProduit(nomProduit);
			if (vendeursAvecProduit.length == 0) {
				System.out.println("Désolé, personne ne vend ce produit au marché");
			}
			else {
				System.out.println("Chez quel commerçant voulez-vous acheter des fleurs ?");
				for(int i = 0; i < vendeursAvecProduit.length; i++) {
					System.out.println( (i+1) + " - " + vendeursAvecProduit[i].getNom());
				}
			}
		}
	}
}
