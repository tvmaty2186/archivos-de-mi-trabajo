package defpackage;

import com.fingerprintjs.android.fingerprint.Fingerprinter$Version;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class c99 extends ao3 {
    public static final zn3 b = new zn3(Fingerprinter$Version.V_2, null, StabilityLevel.OPTIMAL);
    public final List a;

    public c99(List list) {
        list.getClass();
        this.a = list;
    }

    @Override // defpackage.ao3
    public final String a() {
        StringBuilder sb = new StringBuilder();
        for (Pair pair : this.a) {
            sb.append((String) pair.getFirst());
            sb.append((String) pair.getSecond());
        }
        return sb.toString();
    }

    @Override // defpackage.ao3
    public final zn3 b() {
        return b;
    }
}
