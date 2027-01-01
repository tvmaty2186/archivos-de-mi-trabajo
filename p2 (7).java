package com.vungle.ads.internal;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class p2 extends Lambda implements Function1 {
    public final /* synthetic */ v2 a;
    public final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(v2 v2Var, Context context) {
        super(1);
        this.a = v2Var;
        this.b = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            ConfigManager.INSTANCE.getClass();
            ConfigManager.c();
        }
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("VungleInitializer", "Config fetch result: " + zBooleanValue);
        if (zBooleanValue && this.a.a.get()) {
            v2 v2Var = this.a;
            Context context = this.b;
            v2Var.getClass();
            v2.a(context);
        }
        return Unit.a;
    }
}
