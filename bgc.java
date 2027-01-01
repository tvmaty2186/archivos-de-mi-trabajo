package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdq;
import com.google.android.gms.measurement.internal.zzp;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class bgc implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ zzp d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ xfc f;
    public final /* synthetic */ Object g;

    public bgc(xfc xfcVar, String str, String str2, zzp zzpVar, boolean z, zzdq zzdqVar) {
        this.b = str;
        this.c = str2;
        this.d = zzpVar;
        this.e = z;
        this.g = zzdqVar;
        this.f = xfcVar;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00ef -> B:52:0x00f6). Please report as a decompilation issue!!! */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zzp zzpVar = this.d;
                String str = this.c;
                String str2 = this.b;
                zzdq zzdqVar = (zzdq) this.g;
                xfc xfcVar = this.f;
                Bundle bundle = new Bundle();
                try {
                    try {
                        adc adcVar = xfcVar.e;
                        if (adcVar == null) {
                            xfcVar.zzj().g.c("Failed to get user properties; not connected to service", str2, str);
                            xfcVar.H().e0(zzdqVar, bundle);
                        } else {
                            Preconditions.checkNotNull(zzpVar);
                            bundle = hhc.U(adcVar.D(str2, str, this.e, zzpVar));
                            xfcVar.Z();
                            xfcVar.H().e0(zzdqVar, bundle);
                        }
                    } catch (RemoteException e) {
                        xfcVar.zzj().g.c("Failed to get user properties; remote exception", str2, e);
                        xfcVar.H().e0(zzdqVar, bundle);
                    }
                    return;
                } catch (Throwable th) {
                    xfcVar.H().e0(zzdqVar, bundle);
                    throw th;
                }
            default:
                synchronized (((AtomicReference) this.g)) {
                    try {
                        try {
                            xfc xfcVar2 = this.f;
                            adc adcVar2 = xfcVar2.e;
                            if (adcVar2 == null) {
                                xfcVar2.zzj().g.d("(legacy) Failed to get user properties; not connected to service", null, this.b, this.c);
                                ((AtomicReference) this.g).set(Collections.EMPTY_LIST);
                                ((AtomicReference) this.g).notify();
                                return;
                            } else {
                                if (TextUtils.isEmpty(null)) {
                                    Preconditions.checkNotNull(this.d);
                                    ((AtomicReference) this.g).set(adcVar2.D(this.b, this.c, this.e, this.d));
                                } else {
                                    ((AtomicReference) this.g).set(adcVar2.d(null, this.b, this.c, this.e));
                                }
                                this.f.Z();
                                ((AtomicReference) this.g).notify();
                                return;
                            }
                        } catch (RemoteException e2) {
                            this.f.zzj().g.d("(legacy) Failed to get user properties; remote exception", null, this.b, e2);
                            ((AtomicReference) this.g).set(Collections.EMPTY_LIST);
                            ((AtomicReference) this.g).notify();
                        }
                    } catch (Throwable th2) {
                        ((AtomicReference) this.g).notify();
                        throw th2;
                    }
                }
                break;
        }
    }

    public bgc(xfc xfcVar, AtomicReference atomicReference, String str, String str2, zzp zzpVar, boolean z) {
        this.g = atomicReference;
        this.b = str;
        this.c = str2;
        this.d = zzpVar;
        this.e = z;
        this.f = xfcVar;
    }
}
