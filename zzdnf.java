package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdnf extends zzdka {
    private boolean zzb;

    public zzdnf(Set set) {
        super(set);
    }

    public final void zza() {
        zzs(zzdne.zza);
    }

    public final void zzb() {
        zzs(zzdna.zza);
    }

    public final synchronized void zzc() {
        zzs(zzdnb.zza);
        this.zzb = true;
    }

    public final synchronized void zzd() {
        try {
            if (!this.zzb) {
                zzs(zzdnd.zza);
                this.zzb = true;
            }
            zzs(zzdnc.zza);
        } catch (Throwable th) {
            throw th;
        }
    }
}
