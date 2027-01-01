package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d59 implements c59 {
    public final Function1 a;
    public final LinkedHashMap b;
    public final LinkedHashMap c;

    public d59(LinkedHashMap linkedHashMap, Function1 function1) {
        this.a = function1;
        this.b = linkedHashMap != null ? new LinkedHashMap(linkedHashMap) : new LinkedHashMap();
        this.c = new LinkedHashMap();
    }

    @Override // defpackage.c59
    public final rl7 a(String str, Function0 function0) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (!CharsKt.b(str.charAt(i2))) {
                LinkedHashMap linkedHashMap = this.c;
                Object arrayList = linkedHashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(str, arrayList);
                }
                ((List) arrayList).add(function0);
                return new rl7(this, 9, str, function0);
            }
        }
        zg0.p("Registered key is empty or blank");
        return null;
    }

    @Override // defpackage.c59
    public final boolean b(Object obj) {
        return ((Boolean) this.a.invoke(obj)).booleanValue();
    }

    @Override // defpackage.c59
    public final Object c(String str) {
        LinkedHashMap linkedHashMap = this.b;
        List list = (List) linkedHashMap.remove(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1) {
            linkedHashMap.put(str, list.subList(1, list.size()));
        }
        return list.get(0);
    }
}
