package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class qn9 implements tj6 {
    public final ArrayList a;

    public qn9(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((pn9) arrayList.get(0)).b;
            for (int i2 = 1; i2 < arrayList.size(); i2++) {
                if (((pn9) arrayList.get(i2)).a < j) {
                    z = true;
                    break;
                }
                j = ((pn9) arrayList.get(i2)).b;
            }
        }
        bxb.h(!z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qn9.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((qn9) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }
}
