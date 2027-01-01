package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
abstract class zzdn extends zzdc {
    final CharSequence zza;
    int zzb = 0;
    int zzc = Integer.MAX_VALUE;

    public zzdn(zzdo zzdoVar, CharSequence charSequence) {
        this.zza = charSequence;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdc
    public final /* bridge */ /* synthetic */ Object zza() {
        int iZzc;
        int i2 = this.zzb;
        while (true) {
            int i3 = this.zzb;
            if (i3 == -1) {
                zzb();
                return null;
            }
            int iZzd = zzd(i3);
            if (iZzd == -1) {
                iZzd = this.zza.length();
                this.zzb = -1;
                iZzc = -1;
            } else {
                iZzc = zzc(iZzd);
                this.zzb = iZzc;
            }
            if (iZzc != i2) {
                if (i2 < iZzd) {
                    this.zza.charAt(i2);
                }
                if (i2 < iZzd) {
                    this.zza.charAt(iZzd - 1);
                }
                int i4 = this.zzc;
                if (i4 == 1) {
                    CharSequence charSequence = this.zza;
                    int length = charSequence.length();
                    this.zzb = -1;
                    if (length > i2) {
                        charSequence.charAt(length - 1);
                    }
                    iZzd = length;
                } else {
                    this.zzc = i4 - 1;
                }
                return this.zza.subSequence(i2, iZzd).toString();
            }
            int i5 = iZzc + 1;
            this.zzb = i5;
            if (i5 > this.zza.length()) {
                this.zzb = -1;
            }
        }
    }

    public abstract int zzc(int i2);

    public abstract int zzd(int i2);
}
