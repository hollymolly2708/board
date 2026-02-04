package com.example.board.service;

import com.example.board.dto.BoardDto;
import com.example.board.mapper.BoardMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BoardService {

    private final BoardMapper boardMapper;

    public BoardService(BoardMapper boardMapper){
        this.boardMapper = boardMapper;
    }

    public List<BoardDto> list() {
        return boardMapper.findAll();
    }

    public BoardDto detail(Long id) {
        boardMapper.increaseViews(id);
        return boardMapper.findById(id);
    }

    public void create(BoardDto board) {
        boardMapper.insert(board);
    }

    public boolean update(BoardDto board, String password) {
        BoardDto origin = boardMapper.findById(board.getId());
        if (!origin.getPassword().equals(password)) return false;
        boardMapper.update(board);
        return true;
    }

    public boolean delete(Long id, String password) {
        BoardDto origin = boardMapper.findById(id);
        if (!origin.getPassword().equals(password)) return false;
        boardMapper.softDelete(id);
        return true;
    }
}
