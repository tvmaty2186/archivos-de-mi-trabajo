package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzjp extends zzkj {
    private final zziw zzh;

    public zzjp(zziv zzivVar, String str, String str2, zzad zzadVar, int i2, int i3, zziw zziwVar) {
        super(zzivVar, "OKoG374XK3cB1cjYFPuO/Bg6vy6AufzuCyu4QCURxkWhJwL4+NqQjs8XziSHB+CQ", "PjHrXBXcXoGkJe75zH8RZ0khapXmOV4o2gX+YgkGdus=", zzadVar, i2, 85);
        this.zzh = zziwVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkj
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        Method method = this.zze;
        zziw zziwVar = this.zzh;
        long[] jArr = (long[]) method.invoke(null, Long.valueOf(zziwVar.zzf()), Long.valueOf(zziwVar.zzg()), Long.valueOf(zziwVar.zzi()), Long.valueOf(zziwVar.zzh()));
        zzad zzadVar = this.zzd;
        synchronized (zzadVar) {
            zzadVar.zzV(jArr[0]);
            zzadVar.zzW(jArr[1]);
        }
    }
}
