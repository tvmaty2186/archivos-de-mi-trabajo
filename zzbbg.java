package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbbg implements zzbbj {

    @Nullable
    private static zzbbg zzb;
    private final Context zzc;
    private final zzgbi zzd;
    private final zzgbp zze;
    private final zzgbr zzf;
    private final zzbcl zzg;
    private final zzfzx zzh;
    private final Executor zzi;
    private final zzbet zzj;
    private final zzgbo zzk;
    private final zzbda zzm;

    @Nullable
    private final zzbcs zzn;

    @Nullable
    private final zzbcj zzo;
    private volatile boolean zzq;
    private volatile boolean zzr;
    volatile long zza = 0;
    private final Object zzp = new Object();
    private final CountDownLatch zzl = new CountDownLatch(1);

    public zzbbg(@NonNull Context context, @NonNull zzfzx zzfzxVar, @NonNull zzgbi zzgbiVar, @NonNull zzgbp zzgbpVar, @NonNull zzgbr zzgbrVar, @NonNull zzbcl zzbclVar, @NonNull Executor executor, @NonNull zzfzs zzfzsVar, zzbet zzbetVar, @Nullable zzbda zzbdaVar, @Nullable zzbcs zzbcsVar, @Nullable zzbcj zzbcjVar) {
        this.zzr = false;
        this.zzc = context;
        this.zzh = zzfzxVar;
        this.zzd = zzgbiVar;
        this.zze = zzgbpVar;
        this.zzf = zzgbrVar;
        this.zzg = zzbclVar;
        this.zzi = executor;
        this.zzj = zzbetVar;
        this.zzm = zzbdaVar;
        this.zzn = zzbcsVar;
        this.zzo = zzbcjVar;
        this.zzr = false;
        this.zzk = new zzbbe(this, zzfzsVar);
    }

    public static synchronized zzbbg zza(@NonNull Context context, @NonNull zzaxl zzaxlVar, boolean z) {
        zzfzy zzfzyVarZzh;
        zzfzyVarZzh = zzfzz.zzh();
        zzfzyVarZzh.zza(zzaxlVar.zza());
        zzfzyVarZzh.zzb(zzaxlVar.zzb());
        return zzs(context, Executors.newCachedThreadPool(), zzfzyVarZzh.zzh(), z);
    }

    private static synchronized zzbbg zzs(@NonNull Context context, @NonNull Executor executor, zzfzz zzfzzVar, boolean z) {
        try {
            if (zzb == null) {
                zzfzx zzfzxVarZza = zzfzx.zza(context, executor, z);
                zzbbu zzbbuVarZza = zzbbu.zza(context);
                zzbda zzbdaVarZza = zzbda.zza(context, executor);
                zzbcs zzbcsVar = new zzbcs();
                zzbcj zzbcjVar = new zzbcj();
                zzgan zzganVarZza = zzgan.zza(context, executor, zzfzxVarZza, zzfzzVar);
                zzbck zzbckVar = new zzbck(context);
                zzbcl zzbclVar = new zzbcl(zzfzzVar, zzganVarZza, new zzbcy(context, zzbckVar), zzbckVar, zzbbuVarZza, zzbdaVarZza, zzbcsVar, zzbcjVar);
                zzbet zzbetVarZzb = zzgav.zzb(context, zzfzxVarZza);
                zzfzs zzfzsVar = new zzfzs();
                zzbbg zzbbgVar = new zzbbg(context, zzfzxVarZza, new zzgbi(context, zzbetVarZzb), new zzgbp(context, zzbetVarZzb, new zzbbd(zzfzxVarZza), ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdt)).booleanValue()), new zzgbr(context, zzbclVar, zzfzxVarZza, zzfzsVar, false), zzbclVar, executor, zzfzsVar, zzbetVarZzb, zzbdaVarZza, zzbcsVar, zzbcjVar);
                zzb = zzbbgVar;
                zzbbgVar.zzc();
                zzb.zzm();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzb;
    }

    private final zzgbh zzt(int i2) {
        if (zzgav.zza(this.zzj)) {
            return ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdr)).booleanValue() ? this.zze.zzc(1) : this.zzd.zzb(1);
        }
        return null;
    }

    public final synchronized boolean zzb() {
        return this.zzr;
    }

    public final synchronized void zzc() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        zzgbh zzgbhVarZzt = zzt(1);
        if (zzgbhVarZzt == null) {
            this.zzh.zzb(4013, System.currentTimeMillis() - jCurrentTimeMillis);
        } else if (this.zzf.zza(zzgbhVarZzt)) {
            this.zzr = true;
            this.zzl.countDown();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final void zzd(@Nullable MotionEvent motionEvent) {
        zzgaa zzgaaVarZzb = this.zzf.zzb();
        if (zzgaaVarZzb != null) {
            try {
                zzgaaVarZzb.zzd(null, motionEvent);
            } catch (zzgbq e) {
                this.zzh.zzc(e.zza(), -1L, e);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final void zze(int i2, int i3, int i4) {
        DisplayMetrics displayMetrics;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznQ)).booleanValue() || (displayMetrics = this.zzc.getResources().getDisplayMetrics()) == null) {
            return;
        }
        float f = i2;
        float f2 = displayMetrics.density;
        float f3 = i3;
        MotionEvent motionEventObtain = MotionEvent.obtain(0L, 0L, 0, f * f2, f3 * f2, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        zzd(motionEventObtain);
        motionEventObtain.recycle();
        float f4 = displayMetrics.density;
        MotionEvent motionEventObtain2 = MotionEvent.obtain(0L, 0L, 2, f * f4, f3 * f4, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        zzd(motionEventObtain2);
        motionEventObtain2.recycle();
        float f5 = displayMetrics.density;
        MotionEvent motionEventObtain3 = MotionEvent.obtain(0L, i4, 1, f * f5, f3 * f5, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        zzd(motionEventObtain3);
        motionEventObtain3.recycle();
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzf(Context context, String str, @Nullable View view, @Nullable Activity activity) {
        this.zzm.zzb();
        this.zzn.zzc();
        zzm();
        zzgaa zzgaaVarZzb = this.zzf.zzb();
        if (zzgaaVarZzb == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZzc = zzgaaVarZzb.zzc(context, null, str, view, activity);
        this.zzh.zzd(5000, System.currentTimeMillis() - jCurrentTimeMillis, strZzc, null);
        return strZzc;
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzg(Context context, @Nullable String str, @Nullable View view) {
        return zzf(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final void zzh(@Nullable View view) {
        this.zzg.zza(view);
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final void zzi(StackTraceElement[] stackTraceElementArr) {
        this.zzo.zza(Arrays.asList(stackTraceElementArr));
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzj(Context context, @Nullable View view, @Nullable Activity activity) {
        this.zzm.zzb();
        this.zzn.zzb(context, view);
        zzm();
        zzgaa zzgaaVarZzb = this.zzf.zzb();
        if (zzgaaVarZzb == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZzb = zzgaaVarZzb.zzb(context, null, view, activity);
        this.zzh.zzd(5002, System.currentTimeMillis() - jCurrentTimeMillis, strZzb, null);
        return strZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzk(Context context) {
        return "19";
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzl(Context context) {
        this.zzm.zzb();
        this.zzn.zza();
        zzm();
        zzgaa zzgaaVarZzb = this.zzf.zzb();
        if (zzgaaVarZzb == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZza = zzgaaVarZzb.zza(context, null);
        this.zzh.zzd(5001, System.currentTimeMillis() - jCurrentTimeMillis, strZza, null);
        return strZza;
    }

    public final void zzm() {
        if (this.zzq) {
            return;
        }
        synchronized (this.zzp) {
            try {
                if (!this.zzq) {
                    if ((System.currentTimeMillis() / 1000) - this.zza < 3600) {
                        return;
                    }
                    zzgbh zzgbhVarZzc = this.zzf.zzc();
                    if ((zzgbhVarZzc == null || zzgbhVarZzc.zze(3600L)) && zzgav.zza(this.zzj)) {
                        this.zzi.execute(new zzbbf(this));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00d7 A[Catch: all -> 0x009f, zzihu -> 0x00a2, TryCatch #0 {zzihu -> 0x00a2, blocks: (B:6:0x0021, B:8:0x0032, B:12:0x0038, B:13:0x0044, B:15:0x0052, B:17:0x0060, B:20:0x006d, B:34:0x00a5, B:38:0x00be, B:44:0x00d7, B:45:0x00e4, B:47:0x00ea, B:49:0x00f2, B:50:0x00f4, B:41:0x00c8, B:42:0x00cf, B:23:0x0074, B:25:0x007a, B:27:0x008c, B:51:0x00fe, B:52:0x010b, B:53:0x0118), top: B:60:0x0021, outer: #2 }] */
    public final /* synthetic */ void zzn() {
        String str;
        String strZzb;
        int length;
        zzgbh zzgbhVarZzt;
        zzbfc zzbfcVarZza;
        boolean zZza;
        long jCurrentTimeMillis = System.currentTimeMillis();
        zzgbh zzgbhVarZzt2 = zzt(1);
        if (zzgbhVarZzt2 != null) {
            String strZza = zzgbhVarZzt2.zza().zza();
            strZzb = zzgbhVarZzt2.zza().zzb();
            str = strZza;
        } else {
            str = null;
            strZzb = null;
        }
        try {
            try {
                Context context = this.zzc;
                zzbet zzbetVar = this.zzj;
                zzfzx zzfzxVar = this.zzh;
                zzgbm zzgbmVarZza = zzgag.zza(context, 1, zzbetVar, str, strZzb, "1", zzfzxVar);
                byte[] bArr = zzgbmVarZza.zzb;
                if (bArr == null || (length = bArr.length) == 0) {
                    zzfzxVar.zzb(5009, System.currentTimeMillis() - jCurrentTimeMillis);
                } else {
                    try {
                        zzbev zzbevVarZzd = zzbev.zzd(zzifx.zzt(bArr, 0, length), zzigm.zzb());
                        if (zzbevVarZzd.zza().zza().isEmpty() || zzbevVarZzd.zza().zzb().isEmpty() || zzbevVarZzd.zzc().zzA().length == 0 || ((zzgbhVarZzt = zzt(1)) != null && (zzbfcVarZza = zzgbhVarZzt.zza()) != null && zzbevVarZzd.zza().zza().equals(zzbfcVarZza.zza()) && zzbevVarZzd.zza().zzb().equals(zzbfcVarZza.zzb()))) {
                            this.zzh.zzb(5010, System.currentTimeMillis() - jCurrentTimeMillis);
                        } else {
                            zzgbo zzgboVar = this.zzk;
                            int i2 = zzgbmVarZza.zzc;
                            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdr)).booleanValue()) {
                                zZza = this.zzd.zza(zzbevVarZzd, zzgboVar);
                            } else if (i2 == 3) {
                                zZza = this.zze.zzb(zzbevVarZzd);
                            } else if (i2 == 4) {
                                zZza = this.zze.zza(zzbevVarZzd, zzgboVar);
                            } else {
                                this.zzh.zzb(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                            }
                            if (zZza) {
                                zzgbh zzgbhVarZzt3 = zzt(1);
                                if (zzgbhVarZzt3 != null) {
                                    if (this.zzf.zza(zzgbhVarZzt3)) {
                                        this.zzr = true;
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
            } catch (zzihu e) {
                this.zzh.zzc(4002, System.currentTimeMillis() - jCurrentTimeMillis, e);
            }
        } finally {
            this.zzl.countDown();
        }
    }

    public final /* synthetic */ zzfzx zzo() {
        return this.zzh;
    }

    public final /* synthetic */ Object zzp() {
        return this.zzp;
    }

    public final /* synthetic */ boolean zzq() {
        return this.zzq;
    }

    public final /* synthetic */ void zzr(boolean z) {
        this.zzq = z;
    }
}
