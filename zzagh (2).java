package com.google.android.gms.internal.ads;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzagh implements zzagi {
    static final /* synthetic */ zzagh zza = new zzagh();

    private /* synthetic */ zzagh() {
    }

    @Override // com.google.android.gms.internal.ads.zzagi
    public final /* synthetic */ Constructor zza() throws IllegalAccessException, InvocationTargetException {
        int i2 = zzagk.zza;
        if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
            return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(zzago.class).getConstructor(Integer.TYPE);
        }
        return null;
    }
}
