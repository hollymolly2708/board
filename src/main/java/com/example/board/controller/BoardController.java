package com.example.board.controller;

import com.example.board.dto.BoardDto;
import com.example.board.service.BoardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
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
    public String createForm(Model model) {
        model.addAttribute("board", new BoardDto());
        return "create";
    }


    @PostMapping("/create")
    public String create(
            @Valid @ModelAttribute("board") BoardDto board,
            BindingResult bindingResult
    ) {
        if (bindingResult.hasErrors()) {
            return "create";
        }

        boardService.create(board);
        return "redirect:/board/list";
    }

    @PostMapping("/edit")
    public String edit(@Valid @ModelAttribute("board") BoardDto board,
                       BindingResult bindingResult,
                       String password,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("board", boardService.detail(board.getId()));
            return "detail";
        }
        if (!boardService.update(board, password)) {
            redirectAttributes.addFlashAttribute("error", "Wrong password");
        }
        return "redirect:/board/detail/" + board.getId();
    }


    @PostMapping("/delete")
    public String delete(Long id, String password, RedirectAttributes redirectAttributes) {
        if (!boardService.delete(id, password)) {
            redirectAttributes.addFlashAttribute("error", "Wrong password");
            return "redirect:/board/detail/" + id;
        }
        return "redirect:/board/list";
    }
}
