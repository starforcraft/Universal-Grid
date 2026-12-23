package com.ultramega.universalgrid.common;

import com.refinedmods.refinedstorage.common.grid.GridSearchField;

import org.jspecify.annotations.Nullable;

/**
 * Carries the search text over when switching between grid types. Cleared as soon as the player leaves the grid.
 */
public final class GridSearchText {
    @Nullable
    private static String text;

    private GridSearchText() {
    }

    public static void attach(final GridSearchField searchField) {
        if (text != null) {
            searchField.setValue(text);
        }
        searchField.addListener(GridSearchText::update);
    }

    public static void clear() {
        text = null;
    }

    private static void update(final String newText) {
        text = newText;
    }
}
