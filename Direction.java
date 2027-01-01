package razerdp.util.animation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public enum Direction {
    IDLE(0),
    LEFT(3),
    TOP(48),
    RIGHT(5),
    BOTTOM(80),
    CENTER(17),
    CENTER_HORIZONTAL(1),
    CENTER_VERTICAL(16);

    final int flag;

    Direction(int i2) {
        this.flag = i2;
    }

    public static boolean isDirectionFlag(Direction direction, int i2) {
        int i3 = i2 & 7;
        int i4 = direction.flag;
        return i3 == i4 || (i2 & 112) == i4;
    }
}
