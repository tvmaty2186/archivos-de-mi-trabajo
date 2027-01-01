package com.crazymaple.apm.runtime.capability;

import defpackage.ot1;
import defpackage.xg6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CrashCapability$memoryChanged$1 extends FunctionReferenceImpl implements Function1<xg6, Unit> {
    public CrashCapability$memoryChanged$1(Object obj) {
        super(1, obj, ot1.class, "memory", "memory(Lcom/crazymaple/apm/runtime/monitor/MemoryMonitor$Snapshot;)V", 0);
    }

    public final void invoke(xg6 xg6Var) {
        xg6Var.getClass();
        ((ot1) this.receiver).a(xg6Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((xg6) obj);
        return Unit.a;
    }
}
