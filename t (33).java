package com.moloco.sdk.internal.services.bidtoken.providers;

import android.content.Context;
import android.net.ConnectivityManager;
import android.telephony.TelephonyManager;
import com.moloco.sdk.internal.MolocoLogger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class t implements j {
    public final com.moloco.sdk.internal.services.c a;
    public s b;

    public t(com.moloco.sdk.internal.services.c cVar) {
        cVar.getClass();
        this.a = cVar;
        this.b = d();
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public final void a() {
        this.b = d();
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public final boolean b() {
        s sVarD = d();
        boolean z = !sVarD.equals(this.b);
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "NISignalProvider", "[CBT] NIS needsRefresh: " + z + ", with nis: " + sVarD + ", cached: " + this.b, false, 4, null);
        return z;
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public final String c() {
        return "NISignalProvider";
    }

    public final s d() {
        com.moloco.sdk.internal.services.c cVar = this.a;
        try {
            Context context = cVar.a;
            Context context2 = cVar.a;
            Object systemService = context.getSystemService("phone");
            systemService.getClass();
            String networkOperator = ((TelephonyManager) systemService).getNetworkOperator();
            Integer numValueOf = (networkOperator == null || networkOperator.length() == 0) ? null : Integer.valueOf(Integer.parseInt(networkOperator.substring(0, 3)));
            Object systemService2 = context2.getSystemService("phone");
            systemService2.getClass();
            String networkOperator2 = ((TelephonyManager) systemService2).getNetworkOperator();
            Integer numValueOf2 = (networkOperator2 == null || networkOperator2.length() == 0) ? null : Integer.valueOf(Integer.parseInt(networkOperator2.substring(3)));
            Object systemService3 = context2.getSystemService("connectivity");
            systemService3.getClass();
            s sVar = new s(numValueOf, numValueOf2, Boolean.valueOf(((ConnectivityManager) systemService3).getRestrictBackgroundStatus() == 3), cVar.a());
            MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "NISignalProvider", "[CBT] NIS providing " + sVar, false, 4, null);
            return sVar;
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "NISignalProvider", "[CBT] NIS Error", e, false, 8, null);
            return new s(null, null, null, null);
        }
    }
}
