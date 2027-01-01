package defpackage;

import androidx.lifecycle.Lifecycle$Event;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class g81 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public g81(HashMap map) {
        this.b = map;
        for (Map.Entry entry : map.entrySet()) {
            Lifecycle$Event lifecycle$Event = (Lifecycle$Event) entry.getValue();
            List arrayList = (List) this.a.get(lifecycle$Event);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a.put(lifecycle$Event, arrayList);
            }
            arrayList.add((h81) entry.getKey());
        }
    }

    public static void a(List list, ds5 ds5Var, Lifecycle$Event lifecycle$Event, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                h81 h81Var = (h81) list.get(size);
                Method method = h81Var.b;
                try {
                    int i2 = h81Var.a;
                    if (i2 == 0) {
                        method.invoke(obj, null);
                    } else if (i2 == 1) {
                        method.invoke(obj, ds5Var);
                    } else if (i2 == 2) {
                        method.invoke(obj, ds5Var, lifecycle$Event);
                    }
                } catch (IllegalAccessException e) {
                    kd4.k(e);
                    return;
                } catch (InvocationTargetException e2) {
                    x7c.o("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
