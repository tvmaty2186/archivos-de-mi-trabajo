package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgwg extends zzgwm {
    final /* synthetic */ zzgvo zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgwg(zzgwo zzgwoVar, CharSequence charSequence, zzgvo zzgvoVar) {
        super(zzgwoVar, charSequence);
        this.zza = zzgvoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    public final int zzc(int i2) {
        Matcher matcher = ((zzgvr) this.zza).zza;
        if (matcher.find(i2)) {
            return matcher.start();
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzgwm
    public final int zzd(int i2) {
        return ((zzgvr) this.zza).zza.end();
    }
}
