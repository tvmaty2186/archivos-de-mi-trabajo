package io.adjoe.core.net;

import android.app.Activity;
import io.adjoe.sdk.studio.PlaytimeCampaign;
import io.adjoe.sdk.studio.PlaytimeResponseError;
import io.adjoe.sdk.studio.PlaytimeStudio;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class pb extends Lambda implements Function0 {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ PlaytimeCampaign b;
    public final /* synthetic */ m9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb(Activity activity, PlaytimeCampaign playtimeCampaign, m9 m9Var) {
        super(0);
        this.a = activity;
        this.b = playtimeCampaign;
        this.c = m9Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        io.adjoe.sdk.internal.j jVar = PlaytimeStudio.a;
        Activity activity = this.a;
        PlaytimeCampaign playtimeCampaign = this.b;
        m9 m9Var = this.c;
        jVar.getClass();
        activity.getClass();
        m9Var.getClass();
        jVar.a();
        try {
            ((b4) jVar.e.getValue()).b(activity, playtimeCampaign);
            m9Var.onOpened();
            try {
                ((z4) z3.G.getValue()).a(z3.a(), new c9("studio_chatbot_opened", d9.USER), new r5(q5.STUDIO));
            } catch (Exception unused) {
            }
        } catch (Exception e) {
            m9Var.onError(new PlaytimeResponseError(e));
        }
        return Unit.a;
    }
}
