package io.bidmachine.rendering.internal.controller;

import io.bidmachine.rendering.model.EventType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
final /* synthetic */ class f$j extends FunctionReferenceImpl implements Function0 {
    public f$j(Object obj) {
        super(0, obj, io.bidmachine.rendering.internal.event.b.class, "onLayoutChanged", "onLayoutChanged()V", 0);
    }

    public final void a() {
        io.bidmachine.rendering.internal.event.b bVar = (io.bidmachine.rendering.internal.event.b) this.receiver;
        bVar.getClass();
        bVar.b(EventType.OnLayoutChanged, null, null);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.a;
    }
}
