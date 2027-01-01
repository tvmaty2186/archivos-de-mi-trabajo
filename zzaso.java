package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaso {
    public final int zza;
    public final long zzb;

    private zzaso(int i2, long j) {
        this.zza = i2;
        this.zzb = j;
    }

    public static zzaso zza(zzagp zzagpVar, zzey zzeyVar) throws IOException {
        zzagpVar.zzi(zzeyVar.zzi(), 0, 8);
        zzeyVar.zzh(0);
        return new zzaso(zzeyVar.zzB(), zzeyVar.zzA());
    }
}
