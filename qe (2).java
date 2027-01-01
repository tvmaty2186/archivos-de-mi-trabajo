package io.adjoe.core.net;

import com.applovin.sdk.AppLovinEventTypes;
import com.unity3d.services.core.di.ServiceProvider;
import io.adjoe.logger.JoeLogger;
import java.util.HashMap;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class qe implements m6 {
    public final o6 a;
    public final String b;
    public final UUID c;
    public final long d;
    public final xe e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f3061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f3062i;
    public final String j;
    public final se k;
    public final ve l;
    public final af m;
    public final ke n;

    public qe(me meVar, o6 o6Var, ve veVar, Throwable th, String str) {
        meVar.getClass();
        str.getClass();
        this.a = o6Var;
        this.b = str;
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        this.c = uuidRandomUUID;
        this.d = System.currentTimeMillis() / 1000;
        this.e = new xe();
        this.f = ((JoeLogger) e7.a.getValue()).getClass().getCanonicalName();
        this.g = "4.5.2";
        HashMap map = new HashMap();
        this.f3061h = map;
        this.f3062i = "https://prod.adjoe.zone/";
        this.j = "production";
        this.m = new af(meVar);
        this.n = new ke(meVar);
        if (th != null) {
            this.k = new se(th);
        }
        this.l = veVar;
        map.put("platform", str);
        map.put("app.build_id", meVar.f3055h);
    }

    @Override // io.adjoe.core.net.m6
    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        String string = this.c.toString();
        string.getClass();
        JSONObject jSONObjectPut = jSONObject.put("event_id", kotlin.text.d.u(string, "-", "", false)).put("timestamp", this.d).put("debug_meta", new oe().a()).put("platform", this.b);
        o6 o6Var = this.a;
        if (o6Var != null) {
            jSONObjectPut.put(AppLovinEventTypes.USER_COMPLETED_LEVEL, o6Var.toString());
        }
        String str = this.f;
        if (str != null && str.length() != 0) {
            jSONObjectPut.put("logger", this.f);
        }
        String str2 = this.f3062i;
        if (str2 != null && str2.length() != 0) {
            jSONObjectPut.put("server_name", this.f3062i);
        }
        String str3 = this.g;
        if (str3 != null && str3.length() != 0) {
            jSONObjectPut.put("release", this.g);
        }
        if (!this.f3061h.isEmpty()) {
            jSONObjectPut.put("tags", kg.a(this.f3061h));
        }
        String str4 = this.j;
        if (str4 != null && str4.length() != 0) {
            jSONObjectPut.put("environment", this.j);
        }
        jSONObjectPut.put(ServiceProvider.NAMED_SDK, this.e.a());
        se seVar = this.k;
        if (seVar != null) {
            jSONObjectPut.put("exception", seVar.a());
        }
        ve veVar = this.l;
        if (veVar != null) {
            jSONObjectPut.put("message", veVar.a());
        }
        jSONObjectPut.put("user", this.m.a());
        jSONObjectPut.put("contexts", this.n.a());
        return jSONObjectPut;
    }
}
