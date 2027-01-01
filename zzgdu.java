package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.datastore.core.b;
import androidx.datastore.core.f;
import defpackage.xz8;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgdu implements zzipf {
    private final zzipo zza;

    private zzgdu(zzipo zzipoVar, zzipo zzipoVar2) {
        this.zza = zzipoVar;
    }

    public static zzgdu zza(zzipo zzipoVar, zzipo zzipoVar2) {
        return new zzgdu(zzipoVar, zzipoVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        final Context contextZza = ((zzcov) this.zza).zza();
        zzgdy zzgdyVarZzc = zzcoz.zzc();
        contextZza.getClass();
        zzgdyVarZzc.getClass();
        f fVarB = b.b(zzgds.zza, null, null, zzgdyVarZzc.zza(), new Function0() { // from class: com.google.android.gms.internal.ads.zzgdt
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return xz8.x(contextZza, "ad_quality_data.pb");
            }
        }, 6);
        zzipn.zzb(fVarB);
        return fVarB;
    }
}
