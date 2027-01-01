package io.adjoe.core.net;

import defpackage.hr0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i4 extends Lambda implements Function0 {
    public final /* synthetic */ j4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(j4 j4Var) {
        super(0);
        this.a = j4Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        hr0 hr0Var = this.a.f3054i;
        if (hr0Var != null) {
            hr0Var.dismiss();
        }
        this.a.f3054i = null;
        return Unit.a;
    }
}
