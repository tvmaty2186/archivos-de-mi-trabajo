package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import defpackage.zu5;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzffx implements zzfdv {
    final ScheduledExecutorService zza;

    public zzffx(zzcaj zzcajVar, ScheduledExecutorService scheduledExecutorService, Context context) {
        this.zza = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        return zzheh.zzk(zzheh.zzi(zzheh.zza(new Bundle()), ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzft)).longValue(), TimeUnit.MILLISECONDS, this.zza), zzffw.zza, zzcgv.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 49;
    }
}
