package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import defpackage.cz1;
import defpackage.dz1;
import defpackage.vy1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbks {

    @Nullable
    private dz1 zza;

    @Nullable
    private vy1 zzb;

    @Nullable
    private cz1 zzc;

    @Nullable
    private zzbkr zzd;

    public static boolean zza(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            if (listQueryIntentActivities != null && resolveInfoResolveActivity != null) {
                for (int i2 = 0; i2 < listQueryIntentActivities.size(); i2++) {
                    if (resolveInfoResolveActivity.activityInfo.name.equals(listQueryIntentActivities.get(i2).activityInfo.name)) {
                        return resolveInfoResolveActivity.activityInfo.packageName.equals(zzipv.zza(context));
                    }
                }
            }
        }
        return false;
    }

    public final void zzb(Activity activity) {
        cz1 cz1Var = this.zzc;
        if (cz1Var == null) {
            return;
        }
        activity.unbindService(cz1Var);
        this.zzb = null;
        this.zza = null;
        this.zzc = null;
    }

    @Nullable
    public final dz1 zzc() {
        vy1 vy1Var = this.zzb;
        if (vy1Var == null) {
            this.zza = null;
        } else if (this.zza == null) {
            this.zza = vy1Var.c(null);
        }
        return this.zza;
    }

    public final void zzd(zzbkr zzbkrVar) {
        this.zzd = zzbkrVar;
    }

    public final void zze(Activity activity) {
        String strZza;
        if (this.zzb == null && (strZza = zzipv.zza(activity)) != null) {
            zzipw zzipwVar = new zzipw(this);
            this.zzc = zzipwVar;
            vy1.a(activity, strZza, zzipwVar);
        }
    }

    public final void zzf(vy1 vy1Var) {
        this.zzb = vy1Var;
        vy1Var.getClass();
        try {
            vy1Var.a.warmup(0L);
        } catch (RemoteException unused) {
        }
        zzbkr zzbkrVar = this.zzd;
        if (zzbkrVar != null) {
            zzbkrVar.zza();
        }
    }

    public final void zzg() {
        this.zzb = null;
        this.zza = null;
    }
}
