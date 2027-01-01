package com.google.android.gms.internal.pal;

import android.os.ConditionVariable;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcp {
    protected volatile Boolean zzb;
    private final zzdu zze;
    private static final ConditionVariable zzc = new ConditionVariable();
    protected static volatile zzhp zza = null;
    private static volatile Random zzd = null;

    public zzcp(zzdu zzduVar) {
        this.zze = zzduVar;
        zzduVar.zzk().execute(new zzco(this));
    }

    public static final int zzd() {
        try {
            return ThreadLocalRandom.current().nextInt();
        } catch (RuntimeException unused) {
            return zze().nextInt();
        }
    }

    private static Random zze() {
        if (zzd == null) {
            synchronized (zzcp.class) {
                try {
                    if (zzd == null) {
                        zzd = new Random();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return zzd;
    }

    public final void zzc(int i2, int i3, long j, String str, Exception exc) {
        try {
            zzc.block();
            if (!this.zzb.booleanValue() || zza == null) {
                return;
            }
            zzb zzbVarZza = zzf.zza();
            zzbVarZza.zza(this.zze.zza.getPackageName());
            zzbVarZza.zzd(j);
            if (str != null) {
                zzbVarZza.zzb(str);
            }
            if (exc != null) {
                StringWriter stringWriter = new StringWriter();
                exc.printStackTrace(new PrintWriter(stringWriter));
                zzbVarZza.zze(stringWriter.toString());
                zzbVarZza.zzc(exc.getClass().getName());
            }
            zzho zzhoVarZza = zza.zza(((zzf) zzbVarZza.zzan()).zzas());
            zzhoVarZza.zza(i2);
            if (i3 != -1) {
                zzhoVarZza.zzb(i3);
            }
            zzhoVarZza.zzc();
        } catch (Exception unused) {
        }
    }
}
