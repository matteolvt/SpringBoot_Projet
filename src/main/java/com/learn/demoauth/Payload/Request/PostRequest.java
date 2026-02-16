package com.learn.demoauth.Payload.Request;

import jakarta.validation.constraints.NotBlank;
import java.util.Set;

public class PostRequest {

    @NotBlank
    private String title;

    @NotBlank
    private String content;

    private Long categoryId;

    private Set<String> tags;


    public String getTitle() {
        return title; }
    public void setTitle(String title) {
        this.title = title; }

    public String getContent() {
        return content; }
    public void setContent(String content) {
        this.content = content; }

    public Long getCategoryId() {
        return categoryId; }
    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId; }

    public Set<String> getTags() {
        return tags; }
    public void setTags(Set<String> tags) {
        this.tags = tags; }
}