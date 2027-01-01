package com.google.android.gms.internal.ads;

import android.content.Context;
import defpackage.zu5;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzffi implements zzfdv {
    final zzher zza;

    public zzffi(zzbif zzbifVar, zzher zzherVar, Context context) {
        this.zza = zzherVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final zu5 zza() {
        return this.zza.submit(new Callable(this) { // from class: com.google.android.gms.internal.ads.zzffh
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new zzffj(new JSONObject());
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 45;
    }
}
