package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcza implements zzczb {
    private final Map zza;

    public zzcza(Map map) {
        this.zza = map;
    }

    @Override // com.google.android.gms.internal.ads.zzczb
    @Nullable
    public final zzend zza(int i2, String str) {
        return (zzend) this.zza.get(str);
    }
}
