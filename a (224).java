package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import defpackage.bl5;
import defpackage.gv4;
import defpackage.i1;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends i1 implements List, Collection, bl5 {
    public abstract a b(int i2, Object obj);

    public abstract a c(Object obj);

    @Override // defpackage.j0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.j0, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public a e(Collection collection) {
        b bVarI = i();
        bVarI.addAll(collection);
        return bVarI.i();
    }

    public abstract b i();

    @Override // defpackage.i1, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final a j(final Collection collection) {
        return l(new Function1<Object, Boolean>() { // from class: androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.AbstractPersistentList$removeAll$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(Object obj) {
                return Boolean.valueOf(collection.contains(obj));
            }
        });
    }

    public abstract a l(Function1 function1);

    @Override // defpackage.i1, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public abstract a m(int i2);

    public abstract a n(int i2, Object obj);

    @Override // defpackage.i1, java.util.List
    public final List subList(int i2, int i3) {
        return new gv4(this, i2, i3);
    }
}
