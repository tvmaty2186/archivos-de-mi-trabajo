package defpackage;

import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class us0 {
    public final int a;
    public final int b;
    public final LinkedList c;
    public int d;

    public us0(int i2, int i3, int i4) {
        gf8.n(i2 > 0);
        gf8.n(i3 >= 0);
        gf8.n(i4 >= 0);
        this.a = i2;
        this.b = i3;
        this.c = new LinkedList();
        this.d = i4;
    }

    public Object a() {
        return this.c.poll();
    }
}
