package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinPostbackListener;
import defpackage.js1;
import defpackage.zg0;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class v5 extends n5 {
    private final com.applovin.impl.sdk.network.e g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AppLovinPostbackListener f683h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final i6.b f684i;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements AppLovinPostbackListener {
        public a() {
        }

        @Override // com.applovin.sdk.AppLovinPostbackListener
        public void onPostbackFailure(String str, int i2) {
            v5.this.e();
        }

        @Override // com.applovin.sdk.AppLovinPostbackListener
        public void onPostbackSuccess(String str) {
            if (v5.this.f683h != null) {
                v5.this.f683h.onPostbackSuccess(v5.this.g.f());
            }
        }
    }

    public v5(com.applovin.impl.sdk.network.e eVar, i6.b bVar, com.applovin.impl.sdk.l lVar, AppLovinPostbackListener appLovinPostbackListener) {
        super("TaskDispatchPostback", lVar);
        if (eVar == null) {
            zg0.p("No request specified");
            throw null;
        }
        this.g = eVar;
        this.f683h = appLovinPostbackListener;
        this.f684i = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        b bVar = new b(this.g, b());
        bVar.a(this.f684i);
        b().s0().a(bVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (StringUtils.isValidString(this.g.f())) {
            if (this.g.u()) {
                b().A0().a(this.g, new a());
                return;
            } else {
                e();
                return;
            }
        }
        if (com.applovin.impl.sdk.p.a()) {
            this.c.d(this.b, "Requested URL is not valid; nothing to do...");
        }
        AppLovinPostbackListener appLovinPostbackListener = this.f683h;
        if (appLovinPostbackListener != null) {
            appLovinPostbackListener.onPostbackFailure(this.g.f(), AppLovinErrorCodes.INVALID_URL);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class b extends r6 {
        private final String n;

        public b(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.l lVar) {
            super(aVar, lVar);
            this.n = v5.this.g.f();
        }

        @Override // com.applovin.impl.r6, com.applovin.impl.r0.e
        public void a(String str, Object obj, int i2) {
            if (obj instanceof String) {
                Iterator it = this.a.c(c5.j0).iterator();
                while (it.hasNext()) {
                    if (this.n.startsWith((String) it.next())) {
                        String str2 = (String) obj;
                        if (TextUtils.isEmpty(str2)) {
                            continue;
                        } else {
                            try {
                                JSONObject jSONObject = new JSONObject(str2);
                                s0.c(jSONObject, this.a);
                                s0.b(jSONObject, this.a);
                                s0.a(jSONObject, this.a);
                                break;
                            } catch (JSONException unused) {
                                continue;
                            }
                        }
                    }
                }
            }
            if (v5.this.f683h != null) {
                v5.this.f683h.onPostbackSuccess(this.n);
            }
            if (v5.this.g.t()) {
                this.a.u().a(v5.this.g.s(), this.n, i2, obj, null, true);
            }
        }

        @Override // com.applovin.impl.r6, com.applovin.impl.r0.e
        public void a(String str, int i2, String str2, Object obj) {
            if (com.applovin.impl.sdk.p.a()) {
                com.applovin.impl.sdk.p pVar = this.c;
                String str3 = this.b;
                StringBuilder sbM = js1.m(i2, "Failed to dispatch postback. Error code: ", " URL: ");
                sbM.append(this.n);
                pVar.b(str3, sbM.toString());
            }
            if (v5.this.f683h != null) {
                v5.this.f683h.onPostbackFailure(this.n, i2);
            }
            if (v5.this.g.t()) {
                this.a.u().a(v5.this.g.s(), this.n, i2, obj, str2, false);
            }
        }
    }
}
