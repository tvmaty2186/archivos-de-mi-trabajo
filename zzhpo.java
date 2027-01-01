package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhpo {
    public static final zzidx zza = zzidx.zza(new byte[0]);

    public static final zzidx zza(int i2) {
        return zzidx.zza(ByteBuffer.allocate(5).put((byte) 0).putInt(i2).array());
    }

    public static final zzidx zzb(int i2) {
        return zzidx.zza(ByteBuffer.allocate(5).put((byte) 1).putInt(i2).array());
    }
}
