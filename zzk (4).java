package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzaxk;
import com.google.android.gms.internal.ads.zzaxl;
import com.google.android.gms.internal.ads.zzbbc;
import com.google.android.gms.internal.ads.zzbbg;
import com.google.android.gms.internal.ads.zzbbj;
import com.google.android.gms.internal.ads.zzbbn;
import com.google.android.gms.internal.ads.zzbjr;
import com.google.android.gms.internal.ads.zzcgv;
import com.google.android.gms.internal.ads.zzfzx;
import com.google.android.gms.internal.ads.zzgav;
import com.google.android.gms.internal.ads.zzgbp;
import com.google.android.gms.internal.ads.zzheh;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzk implements Runnable, zzbbj {
    private static final long zzc = System.currentTimeMillis();
    protected boolean zza;
    private final boolean zzg;
    private final boolean zzh;
    private final Executor zzi;
    private final zzfzx zzj;
    private Context zzk;
    private final Context zzl;
    private VersionInfoParcel zzm;
    private final VersionInfoParcel zzn;
    private final boolean zzo;
    private int zzp;
    private final List zzd = new Vector();
    private final AtomicReference zze = new AtomicReference();
    private final AtomicReference zzf = new AtomicReference();
    final CountDownLatch zzb = new CountDownLatch(1);

    public zzk(Context context, VersionInfoParcel versionInfoParcel) {
        this.zzk = context;
        this.zzl = context;
        this.zzm = versionInfoParcel;
        this.zzn = versionInfoParcel;
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        this.zzi = executorServiceNewCachedThreadPool;
        boolean zBooleanValue = ((Boolean) zzba.zzc().zzd(zzbjr.zzdv)).booleanValue();
        this.zzo = zBooleanValue;
        this.zzj = zzfzx.zza(context, executorServiceNewCachedThreadPool, zBooleanValue);
        this.zzg = ((Boolean) zzba.zzc().zzd(zzbjr.zzds)).booleanValue();
        this.zzh = ((Boolean) zzba.zzc().zzd(zzbjr.zzdw)).booleanValue();
        if (((Boolean) zzba.zzc().zzd(zzbjr.zzdu)).booleanValue()) {
            this.zzp = 2;
        } else {
            this.zzp = 1;
        }
        if (!((Boolean) zzba.zzc().zzd(zzbjr.zzeD)).booleanValue()) {
            this.zza = zzm();
        }
        if (((Boolean) zzba.zzc().zzd(zzbjr.zzey)).booleanValue()) {
            zzcgv.zza.execute(this);
            return;
        }
        zzay.zza();
        if (com.google.android.gms.ads.internal.util.client.zzf.zzB()) {
            zzcgv.zza.execute(this);
        } else {
            run();
        }
    }

    private final void zzq() {
        List<Object[]> list = this.zzd;
        zzbbj zzbbjVarZzs = zzs();
        if (list.isEmpty() || zzbbjVarZzs == null) {
            return;
        }
        for (Object[] objArr : list) {
            try {
                int length = objArr.length;
                if (length == 1) {
                    zzbbjVarZzs.zzd((MotionEvent) objArr[0]);
                } else if (length == 3) {
                    zzbbjVarZzs.zze(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue());
                }
            } catch (NullPointerException unused) {
            }
        }
        this.zzd.clear();
    }

    private final void zzr(boolean z) {
        String str = this.zzm.afmaVersion;
        Context contextZzt = zzt(this.zzk);
        zzaxk zzaxkVarZze = zzaxl.zze();
        zzaxkVarZze.zzb(z);
        zzaxkVarZze.zza(str);
        this.zze.set(zzbbn.zzt(contextZzt, (zzaxl) zzaxkVarZze.zzbu()));
    }

    @Nullable
    private final zzbbj zzs() {
        return zzp() == 2 ? (zzbbj) this.zzf.get() : (zzbbj) this.zze.get();
    }

    private static final Context zzt(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext == null ? context : applicationContext;
    }

    private static final zzbbg zzu(Context context, VersionInfoParcel versionInfoParcel, boolean z, boolean z2) {
        zzaxk zzaxkVarZze = zzaxl.zze();
        zzaxkVarZze.zzb(z);
        zzaxkVarZze.zza(versionInfoParcel.afmaVersion);
        return zzbbg.zza(zzt(context), (zzaxl) zzaxkVarZze.zzbu(), z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (((Boolean) zzba.zzc().zzd(zzbjr.zzeD)).booleanValue()) {
                this.zza = zzm();
            }
            boolean z = this.zzm.isClientJar;
            final boolean z2 = false;
            if (!((Boolean) zzba.zzc().zzd(zzbjr.zzbQ)).booleanValue() && z) {
                z2 = true;
            }
            if (zzp() == 1) {
                zzr(z2);
                if (this.zzp == 2) {
                    this.zzi.execute(new Runnable() { // from class: com.google.android.gms.ads.internal.zzi
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.zza.zzn(z2);
                        }
                    });
                }
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    zzbbg zzbbgVarZzu = zzu(this.zzk, this.zzm, z2, this.zzo);
                    this.zzf.set(zzbbgVarZzu);
                    if (this.zzh && !zzbbgVarZzu.zzb()) {
                        this.zzp = 1;
                        zzr(z2);
                    }
                } catch (NullPointerException e) {
                    this.zzp = 1;
                    zzr(z2);
                    this.zzj.zzc(2031, System.currentTimeMillis() - jCurrentTimeMillis, e);
                }
            }
        } finally {
            this.zzb.countDown();
            this.zzk = null;
            this.zzm = null;
        }
    }

    public final boolean zza() {
        try {
            this.zzb.await();
            return true;
        } catch (InterruptedException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Interrupted during GADSignals creation.", e);
            return false;
        }
    }

    public final String zzb(Context context, byte[] bArr) {
        zzbbj zzbbjVarZzs;
        if (!zza() || (zzbbjVarZzs = zzs()) == null) {
            return "";
        }
        zzq();
        try {
            return zzbbjVarZzs.zzl(zzt(context));
        } catch (NullPointerException unused) {
            return "";
        }
    }

    public final String zzc() {
        int i2 = this.zzp;
        int i3 = i2 - 1;
        if (i2 != 0) {
            return i3 != 0 ? "2" : "1";
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final void zzd(MotionEvent motionEvent) {
        zzbbj zzbbjVarZzs = zzs();
        if (zzbbjVarZzs == null) {
            this.zzd.add(new Object[]{motionEvent});
            return;
        }
        zzq();
        try {
            zzbbjVarZzs.zzd(motionEvent);
        } catch (NullPointerException unused) {
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final void zze(int i2, int i3, int i4) {
        zzbbj zzbbjVarZzs = zzs();
        if (zzbbjVarZzs == null) {
            this.zzd.add(new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
            return;
        }
        zzq();
        try {
            zzbbjVarZzs.zze(i2, i3, i4);
        } catch (NullPointerException unused) {
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzf(Context context, String str, View view, Activity activity) {
        if (!zza()) {
            return "";
        }
        zzbbj zzbbjVarZzs = zzs();
        if (((Boolean) zzba.zzc().zzd(zzbjr.zzmu)).booleanValue()) {
            zzt.zzc();
            com.google.android.gms.ads.internal.util.zzs.zzM(view, 4, null);
        }
        if (zzbbjVarZzs == null) {
            return "";
        }
        zzq();
        try {
            return zzbbjVarZzs.zzf(zzt(context), str, view, activity);
        } catch (NullPointerException unused) {
            return "";
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzg(Context context, String str, View view) {
        return zzf(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final void zzh(View view) {
        zzbbj zzbbjVarZzs = zzs();
        if (zzbbjVarZzs != null) {
            try {
                zzbbjVarZzs.zzh(view);
            } catch (NullPointerException unused) {
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final void zzi(StackTraceElement[] stackTraceElementArr) {
        zzbbj zzbbjVarZzs;
        zzbbj zzbbjVarZzs2;
        try {
            if (((Boolean) zzba.zzc().zzd(zzbjr.zzdQ)).booleanValue()) {
                if (this.zzb.getCount() != 0 || (zzbbjVarZzs2 = zzs()) == null) {
                    return;
                }
                zzbbjVarZzs2.zzi(stackTraceElementArr);
                return;
            }
            if (!zza() || (zzbbjVarZzs = zzs()) == null) {
                return;
            }
            zzbbjVarZzs.zzi(stackTraceElementArr);
        } catch (NullPointerException unused) {
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzj(Context context, View view, Activity activity) {
        try {
            if (!((Boolean) zzba.zzc().zzd(zzbjr.zzmt)).booleanValue()) {
                zzbbj zzbbjVarZzs = zzs();
                if (((Boolean) zzba.zzc().zzd(zzbjr.zzmu)).booleanValue()) {
                    zzt.zzc();
                    com.google.android.gms.ads.internal.util.zzs.zzM(view, 2, null);
                }
                return zzbbjVarZzs != null ? zzbbjVarZzs.zzj(context, view, activity) : "";
            }
            if (!zza()) {
                return "";
            }
            zzbbj zzbbjVarZzs2 = zzs();
            if (((Boolean) zzba.zzc().zzd(zzbjr.zzmu)).booleanValue()) {
                zzt.zzc();
                com.google.android.gms.ads.internal.util.zzs.zzM(view, 2, null);
            }
            return zzbbjVarZzs2 != null ? zzbbjVarZzs2.zzj(context, view, activity) : "";
        } catch (NullPointerException unused) {
            return "";
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzk(final Context context) {
        try {
            return (String) zzheh.zzd(new Callable() { // from class: com.google.android.gms.ads.internal.zzj
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return this.zza.zzb(context, null);
                }
            }, this.zzi).get(((Integer) zzba.zzc().zzd(zzbjr.zzdJ)).intValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException unused) {
            return Integer.toString(17);
        } catch (TimeoutException unused2) {
            return zzbbc.zza(context, this.zzn.afmaVersion, zzc, true);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzl(Context context) {
        return zzb(context, null);
    }

    public final boolean zzm() {
        Context context = this.zzk;
        zzh zzhVar = new zzh(this);
        zzfzx zzfzxVar = this.zzj;
        return new zzgbp(this.zzk, zzgav.zzb(context, zzfzxVar), zzhVar, ((Boolean) zzba.zzc().zzd(zzbjr.zzdt)).booleanValue()).zzd(1);
    }

    public final /* synthetic */ void zzn(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            zzu(this.zzl, this.zzn, z, this.zzo).zzm();
        } catch (NullPointerException e) {
            this.zzj.zzc(2027, System.currentTimeMillis() - jCurrentTimeMillis, e);
        }
    }

    public final /* synthetic */ zzfzx zzo() {
        return this.zzj;
    }

    public final int zzp() {
        if (!this.zzg || this.zza) {
            return this.zzp;
        }
        return 1;
    }
}
