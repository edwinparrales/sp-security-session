package co.epvtecnologia.bloge.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class BlogPost extends BaseAudit{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank
    private String title;
    @NotBlank
    @Column(columnDefinition = "Text")
    private String content;

    private boolean published=true;

}
