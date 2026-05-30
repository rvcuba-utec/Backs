package org.lab.week03lab01.DTO;

import java.sql.Date;

public class RequestAlbumDTO {
    private String title;
    private Date releaseDate;

    public RequestAlbumDTO(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}