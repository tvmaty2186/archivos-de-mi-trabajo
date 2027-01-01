package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import androidx.annotation.Nullable;
import defpackage.zu5;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzffa implements zzfdv {
    private final Executor zza;
    private final String zzb;

    public zzffa(zzcfz zzcfzVar, Executor executor, String str, @Nullable PackageInfo packageInfo, int i2) {
        this.zza = executor;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        zu5 zu5VarZza = zzheh.zza(this.zzb);
        zzfez zzfezVar = zzfez.zza;
        Executor executor = this.zza;
        return zzheh.zzh(zzheh.zzk(zu5VarZza, zzfezVar, executor), Throwable.class, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzfey
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzc((Throwable) obj);
            }
        }, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 41;
    }

    public final /* synthetic */ zu5 zzc(Throwable th) {
        return zzheh.zza(new zzffb(this.zzb));
    }
}
