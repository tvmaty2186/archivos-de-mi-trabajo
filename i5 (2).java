package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.sdk.internal.PlaytimePartnerApp;
import io.adjoe.sdk.studio.PlaytimeExecuteEngagementListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i5 extends Lambda implements Function0 {
    public final /* synthetic */ l5 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ PlaytimePartnerApp d;
    public final /* synthetic */ PlaytimeExecuteEngagementListener e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(l5 l5Var, Context context, String str, PlaytimePartnerApp playtimePartnerApp, PlaytimeExecuteEngagementListener playtimeExecuteEngagementListener) {
        super(0);
        this.a = l5Var;
        this.b = context;
        this.c = str;
        this.d = playtimePartnerApp;
        this.e = playtimeExecuteEngagementListener;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        l5 l5Var = this.a;
        this.d.executeView(this.b, true, (PlaytimePartnerApp.ViewListener) new k5(this.e, l5Var, this.c));
        return Unit.a;
    }
}
