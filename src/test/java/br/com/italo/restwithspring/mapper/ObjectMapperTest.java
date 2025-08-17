package br.com.italo.restwithspring.mapper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ObjectMapperTest {
    private static final Long FIRST_ID = 1L;
    private static final String FIRST_NAME = "John Doe";
    private static final String FIRST_EMAIL = "john@example.com";

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    static class SourceModel {
        private Long id;
        private String name;
        private String email;
    }

    @Data
    @NoArgsConstructor
    static class DestinationModel {
        private Long id;
        private String name;
        private String email;
    }

    private SourceModel testSource;
    private List<SourceModel> testSourceList;

    @BeforeEach
    void setUp() {
        testSource = new SourceModel(FIRST_ID, FIRST_NAME, FIRST_EMAIL);
        testSourceList = new ArrayList<>();
        testSourceList.add(new SourceModel(1L, "John Doe", "john@example.com"));
        testSourceList.add(new SourceModel(2L, "Jane Smith", "jane@example.com"));
        testSourceList.add(new SourceModel(3L, "Bob Johnson", "bob@example.com"));
    }

    @Test
    void testMapSingleObject() {
        DestinationModel destination = ObjectMapper.parseObject(testSource, DestinationModel.class);
        verifyMapping(testSource, destination);
    }

    @Test
    void testMapListOfObjects() {
        List<DestinationModel> destinationList = ObjectMapper.parseListObjects(testSourceList, DestinationModel.class);

        assertNotNull(destinationList);
        assertEquals(testSourceList.size(), destinationList.size());

        for (int i = 0; i < testSourceList.size(); i++) {
            verifyMapping(testSourceList.get(i), destinationList.get(i));
        }
    }

    @Test
    void testMapEmptyList() {
        List<SourceModel> emptyList = new ArrayList<>();
        List<DestinationModel> result = ObjectMapper.parseListObjects(emptyList, DestinationModel.class);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void testMapNullObject() {
        DestinationModel result = ObjectMapper.parseObject((SourceModel) null, DestinationModel.class);
        assertNull(result);
    }

    @Test
    void testMapNullList() {
        List<DestinationModel> result = ObjectMapper.parseListObjects((List<SourceModel>) null, DestinationModel.class);
        assertNull(result);
    }

    private void verifyMapping(SourceModel source, DestinationModel destination) {
        assertNotNull(destination);
        assertEquals(source.getId(), destination.getId());
        assertEquals(source.getName(), destination.getName());
        assertEquals(source.getEmail(), destination.getEmail());
    }
}