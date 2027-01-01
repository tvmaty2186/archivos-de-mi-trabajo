package defpackage;

import com.fingerprintjs.android.fingerprint.Fingerprinter$Version;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class es1 extends ao3 {
    public static final zn3 b = new zn3(Fingerprinter$Version.V_2, null, StabilityLevel.STABLE);
    public final int a;

    public es1(int i2) {
        this.a = i2;
    }

    @Override // defpackage.ao3
    public final String a() {
        return String.valueOf(this.a);
    }

    @Override // defpackage.ao3
    public final zn3 b() {
        return b;
    }
}
