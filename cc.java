package io.adjoe.core.net;

import android.app.Activity;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.studio.PlaytimeResponseError;
import io.adjoe.sdk.studio.PlaytimeStudio;
import io.adjoe.sdk.studio.PlaytimeStudioException;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class cc extends Lambda implements Function0 {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ m9 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc(Activity activity, String str, String str2, m9 m9Var) {
        super(0);
        this.a = activity;
        this.b = str;
        this.c = str2;
        this.d = m9Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        io.adjoe.sdk.internal.j jVar = PlaytimeStudio.a;
        Activity activity = this.a;
        String str = this.b;
        String str2 = this.c;
        m9 m9Var = this.d;
        jVar.getClass();
        activity.getClass();
        str.getClass();
        str2.getClass();
        m9Var.getClass();
        jVar.a();
        Boolean bool = (Boolean) ((cf) z3.Z.getValue()).a("i", Boolean.TYPE, Boolean.FALSE);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        if (str.length() == 0) {
            m9Var.onError(new PlaytimeResponseError(PlaytimeStudioException.Errors.MISSING_TOKEN.m678getThrowable()));
        } else if (str2.length() == 0) {
            m9Var.onError(new PlaytimeResponseError(PlaytimeStudioException.Errors.MISSING_CAMPAIGN_UUID.m678getThrowable()));
        } else if (zBooleanValue) {
            try {
                b4 b4Var = (b4) jVar.e.getValue();
                b4Var.getClass();
                activity.getClass();
                HashMap map = new HashMap();
                boolean zA = b4Var.c.a(str2);
                map.put("use_deep_link", "true");
                map.put("integration-type", "studio-deeplink");
                if (zA) {
                    map.put("view_sent", "true");
                }
                map.put("studio_sdk_token", str);
                b4Var.a(activity, "details/campaign/".concat(str2), map, null, false);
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
