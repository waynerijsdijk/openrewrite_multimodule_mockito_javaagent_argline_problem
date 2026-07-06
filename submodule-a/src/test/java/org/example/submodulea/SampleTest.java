package org.example.submodulea;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import java.util.List;

@ExtendWith(MockitoExtension.class)
public class SampleTest {

    @Mock
    private List<String> mockList;

    @Test
    public void testMock() {
        when(mockList.getFirst()).thenReturn("hello");
        assertNotNull(mockList.getFirst());
    }
}
