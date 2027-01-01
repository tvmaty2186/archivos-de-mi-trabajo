package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ShowFirstParty;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@ShowFirstParty
public final class zzgah {
    private final Context zza;
    private final Looper zzb;

    public zzgah(@NonNull Context context, @NonNull Looper looper) {
        this.zza = context;
        this.zzb = looper;
    }

    public final void zza(@NonNull String str) {
        zzgas zzgasVarZza = zzgau.zza();
        Context context = this.zza;
        zzgasVarZza.zza(context.getPackageName());
        zzgasVarZza.zzc(2);
        zzgaq zzgaqVarZza = zzgar.zza();
        zzgaqVarZza.zzb(str);
        zzgaqVarZza.zza(zzgap.BLOCKED_REASON_BACKGROUND);
        zzgasVarZza.zzb(zzgaqVarZza);
        new zzgai(context, this.zzb, (zzgau) zzgasVarZza.zzbu()).zza();
    }
}
