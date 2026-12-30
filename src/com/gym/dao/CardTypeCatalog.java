package com.gym.dao;

import com.gym.entity.CardType;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 卡种目录：与参考站点「在线售卡」一致的 8 种会员卡。
 */
public class CardTypeCatalog {

    private static final List<CardType> TYPES = Arrays.asList(
            new CardType("年卡", 365, 599, 899),
            new CardType("季卡", 90, 279, 339),
            new CardType("双月卡", 60, 189, 199),
            new CardType("月卡", 30, 99, 138),
            new CardType("15天卡", 15, 69, 99),
            new CardType("周卡", 7, 49, 69),
            new CardType("1天卡", 1, 15.8, 20),
            new CardType("新人单次体验卡（限新客）", 1, 9.9, 158)
    );

    public static List<CardType> list() {
        return new ArrayList<>(TYPES);
    }

    public static List<String> names() {
        List<String> names = new ArrayList<>();
        for (CardType t : TYPES) {
            names.add(t.getName());
        }
        return names;
    }

    public static CardType byName(String name) {
        if (name == null) return null;
        for (CardType t : TYPES) {
            if (t.getName().equals(name.trim())) {
                return t;
            }
        }
        return null;
    }

    public static int daysOf(String name) {
        CardType t = byName(name);
        return t == null ? 30 : t.getDays();
    }

    public static double priceOf(String name) {
        CardType t = byName(name);
        return t == null ? 0 : t.getPrice();
    }
}
