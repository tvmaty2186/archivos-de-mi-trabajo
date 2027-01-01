package com.newleaf.app.android.victor.search;

import defpackage.b46;
import defpackage.ki1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.sr5;
import defpackage.vd5;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function1 {
    public final /* synthetic */ SearchActivity a;
    public final /* synthetic */ vd5 b;

    public /* synthetic */ c(SearchActivity searchActivity, vd5 vd5Var) {
        this.a = searchActivity;
        this.b = vd5Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        int i2 = SearchActivity.J;
        str.getClass();
        SearchActivity searchActivity = this.a;
        sr5 sr5VarA = androidx.lifecycle.b.a(searchActivity);
        pa2 pa2Var = ow2.a;
        ki1.C(sr5VarA, b46.a, null, new SearchActivity$initSearchHistory$1$4$2$1(searchActivity, this.b, str, null), 2);
        return Unit.a;
    }
}
