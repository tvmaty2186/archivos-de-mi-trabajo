package com.google.common.collect;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.l55;
import defpackage.nh7;
import defpackage.q44;
import defpackage.rv;
import defpackage.sa2;
import defpackage.wj1;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c2 implements Comparator {
    static final int LEFT_IS_GREATER = 1;
    static final int RIGHT_IS_GREATER = -1;

    public static c2 allEqual() {
        return AllEqualOrdering.INSTANCE;
    }

    public static c2 arbitrary() {
        return nh7.a;
    }

    public static <T> c2 explicit(T t, T... tArr) {
        return explicit(new Lists$OnePlusArrayList(t, tArr));
    }

    public static <T> c2 from(Comparator<T> comparator) {
        return comparator instanceof c2 ? (c2) comparator : new ComparatorOrdering(comparator);
    }

    public static <C extends Comparable> c2 natural() {
        return NaturalOrdering.INSTANCE;
    }

    public static c2 usingToString() {
        return UsingToStringOrdering.INSTANCE;
    }

    @Deprecated
    public int binarySearch(List<Object> list, Object obj) {
        return Collections.binarySearch(list, obj, this);
    }

    public <U> c2 compound(Comparator<? super U> comparator) {
        comparator.getClass();
        return new CompoundOrdering(this, comparator);
    }

    public <E> List<E> greatestOf(Iterable<E> iterable, int i2) {
        return reverse().leastOf(iterable, i2);
    }

    public <E> ImmutableList<E> immutableSortedCopy(Iterable<E> iterable) {
        return ImmutableList.sortedCopyOf(this, iterable);
    }

    public boolean isOrdered(Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (compare(next, next2) > 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public boolean isStrictlyOrdered(Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        Object next = it.next();
        while (it.hasNext()) {
            Object next2 = it.next();
            if (compare(next, next2) >= 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public <E> List<E> leastOf(Iterator<E> it, int i2) {
        it.getClass();
        rv.k(i2, CampaignEx.JSON_KEY_AD_K);
        if (i2 == 0 || !it.hasNext()) {
            return Collections.EMPTY_LIST;
        }
        if (i2 >= 1073741823) {
            ArrayList arrayListB = f1.b(it);
            Collections.sort(arrayListB, this);
            if (arrayListB.size() > i2) {
                arrayListB.subList(i2, arrayListB.size()).clear();
            }
            arrayListB.trimToSize();
            return Collections.unmodifiableList(arrayListB);
        }
        wj1 wj1Var = new wj1(this, i2);
        Object[] objArr = (Object[]) wj1Var.c;
        while (true) {
            int iMax = 0;
            if (!it.hasNext()) {
                break;
            }
            E next = it.next();
            if (i2 != 0) {
                int i3 = wj1Var.b;
                if (i3 == 0) {
                    objArr[0] = next;
                    wj1Var.d = next;
                    wj1Var.b = 1;
                } else if (i3 < i2) {
                    wj1Var.b = i3 + 1;
                    objArr[i3] = next;
                    if (compare(next, wj1Var.d) > 0) {
                        wj1Var.d = next;
                    }
                } else if (compare(next, wj1Var.d) < 0) {
                    int i4 = wj1Var.b;
                    int i5 = i4 + 1;
                    wj1Var.b = i5;
                    objArr[i4] = next;
                    int i6 = i2 * 2;
                    if (i5 == i6) {
                        int i7 = i6 - 1;
                        int I = sa2.I(i7, RoundingMode.CEILING) * 3;
                        int i8 = 0;
                        int i9 = 0;
                        while (iMax < i7) {
                            int i10 = ((iMax + i7) + 1) >>> 1;
                            Object obj = objArr[i10];
                            objArr[i10] = objArr[i7];
                            int i11 = iMax;
                            int i12 = i11;
                            while (i11 < i7) {
                                if (compare(objArr[i11], obj) < 0) {
                                    Object obj2 = objArr[i12];
                                    objArr[i12] = objArr[i11];
                                    objArr[i11] = obj2;
                                    i12++;
                                }
                                i11++;
                            }
                            objArr[i7] = objArr[i12];
                            objArr[i12] = obj;
                            if (i12 <= i2) {
                                if (i12 >= i2) {
                                    break;
                                }
                                iMax = Math.max(i12, iMax + 1);
                                i9 = i12;
                            } else {
                                i7 = i12 - 1;
                            }
                            i8++;
                            if (i8 >= I) {
                                Arrays.sort(objArr, iMax, i7 + 1, this);
                                break;
                            }
                        }
                        wj1Var.b = i2;
                        wj1Var.d = objArr[i9];
                        for (int i13 = i9 + 1; i13 < i2; i13++) {
                            if (compare(objArr[i13], wj1Var.d) > 0) {
                                wj1Var.d = objArr[i13];
                            }
                        }
                    }
                }
            }
        }
        Arrays.sort(objArr, 0, wj1Var.b, this);
        if (wj1Var.b > i2) {
            Arrays.fill(objArr, i2, objArr.length, (Object) null);
            wj1Var.b = i2;
            wj1Var.d = objArr[i2 - 1];
        }
        return Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(objArr, wj1Var.b)));
    }

    public <S> c2 lexicographical() {
        return new LexicographicalOrdering(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E> E max(E e, E e2, E e3, E... eArr) {
        E e4 = (E) max(max(e, e2), e3);
        for (E e5 : eArr) {
            e4 = (E) max(e4, e5);
        }
        return e4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <E> E min(E e, E e2, E e3, E... eArr) {
        E e4 = (E) min(min(e, e2), e3);
        for (E e5 : eArr) {
            e4 = (E) min(e4, e5);
        }
        return e4;
    }

    public <S> c2 nullsFirst() {
        return new NullsFirstOrdering(this);
    }

    public <S> c2 nullsLast() {
        return new NullsLastOrdering(this);
    }

    public <T2> c2 onKeys() {
        return onResultOf(Maps$EntryFunction.KEY);
    }

    public <F> c2 onResultOf(q44 q44Var) {
        return new ByFunctionOrdering(q44Var, this);
    }

    public <S> c2 reverse() {
        return new ReverseOrdering(this);
    }

    public <E> List<E> sortedCopy(Iterable<E> iterable) {
        Object[] objArrY = l55.Y(iterable);
        Arrays.sort(objArrY, this);
        return f1.a(Arrays.asList(objArrY));
    }

    public static <T> c2 compound(Iterable<? extends Comparator<? super T>> iterable) {
        return new CompoundOrdering(iterable);
    }

    public <E> List<E> greatestOf(Iterator<E> it, int i2) {
        return reverse().leastOf(it, i2);
    }

    public static <T> c2 explicit(List<T> list) {
        return new ExplicitOrdering(list);
    }

    @Deprecated
    public static <T> c2 from(c2 c2Var) {
        c2Var.getClass();
        return c2Var;
    }

    public <E> E max(Iterable<E> iterable) {
        return (E) max(iterable.iterator());
    }

    public <E> E min(Iterable<E> iterable) {
        return (E) min(iterable.iterator());
    }

    public <E> E max(E e, E e2) {
        return compare(e, e2) >= 0 ? e : e2;
    }

    public <E> E min(E e, E e2) {
        return compare(e, e2) <= 0 ? e : e2;
    }

    public <E> E max(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) max(next, it.next());
        }
        return next;
    }

    public <E> E min(Iterator<E> it) {
        E next = it.next();
        while (it.hasNext()) {
            next = (E) min(next, it.next());
        }
        return next;
    }

    public <E> List<E> leastOf(Iterable<E> iterable, int i2) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= ((long) i2) * 2) {
                Object[] array = collection.toArray();
                Arrays.sort(array, this);
                if (array.length > i2) {
                    array = Arrays.copyOf(array, i2);
                }
                return Collections.unmodifiableList(Arrays.asList(array));
            }
        }
        return leastOf(iterable.iterator(), i2);
    }
}
