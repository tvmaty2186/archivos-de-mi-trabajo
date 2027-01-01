package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.view.View;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbdb extends zzbee {
    private final Activity zzh;
    private final View zzi;

    public zzbdb(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, int i2, int i3, View view, Activity activity) {
        super(zzbcrVar, "QyYMDi1LgA5BLpFAKlMkwtyQ7ImSzOvajxXj984RYUAaZnlZhFCfUXIG8OVC2W7R", "1ge5AUvIi0iL/j5B0zvENe2mm1b5DmQtOieWYx8cLeo=", zzayjVar, i2, 62);
        this.zzi = view;
        this.zzh = activity;
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        View view = this.zzi;
        if (view == null) {
            return;
        }
        Boolean bool = (Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdG);
        boolean zBooleanValue = bool.booleanValue();
        Object[] objArr = (Object[]) this.zze.invoke(null, view, this.zzh, bool);
        zzayj zzayjVar = this.zzd;
        synchronized (zzayjVar) {
            try {
                zzayjVar.zzV(((Long) objArr[0]).longValue());
                zzayjVar.zzW(((Long) objArr[1]).longValue());
                if (zBooleanValue) {
                    zzayjVar.zzX((String) objArr[2]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
