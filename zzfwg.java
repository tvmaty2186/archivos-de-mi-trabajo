package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzfwg {
    public static zzfwg zze(zzfwh zzfwhVar, zzfwi zzfwiVar) {
        zzfyx.zza();
        return new zzfwk(zzfwhVar, zzfwiVar, UUID.randomUUID().toString());
    }

    public abstract void zza();

    public abstract void zzb(@Nullable View view);

    public abstract void zzc();

    public abstract void zzd(View view, zzfwq zzfwqVar, @Nullable String str);
}
