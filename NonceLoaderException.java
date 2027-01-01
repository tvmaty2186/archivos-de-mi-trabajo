package com.google.ads.interactivemedia.pal;

import androidx.annotation.NonNull;
import defpackage.dv9;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class NonceLoaderException extends Exception {
    private final int zza;

    public NonceLoaderException(int i2, @NonNull Exception exc) {
        super(dv9.h("NonceLoader exception, errorCode : ", i2), exc);
        this.zza = i2;
    }

    @NonNull
    public static NonceLoaderException zzb(int i2) {
        return new NonceLoaderException(i2, new Exception());
    }

    public final int zza() {
        return this.zza;
    }
}
