package ma.formations.jdbc.service.model; // Vous pourrez renommer "jdbc" en "jpa" plus tard si vous le souhaitez !

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity 
@Table(name = "article") 
public class Article {

	@Id 
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
	private Long id;

	@Column(name = "description", nullable = false, length = 255) 
	private String description;

	private Double quantite; 
	
	@Column(name = "price")
	private Double price;
}