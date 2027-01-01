package defpackage;

import com.facebook.react.uimanager.style.LogicalEdge;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class lz5 {
    public static LogicalEdge a(int i2) {
        switch (i2) {
            case 0:
                return LogicalEdge.LEFT;
            case 1:
                return LogicalEdge.TOP;
            case 2:
                return LogicalEdge.RIGHT;
            case 3:
                return LogicalEdge.BOTTOM;
            case 4:
                return LogicalEdge.START;
            case 5:
                return LogicalEdge.END;
            case 6:
                return LogicalEdge.HORIZONTAL;
            case 7:
                return LogicalEdge.VERTICAL;
            case 8:
                return LogicalEdge.ALL;
            case 9:
                return LogicalEdge.BLOCK;
            case 10:
                return LogicalEdge.BLOCK_END;
            case 11:
                return LogicalEdge.BLOCK_START;
            default:
                zg0.p(dv9.h("Unknown spacing type: ", i2));
                return null;
        }
    }
}
