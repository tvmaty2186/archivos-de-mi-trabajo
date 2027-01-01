package com.newleaf.app.android.victor.library.viewmodel;

import defpackage.bt6;
import defpackage.ct6;
import defpackage.dt6;
import defpackage.mr6;
import defpackage.xxa;
import defpackage.yt9;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c extends com.newleaf.app.android.victor.base.mvvm.a {
    public final Map g = kotlin.collections.b.h(new Pair("300", new ct6()), new Pair("400", new ct6()));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2120h = new mr6();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f2121i = new mr6();
    public final mr6 j = new mr6();

    public final void j(ct6 ct6Var) {
        bt6 bt6Var = ct6Var.k;
        if (bt6Var == null) {
            return;
        }
        ct6Var.k = null;
        this.f2121i.setValue(bt6Var);
    }

    public final bt6 k(String str, boolean z) {
        str.getClass();
        ct6 ct6Var = (ct6) this.g.get(str);
        bt6 bt6Var = null;
        if (ct6Var != null && !ct6Var.f2570h && (z || (!ct6Var.e && ct6Var.d))) {
            if (z) {
                yt9 yt9Var = ct6Var.j;
                if (yt9Var != null) {
                    yt9Var.h(null);
                }
                j(ct6Var);
            }
            int i2 = ct6Var.f2571i + 1;
            ct6Var.f2571i = i2;
            bt6Var = new bt6(str, i2, z);
            ct6Var.k = bt6Var;
            int i3 = z ? 1 : ct6Var.b;
            ct6Var.e = true;
            ct6Var.g = false;
            this.f2120h.setValue(str);
            ct6Var.j = h("api/ms/mylist/books", new dt6(ct6Var, i2, this, str, 0), new MyListBooksViewModel$load$2(str, i3, ct6Var, i2, z, this, null));
        }
        return bt6Var;
    }

    public final void l(String str, Set set, boolean z) {
        str.getClass();
        set.getClass();
        ct6 ct6Var = (ct6) this.g.get(str);
        if (ct6Var == null || ct6Var.f2570h) {
            return;
        }
        if (z || !set.isEmpty()) {
            String strValueOf = String.valueOf(xxa.a.z());
            yt9 yt9Var = ct6Var.j;
            if (yt9Var != null) {
                yt9Var.h(null);
            }
            j(ct6Var);
            int i2 = ct6Var.f2571i + 1;
            ct6Var.f2571i = i2;
            ct6Var.e = false;
            ct6Var.f2570h = true;
            this.f2120h.setValue(str);
            ct6Var.l = h("api/ms/mylist/books/remove", new dt6(ct6Var, i2, this, str, 1), new MyListBooksViewModel$remove$2(str, z, set, strValueOf, ct6Var, i2, this, null));
        }
    }

    public final ct6 m(String str) {
        str.getClass();
        return (ct6) this.g.get(str);
    }
}
