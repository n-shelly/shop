package com.sunnastyy.shoponline.http.controller;

import com.sunnastyy.shoponline.dto.OrderCreateEditDto;
import com.sunnastyy.shoponline.dto.ProductFilter;
import com.sunnastyy.shoponline.dto.ProductReadDto;
import com.sunnastyy.shoponline.dto.OrderProductCreateEditDto;
import com.sunnastyy.shoponline.dto.PageResponse;
import com.sunnastyy.shoponline.service.ProductService;
import com.sunnastyy.shoponline.service.OrderProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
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
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/orderProducts")
@RequiredArgsConstructor
public class OrderProductController {

    private final OrderProductService orderProductService;
    private final ProductService productService;

    @GetMapping("/{orderId}/findProduct")
    public String findProductToAdd(Model model, @PathVariable("orderId") Long orderId, ProductFilter filter, Pageable pageable) {
        Page<ProductReadDto> page = productService.findAll(filter, pageable);
        model.addAttribute("products", PageResponse.of(page));
        model.addAttribute("orderId", orderId);
        model.addAttribute("filter", filter);
        return "order/products";
    }

    @PostMapping("/{orderId}/create")
    public String create(Model model, @PathVariable("orderId") Long orderId, Long productId) {
        Optional<ProductReadDto> maybeProduct = productService.findById(productId);
        if (maybeProduct.isEmpty()) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        model.addAttribute("orderId", orderId);
        model.addAttribute("product", maybeProduct.get());
        return "order/orderProduct";
    }

    @PostMapping("/{id}/update")
    public String update(@PathVariable("id") Long id, Long orderId, @Validated OrderProductCreateEditDto orderProduct,
                         BindingResult bindingResult, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            Set<String> fieldNames = Arrays.stream(OrderProductCreateEditDto.class.getDeclaredFields())
                    .map(Field::getName)
                    .collect(Collectors.toSet());
            List<FieldError> fieldErrors = bindingResult.getFieldErrors().stream()
                    .filter(error -> fieldNames.contains(error.getField()))
                    .toList();
            redirectAttributes.addFlashAttribute("orderProductErrors", fieldErrors);
            return "redirect:/orders/" + orderId;
        }
        return orderProductService.update(id, orderProduct)
                .map(it -> "redirect:/orders/" + orderProduct.getOrderId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable("id") Long id, Long orderId) {
        if (orderProductService.delete(id)) {
            return "redirect:/orders/" + orderId;
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }
}
