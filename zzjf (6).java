package com.google.ads.interactivemedia.v3.internal;

import android.app.Activity;
import android.view.View;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzjf extends zzkj {
    private final Activity zzh;
    private final View zzi;

    public zzjf(zziv zzivVar, String str, String str2, zzad zzadVar, int i2, int i3, View view, Activity activity) {
        super(zzivVar, "YJMz4lZ/SFOXN6kW19UKnvAqcLtndNv4f6er9d24/5MuXcrsMTIC+9Jfbhpe2HMW", "6iuDHA2XEqaGCIdpenyLvoYWzHjKpoW5EjYN40bz5Cs=", zzadVar, i2, 62);
        this.zzi = view;
        this.zzh = activity;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkj
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        View view = this.zzi;
        if (view == null) {
            return;
        }
        Boolean bool = (Boolean) zzld.zzc().zzc(zzlv.zzm);
        boolean zBooleanValue = bool.booleanValue();
        Object[] objArr = (Object[]) this.zze.invoke(null, view, this.zzh, bool);
        zzad zzadVar = this.zzd;
        synchronized (zzadVar) {
            try {
                zzadVar.zzP(((Long) objArr[0]).longValue());
                zzadVar.zzQ(((Long) objArr[1]).longValue());
                if (zBooleanValue) {
                    zzadVar.zzR((String) objArr[2]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
