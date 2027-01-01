package com.google.android.gms.internal.ads;

import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaip implements zzaig {
    public final String zza;

    private zzaip(String str) {
        this.zza = str;
    }

    public static zzaip zzb(zzey zzeyVar) {
        return new zzaip(zzeyVar.zzK(zzeyVar.zzd(), StandardCharsets.UTF_8));
    }

    @Override // com.google.android.gms.internal.ads.zzaig
    public final int zza() {
        return 1852994675;
    }
}
