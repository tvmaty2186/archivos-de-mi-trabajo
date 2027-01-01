package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbdw extends zzbee {
    private final StackTraceElement[] zzh;

    public zzbdw(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, int i2, int i3, StackTraceElement[] stackTraceElementArr) {
        super(zzbcrVar, "GZf/veAWBQM0/jbyrn8H67cJiuqpXpAd+9T53BBfmWzP5T3uqttu9ou0WokFZSq8", "O4B/kAjR/YQMOddpgzIrgUcoaK62iIn/Qlm3PN6Mw/o=", zzayjVar, i2, 45);
        this.zzh = stackTraceElementArr;
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        StackTraceElement[] stackTraceElementArr = this.zzh;
        if (stackTraceElementArr != null) {
            zzbci zzbciVar = new zzbci((String) this.zze.invoke(null, stackTraceElementArr));
            zzayj zzayjVar = this.zzd;
            synchronized (zzayjVar) {
                try {
                    zzayjVar.zzC(zzbciVar.zza.longValue());
                    if (zzbciVar.zzb.booleanValue()) {
                        zzayjVar.zzK(zzbciVar.zzc.booleanValue() ? zzazv.ENUM_FALSE : zzazv.ENUM_TRUE);
                    } else {
                        zzayjVar.zzK(zzazv.ENUM_FAILURE);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
