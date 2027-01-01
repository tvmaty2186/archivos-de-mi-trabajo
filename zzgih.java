package com.google.android.gms.internal.ads;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import defpackage.zu5;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgih implements zzgic, zzghy, zzgin {
    private static final zzbej zza;
    private final Context zzb;
    private final zzghg zzc;
    private final ExecutorService zzd;
    private final zzggz zze;
    private final boolean zzf;
    private final String zzg;
    private final long zzh;
    private final long zzi;
    private final double zzj;
    private final String zzk;
    private final long zzl;
    private final AtomicBoolean zzm = new AtomicBoolean(false);
    private final Object zzn = new Object();
    private final Object zzo = new Object();
    private final Object zzp = new Object();
    private final zzaxm zzq = zzaxn.zza();
    private final List zzr = new ArrayList();
    private boolean zzs = false;
    private final HashMap zzt = new HashMap();
    private final int zzu;

    static {
        zzbei zzbeiVarZza = zzbej.zza();
        zzbeiVarZza.zza(17);
        zza = (zzbej) zzbeiVarZza.zzbu();
    }

    public zzgih(Context context, zzghg zzghgVar, ExecutorService executorService, zzggz zzggzVar, Random random, String str, long j, long j2, double d, String str2, int i2, long j3) {
        this.zzb = context;
        this.zzc = zzghgVar;
        this.zzd = executorService;
        this.zze = zzggzVar;
        this.zzg = str;
        this.zzh = j;
        this.zzi = j2;
        this.zzj = d;
        this.zzk = str2;
        this.zzu = i2;
        this.zzl = j3;
        this.zzf = random.nextDouble() < d;
    }

    @Override // com.google.android.gms.internal.ads.zzghy
    public final zu5 zza() {
        return zzheh.zze(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgif
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzg();
            }
        }, this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzgic
    public final void zzb(int i2, long j, Throwable th, String str) {
        long jLongValue;
        if (this.zzf) {
            synchronized (this.zzo) {
                try {
                    List list = this.zzr;
                    synchronized (this.zzp) {
                        try {
                            HashMap map = this.zzt;
                            Integer numValueOf = Integer.valueOf(i2);
                            Long l = (Long) map.get(numValueOf);
                            if (l == null) {
                                l = 0L;
                            }
                            jLongValue = 1 + l.longValue();
                            map.put(numValueOf, Long.valueOf(jLongValue));
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    list.add(new zzgie(i2, j, th, str, jLongValue));
                    if (!this.zzs) {
                        this.zzs = true;
                        this.zzc.zza(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgig
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.zza.zze();
                            }
                        }, this.zzi);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgin
    public final void zzc(zzgim zzgimVar) {
        synchronized (this.zzn) {
            this.zzq.zzj(zzgimVar.zza());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgin
    public final void zzd(List list) {
        synchronized (this.zzn) {
            this.zzq.zzm(list);
        }
    }

    public final void zze() {
        zzaxm zzaxmVar;
        zzgzb zzgzbVarZzp;
        String string;
        synchronized (this.zzn) {
            zzaxmVar = (zzaxm) this.zzq.clone();
        }
        synchronized (this.zzo) {
            List list = this.zzr;
            zzgzbVarZzp = zzgzb.zzp(list);
            list.clear();
            this.zzs = false;
        }
        int size = zzgzbVarZzp.size();
        int i2 = 0;
        int i3 = 0;
        while (i2 < size) {
            zzgie zzgieVar = (zzgie) zzgzbVarZzp.get(i2);
            if (i3 >= this.zzh) {
                zzf((zzaxn) zzaxmVar.zzbu());
                zzaxmVar.zzb();
                i3 = 0;
            }
            zzaye zzayeVarZza = zzayf.zza();
            zzayeVarZza.zza(zzgieVar.zza);
            zzayeVarZza.zzb(zzgieVar.zzb);
            zzayeVarZza.zze(zzgieVar.zze);
            String str = zzgieVar.zzd;
            if (str != null) {
                zzayeVarZza.zzf(str);
            }
            Throwable th = zzgieVar.zzc;
            zzayeVarZza.zzg(th == null ? 2 : 3);
            if (th != null) {
                zzayeVarZza.zzc(th.getClass().getName());
                try {
                    StringWriter stringWriter = new StringWriter();
                    try {
                        PrintWriter printWriter = new PrintWriter(stringWriter);
                        try {
                            th.printStackTrace(printWriter);
                            string = stringWriter.toString();
                            printWriter.close();
                            stringWriter.close();
                        } catch (Throwable th2) {
                            try {
                                printWriter.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        try {
                            stringWriter.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                } catch (IOException unused) {
                    string = "";
                }
                zzayeVarZza.zzd(string);
            }
            zzaxmVar.zza((zzayf) zzayeVarZza.zzbu());
            i2++;
            i3++;
        }
        if (i3 > 0) {
            zzf((zzaxn) zzaxmVar.zzbu());
            zzaxmVar.zzb();
        }
    }

    public final void zzf(zzaxn zzaxnVar) {
        try {
            zzbeq zzbeqVarZza = zzber.zza();
            zzbeqVarZza.zzb(zza);
            zzbeo zzbeoVarZza = zzbep.zza();
            zzbeoVarZza.zza(zzaxnVar);
            zzbeqVarZza.zza((zzbep) zzbeoVarZza.zzbu());
            this.zze.zzb(this.zzg, ((zzber) zzbeqVarZza.zzbu()).zzaN(), CommonGatewayClient.HEADER_PROTOBUF);
        } catch (RuntimeException unused) {
        }
    }

    public final /* synthetic */ void zzg() {
        int i2;
        if (!this.zzf || this.zzm.getAndSet(true)) {
            return;
        }
        Context context = this.zzb;
        String str = this.zzk;
        int i3 = this.zzu;
        double d = this.zzj;
        long j = this.zzl;
        Locale locale = Locale.getDefault();
        int iZzb = zzbew.zzb(zzgfw.zza(i3));
        zzaxm zzaxmVarZza = zzaxn.zza();
        zzaxmVarZza.zzc(Build.VERSION.SDK_INT);
        zzaxmVarZza.zzd(Build.MODEL);
        zzaxmVarZza.zze(locale.getLanguage());
        zzaxmVarZza.zzf(locale.getCountry());
        zzaxmVarZza.zzi(str);
        zzaxmVarZza.zzo(iZzb);
        zzaxmVarZza.zzp(3);
        zzaxmVarZza.zzg(context.getPackageName());
        zzaxmVarZza.zzl(j);
        if (d > 0.0d) {
            zzaxmVarZza.zzk(Math.round(1.0d / d));
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            zzaxmVarZza.zzh(packageManager.getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (Exception unused) {
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                i2 = 5;
            } else if (packageManager.hasSystemFeature("android.hardware.type.watch")) {
                i2 = 4;
            } else if (packageManager.hasSystemFeature("android.hardware.type.pc")) {
                i2 = 7;
            } else {
                UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
                i2 = (uiModeManager == null || uiModeManager.getCurrentModeType() != 4) ? 2 : 6;
            }
            zzaxmVarZza.zzn(i2);
        } catch (RuntimeException unused2) {
        }
        zzaxn zzaxnVar = (zzaxn) zzaxmVarZza.zzbu();
        synchronized (this.zzn) {
            this.zzq.zzbo(zzaxnVar);
        }
    }
}
