package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Random;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgid implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;
    private final zzipo zzd;
    private final zzipo zze;

    private zzgid(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
        this.zzd = zzipoVar4;
        this.zze = zzipoVar5;
    }

    public static zzgid zza(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5) {
        return new zzgid(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4, zzipoVar5);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* synthetic */ Object zzb() {
        Context context = (Context) this.zza.zzb();
        zzghg zzghgVar = (zzghg) this.zzb.zzb();
        ExecutorService executorService = (ExecutorService) this.zzc.zzb();
        zzggz zzggzVar = (zzggz) this.zzd.zzb();
        zzgfx zzgfxVar = (zzgfx) this.zze.zzb();
        return new zzgih(context, zzghgVar, executorService, zzggzVar, new Random(), zzgfxVar.zzg().zza(), zzgfxVar.zzg().zzc(), zzgfxVar.zzg().zzd(), zzgfxVar.zzg().zzb(), zzgfxVar.zzd(), zzgfxVar.zzP(), zzgfxVar.zzN() - 1);
    }
}
