package com.newleaf.app.android.victor.library.viewmodel;

import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.library.bean.VipSubCfg;
import defpackage.lf0;
import defpackage.mr6;
import defpackage.yt9;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b extends com.newleaf.app.android.victor.base.mvvm.a {
    public final mr6 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f2118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f2119i;
    public final mr6 j;
    public final mr6 k;
    public final mr6 l;
    public String m;
    public final int n;
    public yt9 o;
    public VipSubCfg p;

    public b() {
        Boolean bool = Boolean.FALSE;
        this.g = new mr6(bool);
        this.f2118h = new ObservableArrayList();
        this.f2119i = new ArrayList();
        this.j = new mr6(Boolean.TRUE);
        this.k = new mr6(bool);
        this.l = new mr6();
        this.m = "";
        this.n = 24;
    }

    public final void j(String str) {
        if (str == null) {
            return;
        }
        h(null, null, new LibraryViewModel$bookOfflineDeal$1(str, this, null));
    }

    public final void k(boolean z) {
        if (z) {
            this.m = "";
        }
        yt9 yt9Var = this.o;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        this.o = h("api/video/book/myList", new lf0(z, this, 10), new LibraryViewModel$getNetData$2(this, z, null));
    }

    public final void l(Function0 function0) {
        h(null, null, new LibraryViewModel$resetSelectDeleteItem$1(this, function0, null));
    }
}
