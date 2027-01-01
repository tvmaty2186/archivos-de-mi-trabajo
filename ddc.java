package defpackage;

import android.os.Bundle;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ddc implements afc {
    public final /* synthetic */ qp9 a;

    public ddc(qp9 qp9Var) {
        this.a = qp9Var;
    }

    @Override // defpackage.afc
    public final void a(Bundle bundle, String str, String str2, long j) {
        if (str == null || mcc.a.contains(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str2);
        bundle2.putLong("timestampInMillis", j);
        bundle2.putBundle(TJAdUnitConstants.String.BEACON_PARAMS, bundle);
        ((py5) this.a.a).D(3, bundle2);
    }
}
