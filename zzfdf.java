package com.google.android.gms.internal.ads;

import android.content.Context;
import defpackage.zu5;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfdf implements zzfdv {
    private final zzcfd zza;
    private final zzher zzb;
    private final Context zzc;

    public zzfdf(zzcfd zzcfdVar, zzher zzherVar, Context context) {
        this.zza = zzcfdVar;
        this.zzb = zzherVar;
        this.zzc = context;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        return this.zzb.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzfde
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 34;
    }

    public final /* synthetic */ zzfdg zzc() {
        zzcfd zzcfdVar = this.zza;
        Context context = this.zzc;
        if (!zzcfdVar.zzb(context)) {
            return new zzfdg(null, null, null, null, null);
        }
        String strZzi = zzcfdVar.zzi(context);
        String str = strZzi == null ? "" : strZzi;
        String strZzj = zzcfdVar.zzj(context);
        String str2 = strZzj == null ? "" : strZzj;
        String strZzk = zzcfdVar.zzk(context);
        String str3 = strZzk == null ? "" : strZzk;
        boolean zZzb = zzcfdVar.zzb(context);
        Long l = null;
        String str4 = true != zZzb ? null : "fa";
        if ("TIME_OUT".equals(str2)) {
            l = (Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbc);
        }
        return new zzfdg(str, str2, str3, str4 == null ? "" : str4, l);
    }
}
