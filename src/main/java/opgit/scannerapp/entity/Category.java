package opgit.scannerapp.entity;

import lombok.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Category {
    private String url;
    private String title;
    private int currencyPage;
    private List<Product> products = new ArrayList<>();
}
