package com.moloco.sdk.internal.services.bidtoken.providers;

import android.media.AudioManager;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.z;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g implements j {
    public final com.moloco.sdk.internal.services.u a;
    public f b;

    public g(com.moloco.sdk.internal.services.u uVar) {
        uVar.getClass();
        this.a = uVar;
        this.b = d();
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public final void a() {
        this.b = d();
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public final boolean b() {
        f fVarD = d();
        boolean z = !fVarD.equals(this.b);
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "AudSignalProvider", "[CBT] needsRefresh: " + z + ", with current: " + fVarD + ", cached: " + this.b, false, 4, null);
        return z;
    }

    @Override // com.moloco.sdk.internal.services.bidtoken.providers.j
    public final String c() {
        return "AudSignalProvider";
    }

    public final f d() {
        z zVar;
        com.moloco.sdk.internal.services.u uVar = this.a;
        try {
            AudioManager audioManager = uVar.a;
            Integer numValueOf = audioManager != null ? Integer.valueOf(audioManager.getRingerMode()) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                zVar = z.SILENT;
            } else if (numValueOf != null && numValueOf.intValue() == 1) {
                zVar = z.VIBRATE;
            } else {
                zVar = (numValueOf != null && numValueOf.intValue() == 2) ? z.NORMAL : z.NORMAL;
            }
            AudioManager audioManager2 = uVar.a;
            return new f(zVar, Integer.valueOf(audioManager2 != null ? audioManager2.getStreamVolume(3) : 0));
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "AudSignalProvider", "[CBT] AS Error", e, false, 8, null);
            return new f(null, null);
        }
    }
}
