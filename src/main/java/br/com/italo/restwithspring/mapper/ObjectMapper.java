package br.com.italo.restwithspring.mapper;

import com.github.dozermapper.core.DozerBeanMapperBuilder;
import com.github.dozermapper.core.Mapper;

import java.util.ArrayList;
import java.util.List;

public class ObjectMapper {

    private static Mapper mapper = DozerBeanMapperBuilder.buildDefault();

    public static <O, D> D parseObject(O origin, Class<D> destinationClass) {
        if (origin == null) {
            return null;
        }
        return mapper.map(origin, destinationClass);
    }

    public static <O, D> List<D> parseListObjects(List<O> origin, Class<D> destinationClass) {
        if (origin == null) {
            return null;
        }
        
        List<D> destination = new ArrayList<D>();
        for (O o : origin) {
            destination.add(parseObject(o, destinationClass));
        }
        return destination;
    }

}
