package defpackage;

import com.fingerprintjs.android.fingerprint.Fingerprinter$Version;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ly4 extends ao3 {
    public static final zn3 b = new zn3(Fingerprinter$Version.V_4, null, StabilityLevel.STABLE);
    public final List a;

    public ly4(List list) {
        list.getClass();
        this.a = list;
    }

    @Override // defpackage.ao3
    public final String a() {
        StringBuilder sb = new StringBuilder();
        List<jy4> list = this.a;
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        for (jy4 jy4Var : list) {
            arrayList.add(jy4Var.a + jy4Var.b);
        }
        Iterator it = CollectionsKt.i0(arrayList, new se7(19)).iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
        }
        return sb.toString();
    }

    @Override // defpackage.ao3
    public final zn3 b() {
        return b;
    }
}
