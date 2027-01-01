package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class fk6 {
    public static final CopyOnWriteArraySet d = new CopyOnWriteArraySet();
    public final String a;
    public final String b;
    public final List c;

    public fk6(String str, List list, String str2) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public static final CopyOnWriteArraySet a() {
        if (st1.a.contains(fk6.class)) {
            return null;
        }
        try {
            return d;
        } catch (Throwable th) {
            st1.a(fk6.class, th);
            return null;
        }
    }

    public final ArrayList b() {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            return new ArrayList(this.c);
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }

    public final String c() {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            return this.a;
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }
}
