package defpackage;

import com.fingerprintjs.android.fingerprint.Fingerprinter$Version;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class vb1 extends ao3 {
    public static final zn3 b = new zn3(Fingerprinter$Version.V_2, null, StabilityLevel.OPTIMAL);
    public final List a;

    public vb1(List list) {
        list.getClass();
        this.a = list;
    }

    @Override // defpackage.ao3
    public final String a() {
        StringBuilder sb = new StringBuilder();
        for (zb6 zb6Var : this.a) {
            sb.append(zb6Var.a);
            ArrayList arrayList = zb6Var.b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                sb.append((String) obj);
            }
        }
        return sb.toString();
    }

    @Override // defpackage.ao3
    public final zn3 b() {
        return b;
    }
}
