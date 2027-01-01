package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;
import defpackage.lp4;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbkh extends zzbki {
    private final com.google.android.gms.ads.internal.zzg zza;

    @Nullable
    private final String zzb;
    private final String zzc;

    public zzbkh(com.google.android.gms.ads.internal.zzg zzgVar, @Nullable String str, String str2) {
        this.zza = zzgVar;
        this.zzb = str;
        this.zzc = str2;
    }

    @Override // com.google.android.gms.internal.ads.zzbkj
    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbkj
    public final String zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzbkj
    public final void zzc(@Nullable lp4 lp4Var) {
        if (lp4Var == null) {
            return;
        }
        this.zza.zza((View) vb7.G(lp4Var));
    }

    @Override // com.google.android.gms.internal.ads.zzbkj
    public final void zzd() {
        this.zza.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzbkj
    public final void zze() {
        this.zza.zzc();
    }
}
