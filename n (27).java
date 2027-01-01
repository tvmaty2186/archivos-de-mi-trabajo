package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall;

import androidx.activity.ComponentActivity;
import defpackage.c33;
import defpackage.ca;
import defpackage.d33;
import defpackage.gr3;
import defpackage.rv;
import defpackage.sr5;
import defpackage.u44;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class n {
    public final ComponentActivity a;
    public final ca b;
    public final sr5 c;
    public final gr3 d;
    public final long e;
    public final u44 f;
    public final Function2 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m f1768h;

    public n(ComponentActivity componentActivity, ca caVar, sr5 sr5Var, f0 f0Var) {
        c33 c33Var = d33.b;
        long jP0 = rv.p0(60, DurationUnit.SECONDS);
        com.moloco.sdk.internal.publisher.nativead.ui.k kVar = new com.moloco.sdk.internal.publisher.nativead.ui.k(2);
        com.moloco.sdk.publisher.c cVar = new com.moloco.sdk.publisher.c(5);
        caVar.getClass();
        f0Var.getClass();
        this.a = componentActivity;
        this.b = caVar;
        this.c = sr5Var;
        this.d = f0Var;
        this.e = jP0;
        this.f = kVar;
        this.g = cVar;
    }

    public final void a() {
        m mVar = this.f1768h;
        if (mVar == null) {
            return;
        }
        mVar.c.h(null);
        mVar.d.h(null);
        mVar.b.invoke(mVar.a ? h.a : j.a);
        this.f1768h = null;
    }

    public final void b() {
        m mVar = this.f1768h;
        if (mVar != null) {
            mVar.c.h(null);
        }
        m mVar2 = this.f1768h;
        if (mVar2 != null) {
            mVar2.d.h(null);
        }
        this.f1768h = null;
    }
}
