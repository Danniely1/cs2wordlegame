package com.cs2dle.main;

import jakarta.persistence.*;

import java.util.ArrayList;


@Entity
public class Skin {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long skinId;
    private String skinName;
    private String rarity;
    private String collection;
    private String weapon;
    private String weaponType;
    private ArrayList<String> colors;
    //private Double price;

    protected Skin() {}

    public Skin(String skinName, String rarityName, String collectionName, String weaponName, String weaponTypeName, ArrayList<String> colors)
    {
        this.skinName = skinName;
        this.rarity = rarityName;
        this.collection = collectionName;
        this.weapon = weaponName;
        this.weaponType = weaponTypeName;
        this.colors= colors;
    }

    @Override
    public String toString() {
        return String.format(
                "Skin[id=%d, skinName='%s', rarity='%s', collection='%s', weapon='%s', weaponType='%s', colors='%s']",
                skinId, skinName, rarity, collection, weapon, weaponType, colors.toString());
    }

    public String getRarity() {
        return rarity;
    }

    public String getCollection() {
        return collection;
    }

    public String getWeapon() {
        return weapon;
    }

    public String getWeaponType() {
        return weaponType;
    }

    public ArrayList<String> getColors() {
        return colors;
    }

    public String compare(Skin otherSkin) {
        StringBuilder result = new StringBuilder();

        return result.toString();
    }
}
