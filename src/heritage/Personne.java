package heritage;

public class Personne {
	protected String nom ;
	protected byte age ;
	public Personne() {
		this.age=1;
	}
	public Personne(String nom,byte age) {
		this.nom=nom;
		this.age=age;
		if(age<=0) {
			System.out.print("Age est invaliable");
		}
	}
	public Personne(Personne p) {
		this.nom=p.nom;
		this.age=p.age;
	}
	public void setPersonne (String nom,byte age){
		this.nom=nom;
		this.age=age;
	}
	public String getNom() {
		return nom;
	}
	public byte getage() {
		return age;
	}
	public String toString() {
        return "Nom: " + nom + ", Age: " + age;
    }

	
	

}
