package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import defpackage.al1;
import defpackage.hw6;
import defpackage.nn;
import defpackage.u44;
import defpackage.zl6;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j implements u44 {
    public final /* synthetic */ a$a$c$a a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ x d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function0 f1769h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f1770i;
    public final /* synthetic */ long j;
    public final /* synthetic */ long k;
    public final /* synthetic */ com.moloco.sdk.internal.ortb.model.i0 l;
    public final /* synthetic */ Function0 m;

    public j(a$a$c$a a_a_c_a, Function1 function1, boolean z, x xVar, boolean z2, int i2, int i3, Function0 function0, long j, long j2, long j3, com.moloco.sdk.internal.ortb.model.i0 i0Var, Function0 function2) {
        this.a = a_a_c_a;
        this.b = function1;
        this.c = z;
        this.d = xVar;
        this.e = z2;
        this.f = i2;
        this.g = i3;
        this.f1769h = function0;
        this.f1770i = j;
        this.j = j2;
        this.k = j3;
        this.l = i0Var;
        this.m = function2;
    }

    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        al1 al1Var = (al1) obj2;
        ((Number) obj3).intValue();
        ((nn) obj).getClass();
        h1.l(zl6.a, this.a, this.b, hw6.S(al1Var, 936111551, new i(this.c, this.d, this.e, this.f, this.g, this.f1769h, this.f1770i, this.j, this.k, this.l, this.m)), al1Var, 3078, 0);
        return Unit.a;
    }
}
