package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzjx extends zzkj {
    public zzjx(zziv zzivVar, String str, String str2, zzad zzadVar, int i2, int i3) {
        super(zzivVar, "8W5EiIZWvw8ca0gdEf2baMelwD0v1LgWFEv6AqIRDGIzRlZJKgzzVYcusXATxgKN", "ZXwHOojdfPkjtU4/T1kRX8Zucxdzz/LL+/XimOcPDrc=", zzadVar, i2, 3);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkj
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        Boolean bool = (Boolean) zzld.zzc().zzc(zzlv.zzv);
        bool.booleanValue();
        zzib zzibVar = new zzib((String) this.zze.invoke(null, this.zza.zzb(), bool));
        zzad zzadVar = this.zzd;
        synchronized (zzadVar) {
            zzadVar.zzc(zzibVar.zza);
            zzadVar.zzN(zzibVar.zzb);
        }
    }
}
