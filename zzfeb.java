package com.google.android.gms.internal.ads;

import android.content.Context;
import defpackage.zu5;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfeb implements zzfdv {
    private final Context zza;
    private final zzher zzb;

    public zzfeb(Context context, zzher zzherVar) {
        this.zza = context;
        this.zzb = zzherVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        return ((Boolean) zzblk.zzb.zze()).booleanValue() ? this.zzb.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzfea
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc();
            }
        }) : zzheh.zza(new zzfec(-1, -1));
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 59;
    }

    public final /* synthetic */ zzfec zzc() {
        Context context = this.zza;
        return new zzfec(zzbjc.zzc(context), zzbjc.zzd(context));
    }
}
