package knk.hibernate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import org.mindrot.jbcrypt.BCrypt; 

@Entity
@Table(name = "utilisateurs") 
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "username", unique = true, nullable = false)
    private String username;

    @Column(name = "hashed_password", nullable = false) // Store hashed password
    private String hashedPassword;

    @Column(name = "email", unique = true, nullable = false)
    private String email;

    
    public Utilisateur() {}

    public Utilisateur(String username, String password, String email) {
        this.username = username;
        
        this.hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
        this.email = email;
    }

    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getHashedPassword() {
        return hashedPassword;
    }

    public void setHashedPassword(String hashedPassword) {
        this.hashedPassword = hashedPassword;
    }

    
    public void setPassword(String password) {
        this.hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
    }

    
    public boolean checkPassword(String plainPassword) {
        return BCrypt.checkpw(plainPassword, this.hashedPassword);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Utilisateur{" +
               "id=" + id +
               ", username='" + username + '\'' +
               ", email='" + email + '\'' +
               '}';
    }

	public Object getMotDePasse() {
		
		return null;
	}

	public void setMotDePasse(String pwd) {
		
		
	}

	public void setNom(String nom) {
		
	}

	public void setPrenom(String prenom) {
		
		
	}


	public void setTelephone(String tel) {
		
		
	}
}