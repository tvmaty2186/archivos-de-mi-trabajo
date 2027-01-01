package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzua {
    final /* synthetic */ zzub zza;

    @Nullable
    private Exception zzb;
    private long zzc;
    private long zzd;

    public zzua(zzub zzubVar) {
        Objects.requireNonNull(zzubVar);
        this.zza = zzubVar;
        this.zzc = C.TIME_UNSET;
        this.zzd = C.TIME_UNSET;
    }

    public final void zza(Exception exc) throws Exception {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.zzb == null) {
            this.zzb = exc;
        }
        if (this.zzc == C.TIME_UNSET && !zzth.zzp()) {
            this.zzc = 200 + jElapsedRealtime;
        }
        long j = this.zzc;
        if (j == C.TIME_UNSET || jElapsedRealtime < j) {
            this.zzd = jElapsedRealtime + 50;
            return;
        }
        Exception exc2 = this.zzb;
        if (exc2 != exc) {
            exc2.addSuppressed(exc);
        }
        Exception exc3 = this.zzb;
        zzc();
        throw exc3;
    }

    public final boolean zzb() {
        if (this.zzb == null) {
            return false;
        }
        return zzth.zzp() || SystemClock.elapsedRealtime() < this.zzd;
    }

    public final void zzc() {
        this.zzb = null;
        this.zzc = C.TIME_UNSET;
        this.zzd = C.TIME_UNSET;
    }
}
