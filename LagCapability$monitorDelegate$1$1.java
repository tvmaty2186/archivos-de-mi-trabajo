package com.crazymaple.apm.runtime.capability;

import defpackage.cn5;
import defpackage.in5;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class LagCapability$monitorDelegate$1$1 extends FunctionReferenceImpl implements Function0<in5> {
    public LagCapability$monitorDelegate$1$1(Object obj) {
        super(0, obj, cn5.class, "policy", "policy()Lcom/crazymaple/apm/stability/LagPolicy;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final in5 invoke() {
        return (in5) ((cn5) this.receiver).t.getValue();
    }
}
