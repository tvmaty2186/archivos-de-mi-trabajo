package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import defpackage.a01;
import defpackage.gr3;
import defpackage.ir3;
import defpackage.m55;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i implements gr3 {
    public final /* synthetic */ a01 a;
    public final /* synthetic */ m b;
    public final /* synthetic */ g c;
    public final /* synthetic */ double d;
    public final /* synthetic */ com.moloco.sdk.common_adapter_internal.a e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f1790h;

    public i(a01 a01Var, m mVar, g gVar, double d, com.moloco.sdk.common_adapter_internal.a aVar, boolean z, String str, Ref$ObjectRef ref$ObjectRef) {
        this.a = a01Var;
        this.b = mVar;
        this.c = gVar;
        this.d = d;
        this.e = aVar;
        this.f = z;
        this.g = str;
        this.f1790h = ref$ObjectRef;
    }

    @Override // defpackage.gr3
    public final Object collect(ir3 ir3Var, Continuation continuation) {
        Object objCollect = this.a.collect(new h(ir3Var, this.b, this.c, this.d, this.e, this.f, this.g, this.f1790h), continuation);
        return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
    }
}
