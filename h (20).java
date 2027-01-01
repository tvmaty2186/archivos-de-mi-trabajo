package io.adjoe.core.net;

import defpackage.a2c;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h {
    public static volatile h b;
    public final i a = new i();

    public final ExecutorService a(g gVar) {
        int iOrdinal = gVar.ordinal();
        if (iOrdinal == 0) {
            this.a.getClass();
            return i.a;
        }
        i iVar = this.a;
        if (iOrdinal != 2) {
            iVar.getClass();
            return i.b;
        }
        iVar.getClass();
        return i.c;
    }

    public final /* synthetic */ void a(v5 v5Var, g gVar, g gVar2, p pVar) {
        try {
            v5Var.run();
            a(gVar, gVar2, v5Var.get(), pVar);
        } catch (Exception e) {
            a(gVar, gVar2, e, pVar);
        }
    }

    public final v5 a(Callable callable, p pVar) {
        g gVar = g.NETWORK;
        g gVar2 = g.MAIN;
        v5 v5Var = new v5(callable);
        a(gVar).execute(new defpackage.vc(this, v5Var, gVar, gVar2, pVar, 10));
        return v5Var;
    }

    public final void a(g gVar, g gVar2, Object obj, p pVar) {
        if (pVar == null) {
            return;
        }
        if (gVar == gVar2) {
            pVar.a(obj);
        }
        a(gVar2).execute(new a2c(25, pVar, obj));
    }

    public static void a(p pVar, Exception exc) {
        r rVar = pVar.a;
        r.a(exc);
    }

    public final void a(g gVar, g gVar2, Exception exc, p pVar) {
        if (pVar == null) {
            return;
        }
        if (gVar == gVar2) {
            r.a(exc);
        }
        a(gVar2).execute(new defpackage.mg(pVar, exc));
    }
}
