package com.aimil.movieAPI;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "reviews")
@AllArgsConstructor
@NoArgsConstructor
@Data

public class Review {
    @Id
    private String objectId;
    private String body;

    public Review(String body) {
        this.body = body;
    }
}
