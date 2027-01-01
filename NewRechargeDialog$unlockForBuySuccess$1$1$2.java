package com.newleaf.app.android.victor.player.newunlock;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class NewRechargeDialog$unlockForBuySuccess$1$1$2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public NewRechargeDialog$unlockForBuySuccess$1$1$2(Object obj) {
        super(1, obj, NewRechargeDialog.class, "processUnlock", "processUnlock(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean z) {
        ((NewRechargeDialog) this.receiver).I(z);
    }
}
