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
public final class l implements gr3 {
    public final /* synthetic */ a01 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ m c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Ref$ObjectRef e;

    public l(a01 a01Var, boolean z, m mVar, String str, Ref$ObjectRef ref$ObjectRef) {
        this.a = a01Var;
        this.b = z;
        this.c = mVar;
        this.d = str;
        this.e = ref$ObjectRef;
    }

    @Override // defpackage.gr3
    public final Object collect(ir3 ir3Var, Continuation continuation) {
        Object objCollect = this.a.collect(new k(ir3Var, this.b, this.c, this.d, this.e), continuation);
        return objCollect == m55.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
    }
}
