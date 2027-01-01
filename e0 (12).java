package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import defpackage.e88;
import defpackage.ir3;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e0 implements ir3 {
    public final /* synthetic */ Ref$IntRef a;
    public final /* synthetic */ Ref$ObjectRef b;
    public final /* synthetic */ e88 c;
    public final /* synthetic */ Ref$IntRef d;

    public e0(Ref$IntRef ref$IntRef, Ref$ObjectRef ref$ObjectRef, e88 e88Var, Ref$IntRef ref$IntRef2) {
        this.a = ref$IntRef;
        this.b = ref$ObjectRef;
        this.c = e88Var;
        this.d = ref$IntRef2;
    }

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Ref$ObjectRef ref$ObjectRef = this.b;
        if (zBooleanValue) {
            g$b.b(this.a, ref$ObjectRef, this.c, this.d);
        } else {
            g$b.c(ref$ObjectRef);
        }
        return Unit.a;
    }
}
