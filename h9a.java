package defpackage;

import com.fingerprintjs.android.fingerprint.Fingerprinter$Version;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class h9a extends ao3 {
    public static final zn3 b = new zn3(Fingerprinter$Version.V_1, Fingerprinter$Version.V_2, StabilityLevel.OPTIMAL);
    public final String a;

    public h9a(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // defpackage.ao3
    public final String a() {
        return this.a;
    }

    @Override // defpackage.ao3
    public final zn3 b() {
        return b;
    }
}
