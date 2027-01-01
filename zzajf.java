package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzajf implements zzago {
    private final zzago zza;

    @Nullable
    private final zzago zzb;
    private zzagr zzc;
    private zzago zzd;

    @Nullable
    private Pair zze;

    public zzajf(int i2) {
        this.zza = new zzaht(-1, -1, "image/heif");
        this.zzb = new zzaje();
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        if (zzajg.zza(zzagpVar, true)) {
            return true;
        }
        zzagpVar.zzl();
        return zzajg.zza(zzagpVar, false);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zzc = zzagrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        if (this.zzd == null) {
            zzago zzagoVar = this.zzb;
            if (!zzagoVar.zza(zzagpVar)) {
                zzagoVar = this.zza;
            }
            this.zzd = zzagoVar;
            zzagpVar.zzl();
            Pair pair = this.zze;
            if (pair != null) {
                this.zzd.zze(((Long) pair.first).longValue(), ((Long) this.zze.second).longValue());
                this.zze = null;
            }
            zzago zzagoVar2 = this.zzd;
            zzagr zzagrVar = this.zzc;
            zzagrVar.getClass();
            zzagoVar2.zzc(zzagrVar);
        }
        return this.zzd.zzd(zzagpVar, zzahoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        zzago zzagoVar = this.zzd;
        if (zzagoVar != null) {
            zzagoVar.zze(j, j2);
        } else {
            this.zze = Pair.create(Long.valueOf(j), Long.valueOf(j2));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
        this.zzb.zzf();
    }

    public zzajf() {
        this(0);
    }
}
