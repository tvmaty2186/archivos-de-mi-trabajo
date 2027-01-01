package com.google.ads.interactivemedia.v3.internal;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzho implements Runnable, zzhj {
    private static final long zzb = System.currentTimeMillis();
    private Context zzd;
    private final zznf zze;
    private final Executor zzf;
    private final zzk zzg;
    private final boolean zzh;
    private final AtomicReference zzc = new AtomicReference();
    final CountDownLatch zza = new CountDownLatch(1);
    private final List zzi = new ArrayList();

    public zzho(Context context, Executor executor, zzk zzkVar) {
        this.zzg = zzkVar;
        this.zzd = context;
        this.zzf = executor;
        zzlv.zza(context);
        boolean z = ((Boolean) zzld.zzc().zzc(zzlv.zzc)).booleanValue() && zzkVar.zzd();
        this.zzh = z;
        this.zze = zznf.zza(context, executor, z);
        executor.execute(this);
    }

    private final void zzo() {
        List<Object[]> list = this.zzi;
        if (list.isEmpty()) {
            return;
        }
        AtomicReference atomicReference = this.zzc;
        if (atomicReference.get() == null) {
            return;
        }
        for (Object[] objArr : list) {
            int length = objArr.length;
            if (length == 1) {
                ((zzhj) atomicReference.get()).zzg((MotionEvent) objArr[0]);
            } else if (length == 3) {
                ((zzhj) atomicReference.get()).zzh(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue());
            }
        }
        list.clear();
    }

    private final String zzp(Context context, byte[] bArr) {
        if (!zzf()) {
            return "";
        }
        zzo();
        return ((zzhj) this.zzc.get()).zzl(zzr(context));
    }

    private final boolean zzq() {
        this.zzc.set(zzhr.zzt(zzr(this.zzd), new zzhp(this.zzg)));
        return true;
    }

    private static final Context zzr(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext == null ? context : applicationContext;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                zzk zzkVar = this.zzg;
                if (zzkVar.zzn() - 1 == 2) {
                    i2 = (new zzom(this.zzd, zznu.zzb(this.zzd, this.zze), new zzhl(this), ((Boolean) zzld.zzc().zzc(zzlv.zzb)).booleanValue()).zzd(1) || !zzkVar.zza()) ? 3 : 2;
                }
                if (i2 - 1 != 2) {
                    zzq();
                    if (zzkVar.zzn() == 3) {
                        this.zzf.execute(new Runnable() { // from class: com.google.ads.interactivemedia.v3.internal.zzhm
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.zza.zzd();
                            }
                        });
                    }
                } else {
                    zzhg zzhgVarZza = zzhg.zza(zzkVar.zzb(), zzr(this.zzd), this.zzf, zzkVar.zzc(), this.zzh);
                    this.zzc.set(zzhgVarZza);
                    if (!zzhgVarZza.zzc() && zzkVar.zza()) {
                        zzq();
                    }
                }
            } catch (NullPointerException e) {
                if (this.zzg.zza()) {
                    zzq();
                }
                this.zze.zzc(2031, System.currentTimeMillis() - jCurrentTimeMillis, e);
            }
        } finally {
            this.zzd = null;
            this.zza.countDown();
        }
    }

    public final zzhj zza() {
        return (zzhj) this.zzc.get();
    }

    public final String zzb(final Context context) {
        try {
            return (String) zzts.zzd(new Callable() { // from class: com.google.ads.interactivemedia.v3.internal.zzhn
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return this.zza.zzc(context);
                }
            }, this.zzf).get(this.zzg.zzf().zza(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException unused) {
            return Integer.toString(17);
        } catch (TimeoutException unused2) {
            return zzhc.zza(context, this.zzg.zzb(), zzb, true);
        }
    }

    public final /* synthetic */ String zzc(Context context) {
        return zzp(context, null);
    }

    public final /* synthetic */ void zzd() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            zzk zzkVar = this.zzg;
            zzhg.zzb(zzkVar.zzb(), zzr(this.zzd), zzkVar.zzc(), this.zzh).zzn();
        } catch (NullPointerException e) {
            this.zze.zzc(2027, System.currentTimeMillis() - jCurrentTimeMillis, e);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzhj
    public final boolean zze() {
        if (this.zza.getCount() != 0) {
            return false;
        }
        AtomicReference atomicReference = this.zzc;
        return atomicReference.get() != null && ((zzhj) atomicReference.get()).zze();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzhj
    public final boolean zzf() {
        try {
            this.zza.await();
            AtomicReference atomicReference = this.zzc;
            return atomicReference.get() != null && ((zzhj) atomicReference.get()).zzf();
        } catch (InterruptedException unused) {
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzhj
    public final void zzg(@Nullable MotionEvent motionEvent) {
        AtomicReference atomicReference = this.zzc;
        if (atomicReference.get() == null) {
            this.zzi.add(new Object[]{motionEvent});
        } else {
            zzo();
            ((zzhj) atomicReference.get()).zzg(motionEvent);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzhj
    public final void zzh(int i2, int i3, int i4) {
        AtomicReference atomicReference = this.zzc;
        if (atomicReference.get() == null) {
            this.zzi.add(new Object[]{Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)});
        } else {
            zzo();
            ((zzhj) atomicReference.get()).zzh(i2, i3, i4);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzhj
    @Deprecated
    public final String zzi(Context context, String str, @Nullable View view, @Nullable Activity activity) {
        if (!zzf()) {
            return "";
        }
        zzo();
        return ((zzhj) this.zzc.get()).zzi(zzr(context), str, view, activity);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzhj
    public final void zzj(@Nullable View view) {
        AtomicReference atomicReference = this.zzc;
        if (atomicReference.get() != null) {
            ((zzhj) atomicReference.get()).zzj(view);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzhj
    public final String zzk(Context context, @Nullable View view, @Nullable Activity activity) {
        return zzf() ? ((zzhj) this.zzc.get()).zzk(context, view, activity) : "";
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzhj
    public final String zzl(Context context) {
        zzk zzkVar = this.zzg;
        return (!zzkVar.zzf().zzb() || System.currentTimeMillis() - zzb > zzkVar.zzf().zzc()) ? zzp(context, null) : zzb(context);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzhj
    public final String zzm(Context context, byte[] bArr) {
        return zzp(context, bArr);
    }

    public final /* synthetic */ zznf zzn() {
        return this.zze;
    }
}
