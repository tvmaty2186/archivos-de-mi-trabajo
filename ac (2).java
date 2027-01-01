package io.adjoe.core.net;

import android.app.Activity;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.studio.PlaytimeCampaign;
import io.adjoe.sdk.studio.PlaytimeResponseError;
import io.adjoe.sdk.studio.PlaytimeStudio;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ac extends Lambda implements Function0 {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ PlaytimeCampaign b;
    public final /* synthetic */ m9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac(Activity activity, PlaytimeCampaign playtimeCampaign, m9 m9Var) {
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
        playtimeCampaign.getClass();
        m9Var.getClass();
        jVar.a();
        Boolean bool = (Boolean) ((cf) z3.Z.getValue()).a("i", Boolean.TYPE, Boolean.FALSE);
        if (bool != null ? bool.booleanValue() : false) {
            try {
                ((b4) jVar.e.getValue()).a(activity, playtimeCampaign);
                m9Var.onOpened();
            } catch (Exception e) {
                m9Var.onError(new PlaytimeResponseError(e));
            }
        } else {
            m9Var.onError(new PlaytimeResponseError(PlaytimeException.Errors.TOS_NOT_GIVEN.m669getThrowable()));
        }
        return Unit.a;
    }
}
