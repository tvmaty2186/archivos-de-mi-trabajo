package com.google.android.gms.internal.ads;

import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgti extends zzguj {
    private int zza;
    private String zzb;
    private int zzc;
    private Boolean zzd;
    private byte zze;

    @Override // com.google.android.gms.internal.ads.zzguj
    public final zzguj zza(int i2) {
        this.zza = i2;
        this.zze = (byte) (this.zze | 1);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzguj
    public final zzguj zzb(String str) {
        this.zzb = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzguj
    public final zzguj zzc(int i2) {
        this.zzc = i2;
        this.zze = (byte) (this.zze | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzguj
    public final zzguj zzd(Boolean bool) {
        this.zzd = bool;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzguj
    public final zzguk zze() {
        if (this.zze == 3) {
            return new zzgtj(this.zza, this.zzb, this.zzc, this.zzd, null);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.zze & 1) == 0) {
            sb.append(" statusCode");
        }
        if ((this.zze & 2) == 0) {
            sb.append(" uiMode");
        }
        j2b.h("Missing required properties:".concat(sb.toString()));
        return null;
    }
}
