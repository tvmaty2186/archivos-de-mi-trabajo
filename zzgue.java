package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgue extends zzgtc {
    final /* synthetic */ zzgug zza;
    private final zzgul zzb;

    public zzgue(zzgug zzgugVar, zzgul zzgulVar) {
        Objects.requireNonNull(zzgugVar);
        this.zza = zzgugVar;
        this.zzb = zzgulVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgtd
    public final void zza(Bundle bundle) {
        int i2 = bundle.getInt("statusCode", 8150);
        String string = bundle.getString("sessionToken");
        int i3 = bundle.getInt("uiMode", 0);
        zzguj zzgujVarZze = zzguk.zze();
        zzgujVarZze.zza(i2);
        if (string != null) {
            zzgujVarZze.zzb(string);
        }
        zzgujVarZze.zzc(i3);
        if (bundle.containsKey("userInteracted")) {
            zzgujVarZze.zzd(Boolean.valueOf(bundle.getBoolean("userInteracted")));
        }
        this.zzb.zza(zzgujVarZze.zze());
        if (i2 == 8157) {
            this.zza.zzd();
        }
    }
}
