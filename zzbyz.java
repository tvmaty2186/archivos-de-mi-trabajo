package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbyz implements DialogInterface.OnClickListener {
    final /* synthetic */ zzbzb zza;

    public zzbyz(zzbzb zzbzbVar) {
        Objects.requireNonNull(zzbzbVar);
        this.zza = zzbzbVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        zzbzb zzbzbVar = this.zza;
        Intent intentZzb = zzbzbVar.zzb();
        com.google.android.gms.ads.internal.zzt.zzc();
        com.google.android.gms.ads.internal.util.zzs.zzY(zzbzbVar.zzc(), intentZzb);
    }
}
