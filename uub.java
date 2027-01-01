package defpackage;

import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uub {
    public final xj6 a(cvb cvbVar) {
        cvbVar.getClass();
        List listB = a.b(cvbVar);
        androidx.work.impl.a aVar = (androidx.work.impl.a) this;
        if (!listB.isEmpty()) {
            return new nub(aVar, listB).a();
        }
        zg0.p("enqueue needs at least one WorkRequest.");
        return null;
    }
}
