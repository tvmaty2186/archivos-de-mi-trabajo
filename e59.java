package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.b;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e59 {
    public final LinkedHashMap a;
    public final x72 b;

    public e59() {
        this.a = new LinkedHashMap();
        this.b = new x72(b.d());
    }

    public final Object a(String str) {
        Object value;
        x72 x72Var = this.b;
        LinkedHashMap linkedHashMap = (LinkedHashMap) x72Var.b;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) x72Var.e;
        try {
            as6 as6Var = (as6) linkedHashMap2.get(str);
            if (as6Var != null && (value = ((f0) as6Var).getValue()) != null) {
                return value;
            }
            return linkedHashMap.get(str);
        } catch (ClassCastException unused) {
            linkedHashMap.remove(str);
            ((LinkedHashMap) x72Var.d).remove(str);
            linkedHashMap2.remove(str);
            return null;
        }
    }

    public final ek1 b() {
        return (ek1) this.b.f;
    }

    public final void c(String str, String str2) {
        ArrayList arrayList = g59.a;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                if (((Class) obj).isInstance(str2)) {
                    Object obj2 = this.a.get(str);
                    mr6 mr6Var = obj2 instanceof mr6 ? (mr6) obj2 : null;
                    if (mr6Var != null) {
                        mr6Var.setValue(str2);
                    }
                    this.b.h(str, str2);
                    return;
                }
            }
        }
        gx8.l("Can't put value with type ", str2.getClass(), " into saved state");
    }

    public e59(Map map) {
        map.getClass();
        this.a = new LinkedHashMap();
        this.b = new x72(map);
    }
}
