package cn.oillusions.cct_ipanel.util;

import cn.oillusions.cct_ipanel.foundation.AreaPos;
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
        switch (facing) {
            case UP, WEST -> { return blockPos.getZ(); }
            case DOWN, EAST -> { return -blockPos.getZ(); }
            case SOUTH -> { return blockPos.getX(); }
            case NORTH -> { return -blockPos.getX(); }
        }
        return 0;
    }

    public static int v(@NotNull BlockPos blockPos, @NotNull Direction facing) {
        switch (facing) {
            case UP -> { return -blockPos.getX(); }
            case DOWN -> { return blockPos.getX(); }
            case SOUTH, NORTH, EAST, WEST -> { return blockPos.getY(); }
        }
        return 0;
    }

    @NotNull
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
