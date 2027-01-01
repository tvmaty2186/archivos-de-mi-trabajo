package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ld implements n6 {
    public final me a;
    public final String b;
    public final String c;

    public ld(me meVar, String str, String str2) {
        meVar.getClass();
        str.getClass();
        str2.getClass();
        this.a = meVar;
        this.b = str;
        this.c = str2;
    }

    public final void a(String str, String str2, Throwable th, o6 o6Var, HashMap map) {
        str.getClass();
        str2.getClass();
        o6Var.getClass();
        String str3 = this.b;
        if (str3 == null || str3.length() == 0) {
            return;
        }
        if (map != null) {
            map.put("tag", str);
        }
        qe qeVar = new qe(this.a, o6Var, new ve(str2), th, this.c);
        qeVar.f3061h.putAll(map != null ? kotlin.collections.b.p(map) : kotlin.collections.b.d());
        c1 c1VarB = z3.b();
        c1VarB.getClass();
        try {
            JSONObject jSONObjectA = qeVar.a();
            HashMap mapA = c1VarB.a(z3.a(), (r5) null);
            String string = jSONObjectA.toString();
            w5 w5Var = new w5("POST", "v1/frontend-error/sentry", mapA, null);
            w5Var.c = string;
            c1VarB.b(w5Var, true, new g1());
        } catch (Exception unused) {
            JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("Failed to send Sentry even");
            logError.withTag(c1.n);
            logError.log();
        }
    }

    @Override // io.adjoe.core.net.n6
    public final ld a() {
        return this;
    }

    @Override // io.adjoe.core.net.n6
    public final void a(String str, String str2) {
        str.getClass();
        str2.getClass();
        o6 o6Var = o6.ERROR;
        str.getClass();
        str2.getClass();
        o6Var.getClass();
        a(str, str2, null, o6Var, null);
    }

    @Override // io.adjoe.core.net.n6
    public final s5 a(p6 p6Var) {
        p6Var.getClass();
        return new s5(this, p6Var);
    }
}
