package defpackage;

import com.fingerprintjs.android.fingerprint.Fingerprinter$Version;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zn3 {
    public final Fingerprinter$Version a;
    public final Fingerprinter$Version b;
    public final StabilityLevel c;

    public zn3(Fingerprinter$Version fingerprinter$Version, Fingerprinter$Version fingerprinter$Version2, StabilityLevel stabilityLevel) {
        fingerprinter$Version.getClass();
        stabilityLevel.getClass();
        this.a = fingerprinter$Version;
        this.b = fingerprinter$Version2;
        this.c = stabilityLevel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zn3)) {
            return false;
        }
        zn3 zn3Var = (zn3) obj;
        return this.a == zn3Var.a && this.b == zn3Var.b && this.c == zn3Var.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Fingerprinter$Version fingerprinter$Version = this.b;
        return this.c.hashCode() + ((iHashCode + (fingerprinter$Version == null ? 0 : fingerprinter$Version.hashCode())) * 31);
    }

    public final String toString() {
        return "Info(addedInVersion=" + this.a + ", removedInVersion=" + this.b + ", stabilityLevel=" + this.c + ')';
    }
}
