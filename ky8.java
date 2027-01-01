package defpackage;

import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ky8 implements ListIterator, bl5 {
    public final /* synthetic */ int a = 1;
    public final Object b;
    public final /* synthetic */ Object c;

    public ky8(k86 k86Var, int i2) {
        this.c = k86Var;
        this.b = ((List) k86Var.b).listIterator(id1.z(i2, k86Var));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.a) {
            case 0:
                ListIterator listIterator = (ListIterator) this.b;
                listIterator.add(obj);
                listIterator.previous();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((ListIterator) obj).hasPrevious();
            case 1:
                return ((ListIterator) obj).hasPrevious();
            default:
                return ((Ref$IntRef) obj).element < ((j0a) this.c).d - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((ListIterator) obj).hasNext();
            case 1:
                return ((ListIterator) obj).hasNext();
            default:
                return ((Ref$IntRef) obj).element >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((ListIterator) obj).previous();
            case 1:
                return ((ListIterator) obj).previous();
            default:
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj;
                int i3 = ref$IntRef.element + 1;
                j0a j0aVar = (j0a) this.c;
                te6.J(i3, j0aVar.d);
                ref$IntRef.element = i3;
                return j0aVar.get(i3);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        int iPreviousIndex;
        int size;
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                iPreviousIndex = ((ListIterator) obj2).previousIndex();
                size = ((ly8) obj).size();
                break;
            case 1:
                iPreviousIndex = ((ListIterator) obj2).previousIndex();
                size = ((k86) obj).size();
                break;
            default:
                return ((Ref$IntRef) obj2).element + 1;
        }
        return (size - 1) - iPreviousIndex;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((ListIterator) obj).next();
            case 1:
                return ((ListIterator) obj).next();
            default:
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj;
                int i3 = ref$IntRef.element;
                j0a j0aVar = (j0a) this.c;
                te6.J(i3, j0aVar.d);
                ref$IntRef.element = i3 - 1;
                return j0aVar.get(i3);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int iNextIndex;
        int size;
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                iNextIndex = ((ListIterator) obj2).nextIndex();
                size = ((ly8) obj).size();
                break;
            case 1:
                iNextIndex = ((ListIterator) obj2).nextIndex();
                size = ((k86) obj).size();
                break;
            default:
                return ((Ref$IntRef) obj2).element;
        }
        return (size - 1) - iNextIndex;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                ((ListIterator) this.b).remove();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.a) {
            case 0:
                ((ListIterator) this.b).set(obj);
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    public ky8(ly8 ly8Var, int i2) {
        this.c = ly8Var;
        this.b = ly8Var.a.listIterator(id1.z(i2, ly8Var));
    }

    public ky8(Ref$IntRef ref$IntRef, j0a j0aVar) {
        this.b = ref$IntRef;
        this.c = j0aVar;
    }
}
