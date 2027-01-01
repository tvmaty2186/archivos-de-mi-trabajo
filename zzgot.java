package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import defpackage.zu5;
import java.io.File;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgot implements zzgoh {
    private final zzgbr zza;
    private final zzgqh zzb;
    private final zzgri zzc;
    private final zzgsw zzd;
    private final ExecutorService zze;
    private final Executor zzf;
    private final boolean zzg;
    private final AtomicReference zzh = new AtomicReference("2.960507516.-1");

    public zzgot(zzgbr zzgbrVar, zzgqh zzgqhVar, zzgri zzgriVar, zzgsw zzgswVar, ExecutorService executorService, zzgfx zzgfxVar) {
        this.zza = zzgbrVar;
        this.zzb = zzgqhVar;
        this.zzc = zzgriVar;
        this.zzd = zzgswVar;
        this.zze = executorService;
        boolean zZzx = zzgfxVar.zzx();
        this.zzg = zZzx;
        this.zzf = zZzx ? zzhey.zzb(executorService) : executorService;
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final String zza() {
        return (String) this.zzh.get();
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final zu5 zzb() {
        return (zzhdy) zzheh.zzk((zzhdy) zzheh.zzk((zzhdy) zzheh.zzj((zzhdy) zzheh.zzk((zzhdy) zzheh.zzg(zzhdy.zzw(this.zzb.zzb()), Throwable.class, zzgos.zza, zzhey.zza()), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgoj
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                this.zza.zzh((zzgil) obj);
                return new Boolean(true);
            }
        }, zzhey.zza()), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzgok
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzi((Boolean) obj);
            }
        }, zzhey.zza()), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgol
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                this.zza.zzj((zzgbh) obj);
                return new Boolean(true);
            }
        }, zzhey.zza()), zzgom.zza, zzhey.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final zu5 zzc(final Context context) {
        return zzheh.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzgon
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzk(context);
            }
        }, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final zu5 zzd(final Context context, String str, final View view, final Activity activity) {
        final String str2 = null;
        return zzheh.zzd(new Callable(context, str2, view, activity) { // from class: com.google.android.gms.internal.ads.zzgoo
            private final /* synthetic */ Context zzb;
            private final /* synthetic */ View zzc;
            private final /* synthetic */ Activity zzd;

            {
                this.zzc = view;
                this.zzd = activity;
            }

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzl(this.zzb, null, this.zzc, this.zzd);
            }
        }, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final zu5 zze(final Context context, final String str, final View view, Activity activity) {
        final Activity activity2 = null;
        return zzheh.zzd(new Callable(context, str, view, activity2) { // from class: com.google.android.gms.internal.ads.zzgop
            private final /* synthetic */ Context zzb;
            private final /* synthetic */ String zzc;
            private final /* synthetic */ View zzd;

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzm(this.zzb, this.zzc, this.zzd, null);
            }
        }, this.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final void zzf(InputEvent inputEvent) {
        final zzgaa zzgaaVarZzb = this.zza.zzb();
        if (zzgaaVarZzb == null) {
            this.zzd.zzb(15004);
            return;
        }
        if (inputEvent instanceof MotionEvent) {
            if (this.zzg) {
                final MotionEvent motionEventObtain = MotionEvent.obtain((MotionEvent) inputEvent);
                this.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgoq
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.zza.zzn(zzgaaVarZzb, motionEventObtain);
                    }
                });
            } else {
                try {
                    zzgaaVarZzb.zzd(null, (MotionEvent) inputEvent);
                } catch (zzgbq e) {
                    this.zzd.zzd(15005, e);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final int zzg() {
        return 3;
    }

    public final /* synthetic */ boolean zzh(zzgil zzgilVar) {
        if (this.zzc.zzb(zzgilVar) && zzgilVar != null) {
            return true;
        }
        this.zzd.zzb(15003);
        throw new zzgoi(1);
    }

    public final /* synthetic */ zu5 zzi(Boolean bool) {
        return this.zzb.zze();
    }

    public final /* synthetic */ boolean zzj(final zzgbh zzgbhVar) {
        if (zzgbhVar == null) {
            throw new zzgoi(3);
        }
        File fileZzb = zzgbhVar.zzb();
        if (Build.VERSION.SDK_INT >= 34) {
            fileZzb.setReadOnly();
        }
        this.zzd.zzf(15002, new Runnable() { // from class: com.google.android.gms.internal.ads.zzgor
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzo(zzgbhVar);
            }
        });
        return true;
    }

    public final /* synthetic */ String zzk(Context context) {
        zzgaa zzgaaVarZzb = this.zza.zzb();
        if (zzgaaVarZzb == null) {
            this.zzd.zzb(15004);
            return "";
        }
        String strZza = zzgaaVarZzb.zza(context, null);
        if (strZza != null) {
            return strZza;
        }
        this.zzd.zzb(15006);
        return "";
    }

    public final /* synthetic */ String zzl(Context context, String str, View view, Activity activity) {
        zzgaa zzgaaVarZzb = this.zza.zzb();
        if (zzgaaVarZzb == null) {
            this.zzd.zzb(15004);
            return "";
        }
        String strZzb = zzgaaVarZzb.zzb(context, null, view, activity);
        if (strZzb != null) {
            return strZzb;
        }
        this.zzd.zzb(15007);
        return "";
    }

    public final /* synthetic */ String zzm(Context context, String str, View view, Activity activity) {
        zzgaa zzgaaVarZzb = this.zza.zzb();
        if (zzgaaVarZzb == null) {
            this.zzd.zzb(15004);
            return "";
        }
        String strZzc = zzgaaVarZzb.zzc(context, null, str, view, null);
        if (strZzc != null) {
            return strZzc;
        }
        this.zzd.zzb(15008);
        return "";
    }

    public final /* synthetic */ void zzn(zzgaa zzgaaVar, MotionEvent motionEvent) {
        try {
            try {
                zzgaaVar.zzd(null, motionEvent);
            } catch (zzgbq e) {
                this.zzd.zzd(15005, e);
            }
        } finally {
            motionEvent.recycle();
        }
    }

    public final /* synthetic */ void zzo(zzgbh zzgbhVar) {
        if (!this.zza.zza(zzgbhVar)) {
            throw new zzgoi(2);
        }
        this.zzh.set("2.960507516.".concat(String.valueOf(zzgbhVar.zza().zza())));
    }
}
