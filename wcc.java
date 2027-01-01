package defpackage;

import android.os.Bundle;
import com.google.common.collect.ImmutableSet;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class wcc implements afc {
    public final /* synthetic */ byb a;

    public wcc(byb bybVar) {
        this.a = bybVar;
    }

    @Override // defpackage.afc
    public final void a(Bundle bundle, String str, String str2, long j) {
        byb bybVar = this.a;
        if (((HashSet) bybVar.a).contains(str2)) {
            Bundle bundle2 = new Bundle();
            ImmutableSet immutableSet = mcc.a;
            String strL = c94.L(str2);
            if (strL != null) {
                str2 = strL;
            }
            bundle2.putString("events", str2);
            ((py5) bybVar.b).D(2, bundle2);
        }
    }
}
