package cn.oillusions.cct_ipanel.util;

import cn.oillusions.cct_ipanel.content.interactive_panel.AreaPos;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import org.jetbrains.annotations.NotNull;

public class Utils {
    @NotNull
    public static Vec3i leftVec3i(@NotNull Direction direction) {
        return transform(direction, Direction.WEST).getNormal();
    }

    @NotNull
    public static Vec3i rightVec3i(@NotNull Direction direction) {
        return transform(direction, Direction.EAST).getNormal();
    }

    @NotNull
    public static Vec3i upVec3i(@NotNull Direction direction) {
        return transform(direction, Direction.NORTH).getNormal();
    }

    @NotNull
    public static Vec3i downVec3i(@NotNull Direction direction) {
        return transform(direction, Direction.SOUTH).getNormal();
    }

    public static int u(@NotNull BlockPos blockPos, @NotNull Direction facing) {
        switch (facing.getAxis()) {
            case Y -> { return blockPos.getX(); }
            case Z -> { return blockPos.getX(); }
            case X -> { return blockPos.getZ(); }
        }
        return 0;
    }

    public static int v(@NotNull BlockPos blockPos, @NotNull Direction facing) {
        switch (facing.getAxis()) {
            case Y -> { return blockPos.getZ(); }
            case Z -> { return blockPos.getY(); }
            case X -> { return blockPos.getY(); }
        }
        return 0;
    }

    public static AreaPos uv(@NotNull BlockPos blockPos, @NotNull Direction facing) {
        return new AreaPos(u(blockPos, facing), v(blockPos, facing));
    }

    @NotNull
    public static Direction transform(@NotNull Direction source, @NotNull Direction direction) {
        switch (source) {
            case UP -> { return direction; }
            case DOWN -> { return direction.getOpposite(); }
            case WEST -> { switch (direction) {
                case NORTH -> { return Direction.UP; }
                case SOUTH -> { return Direction.DOWN; }
                case WEST -> { return Direction.SOUTH; }
                case EAST -> { return Direction.NORTH; }
                case UP -> {return Direction.WEST; }
                case DOWN -> { return Direction.EAST; }}}
            case EAST -> { return transform(Direction.WEST, direction.getOpposite()); }
            case NORTH -> { switch (direction) {
                case NORTH -> { return Direction.UP; }
                case SOUTH -> { return Direction.DOWN; }
                case WEST -> { return Direction.WEST; }
                case EAST -> { return Direction.EAST; }
                case UP -> { return Direction.NORTH; }
                case DOWN -> { return Direction.SOUTH; }}}
            case SOUTH -> { return transform(Direction.NORTH, direction.getOpposite()); }
        }
        return direction;
    }

}
