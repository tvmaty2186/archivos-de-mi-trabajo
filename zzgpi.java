package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.View;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.zu5;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgpi implements zzgoh {
    private final zzgin zza;
    private final zzgri zzb;
    private final zzgqp zzc;
    private final ExecutorService zzd;
    private final Executor zze;
    private final zzgrp zzf;
    private final zzgsw zzg;
    private final Object zzh = new Object();
    private final String zzi;
    private final long zzj;
    private final long zzk;
    private final boolean zzl;
    private final boolean zzm;
    private final boolean zzn;
    private zzgph zzo;

    public zzgpi(zzgin zzginVar, zzipu zzipuVar, zzgri zzgriVar, zzgqp zzgqpVar, zzgrp zzgrpVar, zzgsw zzgswVar, zzgfx zzgfxVar, ExecutorService executorService) {
        this.zza = zzginVar;
        this.zzb = zzgriVar;
        this.zzc = zzgqpVar;
        this.zzd = executorService;
        this.zzf = zzgrpVar;
        this.zzg = zzgswVar;
        this.zzi = zzgfxVar.zzd();
        this.zzj = zzgfxVar.zzm();
        this.zzk = zzgfxVar.zzl();
        this.zzl = zzgfxVar.zzb();
        this.zzm = zzgfxVar.zzc();
        boolean zZzx = zzgfxVar.zzx();
        this.zzn = zZzx;
        this.zze = zZzx ? zzhey.zzb(executorService) : executorService;
    }

    private final void zzt(InputEvent inputEvent) {
        try {
            synchronized (this.zzh) {
                try {
                    zzgph zzgphVar = this.zzo;
                    if (zzgphVar != null) {
                        HashMap map = new HashMap();
                        map.put("evt", inputEvent);
                        zzgphVar.zzc(map);
                    } else {
                        this.zzg.zzb(20105);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (zzavs | zzavw e) {
            this.zzg.zzd(20104, e);
        }
    }

    private final zu5 zzu() {
        return zzheh.zzk(this.zzc.zzf(), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgpd
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                this.zza.zzp((byte[]) obj);
                return null;
            }
        }, zzhey.zza());
    }

    private final void zzv(zzavu zzavuVar, byte[] bArr, boolean z) {
        zzgsu zzgsuVarZza = this.zzg.zza(20102);
        try {
            try {
                zzgsuVarZza.zza();
                synchronized (this.zzh) {
                    this.zzo = zzgph.zza(zzavuVar, bArr, z);
                }
                zzgsuVarZza.zzc();
            } catch (zzavs e) {
                e = e;
                zzgsuVarZza.zzb(e);
                throw new zzgoi(2, e);
            } catch (zzavw e2) {
                e = e2;
                zzgsuVarZza.zzb(e);
                throw new zzgoi(2, e);
            } catch (Throwable th) {
                zzgsuVarZza.zzb(th);
                throw th;
            }
        } catch (Throwable th2) {
            zzgsuVarZza.zzc();
            throw th2;
        }
    }

    private final String zzw(Map map) throws zzavw, zzavs {
        String strZzb;
        zzgsw zzgswVar = this.zzg;
        zzgsu zzgsuVarZza = zzgswVar.zza(20110);
        try {
            zzgsuVarZza.zza();
            synchronized (this.zzh) {
                try {
                    zzgph zzgphVar = this.zzo;
                    if (zzgphVar == null) {
                        zzgswVar.zzb(20109);
                        strZzb = "";
                    } else {
                        strZzb = zzgphVar.zzb(map);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            zzgsuVarZza.zzc();
            return strZzb;
        } catch (Throwable th2) {
            try {
                zzgsuVarZza.zzb(th2);
                throw th2;
            } catch (Throwable th3) {
                zzgsuVarZza.zzc();
                throw th3;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final String zza() {
        synchronized (this.zzh) {
            try {
                zzgph zzgphVar = this.zzo;
                if (zzgphVar == null) {
                    return "3.960507516.-1";
                }
                return zzgphVar.zzd();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final zu5 zzb() {
        if (this.zzm) {
            return zzu();
        }
        zzhdy zzhdyVarZzw = zzhdy.zzw(this.zzc.zzb());
        ExecutorService executorService = this.zzd;
        return (zzhdy) zzheh.zzh((zzhdy) zzheh.zzj((zzhdy) zzheh.zzg(zzhdyVarZzw, Throwable.class, zzgpg.zza, executorService), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzgov
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzi((zzgil) obj);
            }
        }, executorService), Throwable.class, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzgox
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzj((Throwable) obj);
            }
        }, zzhey.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final zu5 zzc(final Context context) {
        return zzheh.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzgoy
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzk(context);
            }
        }, this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final zu5 zzd(final Context context, String str, final View view, final Activity activity) {
        final String str2 = null;
        return zzheh.zzd(new Callable(context, str2, view, activity) { // from class: com.google.android.gms.internal.ads.zzgoz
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
        }, this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final zu5 zze(final Context context, final String str, final View view, Activity activity) {
        final Activity activity2 = null;
        return zzheh.zzd(new Callable(context, str, view, activity2) { // from class: com.google.android.gms.internal.ads.zzgpa
            private final /* synthetic */ Context zzb;
            private final /* synthetic */ String zzc;
            private final /* synthetic */ View zzd;

            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzm(this.zzb, this.zzc, this.zzd, null);
            }
        }, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final void zzf(final InputEvent inputEvent) {
        if (!this.zzn) {
            zzt(inputEvent);
            return;
        }
        if (inputEvent instanceof MotionEvent) {
            inputEvent = MotionEvent.obtain((MotionEvent) inputEvent);
        }
        this.zze.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgpb
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzn(inputEvent);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzgoh
    public final int zzg() {
        return 4;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0165  */
    /* JADX WARN: Code duplicated, block: B:117:0x016c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0173  */
    /* JADX WARN: Code duplicated, block: B:76:0x00df  */
    /* JADX WARN: Code duplicated, block: B:91:0x0115 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:95:0x0130  */
    public final void zzh(Map map) {
        String strZzd;
        Long lValueOf;
        String strZzd2;
        zzgsu zzgsuVarZza;
        String str;
        String strZzB;
        String str2;
        Throwable cause;
        map.put("v", this.zzi);
        zu5 zu5Var = (zu5) map.get("gs");
        zu5 zu5Var2 = (zu5) map.get("ai");
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long jZzg = -1;
        String str3 = null;
        if (zu5Var != null) {
            zzgsu zzgsuVarZza2 = this.zzg.zza(20107);
            try {
                try {
                    zzgsuVarZza2.zza();
                    zzazk zzazkVar = (zzazk) zu5Var.get(this.zzk, timeUnit);
                    if (zzazkVar != null) {
                        if (zzazkVar.zzi()) {
                            zzbaa zzbaaVarZzj = zzazkVar.zzj();
                            strZzB = zzbaaVarZzj.zze() ? zzbaaVarZzj.zzg().zzB(StandardCharsets.ISO_8859_1) : null;
                            try {
                                lValueOf = zzbaaVarZzj.zza() ? Long.valueOf(zzbaaVarZzj.zzb()) : null;
                                try {
                                    strZzd = zzbaaVarZzj.zzc() ? zzbaaVarZzj.zzd() : null;
                                    str3 = strZzB;
                                } catch (ClassCastException e) {
                                    e = e;
                                    str2 = "E";
                                    zzgsuVarZza2.zzb(e);
                                    zzgsuVarZza2.zzc();
                                    String str4 = str2;
                                    strZzd = str3;
                                    str3 = strZzB;
                                    strZzd2 = str4;
                                    if (strZzd2.equals("E")) {
                                        zzgsuVarZza = this.zzg.zza(20108);
                                        try {
                                            zzgsuVarZza.zza();
                                            str = (String) zu5Var2.get(this.zzj, timeUnit);
                                            if (true != zzgwq.zzc(str)) {
                                                strZzd2 = str;
                                            }
                                        } catch (ClassCastException e2) {
                                            zzgsuVarZza.zzb(e2);
                                        } catch (TimeoutException unused) {
                                            this.zzg.zzb(20112);
                                        } catch (InterruptedException unused2) {
                                            Thread.currentThread().interrupt();
                                        } catch (ExecutionException e3) {
                                            e = e3;
                                            Throwable cause2 = e.getCause();
                                            if (cause2 != null) {
                                                e = cause2;
                                            }
                                            zzgsuVarZza.zzb(e);
                                        } finally {
                                            zzgsuVarZza.zzc();
                                        }
                                    }
                                    map.put("int", strZzd2);
                                    if (str3 != null) {
                                        map.put("att", str3);
                                    }
                                    if (lValueOf != null) {
                                        map.put("attts", lValueOf);
                                    }
                                    if (strZzd != null) {
                                        map.put("attkid", strZzd);
                                    }
                                    map.put("gv", Long.valueOf(jZzg));
                                } catch (InterruptedException unused3) {
                                    strZzd = null;
                                    str3 = strZzB;
                                    strZzd2 = "E";
                                    Thread.currentThread().interrupt();
                                    zzgsuVarZza2.zzc();
                                    if (strZzd2.equals("E")) {
                                        zzgsuVarZza = this.zzg.zza(20108);
                                        zzgsuVarZza.zza();
                                        str = (String) zu5Var2.get(this.zzj, timeUnit);
                                        if (true != zzgwq.zzc(str)) {
                                            strZzd2 = str;
                                        }
                                    }
                                    map.put("int", strZzd2);
                                    if (str3 != null) {
                                        map.put("att", str3);
                                    }
                                    if (lValueOf != null) {
                                        map.put("attts", lValueOf);
                                    }
                                    if (strZzd != null) {
                                        map.put("attkid", strZzd);
                                    }
                                    map.put("gv", Long.valueOf(jZzg));
                                } catch (ExecutionException e4) {
                                    e = e4;
                                    str2 = "E";
                                    cause = e.getCause();
                                    if (cause != null) {
                                        e = cause;
                                    }
                                    zzgsuVarZza2.zzb(e);
                                    zzgsuVarZza2.zzc();
                                    String str5 = str2;
                                    strZzd = str3;
                                    str3 = strZzB;
                                    strZzd2 = str5;
                                    if (strZzd2.equals("E")) {
                                        zzgsuVarZza = this.zzg.zza(20108);
                                        zzgsuVarZza.zza();
                                        str = (String) zu5Var2.get(this.zzj, timeUnit);
                                        if (true != zzgwq.zzc(str)) {
                                            strZzd2 = str;
                                        }
                                    }
                                    map.put("int", strZzd2);
                                    if (str3 != null) {
                                        map.put("att", str3);
                                    }
                                    if (lValueOf != null) {
                                        map.put("attts", lValueOf);
                                    }
                                    if (strZzd != null) {
                                        map.put("attkid", strZzd);
                                    }
                                    map.put("gv", Long.valueOf(jZzg));
                                } catch (TimeoutException unused4) {
                                    strZzd = null;
                                    str3 = strZzB;
                                    strZzd2 = "E";
                                    this.zzg.zzb(20111);
                                    zzgsuVarZza2.zzc();
                                    if (strZzd2.equals("E")) {
                                        zzgsuVarZza = this.zzg.zza(20108);
                                        zzgsuVarZza.zza();
                                        str = (String) zu5Var2.get(this.zzj, timeUnit);
                                        if (true != zzgwq.zzc(str)) {
                                            strZzd2 = str;
                                        }
                                    }
                                    map.put("int", strZzd2);
                                    if (str3 != null) {
                                        map.put("att", str3);
                                    }
                                    if (lValueOf != null) {
                                        map.put("attts", lValueOf);
                                    }
                                    if (strZzd != null) {
                                        map.put("attkid", strZzd);
                                    }
                                    map.put("gv", Long.valueOf(jZzg));
                                }
                            } catch (ClassCastException e5) {
                                e = e5;
                                lValueOf = null;
                            } catch (InterruptedException unused5) {
                                strZzd = null;
                                lValueOf = null;
                            } catch (ExecutionException e6) {
                                e = e6;
                                lValueOf = null;
                            } catch (TimeoutException unused6) {
                                strZzd = null;
                                lValueOf = null;
                            }
                        } else {
                            strZzd = null;
                            lValueOf = null;
                        }
                        try {
                            strZzd2 = zzazkVar.zzd().length() > 1 ? zzazkVar.zzd() : "E";
                            try {
                                if (zzazkVar.zze()) {
                                    jZzg = zzazkVar.zzg();
                                }
                            } catch (ClassCastException e7) {
                                e = e7;
                                String str6 = strZzd2;
                                strZzB = str3;
                                str3 = strZzd;
                                str2 = str6;
                                zzgsuVarZza2.zzb(e);
                                zzgsuVarZza2.zzc();
                                String str7 = str2;
                                strZzd = str3;
                                str3 = strZzB;
                                strZzd2 = str7;
                                if (strZzd2.equals("E")) {
                                    zzgsuVarZza = this.zzg.zza(20108);
                                    zzgsuVarZza.zza();
                                    str = (String) zu5Var2.get(this.zzj, timeUnit);
                                    if (true != zzgwq.zzc(str)) {
                                        strZzd2 = str;
                                    }
                                }
                                map.put("int", strZzd2);
                                if (str3 != null) {
                                    map.put("att", str3);
                                }
                                if (lValueOf != null) {
                                    map.put("attts", lValueOf);
                                }
                                if (strZzd != null) {
                                    map.put("attkid", strZzd);
                                }
                                map.put("gv", Long.valueOf(jZzg));
                            } catch (InterruptedException unused7) {
                                Thread.currentThread().interrupt();
                            } catch (ExecutionException e8) {
                                e = e8;
                                String str8 = strZzd2;
                                strZzB = str3;
                                str3 = strZzd;
                                str2 = str8;
                                cause = e.getCause();
                                if (cause != null) {
                                    e = cause;
                                }
                                zzgsuVarZza2.zzb(e);
                                zzgsuVarZza2.zzc();
                                String str9 = str2;
                                strZzd = str3;
                                str3 = strZzB;
                                strZzd2 = str9;
                                if (strZzd2.equals("E")) {
                                    zzgsuVarZza = this.zzg.zza(20108);
                                    zzgsuVarZza.zza();
                                    str = (String) zu5Var2.get(this.zzj, timeUnit);
                                    if (true != zzgwq.zzc(str)) {
                                        strZzd2 = str;
                                    }
                                }
                                map.put("int", strZzd2);
                                if (str3 != null) {
                                    map.put("att", str3);
                                }
                                if (lValueOf != null) {
                                    map.put("attts", lValueOf);
                                }
                                if (strZzd != null) {
                                    map.put("attkid", strZzd);
                                }
                                map.put("gv", Long.valueOf(jZzg));
                            } catch (TimeoutException unused8) {
                                this.zzg.zzb(20111);
                            }
                        } catch (ClassCastException e9) {
                            e = e9;
                            strZzB = str3;
                            str3 = strZzd;
                            str2 = "E";
                            zzgsuVarZza2.zzb(e);
                            zzgsuVarZza2.zzc();
                            String str10 = str2;
                            strZzd = str3;
                            str3 = strZzB;
                            strZzd2 = str10;
                            if (strZzd2.equals("E")) {
                                zzgsuVarZza = this.zzg.zza(20108);
                                zzgsuVarZza.zza();
                                str = (String) zu5Var2.get(this.zzj, timeUnit);
                                if (true != zzgwq.zzc(str)) {
                                    strZzd2 = str;
                                }
                            }
                            map.put("int", strZzd2);
                            if (str3 != null) {
                                map.put("att", str3);
                            }
                            if (lValueOf != null) {
                                map.put("attts", lValueOf);
                            }
                            if (strZzd != null) {
                                map.put("attkid", strZzd);
                            }
                            map.put("gv", Long.valueOf(jZzg));
                        } catch (InterruptedException unused9) {
                            strZzd2 = "E";
                            Thread.currentThread().interrupt();
                            zzgsuVarZza2.zzc();
                            if (strZzd2.equals("E")) {
                                zzgsuVarZza = this.zzg.zza(20108);
                                zzgsuVarZza.zza();
                                str = (String) zu5Var2.get(this.zzj, timeUnit);
                                if (true != zzgwq.zzc(str)) {
                                    strZzd2 = str;
                                }
                            }
                            map.put("int", strZzd2);
                            if (str3 != null) {
                                map.put("att", str3);
                            }
                            if (lValueOf != null) {
                                map.put("attts", lValueOf);
                            }
                            if (strZzd != null) {
                                map.put("attkid", strZzd);
                            }
                            map.put("gv", Long.valueOf(jZzg));
                        } catch (ExecutionException e10) {
                            e = e10;
                            strZzB = str3;
                            str3 = strZzd;
                            str2 = "E";
                            cause = e.getCause();
                            if (cause != null) {
                                e = cause;
                            }
                            zzgsuVarZza2.zzb(e);
                            zzgsuVarZza2.zzc();
                            String str11 = str2;
                            strZzd = str3;
                            str3 = strZzB;
                            strZzd2 = str11;
                            if (strZzd2.equals("E")) {
                                zzgsuVarZza = this.zzg.zza(20108);
                                zzgsuVarZza.zza();
                                str = (String) zu5Var2.get(this.zzj, timeUnit);
                                if (true != zzgwq.zzc(str)) {
                                    strZzd2 = str;
                                }
                            }
                            map.put("int", strZzd2);
                            if (str3 != null) {
                                map.put("att", str3);
                            }
                            if (lValueOf != null) {
                                map.put("attts", lValueOf);
                            }
                            if (strZzd != null) {
                                map.put("attkid", strZzd);
                            }
                            map.put("gv", Long.valueOf(jZzg));
                        } catch (TimeoutException unused10) {
                            strZzd2 = "E";
                            this.zzg.zzb(20111);
                            zzgsuVarZza2.zzc();
                            if (strZzd2.equals("E")) {
                                zzgsuVarZza = this.zzg.zza(20108);
                                zzgsuVarZza.zza();
                                str = (String) zu5Var2.get(this.zzj, timeUnit);
                                if (true != zzgwq.zzc(str)) {
                                    strZzd2 = str;
                                }
                            }
                            map.put("int", strZzd2);
                            if (str3 != null) {
                                map.put("att", str3);
                            }
                            if (lValueOf != null) {
                                map.put("attts", lValueOf);
                            }
                            if (strZzd != null) {
                                map.put("attkid", strZzd);
                            }
                            map.put("gv", Long.valueOf(jZzg));
                        }
                    } else {
                        strZzd = null;
                        lValueOf = null;
                        strZzd2 = "E";
                    }
                } catch (Throwable th) {
                    zzgsuVarZza2.zzc();
                    throw th;
                }
            } catch (ClassCastException e11) {
                e = e11;
                strZzB = null;
                lValueOf = null;
            } catch (InterruptedException unused11) {
                strZzd = null;
                lValueOf = null;
            } catch (ExecutionException e12) {
                e = e12;
                strZzB = null;
                lValueOf = null;
            } catch (TimeoutException unused12) {
                strZzd = null;
                lValueOf = null;
            }
            zzgsuVarZza2.zzc();
        } else {
            strZzd = null;
            lValueOf = null;
            strZzd2 = "E";
        }
        if (strZzd2.equals("E") && zu5Var2 != null) {
            zzgsuVarZza = this.zzg.zza(20108);
            zzgsuVarZza.zza();
            str = (String) zu5Var2.get(this.zzj, timeUnit);
            if (true != zzgwq.zzc(str)) {
                strZzd2 = str;
            }
        }
        map.put("int", strZzd2);
        if (str3 != null) {
            map.put("att", str3);
        }
        if (lValueOf != null) {
            map.put("attts", lValueOf);
        }
        if (strZzd != null) {
            map.put("attkid", strZzd);
        }
        map.put("gv", Long.valueOf(jZzg));
    }

    public final /* synthetic */ zu5 zzi(zzgil zzgilVar) {
        if (zzgilVar != null) {
            this.zza.zzd(zzgilVar.zzd());
        }
        if (this.zzb.zzb(zzgilVar)) {
            return zzheh.zzk(this.zzc.zze(), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgpc
                @Override // com.google.android.gms.internal.ads.zzgvq
                public final /* synthetic */ Object apply(Object obj) {
                    this.zza.zzo((byte[]) obj);
                    return null;
                }
            }, zzhey.zza());
        }
        this.zzg.zzb(20103);
        throw new zzgoi(1);
    }

    public final /* synthetic */ zu5 zzj(Throwable th) {
        return this.zzl ? zzu() : zzheh.zzc(th);
    }

    public final /* synthetic */ String zzk(final Context context) throws zzavw, zzavs {
        final HashMap map = new HashMap();
        this.zzg.zzf(20106, new Runnable() { // from class: com.google.android.gms.internal.ads.zzgpe
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzq(map, context);
            }
        });
        String strZzw = zzw(map);
        map.clear();
        return strZzw;
    }

    public final /* synthetic */ String zzl(final Context context, String str, final View view, final Activity activity) throws zzavw, zzavs {
        final HashMap map = new HashMap();
        final String str2 = null;
        this.zzg.zzf(20106, new Runnable(map, context, view, activity, str2) { // from class: com.google.android.gms.internal.ads.zzgpf
            private final /* synthetic */ Map zzb;
            private final /* synthetic */ Context zzc;
            private final /* synthetic */ View zzd;
            private final /* synthetic */ Activity zze;

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzr(this.zzb, this.zzc, this.zzd, this.zze, null);
            }
        });
        String strZzw = zzw(map);
        map.clear();
        return strZzw;
    }

    public final /* synthetic */ String zzm(final Context context, final String str, final View view, Activity activity) throws zzavw, zzavs {
        final HashMap map = new HashMap();
        final Activity activity2 = null;
        this.zzg.zzf(20106, new Runnable(map, context, view, activity2, str) { // from class: com.google.android.gms.internal.ads.zzgow
            private final /* synthetic */ Map zzb;
            private final /* synthetic */ Context zzc;
            private final /* synthetic */ View zzd;
            private final /* synthetic */ String zze;

            {
                this.zze = str;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzs(this.zzb, this.zzc, this.zzd, null, this.zze);
            }
        });
        String strZzw = zzw(map);
        map.clear();
        return strZzw;
    }

    public final /* synthetic */ void zzn(InputEvent inputEvent) {
        try {
            zzt(inputEvent);
            if (inputEvent instanceof MotionEvent) {
            }
        } finally {
            if (inputEvent instanceof MotionEvent) {
                ((MotionEvent) inputEvent).recycle();
            }
        }
    }

    public final /* synthetic */ Void zzo(byte[] bArr) {
        zzv(zzgpl.zzc(), bArr, false);
        return null;
    }

    public final /* synthetic */ Void zzp(byte[] bArr) {
        zzv(zzgpl.zzc(), bArr, true);
        return null;
    }

    public final /* synthetic */ void zzq(Map map, Context context) {
        map.putAll(this.zzf.zzb());
        zzh(map);
        map.put("f", CampaignEx.JSON_KEY_AD_Q);
        map.put("ctx", context);
    }

    public final /* synthetic */ void zzr(Map map, Context context, View view, Activity activity, String str) {
        map.putAll(this.zzf.zzc(context, view));
        zzh(map);
        map.put("f", "v");
        map.put("ctx", context);
        map.put(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, view);
        map.put("act", activity);
        map.put("bds", null);
    }

    public final /* synthetic */ void zzs(Map map, Context context, View view, Activity activity, String str) {
        map.putAll(this.zzf.zzd());
        zzh(map);
        map.put("f", "c");
        map.put("ctx", context);
        map.put(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, view);
        map.put("act", null);
        map.put("bds", str);
    }
}
