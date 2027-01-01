package com.moloco.sdk.internal.services.bidtoken.providers;

import com.moloco.sdk.internal.MolocoLogger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class p implements j {
    public final com.facebook.imageformat.d a;
    public o b = d();

    public p(com.facebook.imageformat.d dVar) {
        this.a = dVar;
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public final void a() {
        this.b = d();
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public final boolean b() {
        o oVarD = d();
        boolean z = !oVarD.equals(this.b);
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "IlrdSignalProvider", "[Ilrd] needsRefresh: " + z + ", with current: " + oVarD + ", cached: " + this.b, false, 4, null);
        return z;
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public final String c() {
        return "IlrdSignalProvider";
    }

    public final o d() {
        o oVarA;
        try {
            com.moloco.sdk.internal.ilrd.m mVar = (com.moloco.sdk.internal.ilrd.m) this.a.invoke();
            if (mVar != null && (oVarA = mVar.a()) != null) {
                return oVarA;
            }
            return new o("", -1L, -1L, -1, -1, -1, -1, -1);
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "IlrdSignalProvider", "Error retrieving ILRD signal", e, false, 8, null);
            return new o("", -1L, -1L, -1, -1, -1, -1, -1);
        }
    }
}
