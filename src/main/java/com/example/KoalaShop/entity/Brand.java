package com.example.KoalaShop.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
public enum Brand {

    ADIDAS("Adidas"),
    NIKE("Nike"),
    PUMA("Puma"),
    REEBOK("Reebok"),
    UNDER_ARMOUR("Under Armour"),
    NEW_BALANCE("New Balance"),
    CONVERSE("Converse"),
    VANS("Vans"),
    FILA("Fila"),
    HM("H&M"),
    CA("C&A"),
    LC_WAIKIKI("LC Waikiki"),
    ZARA("Zara"),
    GUESS("Guess"),
    LEVIS("Levi's"),
    TOMMY_HILFIGER("Tommy Hilfiger"),
    CALVIN_KLEIN("Calvin Klein"),
    RALPH_LAUREN("Ralph Lauren"),
    BURBERRY("Burberry"),
    PRADA("Prada"),
    GUCCI("Gucci"),
    CHANEL("Chanel"),
    LOUIS_VUITTON("Louis Vuitton"),
    HERMES("Hermès"),
    DIOR("Dior"),
    STONE_ISLAND("Stone Island"),
    THE_NORTH_FACE("The North Face"),
    PATAGONIA("Patagonia"),
    COLUMBIA("Columbia"),
    MARMOT("Marmot"),
    NEXT("Next"),
    NAME_IT("Name It"),
    GEORGE("George"),
    ETNIES("Etnies"),
    DC_SHOES("DC Shoes"),
    GLOBE("Globe"),
    EMERICA("Emerica"),
    CROCS("Crocs"),
    SAMSUNG("Samsung"),
    DELL("Dell"),
    APPLE("Apple"),
    IPHONE("iPhone"),
    BODY_FLIRT("Body Flirt");


    private final String displayName;

    Brand(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}