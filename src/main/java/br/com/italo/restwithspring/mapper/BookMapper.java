package br.com.italo.restwithspring.mapper;

import br.com.italo.restwithspring.dto.BookDTO;
import br.com.italo.restwithspring.model.Book;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BookMapper {

    BookMapper INSTANCE = Mappers.getMapper(BookMapper.class);

    BookDTO toBookDTO(br.com.italo.restwithspring.model.Book book);

    Book toBook(BookDTO bookDTO);
}
