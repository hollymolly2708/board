package com.example.board.controller;

import com.example.board.dto.BoardDto;
import com.example.board.service.BoardService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BoardController.class)
class BoardControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private BoardService service;

    private BoardDto getDummy() {
        return BoardDto.builder()
                .id(1L)
                .title("Learn Web 3")
                .author("Muhammad Fiqri Turham")
                .password("1234")
                .content("Lorem ipsum dolor sit amet")
                .build();
    }

    @Test
    void testListView() throws Exception {
        when(service.list()).thenReturn(Collections.singletonList(getDummy()));

        mvc.perform(get("/board/list"))
                .andExpect(status().isOk())
                .andExpect(view().name("list"))
                .andExpect(model().attributeExists("boards"));
    }

    @Test
    void testDetailView() throws Exception {
        when(service.detail(anyLong())).thenReturn(getDummy());

        mvc.perform(get("/board/detail/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("detail"))
                .andExpect(model().attributeExists("board"));
    }

    @Test
    void testCreateSubmit() throws Exception {

        mvc.perform(post("/board/create")
                        .param("title", "A")
                        .param("author", "B")
                        .param("password", "1234")
                        .param("content", "X"))
                .andExpect(status().is3xxRedirection())

                .andExpect(redirectedUrl("/board/list"));

    }


    @Test
    void testEditSubmit() throws Exception {
        when(service.update(any(), any())).thenReturn(false);
        mvc.perform(post("/board/edit")
                        .param("id", "1")
                        .param("title", "A")
                        .param("author", "B")
                        .param("password", "wrong")
                        .param("content", "X"))
                .andExpect(status().is3xxRedirection());

    }

    @Test
    void testDeleteSuccess() throws Exception {
        when(service.delete(1L, "1234")).thenReturn(true);

        mvc.perform(post("/board/delete")
                        .param("id", "1")
                        .param("password", "1234"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/board/list"));
    }
}