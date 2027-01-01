package com.facebook.soloader;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.measurement.internal.zzag;
import com.google.android.gms.measurement.internal.zzbl;
import com.google.android.gms.measurement.internal.zzp;
import com.google.android.gms.measurement.internal.zzpm;
import defpackage.adc;
import defpackage.kd4;
import defpackage.xfc;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class y implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public y(xfc xfcVar, zzp zzpVar, boolean z, zzag zzagVar, zzag zzagVar2) {
        this.a = 3;
        this.c = zzpVar;
        this.b = z;
        this.d = zzagVar;
        this.e = xfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.d;
        boolean z = this.b;
        Object obj2 = this.e;
        Object obj3 = this.c;
        switch (i2) {
            case 0:
                p pVar = (p) obj;
                File file = ((b0) obj2).a;
                q.e(2, "fb-UnpackingSoSource");
                try {
                    if (z) {
                        try {
                            v.c(file);
                        } finally {
                            Objects.toString(file);
                            q.e(2, "fb-UnpackingSoSource");
                            pVar.close();
                        }
                    }
                    b0.i((File) obj3, (byte) 1, z);
                    return;
                } catch (IOException e) {
                    kd4.k(e);
                    return;
                }
            case 1:
                zzp zzpVar = (zzp) obj3;
                xfc xfcVar = (xfc) obj2;
                adc adcVar = xfcVar.e;
                if (adcVar == null) {
                    xfcVar.zzj().g.a("Discarding data. Failed to set user property");
                    return;
                }
                Preconditions.checkNotNull(zzpVar);
                xfcVar.R(adcVar, z ? null : (zzpm) obj, zzpVar);
                xfcVar.Z();
                return;
            case 2:
                zzbl zzblVar = (zzbl) obj;
                zzp zzpVar2 = (zzp) obj3;
                xfc xfcVar2 = (xfc) obj2;
                adc adcVar2 = xfcVar2.e;
                if (adcVar2 == null) {
                    xfcVar2.zzj().g.a("Discarding data. Failed to send event to service");
                    return;
                }
                Preconditions.checkNotNull(zzpVar2);
                xfcVar2.R(adcVar2, z ? null : zzblVar, zzpVar2);
                xfcVar2.Z();
                return;
            default:
                zzp zzpVar3 = (zzp) obj3;
                xfc xfcVar3 = (xfc) obj2;
                adc adcVar3 = xfcVar3.e;
                if (adcVar3 == null) {
                    xfcVar3.zzj().g.a("Discarding data. Failed to send conditional user property to service");
                    return;
                }
                Preconditions.checkNotNull(zzpVar3);
                xfcVar3.R(adcVar3, z ? null : (zzag) obj, zzpVar3);
                xfcVar3.Z();
                return;
        }
    }

    public /* synthetic */ y(xfc xfcVar, zzp zzpVar, boolean z, AbstractSafeParcelable abstractSafeParcelable, int i2) {
        this.a = i2;
        this.c = zzpVar;
        this.b = z;
        this.d = abstractSafeParcelable;
        this.e = xfcVar;
    }

    public y(b0 b0Var, boolean z, File file, p pVar) {
        this.a = 0;
        this.e = b0Var;
        this.b = z;
        this.c = file;
        this.d = pVar;
    }
}
