package com.google.android.gms.internal.ads;

import com.tiktok.appevents.edp.TTEDPEventConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgwf extends zzgwm {
    final /* synthetic */ zzgvn zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgwf(zzgwo zzgwoVar, CharSequence charSequence, zzgvn zzgvnVar) {
        super(zzgwoVar, charSequence);
        this.zza = zzgvnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    public final int zzc(int i2) {
        CharSequence charSequence = ((zzgwm) this).zzb;
        int length = charSequence.length();
        zzgvz.zzm(i2, length, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        while (i2 < length) {
            if (this.zza.zzb(charSequence.charAt(i2))) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    public final int zzd(int i2) {
        return i2 + 1;
    }
}
