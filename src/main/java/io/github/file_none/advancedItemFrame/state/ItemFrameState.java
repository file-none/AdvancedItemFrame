package io.github.file_none.advancedItemFrame.state;

import org.jetbrains.annotations.NotNull;

public record ItemFrameState(
        boolean glow,
        boolean visible,
        boolean lock
) {
    @Override
    public @NotNull String toString() {
        return "ItemFrameState is\n\tglow: %b\n\tvisible: %b\n\tlock: %b\n"
                .formatted(
                        glow,
                        visible,
                        lock
                );
    }
}
