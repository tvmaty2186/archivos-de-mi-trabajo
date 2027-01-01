package defpackage;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzlu;
import com.google.android.gms.measurement.internal.zzop;
import com.google.android.gms.measurement.internal.zzp;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class efc implements Runnable {
    public final /* synthetic */ int a;
    public /* synthetic */ bfc b;
    public /* synthetic */ AtomicReference c;

    public /* synthetic */ efc(bfc bfcVar, AtomicReference atomicReference, int i2) {
        this.a = i2;
        this.c = atomicReference;
        this.b = bfcVar;
    }

    private final void a() {
        synchronized (this.c) {
            try {
                try {
                    AtomicReference atomicReference = this.c;
                    oec oecVar = (oec) this.b.b;
                    atomicReference.set(Double.valueOf(oecVar.g.J(oecVar.j().P(), vbc.Y)));
                    this.c.notify();
                } catch (Throwable th) {
                    this.c.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bfc bfcVar = this.b;
                AtomicReference atomicReference = this.c;
                Bundle bundleB = bfcVar.G().p.b();
                xfc xfcVarN = ((oec) bfcVar.b).n();
                xfcVarN.I();
                xfcVarN.N();
                zzp zzpVarA0 = xfcVarN.a0(false);
                if (!((oec) xfcVarN.b).g.R(null, vbc.d1)) {
                    xfcVarN.S(new zfc(xfcVarN, atomicReference, zzpVarA0, bundleB));
                    return;
                }
                zfc zfcVar = new zfc();
                zfcVar.e = xfcVarN;
                zfcVar.b = atomicReference;
                zfcVar.c = zzpVarA0;
                zfcVar.d = bundleB;
                xfcVarN.S(zfcVar);
                return;
            case 1:
                bfc bfcVar2 = this.b;
                AtomicReference atomicReference2 = this.c;
                xfc xfcVarN2 = ((oec) bfcVar2.b).n();
                zzop zzopVarZza = zzop.zza(zzlu.SGTM_CLIENT);
                xfcVarN2.I();
                xfcVarN2.N();
                zzp zzpVarA1 = xfcVarN2.a0(false);
                t01 t01Var = new t01(15);
                t01Var.b = xfcVarN2;
                t01Var.c = atomicReference2;
                t01Var.d = zzpVarA1;
                t01Var.e = zzopVarZza;
                xfcVarN2.S(t01Var);
                return;
            case 2:
                synchronized (this.c) {
                    try {
                        try {
                            AtomicReference atomicReference3 = this.c;
                            oec oecVar = (oec) this.b.b;
                            fac facVar = oecVar.g;
                            String strP = oecVar.j().P();
                            facVar.getClass();
                            atomicReference3.set(Boolean.valueOf(facVar.R(strP, vbc.U)));
                            this.c.notify();
                        } catch (Throwable th) {
                            throw th;
                        }
                    } catch (Throwable th2) {
                        this.c.notify();
                        throw th2;
                    }
                }
                return;
            case 3:
                synchronized (this.c) {
                    try {
                        try {
                            AtomicReference atomicReference4 = this.c;
                            oec oecVar2 = (oec) this.b.b;
                            fac facVar2 = oecVar2.g;
                            String strP2 = oecVar2.j().P();
                            facVar2.getClass();
                            atomicReference4.set(facVar2.P(strP2, vbc.V));
                            this.c.notify();
                        } catch (Throwable th3) {
                            this.c.notify();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return;
            case 4:
                synchronized (this.c) {
                    try {
                        try {
                            AtomicReference atomicReference5 = this.c;
                            oec oecVar3 = (oec) this.b.b;
                            atomicReference5.set(Long.valueOf(oecVar3.g.N(oecVar3.j().P(), vbc.W)));
                            this.c.notify();
                        } catch (Throwable th5) {
                            this.c.notify();
                            throw th5;
                        }
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
                return;
            case 5:
                a();
                return;
            default:
                synchronized (this.c) {
                    try {
                        try {
                            AtomicReference atomicReference6 = this.c;
                            oec oecVar4 = (oec) this.b.b;
                            atomicReference6.set(Integer.valueOf(oecVar4.g.M(oecVar4.j().P(), vbc.X)));
                            this.c.notify();
                        } catch (Throwable th7) {
                            this.c.notify();
                            throw th7;
                        }
                    } catch (Throwable th8) {
                        throw th8;
                    }
                }
                return;
        }
    }

    public /* synthetic */ efc(int i2) {
        this.a = i2;
    }
}
