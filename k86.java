package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class k86 extends i1 {
    public final /* synthetic */ int a = 1;
    public final Object b;

    public k86(List list) {
        list.getClass();
        this.b = list;
    }

    @Override // defpackage.j0, java.util.Collection, java.util.List
    public /* bridge */ boolean contains(Object obj) {
        switch (this.a) {
            case 0:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i2) {
        int i3 = this.a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                String strGroup = ((l86) obj).a.group(i2);
                return strGroup == null ? "" : strGroup;
            default:
                return ((List) obj).get(id1.y(i2, this));
        }
    }

    @Override // defpackage.j0
    public final int getSize() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((l86) obj).a.groupCount() + 1;
            default:
                return ((List) obj).size();
        }
    }

    @Override // defpackage.i1, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.a) {
            case 0:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // defpackage.i1, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.a) {
            case 1:
                return new ky8(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // defpackage.i1, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.a) {
            case 0:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // defpackage.i1, java.util.List
    public ListIterator listIterator() {
        switch (this.a) {
            case 1:
                return new ky8(this, 0);
            default:
                return super.listIterator();
        }
    }

    public k86(l86 l86Var) {
        this.b = l86Var;
    }

    @Override // defpackage.i1, java.util.List
    public ListIterator listIterator(int i2) {
        switch (this.a) {
            case 1:
                return new ky8(this, i2);
            default:
                return super.listIterator(i2);
        }
    }
}
