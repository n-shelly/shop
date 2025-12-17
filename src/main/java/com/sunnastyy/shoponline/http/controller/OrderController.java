package com.sunnastyy.shoponline.http.controller;

import com.sunnastyy.shoponline.database.entity.fields.Role;
import com.sunnastyy.shoponline.database.entity.fields.Status;
import com.sunnastyy.shoponline.dto.*;
import com.sunnastyy.shoponline.service.OrderService;
import com.sunnastyy.shoponline.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final UserService userService;

    @GetMapping("")
    public String findAll(Model model, OrderFilter filter, Pageable pageable) {
        Page<OrderReadDto> page = orderService.findAll(filter, pageable);
        model.addAttribute("orders", PageResponse.of(page));
        model.addAttribute("filter", filter);
        model.addAttribute("statuses", Status.values());
        model.addAttribute("roles", Role.values());
        return "order/orders";
    }

    @GetMapping("/my")
    public String findAllByUser(Model model, OrderFilter filter, Pageable pageable,
                                @AuthenticationPrincipal AuthenticatedUser user) {
        Page<OrderReadDto> page = orderService.findAllByUserId(user.getId(), filter, pageable);
        model.addAttribute("orders", PageResponse.of(page));
        model.addAttribute("filter", filter);
        model.addAttribute("statuses", Status.values());
        return "order/orders";
    }

    @GetMapping("/{id}")
    public String findById(@PathVariable("id") Long id, Model model, @AuthenticationPrincipal AuthenticatedUser user) {
        return orderService.findById(id)
                .filter(it -> user.getAuthorities().contains(Role.ADMIN)
                        || user.getId().equals(it.getClientId()))
                .map(order -> {
                    model.addAttribute("order", order);
                    model.addAttribute("client", userService.findById(order.getClientId()).orElseThrow());
                    model.addAttribute("statuses", Status.values());
                    return "order/order";
                })
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @PostMapping("/addOrderProduct")
    public String addOrderProduct(Model model, @Validated OrderProductCreateEditDto orderProduct, BindingResult bindingResult,
                                  RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("orderId", orderProduct.getOrderId());
            model.addAttribute("product", orderProduct.getProductId());
            Set<String> fieldNames = Arrays.stream(OrderProductCreateEditDto.class.getDeclaredFields())
                    .map(Field::getName)
                    .collect(Collectors.toSet());
            List<FieldError> fieldErrors = bindingResult.getFieldErrors().stream()
                    .filter(error -> fieldNames.contains(error.getField()))
                    .toList();
            redirectAttributes.addFlashAttribute("orderProductErrors", fieldErrors);
            return "order/orderProduct";
        }
        return orderService.addOrderProduct(orderProduct)
                .map(order -> "redirect:/orders/" + order.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @PostMapping("/create/{clientId}")
    public String create(@PathVariable Integer clientId) {
        return "redirect:/orders/" + orderService.create(clientId).getId();
    }

    @PostMapping("/{id}/update")
    public String update(@PathVariable("id") Long id, @Validated OrderCreateEditDto order, BindingResult bindingResult,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("order", order);
            Set<String> fieldNames = Arrays.stream(OrderCreateEditDto.class.getDeclaredFields())
                    .map(Field::getName)
                    .collect(Collectors.toSet());
            List<FieldError> fieldErrors = bindingResult.getFieldErrors().stream()
                    .filter(error -> fieldNames.contains(error.getField()))
                    .toList();
            redirectAttributes.addFlashAttribute("orderErrors", fieldErrors);
            return "redirect:/orders/{id}";
        }
        return orderService.update(id, order)
                .map(it -> "redirect:/orders/{id}")
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable("id") Long id, Long clientId) {
        if (orderService.delete(id)) {
            return "redirect:/users/" + clientId;
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }
}
