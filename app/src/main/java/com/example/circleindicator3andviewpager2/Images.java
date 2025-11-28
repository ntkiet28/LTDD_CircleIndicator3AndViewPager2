package com.example.circleindicator3andviewpager2;

import java.io.Serializable;

public class Images implements Serializable {
    private String imageUrl;

    public Images(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getImageUrl(){
        return imageUrl;
    }

    public void setImageUrl(String imageUrl){
        this.imageUrl = imageUrl;
    }
}
