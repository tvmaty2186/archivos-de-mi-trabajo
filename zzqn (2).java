package com.google.android.gms.internal.ads;

import android.media.metrics.LogSessionId;
import android.os.Build;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzqn {
    public static final zzqn zza;
    public final String zzb;

    @Nullable
    private final zzqm zzc;

    static {
        new zzqn("");
        zza = new zzqn("preload");
    }

    public zzqn(String str) {
        this.zzb = str;
        this.zzc = Build.VERSION.SDK_INT >= 31 ? new zzqm() : null;
    }

    public final synchronized LogSessionId zza() {
        zzqm zzqmVar;
        zzqmVar = this.zzc;
        if (zzqmVar == null) {
            throw null;
        }
        return zzqmVar.zza;
    }

    public final synchronized void zzb(LogSessionId logSessionId) {
        zzqm zzqmVar = this.zzc;
        if (zzqmVar == null) {
            throw null;
        }
        zzgvz.zzh(zzqmVar.zza.equals(LogSessionId.LOG_SESSION_ID_NONE));
        zzqmVar.zza = logSessionId;
    }
}
