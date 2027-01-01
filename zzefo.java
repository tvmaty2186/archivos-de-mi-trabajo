package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzefo extends Exception {
    private final int zza;

    public zzefo(int i2, String str, Throwable th) {
        super(str, th);
        this.zza = 1;
    }

    public final int zza() {
        return this.zza;
    }

    public zzefo(int i2, String str) {
        super(str);
        this.zza = i2;
    }

    public zzefo(int i2) {
        this.zza = i2;
    }
}
