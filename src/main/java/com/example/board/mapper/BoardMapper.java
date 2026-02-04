package com.example.board.mapper;

import com.example.board.dto.BoardDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BoardMapper {
    List<BoardDto> findAll();

    BoardDto findById(Long id);

    void insert(BoardDto board);

    void update(BoardDto board);

    void softDelete(Long id);

    void increaseViews(Long id);

}
