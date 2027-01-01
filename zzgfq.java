package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.View;
import defpackage.zu5;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgfq {
    private final zzgia zza;
    private final zzgix zzb;
    private final zzgrp zzc;
    private final zzgsw zzd;
    private final zzghg zze;
    private final long zzf;
    private final zzioz zzg;
    private final long zzh;
    private final long zzi = System.currentTimeMillis();
    private final boolean zzj;
    private final long zzk;
    private final boolean zzl;

    public zzgfq(zzgia zzgiaVar, zzgix zzgixVar, zzgrp zzgrpVar, zzgsw zzgswVar, zzghg zzghgVar, zzioz zziozVar, zzgfx zzgfxVar) {
        this.zza = zzgiaVar;
        this.zzb = zzgixVar;
        this.zzc = zzgrpVar;
        this.zzd = zzgswVar;
        this.zze = zzghgVar;
        this.zzf = zzgfxVar.zzj();
        this.zzg = zziozVar;
        this.zzh = zzgfxVar.zzi();
        this.zzj = zzgfxVar.zzs();
        this.zzk = zzgfxVar.zzr();
        this.zzl = zzgfxVar.zzy();
    }

    public final zu5 zza() {
        return this.zza.zza();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final String zzb(final Context context) {
        boolean z;
        String string;
        if (this.zzj) {
            if (System.currentTimeMillis() - this.zzi <= this.zzk) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        zzgsw zzgswVar = this.zzd;
        boolean z2 = this.zzl;
        zzgsu zzgsuVarZza = zzgswVar.zza(3);
        zzgia zzgiaVar = this.zza;
        zu5 zu5VarZzj = zzheh.zzj(z2 ? zzheh.zzq(zzgiaVar.zzb()) : zzgiaVar.zzb(), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzgfp
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzg(context, (Void) obj);
            }
        }, zzhey.zza());
        try {
            try {
                try {
                    zzgsuVarZza.zza();
                    string = (String) zu5VarZzj.get(z ? this.zzh : this.zzf, TimeUnit.MILLISECONDS);
                } catch (ExecutionException e) {
                    e = e;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    zzgsuVarZza.zzb(e);
                    string = Integer.toString(3);
                } catch (TimeoutException unused) {
                    if (this.zzl) {
                        zu5VarZzj.cancel(false);
                    }
                    if (z) {
                        string = ((zzgmd) this.zzg.zzb()).zza(true, this.zzi);
                    } else {
                        this.zzd.zzb(56);
                        string = Integer.toString(17);
                    }
                }
            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
                zzgsuVarZza.zzb(e2);
                string = "";
            } catch (Throwable th) {
                zzgsuVarZza.zzb(th);
                throw th;
            }
            zzgsuVarZza.zzc();
            this.zze.zzb();
            return string;
        } catch (Throwable th2) {
            zzgsuVarZza.zzc();
            this.zze.zzb();
            throw th2;
        }
    }

    public final String zzc(final Context context, String str, final View view, final Activity activity) {
        String string;
        zzgsu zzgsuVarZza = this.zzd.zza(4);
        boolean z = this.zzl;
        zzgia zzgiaVar = this.zza;
        final String str2 = null;
        zu5 zu5VarZzj = zzheh.zzj(z ? zzheh.zzq(zzgiaVar.zzb()) : zzgiaVar.zzb(), new zzhdo(context, str2, view, activity) { // from class: com.google.android.gms.internal.ads.zzgfn
            private final /* synthetic */ Context zzb;
            private final /* synthetic */ View zzc;
            private final /* synthetic */ Activity zzd;

            {
                this.zzc = view;
                this.zzd = activity;
            }

            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzh(this.zzb, null, this.zzc, this.zzd, (Void) obj);
            }
        }, zzhey.zza());
        try {
            try {
                try {
                    try {
                        zzgsuVarZza.zza();
                        string = (String) zu5VarZzj.get(this.zzf, TimeUnit.MILLISECONDS);
                    } catch (Throwable th) {
                        zzgsuVarZza.zzb(th);
                        throw th;
                    }
                } catch (ExecutionException e) {
                    Throwable th2 = e;
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        th2 = cause;
                    }
                    zzgsuVarZza.zzb(th2);
                    string = Integer.toString(3);
                }
            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
                zzgsuVarZza.zzb(e2);
                string = "";
            } catch (TimeoutException unused) {
                if (this.zzl) {
                    zu5VarZzj.cancel(false);
                }
                this.zzd.zzb(57);
                string = Integer.toString(17);
            }
            zzgsuVarZza.zzc();
            this.zze.zzb();
            return string;
        } catch (Throwable th3) {
            zzgsuVarZza.zzc();
            this.zze.zzb();
            throw th3;
        }
    }

    public final String zzd(final Context context, final String str, final View view, Activity activity) {
        String string;
        zzgsu zzgsuVarZza = this.zzd.zza(5);
        boolean z = this.zzl;
        zzgia zzgiaVar = this.zza;
        final Activity activity2 = null;
        zu5 zu5VarZzj = zzheh.zzj(z ? zzheh.zzq(zzgiaVar.zzb()) : zzgiaVar.zzb(), new zzhdo(context, str, view, activity2) { // from class: com.google.android.gms.internal.ads.zzgfo
            private final /* synthetic */ Context zzb;
            private final /* synthetic */ String zzc;
            private final /* synthetic */ View zzd;

            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzi(this.zzb, this.zzc, this.zzd, null, (Void) obj);
            }
        }, zzhey.zza());
        try {
            try {
                try {
                    try {
                        zzgsuVarZza.zza();
                        string = (String) zu5VarZzj.get(this.zzf, TimeUnit.MILLISECONDS);
                    } catch (Throwable th) {
                        zzgsuVarZza.zzb(th);
                        throw th;
                    }
                } catch (ExecutionException e) {
                    Throwable th2 = e;
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        th2 = cause;
                    }
                    zzgsuVarZza.zzb(th2);
                    string = Integer.toString(3);
                }
            } catch (InterruptedException e2) {
                Thread.currentThread().interrupt();
                zzgsuVarZza.zzb(e2);
                string = "";
            } catch (TimeoutException unused) {
                if (this.zzl) {
                    zu5VarZzj.cancel(false);
                }
                this.zzd.zzb(58);
                string = Integer.toString(17);
            }
            zzgsuVarZza.zzc();
            this.zze.zzb();
            return string;
        } catch (Throwable th3) {
            zzgsuVarZza.zzc();
            this.zze.zzb();
            throw th3;
        }
    }

    public final void zze(List list) {
        this.zzc.zza(list);
    }

    public final void zzf(InputEvent inputEvent) {
        this.zzb.zze(inputEvent);
    }

    public final /* synthetic */ zu5 zzg(Context context, Void r2) {
        return this.zzb.zzb(context);
    }

    public final /* synthetic */ zu5 zzh(Context context, String str, View view, Activity activity, Void r5) {
        return this.zzb.zzc(context, null, view, activity);
    }

    public final /* synthetic */ zu5 zzi(Context context, String str, View view, Activity activity, Void r5) {
        return this.zzb.zzd(context, str, view, null);
    }

    public final int zzj() {
        return this.zzb.zzh();
    }
}
