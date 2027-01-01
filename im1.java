package defpackage;

import com.google.common.collect.MutableClassToInstanceMap;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class im1 extends jy3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ im1(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.tx3, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        boolean zContains;
        switch (this.a) {
            case 0:
                if (obj == null) {
                    return false;
                }
                Set set = (Set) this.b;
                set.getClass();
                try {
                    zContains = set.contains(obj);
                    break;
                } catch (ClassCastException | NullPointerException unused) {
                    zContains = false;
                }
                return zContains;
            default:
                return super.contains(obj);
        }
    }

    @Override // defpackage.tx3, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.a) {
            case 0:
                return standardContainsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // defpackage.jy3, defpackage.tx3, defpackage.ey3
    public final Set delegate() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return (Set) obj;
            default:
                return ((MutableClassToInstanceMap) obj).delegate().entrySet();
        }
    }

    @Override // defpackage.tx3, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        switch (this.a) {
            case 1:
                return new d3(delegate().iterator(), 4);
            default:
                return super.iterator();
        }
    }

    @Override // defpackage.tx3, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        boolean zRemove;
        switch (this.a) {
            case 0:
                if (obj == null) {
                    return false;
                }
                Set set = (Set) this.b;
                set.getClass();
                try {
                    zRemove = set.remove(obj);
                    break;
                } catch (ClassCastException | NullPointerException unused) {
                    zRemove = false;
                }
                return zRemove;
            default:
                return super.remove(obj);
        }
    }

    @Override // defpackage.tx3, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        switch (this.a) {
            case 0:
                return standardRemoveAll(collection);
            default:
                return super.removeAll(collection);
        }
    }

    @Override // defpackage.tx3, java.util.Collection
    public Object[] toArray() {
        switch (this.a) {
            case 1:
                return standardToArray();
            default:
                return super.toArray();
        }
    }

    @Override // defpackage.tx3, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        switch (this.a) {
            case 1:
                return standardToArray(objArr);
            default:
                return super.toArray(objArr);
        }
    }

    @Override // defpackage.jy3, defpackage.ey3
    public Object delegate() {
        switch (this.a) {
            case 0:
                return (Set) this.b;
            default:
                return super.delegate();
        }
    }

    @Override // defpackage.jy3, defpackage.tx3, defpackage.ey3
    public Collection delegate() {
        switch (this.a) {
            case 0:
                return (Set) this.b;
            default:
                return super.delegate();
        }
    }
}
