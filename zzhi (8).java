package com.google.ads.interactivemedia.v3.internal;

import android.os.ConditionVariable;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzhi {
    protected volatile Boolean zzb;
    private final zziv zzc;
    private static final ConditionVariable zzd = new ConditionVariable();
    protected static volatile zzor zza = null;
    private static volatile Random zze = null;

    public zzhi(zziv zzivVar) {
        this.zzc = zzivVar;
        zzivVar.zzd().execute(new zzhh(this));
    }

    public static final int zzd() {
        try {
            return ThreadLocalRandom.current().nextInt();
        } catch (RuntimeException unused) {
            if (zze == null) {
                synchronized (zzhi.class) {
                    try {
                        if (zze == null) {
                            zze = new Random();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return zze.nextInt();
        }
    }

    public final void zza(int i2, int i3, long j, String str, Exception exc) {
        try {
            zzd.block();
            if (!this.zzb.booleanValue() || zza == null) {
                return;
            }
            zzn zznVarZza = zzr.zza();
            zznVarZza.zza(this.zzc.zza.getPackageName());
            zznVarZza.zzb(j);
            if (str != null) {
                zznVarZza.zze(str);
            }
            if (exc != null) {
                StringWriter stringWriter = new StringWriter();
                exc.printStackTrace(new PrintWriter(stringWriter));
                zznVarZza.zzc(stringWriter.toString());
                zznVarZza.zzd(exc.getClass().getName());
            }
            zzoq zzoqVarZza = zza.zza(((zzr) zznVarZza.zzal()).zzaq());
            zzoqVarZza.zzc(i2);
            if (i3 != -1) {
                zzoqVarZza.zzb(i3);
            }
            zzoqVarZza.zza();
        } catch (Exception unused) {
        }
    }

    public final /* synthetic */ zziv zzb() {
        return this.zzc;
    }
}
