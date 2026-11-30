package cn.oillusions.cct_ipanel.content.interactive_panel;

import org.jetbrains.annotations.NotNull;

public class AreaPos {
    public int x;
    public int y;

    public AreaPos(
        int x, int y
    ) {
        this.x = x;
        this.y = y;
    }

    @NotNull
    public AreaPos min(@NotNull AreaPos other) {
        return new AreaPos(
            Math.min(x, other.x),
            Math.max(y, other.y)
        );
    }

    @NotNull
    public AreaPos max(@NotNull AreaPos other) {
        return new AreaPos(
            Math.max(x, other.x),
            Math.min(y, other.y)
        );
    }

    public AreaPos sub(@NotNull AreaPos other) {
        return new AreaPos(
            x - other.x,
            y - other.y
        );
    }

    public AreaPos add(@NotNull AreaPos other) {
        return new AreaPos(
            x + other.x,
            y + other.y
        );
    }

    public AreaPos abs() {
        return new AreaPos(
            Math.abs(x),
            Math.abs(y)
        );
    }
}
