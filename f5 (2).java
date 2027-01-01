package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.sdk.studio.PlaytimeExecuteEngagementListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f5 extends Lambda implements Function0 {
    public final /* synthetic */ l5 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ PlaytimeExecuteEngagementListener d;
    public final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(l5 l5Var, Context context, String str, PlaytimeExecuteEngagementListener playtimeExecuteEngagementListener, String str2) {
        super(0);
        this.a = l5Var;
        this.b = context;
        this.c = str;
        this.d = playtimeExecuteEngagementListener;
        this.e = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((JoExecutorScope) g9.a.getValue()).io(new e5(this.a, this.b, this.c, this.d, this.e));
        return Unit.a;
    }
}
