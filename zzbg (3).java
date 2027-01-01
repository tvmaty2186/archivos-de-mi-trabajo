package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzaue;
import com.google.android.gms.internal.ads.zzauj;
import defpackage.v10;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzbg implements zzaue {
    final /* synthetic */ String zza;
    final /* synthetic */ zzbi zzb;

    public zzbg(zzbl zzblVar, String str, zzbi zzbiVar) {
        this.zza = str;
        this.zzb = zzbiVar;
        Objects.requireNonNull(zzblVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaue
    public final void zza(zzauj zzaujVar) {
        String str = this.zza;
        String string = zzaujVar.toString();
        String strJ = v10.j(new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(string).length()), "Failed to load URL: ", str, "\n", string);
        int i2 = zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi(strJ);
        this.zzb.zza((Object) null);
    }
}
