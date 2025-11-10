package controleur;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import personnages.Chef;
import villagegaulois.Village;

class ControlEmmenagerTest {
	private Village village;
	private Chef abraracourcix;
	
	@BeforeEach
	public void initialiserSituation() {
		System.out.println("Initialisation...");
		village = new Village("Le village des irréductibles", 10, 5);
		abraracourcix = new Chef("Abraracourcix", 10, village);
		village.setChef(abraracourcix);
	}

	@Test
	void testControlEmmenager() {
		ControlEmmenager controlemmenager = new ControlEmmenager(village);
		assertNotNull(controlemmenager, "Le constructeur ne renvoie pas null");
	}
	
	@Test
	void testisHabitant() {
		ControlEmmenager controlEmmenager = new ControlEmmenager(village);
		assertFalse(controlEmmenager.isHabitant("Bonnemine"));
		controlEmmenager.ajouterGaulois("Bonnemine", 3);
		assertTrue(controlEmmenager.isHabitant("Bonnemine"));
	}

	@Test
	void testAjouterDruide() {
		ControlEmmenager controlemmenager = new ControlEmmenager(village);
		assertFalse(controlemmenager.isHabitant("Panoramix"));
		controlemmenager.ajouterDruide("Panoramix", 1, 10, 20);
		assertTrue(controlemmenager.isHabitant("Panoramix"));
	}
	
	
}
