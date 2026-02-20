package mmm.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class NewsItem {

    private Long id;
    private String title;
    private String description;
    private String href;
    private String published_at;
    private String image;

}
