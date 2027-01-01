package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class p1b {
    public static final ArrayList a = new ArrayList();

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new y1b(19, new m1b(21, 0, 0), 2));
        arrayList.add(new y1b(19, new m1b(22, 0, 0), 0));
        arrayList.add(new y1b(21, new m1b(23, 0, 0), 1));
        Collections.sort(arrayList, new v54(17));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            y1b y1bVar = (y1b) arrayList.get(i2);
            m1b m1bVar = null;
            y1b y1bVar2 = i2 < size + (-1) ? (y1b) arrayList.get(i2 + 1) : null;
            m1b m1bVar2 = y1bVar.b;
            if (y1bVar2 != null) {
                m1bVar = y1bVar2.b;
            }
            a.add(new Pair(new q1b(m1bVar2, m1bVar, true, false), y1bVar));
            i2++;
        }
    }
}
