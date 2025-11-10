package controleur;

import frontiere.Clavier;
import villagegaulois.Village;

public class ControlAcheterProduit {
	private Village village;
	private ControlTrouverEtalVendeur controlTrouverEtalVendeur;
	private ControlVerifierIdentite controlVerifierIdentite;

	public ControlAcheterProduit(ControlVerifierIdentite controlVerifierIdentite,
			ControlTrouverEtalVendeur controlTrouverEtalVendeur,
			Village village) {
		this.village = village;
		this.controlVerifierIdentite = controlVerifierIdentite;
		this.controlTrouverEtalVendeur = controlTrouverEtalVendeur;
	}

	public boolean controlerIdentite(String acheteur) {
		return controlVerifierIdentite.verifierIdentite(acheteur);
	}
	
	public void trouverEtals(String nomProduit) {
		
		Etals[] etalsMarche = controlTrouverEtalVendeur.trouverEtalVendeur(nomProduit);
		
		
		if ( controlTrouverEtalVendeur.trouverEtalVendeur(nomProduit) == null) {
			System.out.println("Désolé, personne ne vend se produit sur le marché.");
		}
		else {
			
		}
	}
}
