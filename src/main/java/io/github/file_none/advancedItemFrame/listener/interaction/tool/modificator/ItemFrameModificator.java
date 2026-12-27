package io.github.file_none.advancedItemFrame.listener.interaction.tool.modificator;

public class ItemFrameModificator {
    public static final int GLOW = 1;
    public static final int VISIBLE = 1 << 1;
    public static final int LOCK = 1 << 2;

    private final int bitMask;
    private final Types modificatorType;

    public ItemFrameModificator(int bitMask, Types modificatorType) {
        this.bitMask = bitMask;
        this.modificatorType = modificatorType;
    }

    public int apply(int initialState) {
        return modificatorType.apply(initialState, bitMask);
    }

    public Types getModificatorType() {
        return modificatorType;
    }

    public int getBitMask() {
        return bitMask;
    }

    public enum Types {
        APPLY {
            @Override
            int apply(int in, int mask) {
                return in | mask;
            }
        },
        DENY {
            @Override
            int apply(int in, int mask) {
                return in & (~mask);
            }
        },
        SWITCH {
            @Override
            int apply(int in, int mask) {
                return in ^ mask;
            }
        };

        abstract int apply(int in, int mask);
    }
}
