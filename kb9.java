package defpackage;

import com.fingerprintjs.android.fingerprint.Fingerprinter$Version;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class kb9 extends ao3 {
    public static final zn3 b = new zn3(Fingerprinter$Version.V_1, null, StabilityLevel.STABLE);
    public final List a;

    public kb9(List list) {
        list.getClass();
        this.a = list;
    }

    @Override // defpackage.ao3
    public final String a() {
        StringBuilder sb = new StringBuilder();
        for (jb9 jb9Var : this.a) {
            sb.append(jb9Var.a);
            sb.append(jb9Var.b);
        }
        return sb.toString();
    }

    @Override // defpackage.ao3
    public final zn3 b() {
        return b;
    }
}
