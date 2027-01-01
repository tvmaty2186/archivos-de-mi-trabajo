package io.adjoe.core.net;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class nd extends g1 {
    public final /* synthetic */ ed b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd(ed edVar, String str) {
        super(0);
        this.b = edVar;
        this.c = str;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 x5Var) {
        v4 v4VarA = null;
        try {
            super.a(x5Var);
            throw null;
        } catch (d1 e) {
            if (e.a == 400) {
                try {
                    v4VarA = w4.a(x5Var.b.getBytes());
                } catch (Exception unused) {
                }
                if (v4VarA != null && v4VarA.a.equals("invalid campaign click request")) {
                    this.b.onError(new d1(e.a, "invalid campaign click request", x5Var.getCause()));
                    return;
                }
            }
            this.b.onError(e);
        } catch (Exception e2) {
            this.b.onError(e2);
        }
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        super.a(jSONObject);
        try {
            this.b.a(new md(jSONObject));
        } catch (Exception e) {
            u4 u4Var = new u4("s2s_tracking");
            u4Var.e = "bad Response";
            String str = this.c;
            str.getClass();
            u4Var.b.put("creativeSetUUID", str);
            String string = jSONObject.toString();
            string.getClass();
            u4Var.b.put("response", string);
            u4Var.a();
            this.b.onError(e);
        }
    }
}
