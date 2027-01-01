package defpackage;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class co9 implements Iterator {
    public final /* synthetic */ int a;
    public int b = -1;
    public boolean c;
    public Iterator d;
    public final /* synthetic */ AbstractMap e;

    public /* synthetic */ co9(AbstractMap abstractMap, int i2) {
        this.a = i2;
        this.e = abstractMap;
    }

    public final Iterator a() {
        int i2 = this.a;
        AbstractMap abstractMap = this.e;
        switch (i2) {
            case 0:
                if (this.d == null) {
                    this.d = ((sn9) abstractMap).c.entrySet().iterator();
                }
                break;
            case 1:
                if (this.d == null) {
                    this.d = ((tn9) abstractMap).c.entrySet().iterator();
                }
                break;
            default:
                if (this.d == null) {
                    this.d = ((un9) abstractMap).b.entrySet().iterator();
                }
                break;
        }
        return this.d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.a;
        AbstractMap abstractMap = this.e;
        switch (i2) {
            case 0:
                sn9 sn9Var = (sn9) abstractMap;
                return this.b + 1 < sn9Var.b.size() || (!sn9Var.c.isEmpty() && a().hasNext());
            case 1:
                tn9 tn9Var = (tn9) abstractMap;
                return this.b + 1 < tn9Var.b.size() || (!tn9Var.c.isEmpty() && a().hasNext());
            default:
                un9 un9Var = (un9) abstractMap;
                return this.b + 1 < un9Var.a.size() || (!un9Var.b.isEmpty() && a().hasNext());
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.a;
        AbstractMap abstractMap = this.e;
        switch (i2) {
            case 0:
                this.c = true;
                int i3 = this.b + 1;
                this.b = i3;
                sn9 sn9Var = (sn9) abstractMap;
                return i3 < sn9Var.b.size() ? (Map.Entry) sn9Var.b.get(this.b) : (Map.Entry) a().next();
            case 1:
                this.c = true;
                int i4 = this.b + 1;
                this.b = i4;
                tn9 tn9Var = (tn9) abstractMap;
                return i4 < tn9Var.b.size() ? (Map.Entry) tn9Var.b.get(this.b) : (Map.Entry) a().next();
            default:
                this.c = true;
                int i5 = this.b + 1;
                this.b = i5;
                un9 un9Var = (un9) abstractMap;
                return i5 < un9Var.a.size() ? (Map.Entry) un9Var.a.get(this.b) : (Map.Entry) a().next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i2 = this.a;
        AbstractMap abstractMap = this.e;
        switch (i2) {
            case 0:
                sn9 sn9Var = (sn9) abstractMap;
                if (!this.c) {
                    j2b.h("remove() was called before next()");
                } else {
                    this.c = false;
                    int i3 = sn9.g;
                    sn9Var.b();
                    if (this.b >= sn9Var.b.size()) {
                        a().remove();
                    } else {
                        int i4 = this.b;
                        this.b = i4 - 1;
                        sn9Var.i(i4);
                    }
                }
                break;
            case 1:
                tn9 tn9Var = (tn9) abstractMap;
                if (!this.c) {
                    j2b.h("remove() was called before next()");
                } else {
                    this.c = false;
                    int i5 = tn9.f4216h;
                    tn9Var.b();
                    if (this.b >= tn9Var.b.size()) {
                        a().remove();
                    } else {
                        int i6 = this.b;
                        this.b = i6 - 1;
                        tn9Var.h(i6);
                    }
                }
                break;
            default:
                un9 un9Var = (un9) abstractMap;
                if (!this.c) {
                    j2b.h("remove() was called before next()");
                } else {
                    this.c = false;
                    int i7 = un9.f;
                    un9Var.b();
                    if (this.b >= un9Var.a.size()) {
                        a().remove();
                    } else {
                        int i8 = this.b;
                        this.b = i8 - 1;
                        un9Var.i(i8);
                    }
                }
                break;
        }
    }
}
