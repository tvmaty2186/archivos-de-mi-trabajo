package com.google.ads.interactivemedia.v3.internal;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzhg implements zzhj {

    @Nullable
    private static zzhg zzb;
    private final Context zzc;
    private final zzof zzd;
    private final zzom zze;
    private final zzoo zzf;
    private final zzip zzg;
    private final zznf zzh;
    private final Executor zzi;
    private final zzol zzj;
    private final zzje zzl;

    @Nullable
    private final zziw zzm;
    private volatile boolean zzo;
    private volatile boolean zzp;
    private final int zzq;
    volatile long zza = 0;
    private final Object zzn = new Object();
    private final CountDownLatch zzk = new CountDownLatch(1);

    public zzhg(@NonNull Context context, @NonNull zznf zznfVar, @NonNull zzof zzofVar, @NonNull zzom zzomVar, @NonNull zzoo zzooVar, @NonNull zzip zzipVar, @NonNull Executor executor, @NonNull zzna zznaVar, int i2, @Nullable zzje zzjeVar, @Nullable zziw zziwVar, @Nullable zzin zzinVar) {
        this.zzp = false;
        this.zzc = context;
        this.zzh = zznfVar;
        this.zzd = zzofVar;
        this.zze = zzomVar;
        this.zzf = zzooVar;
        this.zzg = zzipVar;
        this.zzi = executor;
        this.zzq = i2;
        this.zzl = zzjeVar;
        this.zzm = zziwVar;
        this.zzp = false;
        this.zzj = new zzhe(this, zznaVar);
    }

    @Deprecated
    public static synchronized zzhg zza(@NonNull String str, @NonNull Context context, @NonNull Executor executor, boolean z, boolean z2) {
        zzng zzngVarZzh;
        zzngVarZzh = zznh.zzh();
        zzngVarZzh.zza(str);
        zzngVarZzh.zzb(z);
        return zzt(context, executor, zzngVarZzh.zzh(), z2);
    }

    @Deprecated
    public static synchronized zzhg zzb(@NonNull String str, @NonNull Context context, boolean z, boolean z2) {
        return zza(str, context, Executors.newCachedThreadPool(), z, z2);
    }

    private static synchronized zzhg zzt(@NonNull Context context, @NonNull Executor executor, zznh zznhVar, boolean z) {
        try {
            if (zzb == null) {
                zznf zznfVarZza = zznf.zza(context, executor, z);
                zzhy zzhyVarZza = ((Boolean) zzld.zzc().zzc(zzlv.zzz)).booleanValue() ? zzhy.zza(context) : null;
                zzje zzjeVarZza = ((Boolean) zzld.zzc().zzc(zzlv.zzA)).booleanValue() ? zzje.zza(context, executor) : null;
                zziw zziwVar = ((Boolean) zzld.zzc().zzc(zzlv.zzp)).booleanValue() ? new zziw() : null;
                zzin zzinVar = ((Boolean) zzld.zzc().zzc(zzlv.zzu)).booleanValue() ? new zzin() : null;
                zznt zzntVarZza = zznt.zza(context, executor, zznfVarZza, zznhVar);
                zzio zzioVar = new zzio(context);
                zzip zzipVar = new zzip(zznhVar, zzntVarZza, new zzjc(context, zzioVar), zzioVar, zzhyVarZza, zzjeVarZza, zziwVar, zzinVar);
                int iZzb = zznu.zzb(context, zznfVarZza);
                zzna zznaVar = new zzna();
                zzhg zzhgVar = new zzhg(context, zznfVarZza, new zzof(context, iZzb), new zzom(context, iZzb, new zzhd(zznfVarZza), ((Boolean) zzld.zzc().zzc(zzlv.zzb)).booleanValue()), new zzoo(context, zzipVar, zznfVarZza, zznaVar, false), zzipVar, executor, zznaVar, iZzb, zzjeVarZza, zziwVar, zzinVar);
                zzb = zzhgVar;
                zzhgVar.zzd();
                zzb.zzn();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzb;
    }

    private final void zzu() {
        zzje zzjeVar = this.zzl;
        if (zzjeVar != null) {
            zzjeVar.zzb();
        }
    }

    private final zzoe zzv(int i2) {
        if (zznu.zza(this.zzq)) {
            return ((Boolean) zzld.zzc().zzc(zzlv.zza)).booleanValue() ? this.zze.zzc(1) : this.zzd.zzb(1);
        }
        return null;
    }

    public final synchronized boolean zzc() {
        return this.zzp;
    }

    public final synchronized void zzd() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        zzoe zzoeVarZzv = zzv(1);
        if (zzoeVarZzv == null) {
            this.zzh.zzb(4013, System.currentTimeMillis() - jCurrentTimeMillis);
        } else if (this.zzf.zza(zzoeVarZzv)) {
            this.zzp = true;
            this.zzk.countDown();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzhj
    public final boolean zze() {
        return zzc();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzhj
    public final boolean zzf() {
        try {
            this.zzk.await();
        } catch (InterruptedException unused) {
        }
        return zzc();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzhj
    public final void zzg(@Nullable MotionEvent motionEvent) {
        zzni zzniVarZzb = this.zzf.zzb();
        if (zzniVarZzb != null) {
            try {
                zzniVarZzb.zzd(null, motionEvent);
            } catch (zzon e) {
                this.zzh.zzc(e.zza(), -1L, e);
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzhj
    public final void zzh(int i2, int i3, int i4) {
        DisplayMetrics displayMetrics;
        if (!((Boolean) zzld.zzc().zzc(zzlv.zzF)).booleanValue() || (displayMetrics = this.zzc.getResources().getDisplayMetrics()) == null) {
            return;
        }
        float f = i2;
        float f2 = displayMetrics.density;
        float f3 = i3;
        MotionEvent motionEventObtain = MotionEvent.obtain(0L, 0L, 0, f * f2, f3 * f2, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        zzg(motionEventObtain);
        motionEventObtain.recycle();
        float f4 = displayMetrics.density;
        MotionEvent motionEventObtain2 = MotionEvent.obtain(0L, 0L, 2, f * f4, f3 * f4, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        zzg(motionEventObtain2);
        motionEventObtain2.recycle();
        float f5 = displayMetrics.density;
        MotionEvent motionEventObtain3 = MotionEvent.obtain(0L, i4, 1, f * f5, f3 * f5, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        zzg(motionEventObtain3);
        motionEventObtain3.recycle();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzhj
    public final String zzi(Context context, String str, @Nullable View view, @Nullable Activity activity) {
        zzu();
        if (((Boolean) zzld.zzc().zzc(zzlv.zzp)).booleanValue()) {
            this.zzm.zzc();
        }
        zzn();
        zzni zzniVarZzb = this.zzf.zzb();
        if (zzniVarZzb == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZzc = zzniVarZzb.zzc(context, null, str, view, activity);
        this.zzh.zzd(5000, System.currentTimeMillis() - jCurrentTimeMillis, strZzc, null);
        return strZzc;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzhj
    public final void zzj(@Nullable View view) {
        this.zzg.zza(view);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzhj
    public final String zzk(Context context, @Nullable View view, @Nullable Activity activity) {
        zzu();
        if (((Boolean) zzld.zzc().zzc(zzlv.zzp)).booleanValue()) {
            this.zzm.zzb(context, view);
        }
        zzn();
        zzni zzniVarZzb = this.zzf.zzb();
        if (zzniVarZzb == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZzb = zzniVarZzb.zzb(context, null, view, activity);
        this.zzh.zzd(5002, System.currentTimeMillis() - jCurrentTimeMillis, strZzb, null);
        return strZzb;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzhj
    public final String zzl(Context context) {
        zzu();
        if (((Boolean) zzld.zzc().zzc(zzlv.zzp)).booleanValue()) {
            this.zzm.zza();
        }
        zzn();
        zzni zzniVarZzb = this.zzf.zzb();
        if (zzniVarZzb == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZza = zzniVarZzb.zza(context, null);
        this.zzh.zzd(5001, System.currentTimeMillis() - jCurrentTimeMillis, strZza, null);
        return strZza;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzhj
    public final String zzm(Context context, byte[] bArr) {
        throw null;
    }

    public final void zzn() {
        if (this.zzo) {
            return;
        }
        synchronized (this.zzn) {
            try {
                if (!this.zzo) {
                    if ((System.currentTimeMillis() / 1000) - this.zza < 3600) {
                        return;
                    }
                    zzoe zzoeVarZzc = this.zzf.zzc();
                    if ((zzoeVarZzc == null || zzoeVarZzc.zze(3600L)) && zznu.zza(this.zzq)) {
                        this.zzi.execute(new zzhf(this));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d5 A[Catch: all -> 0x009d, zzadd -> 0x00a0, TryCatch #0 {zzadd -> 0x00a0, blocks: (B:6:0x0021, B:8:0x0032, B:12:0x0038, B:13:0x0044, B:15:0x0052, B:17:0x0060, B:20:0x006d, B:32:0x00a3, B:36:0x00bc, B:42:0x00d5, B:43:0x00e2, B:45:0x00e8, B:47:0x00f0, B:48:0x00f2, B:39:0x00c6, B:40:0x00cd, B:23:0x0074, B:25:0x008a, B:49:0x00fc, B:50:0x0109, B:51:0x0116), top: B:58:0x0021, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fc A[Catch: all -> 0x009d, zzadd -> 0x00a0, TryCatch #0 {zzadd -> 0x00a0, blocks: (B:6:0x0021, B:8:0x0032, B:12:0x0038, B:13:0x0044, B:15:0x0052, B:17:0x0060, B:20:0x006d, B:32:0x00a3, B:36:0x00bc, B:42:0x00d5, B:43:0x00e2, B:45:0x00e8, B:47:0x00f0, B:48:0x00f2, B:39:0x00c6, B:40:0x00cd, B:23:0x0074, B:25:0x008a, B:49:0x00fc, B:50:0x0109, B:51:0x0116), top: B:58:0x0021, outer: #2 }] */
    public final /* synthetic */ void zzo() {
        String str;
        String strZzb;
        int length;
        boolean zZza;
        long jCurrentTimeMillis = System.currentTimeMillis();
        zzoe zzoeVarZzv = zzv(1);
        if (zzoeVarZzv != null) {
            String strZza = zzoeVarZzv.zza().zza();
            strZzb = zzoeVarZzv.zza().zzb();
            str = strZza;
        } else {
            str = null;
            strZzb = null;
        }
        try {
            try {
                Context context = this.zzc;
                int i2 = this.zzq;
                zznf zznfVar = this.zzh;
                zzoj zzojVarZza = zzno.zza(context, 1, i2, str, strZzb, "1", zznfVar);
                byte[] bArr = zzojVarZza.zzb;
                if (bArr == null || (length = bArr.length) == 0) {
                    zznfVar.zzb(5009, System.currentTimeMillis() - jCurrentTimeMillis);
                } else {
                    try {
                        zzko zzkoVarZzd = zzko.zzd(zzabt.zzn(bArr, 0, length), zzace.zza());
                        if (zzkoVarZzd.zza().zza().isEmpty() || zzkoVarZzd.zza().zzb().isEmpty() || zzkoVarZzd.zzc().zzq().length == 0) {
                            this.zzh.zzb(5010, System.currentTimeMillis() - jCurrentTimeMillis);
                        } else {
                            zzoe zzoeVarZzv2 = zzv(1);
                            if (zzoeVarZzv2 != null) {
                                zzkq zzkqVarZza = zzoeVarZzv2.zza();
                                if (zzkoVarZzd.zza().zza().equals(zzkqVarZza.zza()) && zzkoVarZzd.zza().zzb().equals(zzkqVarZza.zzb())) {
                                    this.zzh.zzb(5010, System.currentTimeMillis() - jCurrentTimeMillis);
                                }
                            }
                            zzol zzolVar = this.zzj;
                            int i3 = zzojVarZza.zzc;
                            if (!((Boolean) zzld.zzc().zzc(zzlv.zza)).booleanValue()) {
                                zZza = this.zzd.zza(zzkoVarZzd, zzolVar);
                            } else if (i3 == 3) {
                                zZza = this.zze.zzb(zzkoVarZzd);
                            } else if (i3 == 4) {
                                zZza = this.zze.zza(zzkoVarZzd, zzolVar);
                            } else {
                                this.zzh.zzb(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                            }
                            if (zZza) {
                                zzoe zzoeVarZzv3 = zzv(1);
                                if (zzoeVarZzv3 != null) {
                                    if (this.zzf.zza(zzoeVarZzv3)) {
                                        this.zzp = true;
                                    }
                                    this.zza = System.currentTimeMillis() / 1000;
                                }
                            } else {
                                this.zzh.zzb(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                            }
                        }
                    } catch (NullPointerException unused) {
                        this.zzh.zzb(2030, System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                }
            } catch (zzadd e) {
                this.zzh.zzc(4002, System.currentTimeMillis() - jCurrentTimeMillis, e);
            }
        } finally {
            this.zzk.countDown();
        }
    }

    public final /* synthetic */ zznf zzp() {
        return this.zzh;
    }

    public final /* synthetic */ Object zzq() {
        return this.zzn;
    }

    public final /* synthetic */ boolean zzr() {
        return this.zzo;
    }

    public final /* synthetic */ void zzs(boolean z) {
        this.zzo = z;
    }
}
