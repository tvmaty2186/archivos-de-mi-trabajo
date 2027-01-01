package defpackage;

import com.facebook.react.bridge.ReactMarkerConstants;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class lh2 {
    public final long a;
    public final LinkedHashMap b = new LinkedHashMap();

    public lh2(int i2) {
        this.a = i2;
    }

    public final long a(ReactMarkerConstants reactMarkerConstants) {
        mh2 mh2Var = (mh2) this.b.get(reactMarkerConstants);
        if (mh2Var != null) {
            return mh2Var.a;
        }
        return -1L;
    }

    public final String toString() {
        return "FabricCommitPoint{mCommitNumber=" + this.a + ", mPoints=" + this.b + "}";
    }
}
