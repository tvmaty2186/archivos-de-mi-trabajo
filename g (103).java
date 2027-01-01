package com.newleaf.app.android.victor.deeplink;

import defpackage.lt8;
import defpackage.s42;
import defpackage.yz0;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g {
    public final String a = yz0.h("--", g.class.getSimpleName(), "--");

    public static final void a(g gVar, s42 s42Var, int i2) {
        String str;
        String str2;
        String str3;
        String str4;
        gVar.getClass();
        lt8.a.n("unexecuted", (s42Var == null || (str4 = s42Var.f4092i) == null) ? "" : str4, s42Var != null ? s42Var.a() : "", (s42Var == null || (str3 = s42Var.c) == null) ? "" : str3, (s42Var == null || (str2 = s42Var.e) == null) ? "" : str2, (s42Var == null || (str = s42Var.f4091h) == null) ? "" : str, -1, -1L, i2, b.I.z);
    }

    public final void b(String str, s42 s42Var, Function1 function1) {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, "api/video/book/isOnShelves", new PlayStoreBookShelvesHandler$getBookShelves$1(this, s42Var, null), new PlayStoreBookShelvesHandler$getBookShelves$2(this, s42Var, str, function1, null));
    }
}
