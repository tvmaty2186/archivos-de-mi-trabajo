package com.facebook;

import defpackage.ao1;
import defpackage.gz6;
import defpackage.px8;
import defpackage.zz0;
import kotlin.Result;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class j implements n0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // com.facebook.n0
    public final void a(t0 t0Var) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ao1 ao1Var = (ao1) obj;
                t0Var.getClass();
                JSONObject jSONObject = t0Var.d;
                if (jSONObject != null) {
                    ao1Var.c = jSONObject.optString(AccessToken.ACCESS_TOKEN_KEY);
                    ao1Var.a = jSONObject.optInt("expires_at");
                    ao1Var.b = jSONObject.optInt(AccessToken.EXPIRES_IN_KEY);
                    ao1Var.d = Long.valueOf(jSONObject.optLong(AccessToken.DATA_ACCESS_EXPIRATION_TIME));
                    ao1Var.e = jSONObject.optString(AccessToken.GRAPH_DOMAIN, null);
                    break;
                }
                break;
            default:
                gz6 gz6Var = (gz6) obj;
                t0Var.getClass();
                if (gz6Var != null) {
                    JSONObject jSONObject2 = t0Var.b;
                    zz0 zz0Var = (zz0) gz6Var.b;
                    if (jSONObject2 == null) {
                        px8 px8Var = Result.Companion;
                        zz0Var.resumeWith(Result.m806constructorimpl(new Result.Failure(new RuntimeException("get facebook user info fail"))));
                    } else {
                        zz0Var.resumeWith(Result.m806constructorimpl(jSONObject2));
                    }
                }
                break;
        }
    }
}
