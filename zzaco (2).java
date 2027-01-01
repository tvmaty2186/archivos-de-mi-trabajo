package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaco {
    public static final zzaci zza = new zzaci(2, C.TIME_UNSET, null);
    public static final zzaci zzb = new zzaci(3, C.TIME_UNSET, null);
    private final zzacu zzc = zzacu.zzb(zzfq.zzg("ExoPlayer:Loader:ProgressiveMediaPeriod"), zzach.zza);

    @Nullable
    private zzacj zzd;

    @Nullable
    private IOException zze;

    public zzaco(String str) {
    }

    public static zzaci zza(boolean z, long j) {
        return new zzaci(z ? 1 : 0, j, null);
    }

    public final void zzb() {
        this.zze = null;
    }

    public final long zzc(zzack zzackVar, zzacg zzacgVar, int i2) {
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        this.zze = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new zzacj(this, looperMyLooper, zzackVar, zzacgVar, i2, jElapsedRealtime).zzb(0L);
        return jElapsedRealtime;
    }

    public final boolean zzd() {
        return this.zzd != null;
    }

    public final void zze() {
        zzacj zzacjVar = this.zzd;
        zzacjVar.getClass();
        zzacjVar.zzc(false);
    }

    public final void zzf(@Nullable zzacl zzaclVar) {
        zzacj zzacjVar = this.zzd;
        if (zzacjVar != null) {
            zzacjVar.zzc(true);
        }
        zzacu zzacuVar = this.zzc;
        zzacuVar.execute(new zzacm(zzaclVar));
        zzacuVar.zza();
    }

    public final void zzg(int i2) throws IOException {
        IOException iOException = this.zze;
        if (iOException != null) {
            throw iOException;
        }
        zzacj zzacjVar = this.zzd;
        if (zzacjVar != null) {
            zzacjVar.zza(i2);
        }
    }

    public final /* synthetic */ zzacu zzh() {
        return this.zzc;
    }

    public final /* synthetic */ zzacj zzi() {
        return this.zzd;
    }

    public final /* synthetic */ void zzj(zzacj zzacjVar) {
        this.zzd = zzacjVar;
    }

    public final /* synthetic */ void zzk(IOException iOException) {
        this.zze = iOException;
    }
}
