package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class mn9 implements Iterable, bl5 {
    public int b;
    public int d;
    public int e;
    public boolean f;
    public int g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HashMap f3658i;
    public ir6 j;
    public int[] a = new int[0];
    public Object[] c = new Object[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f3657h = new ArrayList();

    public final int b(ek ekVar) {
        if (this.f) {
            iw6.o("Use active SlotWriter to determine anchor location instead");
            throw null;
        }
        if (ekVar.a()) {
            return ekVar.a;
        }
        n39.J("Anchor refers to a group that was removed");
        throw null;
    }

    public final void c() {
        this.f3658i = new HashMap();
    }

    public final ln9 e() {
        if (this.f) {
            j2b.h("Cannot read while a writer is pending");
            return null;
        }
        this.e++;
        return new ln9(this);
    }

    public final on9 f() {
        if (this.f) {
            iw6.o("Cannot start a writer when another writer is pending");
            throw null;
        }
        if (this.e > 0) {
            iw6.o("Cannot start a writer when a reader is pending");
            throw null;
        }
        this.f = true;
        this.g++;
        return new on9(this);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new fc4(this, 0, this.b);
    }
}
