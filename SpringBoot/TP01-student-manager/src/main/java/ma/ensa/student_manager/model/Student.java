package ma.ensa.student_manager.model;

public class Student {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String filiere;
    private double moyenne;

    public Student() { }

    public Student(Long id, String nom, String prenom,
                   String email, String filiere, double moyenne) {
        this.id = id; this.nom = nom; this.prenom = prenom;
        this.email = email; this.filiere = filiere; this.moyenne = moyenne;
    }

    // getters et setters pour les six champs (générés par l'IDE)

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFiliere() {
        return filiere;
    }

    public void setFiliere(String filiere) {
        this.filiere = filiere;
    }

    public double getMoyenne() {
        return moyenne;
    }

    public void setMoyenne(double moyenne) {
        this.moyenne = moyenne;
    }
}
