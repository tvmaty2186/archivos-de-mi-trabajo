package com.google.ads.interactivemedia.v3.internal;

import defpackage.dv9;
import defpackage.ij6;
import defpackage.zu5;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
abstract class zzsq extends zztj implements Runnable {
    public static final /* synthetic */ int zzd = 0;
    zu5 zza;
    Class zzb;
    Object zzc;

    public zzsq(zu5 zu5Var, Class cls, Object obj) {
        zu5Var.getClass();
        this.zza = zu5Var;
        this.zzb = cls;
        this.zzc = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object objZzj;
        zu5 zu5Var = this.zza;
        Class cls = this.zzb;
        Object obj = this.zzc;
        if (((obj == null) || ((zu5Var == 0) | (cls == null))) || isCancelled()) {
            return;
        }
        this.zza = null;
        try {
            th = zu5Var instanceof zzuo ? ((zzuo) zu5Var).zzl() : null;
            objZzj = th == null ? zzts.zzj(zu5Var) : null;
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                String strValueOf = String.valueOf(zu5Var.getClass());
                String strValueOf2 = String.valueOf(e.getClass());
                StringBuilder sb = new StringBuilder(strValueOf2.length() + strValueOf.length() + 19 + 16);
                dv9.x(sb, "Future type ", strValueOf, " threw ", strValueOf2);
                sb.append(" without a cause");
                cause = new NullPointerException(sb.toString());
            }
            th = cause;
        } catch (Throwable th) {
            th = th;
        }
        if (th == null) {
            zza(objZzj);
            return;
        }
        if (!cls.isInstance(th)) {
            zzk(zu5Var);
            return;
        }
        try {
            Object objZzf = zzf(obj, th);
            this.zzb = null;
            this.zzc = null;
            zze(objZzf);
        } catch (Throwable th2) {
            try {
                zzui.zza(th2);
                zzb(th2);
            } finally {
                this.zzb = null;
                this.zzc = null;
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsr
    public final void zzc() {
        zzm(this.zza);
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsr
    public final String zzd() {
        String strQ;
        zu5 zu5Var = this.zza;
        Class cls = this.zzb;
        Object obj = this.zzc;
        String strZzd = super.zzd();
        if (zu5Var != null) {
            String string = zu5Var.toString();
            strQ = ij6.q(new StringBuilder(string.length() + 16), "inputFuture=[", string, "], ");
        } else {
            strQ = "";
        }
        if (cls == null || obj == null) {
            if (strZzd != null) {
                return strQ.concat(strZzd);
            }
            return null;
        }
        int length = strQ.length();
        String string2 = cls.toString();
        int length2 = string2.length();
        String string3 = obj.toString();
        StringBuilder sb = new StringBuilder(string3.length() + length + 15 + length2 + 13 + 1);
        dv9.x(sb, strQ, "exceptionType=[", string2, "], fallback=[");
        return dv9.l(sb, string3, "]");
    }

    public abstract void zze(Object obj);

    public abstract Object zzf(Object obj, Throwable th) throws Exception;
}
