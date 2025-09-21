package com.example.render;

public class Renderer {
    private final TextStyleFactory styleFactory;

    public Renderer(TextStyleFactory styleFactory) {
        this.styleFactory = styleFactory;
    }

    public int render(String text) {
        int cost = 0;
        for (char c : text.toCharArray()) {
            Glyph g = new Glyph(c, styleFactory.getStyle("Inter", 14, (c % 7 == 0))); // TODO: refactor with TextStyle flyweights
            cost += g.drawCost();
        }
        return cost;
    }
}
