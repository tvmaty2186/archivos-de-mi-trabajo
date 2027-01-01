package com.google.ads.interactivemedia.v3.internal;

import defpackage.k5c;
import java.io.IOException;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
abstract class zzyt {
    final String zzg;
    final Field zzh;
    final String zzi;

    public zzyt(String str, Field field) {
        this.zzg = str;
        this.zzh = field;
        this.zzi = field.getName();
    }

    public static /* synthetic */ String zzd(byte b, String str, zzabb zzabbVar, String str2, String str3) {
        String strZzq = zzabbVar.zzq();
        StringBuilder sb = new StringBuilder(strZzq.length() + k5c.d(b, str));
        sb.append(str2);
        sb.append(str);
        sb.append(str3);
        sb.append(strZzq);
        return sb.toString();
    }

    public abstract void zza(zzabd zzabdVar, Object obj) throws IllegalAccessException, IOException;

    public abstract void zzb(zzabb zzabbVar, int i2, Object[] objArr) throws IOException, zzvg;

    public abstract void zzc(zzabb zzabbVar, Object obj) throws IllegalAccessException, IOException;
}
