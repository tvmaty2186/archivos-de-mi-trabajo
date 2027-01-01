package com.google.ads.interactivemedia.v3.internal;

import defpackage.ij6;
import defpackage.v10;
import defpackage.zu5;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
abstract class zzsx extends zztj implements Runnable {
    public static final /* synthetic */ int zzc = 0;
    zu5 zza;
    Object zzb;

    public zzsx(zu5 zu5Var, Object obj) {
        zu5Var.getClass();
        this.zza = zu5Var;
        this.zzb = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zu5 zu5Var = this.zza;
        Object obj = this.zzb;
        if ((isCancelled() | (zu5Var == null)) || (obj == null)) {
            return;
        }
        this.zza = null;
        if (zu5Var.isCancelled()) {
            zzk(zu5Var);
            return;
        }
        try {
            try {
                Object objZzf = zzf(obj, zzts.zzj(zu5Var));
                this.zzb = null;
                zze(objZzf);
            } catch (Throwable th) {
                try {
                    zzui.zza(th);
                    zzb(th);
                } finally {
                    this.zzb = null;
                }
            }
        } catch (Error e) {
            zzb(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            zzb(e2.getCause());
        } catch (Exception e3) {
            zzb(e3);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsr
    public final void zzc() {
        zzm(this.zza);
        this.zza = null;
        this.zzb = null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsr
    public final String zzd() {
        String strQ;
        zu5 zu5Var = this.zza;
        Object obj = this.zzb;
        String strZzd = super.zzd();
        if (zu5Var != null) {
            String string = zu5Var.toString();
            strQ = ij6.q(new StringBuilder(string.length() + 16), "inputFuture=[", string, "], ");
        } else {
            strQ = "";
        }
        if (obj == null) {
            if (strZzd != null) {
                return strQ.concat(strZzd);
            }
            return null;
        }
        int length = strQ.length();
        String string2 = obj.toString();
        return v10.j(new StringBuilder(string2.length() + length + 10 + 1), strQ, "function=[", string2, "]");
    }

    public abstract void zze(Object obj);

    public abstract Object zzf(Object obj, Object obj2) throws Exception;
}
