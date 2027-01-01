package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class gc2 {
    public final String a;
    public final aa4 b;

    public gc2(Set set, aa4 aa4Var) {
        this.a = b(set);
        this.b = aa4Var;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            f90 f90Var = (f90) it.next();
            sb.append(f90Var.a);
            sb.append('/');
            sb.append(f90Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set setUnmodifiableSet;
        Set setUnmodifiableSet2;
        aa4 aa4Var = this.b;
        synchronized (((HashSet) aa4Var.b)) {
            setUnmodifiableSet = Collections.unmodifiableSet((HashSet) aa4Var.b);
        }
        boolean zIsEmpty = setUnmodifiableSet.isEmpty();
        String str = this.a;
        if (zIsEmpty) {
            return str;
        }
        StringBuilder sbM = do3.m(str, ' ');
        synchronized (((HashSet) aa4Var.b)) {
            setUnmodifiableSet2 = Collections.unmodifiableSet((HashSet) aa4Var.b);
        }
        sbM.append(b(setUnmodifiableSet2));
        return sbM.toString();
    }
}
