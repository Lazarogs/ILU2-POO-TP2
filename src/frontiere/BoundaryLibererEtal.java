package frontiere;

import controleur.ControlLibererEtal;

public class BoundaryLibererEtal {
	private ControlLibererEtal controlLibererEtal;

	public BoundaryLibererEtal(ControlLibererEtal controlLibererEtal) {
		this.controlLibererEtal = controlLibererEtal;
	}

	public void libererEtal(String nomVendeur) {
		
		boolean vendeurReconnu = (controlLibererEtal.isVendeur(nomVendeur));
		
		if (!vendeurReconnu) {
			System.out.println("Mais vous n'êtes pas inscrits sur le marché aujourd'hui !");
		}
		else {
			String[] infosEtal = controlLibererEtal.libererEtal(nomVendeur);
			if ( infosEtal[0].equals("true") ) {
				System.out.println("Vous avez vendu " + infosEtal[4] + " sur " + infosEtal[3] + " " + infosEtal[2]);
				System.out.println("Au revoir " + nomVendeur + ", passez une bonne journée !");
			}
			
		}
	}

}
