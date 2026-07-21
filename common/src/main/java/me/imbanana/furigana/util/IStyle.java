package me.imbanana.furigana.util;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;

public interface IStyle {
    default Style withFurigana(Component furigana) {
        return null;
    }

    default boolean hasFurigana() {
        return false;
    }

    default Component getFurigana() {
        return null;
    }
    default Component getRawFurigana() {
        return null;
    }

    default void setFurigana(Component furigana) {
    }

    default Style withSpaceBetween(Float space) {
        return null;
    }

    default void setSpaceBetween(Float space) {
    }

    default float getSpaceBetween() {
        return 0f;
    }

    default Float getRawSpaceBetween() {
        return 0f;
    }

    default Style withScale(Float scale) {
        return null;
    }

    default void setScale(Float scale) {
    }

    default float getScale() {
        return 1f;
    }

    default Float getRawScale() {
        return 1f;
    }
}
