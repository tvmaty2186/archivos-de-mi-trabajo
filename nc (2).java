package io.adjoe.core.net;

import android.content.Context;
import defpackage.jl5;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.custom.PlaytimeCampaignResponseError;
import io.adjoe.sdk.studio.PlaytimeStudioException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class nc extends Lambda implements Function0 {
    public final /* synthetic */ List a;
    public final /* synthetic */ PlaytimeOptions b;
    public final /* synthetic */ jc c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc(List list, PlaytimeOptions playtimeOptions, jc jcVar) {
        super(0);
        this.a = list;
        this.b = playtimeOptions;
        this.c = jcVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws PlaytimeException, JSONException, InterruptedException {
        c1 c1VarB = z3.b();
        List list = this.a;
        PlaytimeParams params = this.b.getParams();
        jc jcVar = this.c;
        c1VarB.getClass();
        Context contextA = z3.a();
        try {
            c1VarB.a(contextA);
            boolean zT = io.adjoe.sdk.internal.o.t(contextA);
            if (list.isEmpty()) {
                jcVar.onCampaignsReceivedError(new PlaytimeCampaignResponseError(PlaytimeStudioException.Errors.MISSING_TOKEN.m678getThrowable()));
            } else {
                HashMap mapA = c1VarB.a(params, Boolean.valueOf(zT), Boolean.FALSE);
                String strConcat = "https://prod.adjoe.zone/".concat(jl5.i("v1/studio-sdk/sdk/", c1VarB.b, "/language/", Locale.getDefault().getLanguage(), "/campaign-details"));
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                jSONObject.put("Tokens", jSONArray);
                HashMap mapA2 = c1VarB.a(contextA, (r5) null);
                String string = jSONObject.toString();
                w5 w5Var = new w5("POST", strConcat, mapA2, mapA);
                w5Var.c = string;
                c1VarB.b(w5Var, true, new x0(jcVar, contextA));
            }
        } catch (q8 e) {
            jcVar.onCampaignsReceivedError(new PlaytimeCampaignResponseError(e));
        }
        return Unit.a;
    }
}
