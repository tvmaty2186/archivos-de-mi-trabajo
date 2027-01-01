package defpackage;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.LinkedList;
import razerdp.basepopup.a;
import razerdp.basepopup.b;
import razerdp.basepopup.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class stb {
    public static final HashMap a = new HashMap();

    public static String a(c cVar) {
        a aVar;
        b bVar;
        if (cVar == null || (aVar = cVar.c) == null || (bVar = aVar.a) == null) {
            return null;
        }
        return String.valueOf(bVar.d);
    }

    public static void b(c cVar) {
        if (cVar == null || !cVar.d) {
            return;
        }
        String strA = a(cVar);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        LinkedList linkedList = (LinkedList) a.get(strA);
        if (linkedList != null) {
            linkedList.remove(cVar);
        }
        cVar.d = false;
        razerdp.util.log.b.a("WindowManagerProxy", linkedList);
    }
}
