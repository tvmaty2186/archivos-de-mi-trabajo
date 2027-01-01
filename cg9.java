package defpackage;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class cg9 extends bg9 {
    public static HashSet b(Object... objArr) {
        HashSet hashSet = new HashSet(t76.b(objArr.length));
        oz.M(objArr, hashSet);
        return hashSet;
    }

    public static Set c(Object... objArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet(t76.b(objArr.length));
        oz.M(objArr, linkedHashSet);
        return linkedHashSet;
    }
}
