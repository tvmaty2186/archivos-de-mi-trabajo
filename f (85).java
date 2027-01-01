package com.moloco.sdk.internal.ilrd;

import com.moloco.sdk.internal.MolocoLogger;
import defpackage.dv9;
import defpackage.ej5;
import defpackage.fj5;
import defpackage.js1;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f {
    public final com.moloco.sdk.internal.services.g a;
    public final e b;
    public final Lazy c;
    public final long d;
    public final AtomicReference e;
    public boolean f;

    public f(com.moloco.sdk.internal.services.g gVar, String str) {
        long jCurrentTimeMillis;
        c cVar;
        gVar.getClass();
        this.a = gVar;
        e eVar = null;
        if (str != null) {
            try {
                ej5 ej5Var = fj5.d;
                ej5Var.getClass();
                eVar = (e) ej5Var.a(str, e.Companion.serializer());
            } catch (Exception e) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "IlrdActiveSession", "Error deserializing session data", e, false, 8, null);
            }
        }
        this.b = eVar;
        this.c = kotlin.a.b(new com.moloco.sdk.acm.services.d(this, 3));
        if (eVar != null) {
            jCurrentTimeMillis = eVar.d;
        } else {
            this.a.getClass();
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        this.d = jCurrentTimeMillis;
        this.e = new AtomicReference((eVar == null || (cVar = eVar.b) == null) ? new c(0, 0, 0, -1L, 0, 0) : cVar);
        this.f = eVar != null ? eVar.c : false;
    }

    public final void a(String str) {
        c cVarA;
        this.a.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        AtomicReference atomicReference = this.e;
        c cVar = (c) atomicReference.get();
        if (StringsKt.M(str, "BANNER", false)) {
            cVarA = c.a(cVar, jCurrentTimeMillis, cVar.b + 1, 0, 0, 0, 0, 60);
        } else if (StringsKt.M(str, "MREC", false)) {
            cVarA = c.a(cVar, jCurrentTimeMillis, 0, cVar.c + 1, 0, 0, 0, 58);
        } else if (StringsKt.M(str, "NATIVE", false)) {
            cVarA = c.a(cVar, jCurrentTimeMillis, 0, 0, cVar.d + 1, 0, 0, 54);
        } else if (StringsKt.M(str, "INTER", false)) {
            cVarA = c.a(cVar, jCurrentTimeMillis, 0, 0, 0, cVar.e + 1, 0, 46);
        } else {
            if (!StringsKt.M(str, "REWARD", false)) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "IlrdActiveSession", "Unknown ad format for Applovin: ".concat(str), null, false, 12, null);
                return;
            }
            cVarA = c.a(cVar, jCurrentTimeMillis, 0, 0, 0, 0, cVar.f + 1, 30);
        }
        atomicReference.set(cVarA);
    }

    public final c b() {
        Object obj = this.e.get();
        obj.getClass();
        return (c) obj;
    }

    public final String c() {
        return (String) this.c.getValue();
    }

    public final String toString() {
        c cVarB = b();
        int i2 = cVarB.b;
        int i3 = cVarB.c;
        int i4 = cVarB.d;
        int i5 = cVarB.e;
        int i6 = cVarB.f;
        StringBuilder sb = new StringBuilder("IlrdActiveSession(id=");
        sb.append(c());
        sb.append(", startTs=");
        sb.append(this.d);
        sb.append(", expired=");
        sb.append(this.f);
        sb.append(", impressions=");
        sb.append(i2 + i3 + i4 + i5 + i6);
        sb.append(" [banner=");
        dv9.r(cVarB.b, i3, ", mrec=", ", native=", sb);
        dv9.r(i4, i5, ", interstitial=", ", rewarded=", sb);
        return js1.k(sb, "])", i6);
    }
}
