package defpackage;

import com.facebook.g0;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class iv9 implements Iterator, bl5 {
    public final kp9 a;
    public final Iterator b;
    public int c;
    public Map.Entry d;
    public Map.Entry e;
    public final /* synthetic */ int f;

    public iv9(kp9 kp9Var, Iterator it, int i2) {
        this.f = i2;
        this.a = kp9Var;
        this.b = it;
        this.c = kp9Var.a().d;
        a();
    }

    public final void a() {
        this.d = this.e;
        Iterator it = this.b;
        this.e = it.hasNext() ? (Map.Entry) it.next() : null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.e != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f) {
            case 0:
                a();
                if (this.d != null) {
                    return new hv9(this);
                }
                g0.e();
                return null;
            case 1:
                Map.Entry entry = this.e;
                if (entry != null) {
                    a();
                    return entry.getKey();
                }
                g0.e();
                return null;
            default:
                Map.Entry entry2 = this.e;
                if (entry2 != null) {
                    a();
                    return entry2.getValue();
                }
                g0.e();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        kp9 kp9Var = this.a;
        if (kp9Var.a().d != this.c) {
            cp.m();
            return;
        }
        Map.Entry entry = this.d;
        if (entry == null) {
            g0.e();
            return;
        }
        kp9Var.remove(entry.getKey());
        this.d = null;
        Unit unit = Unit.a;
        this.c = kp9Var.a().d;
    }
}
