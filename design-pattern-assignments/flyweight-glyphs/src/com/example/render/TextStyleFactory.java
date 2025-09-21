package com.example.render;

import java.util.HashMap;

public class TextStyleFactory {
    HashMap<String, TextStyle> styles;

    public TextStyleFactory() {
        this.styles = new HashMap<>();
    }

    public TextStyle getStyle(String font, int size, boolean bold) {
        String key = font + "|" + size + "|" + bold;
        if (!styles.containsKey(key)) {
            styles.put(key, new TextStyle(font, size, bold));
        }
        return styles.get(key);
    }
    
}
