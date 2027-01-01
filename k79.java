package defpackage;

import com.facebook.react.views.scroll.ScrollEventType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class k79 {
    public static String a(ScrollEventType scrollEventType) {
        scrollEventType.getClass();
        int i2 = j79.$EnumSwitchMapping$0[scrollEventType.ordinal()];
        if (i2 == 1) {
            return "topScrollBeginDrag";
        }
        if (i2 == 2) {
            return "topScrollEndDrag";
        }
        if (i2 == 3) {
            return "topScroll";
        }
        if (i2 == 4) {
            return "topMomentumScrollBegin";
        }
        if (i2 == 5) {
            return "topMomentumScrollEnd";
        }
        l2c.g();
        return null;
    }
}
