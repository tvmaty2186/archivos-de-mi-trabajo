package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzjt extends zzkj {
    private final zzin zzh;

    public zzjt(zziv zzivVar, String str, String str2, zzad zzadVar, int i2, int i3, zzin zzinVar) {
        super(zzivVar, "sl6J6ogR1CQFBNHXqYqYlsoHhQEQ3GzqykotbgjuxxtAslvwVDD28XhO/FGDcWNY", "etPaLFHhmzrmC9guV7/txSJ19uqkwWx/gSnrE4vBCvs=", zzadVar, i2, 94);
        this.zzh = zzinVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkj
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        int iIntValue = ((Integer) this.zze.invoke(null, this.zzh.zza())).intValue();
        zzad zzadVar = this.zzd;
        synchronized (zzadVar) {
            zzadVar.zzae(zzap.zza(iIntValue));
        }
    }
}
