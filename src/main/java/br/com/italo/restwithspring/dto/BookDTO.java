package br.com.italo.restwithspring.dto;

import lombok.Data;
import org.springframework.hateoas.RepresentationModel;

import java.io.Serial;
import java.io.Serializable;

@Data
public class BookDTO extends RepresentationModel<BookDTO> implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private Long id;
    private String author;
    private String title;
    private String launchDate;
    private String price;
}
