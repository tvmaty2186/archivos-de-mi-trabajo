package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import defpackage.b88;
import defpackage.dpa;
import defpackage.e88;
import defpackage.ir3;
import defpackage.m55;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f0 implements ir3 {
    public final /* synthetic */ Ref$IntRef a;
    public final /* synthetic */ Ref$IntRef b;
    public final /* synthetic */ e88 c;

    public f0(Ref$IntRef ref$IntRef, Ref$IntRef ref$IntRef2, e88 e88Var) {
        this.a = ref$IntRef;
        this.b = ref$IntRef2;
        this.c = e88Var;
    }

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        int i2 = ((dpa) obj).a;
        this.a.element = i2;
        Ref$IntRef ref$IntRef = this.b;
        if (i2 == ref$IntRef.element) {
            return Unit.a;
        }
        ref$IntRef.element = i2;
        Object objX = ((b88) this.c).f.x(new dpa(i2), continuation);
        return objX == m55.getCOROUTINE_SUSPENDED() ? objX : Unit.a;
    }
}
