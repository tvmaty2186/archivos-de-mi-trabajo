package defpackage;

import com.google.firebase.sessions.DataCollectionState;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class e12 {
    public final DataCollectionState a;
    public final DataCollectionState b;
    public final double c;

    public e12(DataCollectionState dataCollectionState, DataCollectionState dataCollectionState2, double d) {
        dataCollectionState.getClass();
        dataCollectionState2.getClass();
        this.a = dataCollectionState;
        this.b = dataCollectionState2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e12)) {
            return false;
        }
        e12 e12Var = (e12) obj;
        return this.a == e12Var.a && this.b == e12Var.b && Double.compare(this.c, e12Var.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DataCollectionStatus(performance=" + this.a + ", crashlytics=" + this.b + ", sessionSamplingRate=" + this.c + ')';
    }
}
