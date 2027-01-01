package defpackage;

import com.google.common.collect.c2;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rma extends c2 {
    public final /* synthetic */ Comparator a;
    public final /* synthetic */ HashMap b;

    public rma(c2 c2Var, HashMap map) {
        this.a = c2Var;
        this.b = map;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        HashMap map = this.b;
        Object obj3 = map.get(obj);
        Objects.requireNonNull(obj3);
        Object obj4 = map.get(obj2);
        Objects.requireNonNull(obj4);
        return this.a.compare(obj3, obj4);
    }
}
