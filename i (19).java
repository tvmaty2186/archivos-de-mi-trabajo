package io.adjoe.protection.core;

import androidx.annotation.NonNull;
import defpackage.l3c;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class i {
    @SafeVarargs
    public static Collection<? extends x> a(@NonNull Iterator<? extends x>... itArr) {
        HashMap map = new HashMap();
        for (Iterator<? extends x> it : itArr) {
            while (it.hasNext()) {
                x next = it.next();
                map.merge(next.a.trim().toLowerCase(), next, new l3c(6));
            }
        }
        return map.values();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static x a(x xVar, x xVar2) {
        return xVar.b >= xVar2.b ? xVar : xVar2;
    }
}
