package com.google.ads.interactivemedia.v3.internal;

import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zznj extends zzng {
    private String zza;
    private boolean zzb;
    private boolean zzc;
    private long zzd;
    private long zze;
    private byte zzf;

    @Override // com.google.ads.interactivemedia.v3.internal.zzng
    public final zzng zza(String str) {
        if (str != null) {
            this.zza = str;
            return this;
        }
        j2b.o("Null clientVersion");
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzng
    public final zzng zzb(boolean z) {
        this.zzb = z;
        this.zzf = (byte) (this.zzf | 1);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzng
    public final zzng zzc(boolean z) {
        this.zzc = true;
        this.zzf = (byte) (this.zzf | 2);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzng
    public final zzng zzd(boolean z) {
        this.zzf = (byte) (this.zzf | 4);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzng
    public final zzng zze(long j) {
        this.zzd = 100L;
        this.zzf = (byte) (this.zzf | 8);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzng
    public final zzng zzf(boolean z) {
        this.zzf = (byte) (this.zzf | 16);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzng
    public final zzng zzg(long j) {
        this.zze = 300L;
        this.zzf = (byte) (this.zzf | 32);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzng
    public final zznh zzh() {
        String str;
        if (this.zzf == 63 && (str = this.zza) != null) {
            return new zznk(str, this.zzb, this.zzc, false, this.zzd, false, this.zze, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" clientVersion");
        }
        if ((this.zzf & 1) == 0) {
            sb.append(" shouldGetAdvertisingId");
        }
        if ((this.zzf & 2) == 0) {
            sb.append(" isGooglePlayServicesAvailable");
        }
        if ((this.zzf & 4) == 0) {
            sb.append(" enableQuerySignalsTimeout");
        }
        if ((this.zzf & 8) == 0) {
            sb.append(" querySignalsTimeoutMs");
        }
        if ((this.zzf & 16) == 0) {
            sb.append(" enableQuerySignalsCache");
        }
        if ((this.zzf & 32) == 0) {
            sb.append(" querySignalsCacheTtlSeconds");
        }
        j2b.h("Missing required properties:".concat(sb.toString()));
        return null;
    }
}
