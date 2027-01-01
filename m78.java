package defpackage;

import com.fingerprintjs.android.fingerprint.Fingerprinter$Version;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class m78 extends ao3 {
    public static final zn3 b = new zn3(Fingerprinter$Version.V_4, null, StabilityLevel.STABLE);
    public static final Set c = bg9.a("processor");
    public static final Set d = oz.Q(new String[]{"bogomips", "cpu mhz"});
    public final mt1 a;

    public m78(mt1 mt1Var) {
        mt1Var.getClass();
        List list = mt1Var.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String lowerCase = ((String) ((Pair) obj).getFirst()).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (!c.contains(lowerCase)) {
                arrayList.add(obj);
            }
        }
        List<List> list2 = mt1Var.b;
        ArrayList arrayList2 = new ArrayList(dd1.o(list2, 10));
        for (List list3 : list2) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list3) {
                String lowerCase2 = ((String) ((Pair) obj2).getFirst()).toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                if (!d.contains(lowerCase2)) {
                    arrayList3.add(obj2);
                }
            }
            arrayList2.add(arrayList3);
        }
        this.a = new mt1(arrayList, arrayList2);
    }

    @Override // defpackage.ao3
    public final String a() {
        StringBuilder sb = new StringBuilder();
        mt1 mt1Var = this.a;
        sb.append(mt1Var.a);
        sb.append(mt1Var.b);
        return sb.toString();
    }

    @Override // defpackage.ao3
    public final zn3 b() {
        return b;
    }
}
