package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzggf implements zzgft {
    private ExecutorService zza;
    private Context zzb;
    private zzgfx zzc;

    public /* synthetic */ zzggf(byte[] bArr) {
    }

    @Override // com.google.android.gms.internal.ads.zzgft
    public final zzgfu zza() {
        zzipn.zzc(this.zza, ExecutorService.class);
        zzipn.zzc(this.zzb, Context.class);
        zzipn.zzc(this.zzc, zzgfx.class);
        return new zzgge(new zzgmg(), new zzgmi(), new zzgmk(), new zzgmm(), this.zza, this.zzb, this.zzc);
    }

    public final zzggf zzb(ExecutorService executorService) {
        executorService.getClass();
        this.zza = executorService;
        return this;
    }

    public final zzggf zzc(Context context) {
        context.getClass();
        this.zzb = context;
        return this;
    }

    public final zzggf zzd(zzgfx zzgfxVar) {
        zzgfxVar.getClass();
        this.zzc = zzgfxVar;
        return this;
    }

    private zzggf() {
        throw null;
    }
}
