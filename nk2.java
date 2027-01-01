package defpackage;

import com.newleaf.app.android.victor.common.b;
import com.newleaf.app.android.victor.hall.TabType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nk2 {
    public static final HashMap a = new HashMap();
    public static TabType b;

    public static b a(TabType tabType) {
        tabType.getClass();
        HashMap map = a;
        if (((b) map.get(tabType)) == null) {
            map.put(tabType, new b(tabType));
        }
        Object obj = map.get(tabType);
        obj.getClass();
        return (b) obj;
    }

    public static TabType b() {
        return b;
    }

    public static b c() {
        return a(TabType.H5_ACTIVITY);
    }

    public static b d() {
        return a(TabType.HOME);
    }

    public static void e(c81 c81Var) {
        Iterator it = a.entrySet().iterator();
        while (it.hasNext()) {
            ((b) ((Map.Entry) it.next()).getValue()).m(c81Var);
        }
    }
}
