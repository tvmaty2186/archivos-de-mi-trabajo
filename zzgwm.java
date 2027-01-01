package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
abstract class zzgwm extends zzgvg {
    final CharSequence zzb;
    final zzgvn zzc;
    final boolean zzd;
    int zze = 0;
    int zzf = Integer.MAX_VALUE;

    public zzgwm(zzgwo zzgwoVar, CharSequence charSequence) {
        this.zzc = zzgwoVar.zzi();
        this.zzd = zzgwoVar.zzj();
        this.zzb = charSequence;
    }

    @Override // com.google.android.gms.internal.ads.zzgvg
    public final /* bridge */ /* synthetic */ Object zza() {
        int iZzd;
        int i2 = this.zze;
        while (true) {
            int i3 = this.zze;
            if (i3 == -1) {
                zzb();
                return null;
            }
            int iZzc = zzc(i3);
            if (iZzc == -1) {
                iZzc = this.zzb.length();
                this.zze = -1;
                iZzd = -1;
            } else {
                iZzd = zzd(iZzc);
                this.zze = iZzd;
            }
            if (iZzd == i2) {
                int i4 = iZzd + 1;
                this.zze = i4;
                if (i4 > this.zzb.length()) {
                    this.zze = -1;
                }
            } else {
                while (i2 < iZzc && this.zzc.zzb(this.zzb.charAt(i2))) {
                    i2++;
                }
                while (iZzc > i2) {
                    int i5 = iZzc - 1;
                    if (!this.zzc.zzb(this.zzb.charAt(i5))) {
                        break;
                    }
                    iZzc = i5;
                }
                if (!this.zzd || i2 != iZzc) {
                    int i6 = this.zzf;
                    if (i6 == 1) {
                        CharSequence charSequence = this.zzb;
                        int length = charSequence.length();
                        this.zze = -1;
                        while (length > i2) {
                            int i7 = length - 1;
                            if (!this.zzc.zzb(charSequence.charAt(i7))) {
                                break;
                            }
                            length = i7;
                        }
                        iZzc = length;
                    } else {
                        this.zzf = i6 - 1;
                    }
                    return this.zzb.subSequence(i2, iZzc).toString();
                }
                i2 = this.zze;
            }
        }
    }

    public abstract int zzc(int i2);

    public abstract int zzd(int i2);
}
