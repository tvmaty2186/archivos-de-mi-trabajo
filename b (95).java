package androidx.datastore.core;

import defpackage.aa4;
import defpackage.bs8;
import defpackage.kc9;
import defpackage.ws1;
import defpackage.zs1;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static f a(h hVar, aa4 aa4Var, List list, ws1 ws1Var) {
        list.getClass();
        zs1 bs8Var = aa4Var;
        if (aa4Var == null) {
            bs8Var = new bs8(14);
        }
        return new f(hVar, kotlin.collections.a.b(new DataMigrationInitializer$Companion$getInitializer$1(list, null)), bs8Var, ws1Var);
    }

    public static f b(kc9 kc9Var, aa4 aa4Var, List list, ws1 ws1Var, Function0 function0, int i2) {
        if ((i2 & 2) != 0) {
            aa4Var = null;
        }
        if ((i2 & 4) != 0) {
            list = EmptyList.INSTANCE;
        }
        kc9Var.getClass();
        list.getClass();
        ws1Var.getClass();
        return a(new h(kc9Var, function0), aa4Var, list, ws1Var);
    }
}
