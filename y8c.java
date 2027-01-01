package defpackage;

import android.content.Context;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zziu;
import com.google.android.gms.internal.play_billing.zziw;
import com.google.android.gms.internal.play_billing.zziy;
import com.google.android.gms.internal.play_billing.zzja;
import com.google.android.gms.internal.play_billing.zzjp;
import com.google.android.gms.internal.play_billing.zzjr;
import com.google.android.gms.internal.play_billing.zzjz;
import com.google.android.gms.internal.play_billing.zzkf;
import com.google.android.gms.internal.play_billing.zzkh;
import com.google.android.gms.internal.play_billing.zzkn;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class y8c implements icc {
    public Object b;
    public Object c;

    public y8c(Context context, zzjr zzjrVar) {
        eg0 eg0Var = new eg0();
        try {
            eka.b(context);
            eg0Var.b = eka.a().c(lw0.e).a("PLAY_BILLING_LIBRARY", new y83("proto"), new aja() { // from class: com.android.billingclient.api.zzdm
                @Override // defpackage.aja
                public final Object apply(Object obj) {
                    return ((zzkh) obj).zzQ();
                }
            });
        } catch (Throwable unused) {
            eg0Var.a = true;
        }
        this.c = eg0Var;
        this.b = zzjrVar;
    }

    public void a(zziw zziwVar) {
        try {
            h(zziwVar, (zzjr) this.b);
        } catch (Throwable th) {
            zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    public void b(zziw zziwVar, int i2) {
        try {
            zzjp zzjpVar = (zzjp) ((zzjr) this.b).zzq();
            zzjpVar.zzc(i2);
            this.b = (zzjr) zzjpVar.zzi();
            a(zziwVar);
        } catch (Throwable th) {
            zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    public void c(zziw zziwVar, int i2, long j) {
        try {
            zzjp zzjpVar = (zzjp) ((zzjr) this.b).zzq();
            zzjpVar.zzc(i2);
            zzjr zzjrVar = (zzjr) zzjpVar.zzi();
            this.b = zzjrVar;
            if (j != 0) {
                zzjp zzjpVar2 = (zzjp) zzjrVar.zzq();
                zzjpVar2.zze(j);
                zzjrVar = (zzjr) zzjpVar2.zzi();
            }
            h(zziwVar, zzjrVar);
        } catch (Throwable th) {
            zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    public void d(zziw zziwVar, long j, boolean z) {
        try {
            zziu zziuVar = (zziu) zziwVar.zzq();
            zzjz zzjzVar = (zzjz) zziwVar.zze().zzq();
            zzjzVar.zza(z);
            zziuVar.zzd(zzjzVar);
            zziw zziwVar2 = (zziw) zziuVar.zzi();
            zzjr zzjrVar = (zzjr) this.b;
            if (j != 0) {
                zzjp zzjpVar = (zzjp) zzjrVar.zzq();
                zzjpVar.zze(j);
                zzjrVar = (zzjr) zzjpVar.zzi();
            }
            h(zziwVar2, zzjrVar);
        } catch (Throwable th) {
            zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    public void e(zziw zziwVar, int i2, long j, boolean z) {
        try {
            zzjp zzjpVar = (zzjp) ((zzjr) this.b).zzq();
            zzjpVar.zzc(i2);
            this.b = (zzjr) zzjpVar.zzi();
            zziu zziuVar = (zziu) zziwVar.zzq();
            zzjz zzjzVar = (zzjz) zziwVar.zze().zzq();
            zzjzVar.zza(z);
            zziuVar.zzd(zzjzVar);
            zziw zziwVar2 = (zziw) zziuVar.zzi();
            zzjr zzjrVar = (zzjr) this.b;
            if (j != 0) {
                zzjp zzjpVar2 = (zzjp) zzjrVar.zzq();
                zzjpVar2.zze(j);
                zzjrVar = (zzjr) zzjpVar2.zzi();
            }
            h(zziwVar2, zzjrVar);
        } catch (Throwable th) {
            zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    public void f(zzja zzjaVar, long j, boolean z) {
        try {
            zziy zziyVar = (zziy) zzjaVar.zzq();
            zzjz zzjzVar = (zzjz) zzjaVar.zzc().zzq();
            zzjzVar.zza(z);
            zziyVar.zzc(zzjzVar);
            zzja zzjaVar2 = (zzja) zziyVar.zzi();
            zzjr zzjrVar = (zzjr) this.b;
            if (j != 0) {
                zzjp zzjpVar = (zzjp) zzjrVar.zzq();
                zzjpVar.zze(j);
                zzjrVar = (zzjr) zzjpVar.zzi();
            }
            i(zzjaVar2, zzjrVar);
        } catch (Throwable th) {
            zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    public void g(zzkn zzknVar) {
        try {
            eg0 eg0Var = (eg0) this.c;
            zzkf zzkfVarZza = zzkh.zza();
            zzkfVarZza.zzd((zzjr) this.b);
            zzkfVarZza.zze(zzknVar);
            eg0Var.B((zzkh) zzkfVarZza.zzi());
        } catch (Throwable th) {
            zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    public void h(zziw zziwVar, zzjr zzjrVar) {
        if (zziwVar == null) {
            return;
        }
        try {
            zzkf zzkfVarZza = zzkh.zza();
            zzkfVarZza.zzd(zzjrVar);
            zzkfVarZza.zza(zziwVar);
            ((eg0) this.c).B((zzkh) zzkfVarZza.zzi());
        } catch (Throwable th) {
            zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }

    public void i(zzja zzjaVar, zzjr zzjrVar) {
        if (zzjaVar == null) {
            return;
        }
        try {
            zzkf zzkfVarZza = zzkh.zza();
            zzkfVarZza.zzd(zzjrVar);
            zzkfVarZza.zzb(zzjaVar);
            ((eg0) this.c).B((zzkh) zzkfVarZza.zzi());
        } catch (Throwable th) {
            zzc.zzp("BillingLogger", "Unable to log.", th);
        }
    }
}
