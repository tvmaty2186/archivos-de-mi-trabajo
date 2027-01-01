package com.crazymaple.im.tracking;

import defpackage.kb1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
final /* synthetic */ class CmImTrackingEvents$sink$1 extends FunctionReferenceImpl implements Function1<kb1, Unit> {
    public CmImTrackingEvents$sink$1(Object obj) {
        super(1, obj, e.class, "trackInternal", "trackInternal$module_im_release(Lcom/crazymaple/im/tracking/CmImTrackingEvent;)V", 0);
    }

    public final void invoke(@NotNull kb1 kb1Var) {
        boolean z;
        kb1Var.getClass();
        e eVar = (e) this.receiver;
        eVar.getClass();
        kb1Var.getClass();
        synchronized (eVar) {
            z = false;
            if (e.b) {
                e.f791i.addLast(kb1Var);
                if (e.c != null && !e.e) {
                    z = true;
                    e.e = true;
                }
            }
        }
        if (z) {
            eVar.h();
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((kb1) obj);
        return Unit.a;
    }
}
