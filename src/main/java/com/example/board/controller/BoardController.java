package com.example.board.controller;

import com.example.board.dto.BoardDto;
import com.example.board.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
@RequestMapping("/board")
public class BoardController {

    private final BoardService boardService;

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("boards", boardService.list());
        return "list";
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("board", boardService.detail(id));
        return "detail";
    }

    @GetMapping("/create")
    public String createForm() {
        return "create";
    }

    @PostMapping("/create")
    public String create(BoardDto board) {
        boardService.create(board);
        return "redirect:/board/list";
    }

    @PostMapping("/edit")
    public String edit(BoardDto board, String password, RedirectAttributes ra) {
        if (!boardService.update(board, password)) {
            ra.addFlashAttribute("error", "Wrong password");
        }
        return "redirect:/board/detail/" + board.getId();
    }

    @PostMapping("/delete")
    public String delete(Long id, String password, RedirectAttributes ra) {
        if (!boardService.delete(id, password)) {
            ra.addFlashAttribute("error", "Wrong password");
            return "redirect:/board/detail/" + id;
        }
        return "redirect:/board/list";
    }
}
