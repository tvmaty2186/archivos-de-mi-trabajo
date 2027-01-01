package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.l2c;
import java.lang.reflect.Constructor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzagj {
    private final zzagi zza;
    private final AtomicBoolean zzb = new AtomicBoolean(false);

    public zzagj(zzagi zzagiVar) {
        this.zza = zzagiVar;
    }

    @Nullable
    public final zzago zza(Object... objArr) {
        Constructor constructorZza;
        AtomicBoolean atomicBoolean = this.zzb;
        synchronized (atomicBoolean) {
            try {
                if (!atomicBoolean.get()) {
                    try {
                        constructorZza = this.zza.zza();
                    } catch (ClassNotFoundException unused) {
                        this.zzb.set(true);
                        constructorZza = null;
                    } catch (Exception e) {
                        throw new RuntimeException("Error instantiating extension", e);
                    }
                }
                constructorZza = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (constructorZza == null) {
            return null;
        }
        try {
            return (zzago) constructorZza.newInstance(objArr);
        } catch (Exception e2) {
            l2c.q("Unexpected error creating extractor", e2);
            return null;
        }
    }
}
