package io.adjoe.core.net;

import android.content.Context;
import android.widget.FrameLayout;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.custom.PlaytimeCampaignListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class y8 extends Lambda implements Function0 {
    public final /* synthetic */ a9 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ PlaytimeOptions e;
    public final /* synthetic */ PlaytimeCampaignListener f;
    public final /* synthetic */ r5 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8(a9 a9Var, Context context, FrameLayout frameLayout, boolean z, PlaytimeOptions playtimeOptions, PlaytimeCampaignListener playtimeCampaignListener, r5 r5Var) {
        super(0);
        this.a = a9Var;
        this.b = context;
        this.c = frameLayout;
        this.d = z;
        this.e = playtimeOptions;
        this.f = playtimeCampaignListener;
        this.g = r5Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        a9 a9Var = this.a;
        Context context = this.b;
        FrameLayout frameLayout = this.c;
        boolean z = this.d;
        PlaytimeOptions playtimeOptions = this.e;
        a9Var.a(context, frameLayout, this.g, playtimeOptions != null ? playtimeOptions.getParams() : null, this.f, z);
        return Unit.a;
    }
}
