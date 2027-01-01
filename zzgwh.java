package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgwh extends zzgwm {
    public zzgwh(zzgwo zzgwoVar, CharSequence charSequence, int i2) {
        super(zzgwoVar, charSequence);
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    public final int zzc(int i2) {
        int i3 = i2 + 4000;
        if (i3 < ((zzgwm) this).zzb.length()) {
            return i3;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    public final int zzd(int i2) {
        return i2;
    }
}
