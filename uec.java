package defpackage;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.b;
import com.google.android.gms.measurement.internal.zzp;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class uec implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ zzp b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ pec d;

    public /* synthetic */ uec(pec pecVar, zzp zzpVar, Bundle bundle, int i2) {
        this.a = i2;
        this.b = zzpVar;
        this.c = bundle;
        this.d = pecVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        int i2 = this.a;
        Bundle bundle = this.c;
        zzp zzpVar = this.b;
        pec pecVar = this.d;
        switch (i2) {
            case 0:
                b bVar = pecVar.a;
                bVar.e0();
                return bVar.h(bundle, zzpVar);
            default:
                b bVar2 = pecVar.a;
                bVar2.e0();
                return bVar2.h(bundle, zzpVar);
        }
    }
}
