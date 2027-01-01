package defpackage;

import com.fingerprintjs.android.fingerprint.Fingerprinter$Version;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class l78 extends ao3 {
    public static final zn3 b = new zn3(Fingerprinter$Version.V_1, Fingerprinter$Version.V_4, StabilityLevel.STABLE);
    public final Map a;

    public l78(Map map) {
        map.getClass();
        this.a = map;
    }

    @Override // defpackage.ao3
    public final String a() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : this.a.entrySet()) {
            sb.append((String) entry.getKey());
            sb.append((String) entry.getValue());
        }
        return sb.toString();
    }

    @Override // defpackage.ao3
    public final zn3 b() {
        return b;
    }
}
