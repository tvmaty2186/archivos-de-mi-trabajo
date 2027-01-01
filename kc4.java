package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class kc4 {
    public static Map a(jc4 jc4Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator itB = jc4Var.b();
        while (itB.hasNext()) {
            String strA = jc4Var.a(itB.next());
            Object ref$IntRef = linkedHashMap.get(strA);
            if (ref$IntRef == null && !linkedHashMap.containsKey(strA)) {
                ref$IntRef = new Ref$IntRef();
            }
            Ref$IntRef ref$IntRef2 = (Ref$IntRef) ref$IntRef;
            ref$IntRef2.element++;
            linkedHashMap.put(strA, ref$IntRef2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            entry.getClass();
            xla.d(entry);
            entry.setValue(Integer.valueOf(((Ref$IntRef) entry.getValue()).element));
        }
        return xla.c(linkedHashMap);
    }
}
