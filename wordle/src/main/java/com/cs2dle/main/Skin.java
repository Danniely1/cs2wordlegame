package com.cs2dle.main;

import jakarta.persistence.*;

import java.util.*;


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

    public String getSkinName() {
        return skinName;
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
        if(this.getRarity().equals(otherSkin.getRarity()))
        {
            result.append("Rarity: Green\n");
        }
        else
        {
            result.append("Rarity: Red\n");
        }

        if(this.getCollection().equals(otherSkin.getCollection()))
        {
            result.append("Collection: Green\n");
        }
        else
        {
            result.append("Collection: Red\n");
        }

        if(this.getWeaponType().equals(otherSkin.getWeaponType()))
        {
            if(this.getWeapon().equals(otherSkin.getWeapon()))
            {
                result.append("Weapon: Green\n");
            }
            else
            {
                result.append("Weapon: Yellow\n");
            }
        }
        else
        {
            result.append("Weapon: Red\n");
        }

        if(!Collections.disjoint(this.getColors(), otherSkin.getColors()))
        {
            if(this.getColors().equals(otherSkin.getColors()))
            {
                result.append("Colors: Green\n");
            }
            else
            {
                result.append("Colors: Yellow\n");
            }
        }
        else
        {
            result.append("Colors: Red\n");
        }
        return result.toString();
    }
    public HashMap<String, String> compareSet(Skin otherSkin) {
        HashMap<String, String> result = new HashMap<String, String>();

        if(this.getRarity().equals(otherSkin.getRarity()))
        {
            result.put("Rarity", "Green");
        }
        else
        {
            result.put("Rarity", "Red");
        }

        if(this.getCollection().equals(otherSkin.getCollection()))
        {
            result.put("Collection", "Green");
        }
        else
        {
            result.put("Collection", "Red");
        }

        if(this.getWeaponType().equals(otherSkin.getWeaponType()))
        {
            if(this.getWeapon().equals(otherSkin.getWeapon()))
            {
                result.put("Weapon", "Green");
            }
            else
            {
                result.put("Weapon", "Yellow");
            }
        }
        else
        {
            result.put("Weapon", "Red");
        }

        if(!Collections.disjoint(this.getColors(), otherSkin.getColors()))
        {
            if(this.getColors().equals(otherSkin.getColors()))
            {
                result.put("Colors", "Green");
            }
            else
            {
                result.put("Colors", "Yellow");
            }
        }
        else
        {
            result.put("Colors", "Red");
        }
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Skin skin = (Skin) o;
        return Objects.equals(skinId, skin.skinId) && Objects.equals(skinName, skin.skinName) && Objects.equals(rarity, skin.rarity) && Objects.equals(collection, skin.collection) && Objects.equals(weapon, skin.weapon) && Objects.equals(weaponType, skin.weaponType) && Objects.equals(colors, skin.colors);
    }

    @Override
    public int hashCode() {
        return Objects.hash(skinId, skinName, rarity, collection, weapon, weaponType, colors);
    }
}
