package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class u4 {
    public final String a;
    public final HashMap b = new HashMap();
    public final long c;
    public o6 d;
    public String e;
    public Throwable f;

    public u4(String str) {
        this.a = str;
        LogTag logTag = io.adjoe.sdk.internal.o.a;
        this.c = System.currentTimeMillis();
        this.d = o6.ERROR;
        this.f = new Exception("Error Report: ".concat(str));
    }

    public final void a() {
        try {
            n6 n6Var = (n6) ((te) z3.P.getValue()).a.get();
            if (n6Var == null) {
                JoeLogger.Log logError = ((JoeLogger) e7.a.getValue()).error("Error Report: " + this.e);
                logError.withTag(f7.u);
                logError.withError(this.f);
                logError.log();
                return;
            }
            p6 p6Var = new p6(this.b);
            p6Var.a("report.timestamp", io.adjoe.sdk.internal.o.a(this.c));
            p6Var.a("report.severity", this.d.toString());
            s5 s5VarA = n6Var.a(p6Var);
            String str = this.a;
            String str2 = "Error Report: " + this.e;
            Throwable th = this.f;
            o6 o6Var = this.d;
            str.getClass();
            o6Var.getClass();
            s5VarA.b.a(str, str2, th, o6Var, s5VarA.a.a);
        } catch (Exception unused) {
        }
    }
}
