package me.imbanana.furigana.util;

public interface ICustomInstance {
    default void setFontScale(float scale) {
    }

    default float getFontScale() {
        return 1.0f;
    }

    default void setSpaceBetween(float space) {
    }

    default float getSpaceBetween() {
        return 0f;
    }
}
