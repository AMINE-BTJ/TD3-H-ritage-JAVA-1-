package heritage;

public class TestPersonnel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Personne[] personnel = new Personne[6];
		
		personnel[0]=new Personne("Amine",(byte)19);
		personnel[1]=new Personne("Mohamed",(byte)20);
		
		personnel[2]=new Personnel("Karim",(byte)21,"1000 Oulfa Casablanca",3500.0f);
		personnel[3]=new Personnel("Ahmed",(byte)25,"1000 Maarif Casablanca",4500.0f);
		
		personnel[4]=new Enseignant("Marouane", (byte)45, "1000 Ain chock", 3500.0f, "Mathématiques");
		personnel[5]=new Enseignant("Ayoub", (byte)35, "1000 Anfa Casablanca", 3500.0f, "Informatique");
		
		System.out.println("********* INFORMATIONS DU PERSONNEL *********");
        for (int i = 0; i < personnel.length; i++) {
            System.out.println((i+1) + ". " + personnel[i].toString());
        }

	}

}
