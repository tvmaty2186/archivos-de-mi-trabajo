package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.cz1;
import defpackage.dz1;
import defpackage.vy1;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbkq extends cz1 {
    public static final /* synthetic */ int zza = 0;
    private final AtomicBoolean zzb = new AtomicBoolean(false);

    @Nullable
    private Context zzc;

    @Nullable
    private zzeaw zzd;

    @Nullable
    private dz1 zze;

    @Nullable
    private vy1 zzf;

    private final void zzf(@Nullable Context context) {
        String strB;
        if (this.zzf != null || context == null || (strB = vy1.b(context, null, false)) == null || strB.equals(context.getPackageName())) {
            return;
        }
        vy1.a(context, strB, this);
    }

    @Override // defpackage.cz1
    public final void onCustomTabsServiceConnected(@NonNull ComponentName componentName, @NonNull vy1 vy1Var) {
        this.zzf = vy1Var;
        vy1Var.getClass();
        try {
            vy1Var.a.warmup(0L);
        } catch (RemoteException unused) {
        }
        this.zze = vy1Var.c(new zzbkn(this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.zzf = null;
        this.zze = null;
    }

    public final void zza(Context context, zzeaw zzeawVar) {
        if (this.zzb.getAndSet(true)) {
            return;
        }
        this.zzc = context;
        this.zzd = zzeawVar;
        zzf(context);
    }

    @Nullable
    public final dz1 zzb() {
        if (this.zze == null) {
            zzcgv.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbkp
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzd();
                }
            });
        }
        return this.zze;
    }

    public final void zzc(final int i2) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfO)).booleanValue() || this.zzd == null) {
            return;
        }
        zzcgv.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbko
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zze(i2);
            }
        });
    }

    public final /* synthetic */ void zzd() {
        zzf(this.zzc);
    }

    public final /* synthetic */ void zze(int i2) {
        zzeaw zzeawVar = this.zzd;
        if (zzeawVar != null) {
            zzeav zzeavVarZza = zzeawVar.zza();
            zzeavVarZza.zzc(HandleInvocationsFromAdViewer.KEY_ACTION, "cct_nav");
            zzeavVarZza.zzc("cct_navs", String.valueOf(i2));
            zzeavVarZza.zzd();
        }
    }
}
