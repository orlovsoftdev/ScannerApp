package opgit.scannerapp.service;

import lombok.extern.slf4j.Slf4j;
import opgit.scannerapp.entity.Category;
import opgit.scannerapp.entity.Product;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
public class ScannerService {

    private final String URL = "https://alishop.in.ua/";

    public void scan() {
        try {
            Document doc = Jsoup.connect(URL)
                    .userAgent("Mozilla")
                    .timeout(5000)
                    .get();

            Element elementCategories = doc.select(".header__catalog.header__catalog--fullwidth").getFirst();
            Element elementMainCategories = elementCategories.select(".header__catalog-aside").getFirst();
            Element element = elementMainCategories.select(".header__catalog-menu").getFirst();
            Elements links = element.select("li > a.header__catalog-link");


            List<Category> categoryList = links
                    .stream()
                    .map(e -> {
                        String href = e.attr("href");
                        String title = e.text();
                        return new Category(href, title, 1, new ArrayList<>());
                    })
                    .toList();

            categoryList.forEach(c -> log.info("Category: {} ", c));

            getCategoryProducts(categoryList);

        } catch (Exception ex) {
            log.warn("Exception occured while scanning vandalvape.life", ex);
        }
    }

    public void getCategoryProducts(List<Category> categories) {

        categories
                .stream()
                .forEach(c -> {

                    boolean isContent = true;

                    while (isContent) {

                        try {

                            String newUrl = c.getUrl().concat("/?page=").concat(String.valueOf(c.getCurrencyPage()));


                            Document doc = Jsoup.connect(newUrl)
                                    .userAgent("Mozilla")
                                    .timeout(5000)
                                    .get();


                            Elements elementProducts = doc.select(".products__item");

                            if (elementProducts.isEmpty())
                                isContent = false;


                            log.info("elementProducts size: {}", elementProducts.size());

                            List<Product> productList = elementProducts
                                    .stream()
                                    .map(e -> {
                                        Elements elementData = e.select(".products__item-title");
                                        String url = elementData.attr("href");
                                        String title = elementData.text();
                                        return new Product(url, title);
                                    })
                                    .toList();

                            c.getProducts().addAll(productList);


                            c.setCurrencyPage(c.getCurrencyPage() + 1);


                        } catch (Exception ex) {
                            log.warn("Exception occured while scanning vandalvape.life", ex);
                        }
                    }
                });


    }


}
