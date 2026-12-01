package cn.oillusions.cct_ipanel.util;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class Cycle<T> {
    public final List<T> container;
    private int nextIndex = 0;

    public Cycle(@NotNull List<T> initContainer) {
        this.container = initContainer;
    }

    public Cycle() {
        this.container = new ArrayList<>();
    }

    public T next() {
        var index = nextIndex;
        nextIndex = (nextIndex + 1) % container.size();
        return container.get(index);
    }
}
