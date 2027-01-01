package defpackage;

import android.content.res.Resources;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class w38 {
    public static final HashMap a;
    public static int b;

    static {
        HashMap map = new HashMap();
        a = map;
        map.put("navigationbarbackground", null);
        map.put("immersion_navigation_bar_view", null);
    }

    public static int a() {
        if (b == 0) {
            Resources system = Resources.getSystem();
            int identifier = system.getIdentifier("status_bar_height", "dimen", "android");
            b = identifier > 0 ? system.getDimensionPixelSize(identifier) : 0;
        }
        return b;
    }
}
