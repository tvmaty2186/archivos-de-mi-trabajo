package io.bidmachine;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import defpackage.a7c;
import defpackage.byb;
import defpackage.gf8;
import defpackage.ppb;
import defpackage.rya;
import defpackage.w6c;
import io.bidmachine.protobuf.InitResponse;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class x {
    public final Context a;
    public final String b;
    public final ppb c;
    public w6c d;
    public final Object e;
    public final byb f;

    public x(Context context, String str, ppb ppbVar) {
        w wVar = new w(this);
        this.d = null;
        this.e = new Object();
        SessionManager sessionManager = SessionManager.get();
        this.a = context;
        this.b = str;
        this.c = ppbVar;
        this.f = new byb(this, sessionManager.getSessionId(), false);
        sessionManager.addObserver(wVar);
    }

    public final void a(Executable executable) {
        Context context = this.a;
        SharedPreferences sharedPreferencesA = gf8.a(context);
        InitResponse from = null;
        try {
            from = InitResponse.parseFrom(Base64.decode(sharedPreferencesA.getString("initData", null), 0));
        } catch (Exception unused) {
            gf8.O(sharedPreferencesA, "initData");
        }
        String strH = gf8.H(gf8.a(context), "init_data_session_id");
        if (strH == null) {
            strH = "";
        }
        if (from != null) {
            executable.execute(new a7c(from, strH));
        }
    }

    public final void b() {
        synchronized (this.e) {
            try {
                w6c w6cVar = this.d;
                if (w6cVar == null) {
                    return;
                }
                w6cVar.g = null;
                this.d = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (this.e) {
            b();
            w6c w6cVar = new w6c(this.a, this.b, UrlProvider.getInitUrlQueue());
            this.d = w6cVar;
            w6cVar.g = this.f;
            w6cVar.c.eventStart(TrackEventType.InitLoading, null);
            rya.k(new v(w6cVar));
        }
    }
}
