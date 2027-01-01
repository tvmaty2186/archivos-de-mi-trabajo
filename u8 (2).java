package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.sdk.PlaytimeOptions;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class u8 extends Lambda implements Function0 {
    public final /* synthetic */ a9 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ PlaytimeOptions c;
    public final /* synthetic */ jc d;
    public final /* synthetic */ r5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8(a9 a9Var, Context context, PlaytimeOptions playtimeOptions, jc jcVar, r5 r5Var) {
        super(0);
        this.a = a9Var;
        this.b = context;
        this.c = playtimeOptions;
        this.d = jcVar;
        this.e = r5Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        a9 a9Var = this.a;
        Context context = this.b;
        PlaytimeOptions playtimeOptions = this.c;
        a9Var.a(context, this.e, playtimeOptions != null ? playtimeOptions.getParams() : null, this.d);
        return Unit.a;
    }
}
