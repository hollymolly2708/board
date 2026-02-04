package com.example.board.service;

import com.example.board.dto.BoardDto;
import com.example.board.mapper.BoardMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BoardServiceTest {

    @Mock
    private BoardMapper mapper;

    @InjectMocks
    private BoardService service;

    private BoardDto testDto;

    @BeforeEach
    void setUp() {
        testDto = BoardDto.builder()
                .id(1L)
                .title("Learn Web 3")
                .author("Muhammad Fiqri Turham")
                .password("1234")
                .content("Lorem ipsum dolor sit amet")
                .build();
    }

    @Test
    void testGetList() {
        when(mapper.findAll()).thenReturn(List.of(testDto));

        List<BoardDto> list = service.list();

        assertThat(list).isNotEmpty();
        verify(mapper, times(1)).findAll();
    }

    @Test
    void testGetDetail() {
        when(mapper.findById(1L)).thenReturn(testDto);

        BoardDto result = service.detail(1L);

        assertThat(result.getId()).isEqualTo(1L);
        verify(mapper).increaseViews(1L);
    }

    @Test
    void testSaveBoard() {
        service.create(testDto);
        verify(mapper).insert(testDto);
    }

    @Test
    void testUpdateProcess() {
        when(mapper.findById(1L)).thenReturn(testDto);

        boolean fail = service.update(testDto, "wrong_pass");
        assertThat(fail).isFalse();
        verify(mapper, times(0)).update(any());

        boolean success = service.update(testDto, "1234");
        assertThat(success).isTrue();
        verify(mapper).update(any());
    }

    @Test
    void testDeleteLogic() {
        when(mapper.findById(1L)).thenReturn(testDto);

        assertThat(service.delete(1L, "wrong")).isFalse();
        assertThat(service.delete(1L, "1234")).isTrue();

        verify(mapper).softDelete(1L);
    }
}