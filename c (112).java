package com.moloco.sdk.acm.recorder;

import com.facebook.l;
import com.facebook.q;
import com.moloco.sdk.acm.d;
import com.moloco.sdk.acm.f;
import com.moloco.sdk.acm.i;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c implements b {
    public final String a;

    public c(String str) {
        this.a = str;
    }

    public final void a(d dVar) {
        dVar.getClass();
        String str = this.a;
        if (str == null || str.length() == 0) {
            com.moloco.sdk.acm.a aVar = com.moloco.sdk.acm.a.a;
            com.moloco.sdk.acm.a.a(dVar);
        } else {
            dVar.a("mediator", str);
            com.moloco.sdk.acm.a aVar2 = com.moloco.sdk.acm.a.a;
            com.moloco.sdk.acm.a.a(dVar);
        }
    }

    public final void b(i iVar) {
        iVar.getClass();
        String str = this.a;
        if (str == null || str.length() == 0) {
            com.moloco.sdk.acm.a aVar = com.moloco.sdk.acm.a.a;
            com.moloco.sdk.acm.a.b(iVar);
        } else {
            iVar.a("mediator", str);
            com.moloco.sdk.acm.a aVar2 = com.moloco.sdk.acm.a.a;
            com.moloco.sdk.acm.a.b(iVar);
        }
    }

    public final i c(String str) {
        str.getClass();
        if (com.moloco.sdk.acm.a.f1617h.get() != f.INITIALIZED) {
            Lazy lazy = com.moloco.sdk.acm.services.c.a;
            com.moloco.sdk.acm.services.c.b("AndroidClientMetrics", "Moloco Client Metrics not initialized");
        }
        i.Companion.getClass();
        q qVar = new q(new l(14));
        i iVar = new i(str, qVar);
        ((AtomicLong) qVar.a).set(System.currentTimeMillis());
        return iVar;
    }
}
