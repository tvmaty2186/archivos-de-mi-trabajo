package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import com.google.android.gms.internal.fido.zzp;
import com.google.android.gms.internal.fido.zzs;
import com.google.android.gms.internal.measurement.zzv;
import com.google.android.gms.measurement.internal.b;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class g5c implements RemoteCall, zzv, rdc {
    public Object a;

    @Override // defpackage.rdc
    public void a(String str, int i2, Throwable th, byte[] bArr, Map map) {
        ((b) this.a).r(str, i2, th, bArr, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public void accept(Object obj, Object obj2) throws RemoteException {
        ((zzs) ((zzp) obj).getService()).zzc(new tcc((TaskCompletionSource) obj2), (PublicKeyCredentialCreationOptions) this.a);
    }

    @Override // com.google.android.gms.internal.measurement.zzv
    public void zza(com.google.android.gms.internal.measurement.zzs zzsVar, String str, List list, boolean z, boolean z2) {
        pdc pdcVar;
        cec cecVar = (cec) this.a;
        int i2 = eec.a[zzsVar.ordinal()];
        if (i2 == 1) {
            pdcVar = cecVar.zzj().n;
        } else if (i2 != 2) {
            if (i2 != 3) {
                pdcVar = i2 != 4 ? cecVar.zzj().m : cecVar.zzj().o;
            } else if (z) {
                pdcVar = cecVar.zzj().k;
            } else {
                pdcVar = !z2 ? cecVar.zzj().l : cecVar.zzj().j;
            }
        } else if (z) {
            pdcVar = cecVar.zzj().f3792h;
        } else {
            pdcVar = !z2 ? cecVar.zzj().f3793i : cecVar.zzj().g;
        }
        int size = list.size();
        if (size == 1) {
            pdcVar.b(str, list.get(0));
            return;
        }
        if (size == 2) {
            pdcVar.c(str, list.get(0), list.get(1));
        } else if (size != 3) {
            pdcVar.a(str);
        } else {
            pdcVar.d(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
