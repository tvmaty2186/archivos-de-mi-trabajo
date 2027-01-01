package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzku {
    private volatile zzlm zza;
    private volatile zziy zzb;
    private volatile boolean zzc;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzku)) {
            return false;
        }
        zzku zzkuVar = (zzku) obj;
        zzlm zzlmVar = this.zza;
        zzlm zzlmVar2 = zzkuVar.zza;
        if (zzlmVar == null && zzlmVar2 == null) {
            return zzb().equals(zzkuVar.zzb());
        }
        if (zzlmVar == null || zzlmVar2 == null) {
            return zzlmVar != null ? zzlmVar.equals(zzkuVar.zzb(zzlmVar.zzal())) : zzb(zzlmVar2.zzal()).equals(zzlmVar2);
        }
        return zzlmVar.equals(zzlmVar2);
    }

    public int hashCode() {
        return 1;
    }

    public final int zza() {
        if (this.zzb != null) {
            return this.zzb.zzb();
        }
        if (this.zza != null) {
            return this.zza.zzcf();
        }
        return 0;
    }

    public final zziy zzb() {
        if (this.zzb != null) {
            return this.zzb;
        }
        synchronized (this) {
            try {
                if (this.zzb != null) {
                    return this.zzb;
                }
                if (this.zza == null) {
                    this.zzb = zziy.zza;
                } else {
                    this.zzb = this.zza.zzcd();
                }
                return this.zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zzlm zza(zzlm zzlmVar) {
        zzlm zzlmVar2 = this.zza;
        this.zzb = null;
        this.zza = zzlmVar;
        return zzlmVar2;
    }

    private final zzlm zzb(zzlm zzlmVar) {
        if (this.zza == null) {
            synchronized (this) {
                if (this.zza == null) {
                    try {
                        this.zza = zzlmVar;
                        this.zzb = zziy.zza;
                    } catch (zzkp unused) {
                        this.zzc = true;
                        this.zza = zzlmVar;
                        this.zzb = zziy.zza;
                    }
                }
            }
        }
        return this.zza;
    }
}
