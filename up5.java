package defpackage;

import com.google.protobuf.LazyField;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class up5 implements Iterator {
    public final /* synthetic */ int a;
    public Iterator b;

    public up5(Iterator it) {
        this.a = 0;
        this.b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) this.b.next();
                if (!(entry.getValue() instanceof LazyField)) {
                    return entry;
                }
                sp5 sp5Var = new sp5();
                sp5Var.a = entry;
                return sp5Var;
            case 1:
                Map.Entry entry2 = (Map.Entry) this.b.next();
                if (!(entry2.getValue() instanceof vp5)) {
                    return entry2;
                }
                tp5 tp5Var = new tp5();
                tp5Var.a = entry2;
                return tp5Var;
            case 2:
                return (String) this.b.next();
            case 3:
                return (String) this.b.next();
            default:
                return (String) this.b.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                this.b.remove();
                return;
            case 1:
                this.b.remove();
                return;
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException("Remove not supported");
        }
    }

    public /* synthetic */ up5(int i2) {
        this.a = i2;
    }
}
