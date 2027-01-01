package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzon extends Exception {
    private final int zza;

    public zzon(int i2, String str) {
        super(str);
        this.zza = i2;
    }

    public final int zza() {
        return this.zza;
    }

    public zzon(int i2, Throwable th) {
        super(th);
        this.zza = i2;
    }
}
