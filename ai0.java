package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ai0 implements xh4 {
    public final List a;
    public int b;
    public int c;
    public final String d;

    public ai0(List list, String str) {
        yk7.G(list, "Header list");
        this.a = list;
        this.d = str;
        this.b = a(-1);
        this.c = -1;
    }

    public final int a(int i2) {
        if (i2 < -1) {
            return -1;
        }
        List list = this.a;
        int size = list.size() - 1;
        boolean zEqualsIgnoreCase = false;
        while (!zEqualsIgnoreCase && i2 < size) {
            i2++;
            String str = this.d;
            zEqualsIgnoreCase = str == null ? true : str.equalsIgnoreCase(((sh4) list.get(i2)).getName());
        }
        if (zEqualsIgnoreCase) {
            return i2;
        }
        return -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.b;
        if (i2 < 0) {
            qh1.d("Iteration already finished.");
            return null;
        }
        this.c = i2;
        this.b = a(i2);
        return (sh4) this.a.get(i2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i2 = this.c;
        if (!(i2 >= 0)) {
            j2b.h("No header to remove");
            return;
        }
        this.a.remove(i2);
        this.c = -1;
        this.b--;
    }
}
