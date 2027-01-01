package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class A$c extends FunctionReferenceImpl implements Function0<Unit> {
    public A$c(Object obj) {
        super(0, obj, e.class, "onForciblyClosed", "onForciblyClosed()V", 0);
    }

    public final void a() {
        kotlinx.coroutines.flow.f0 f0Var = ((e) this.receiver).o;
        Boolean bool = Boolean.TRUE;
        f0Var.getClass();
        f0Var.k(null, bool);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.a;
    }
}
