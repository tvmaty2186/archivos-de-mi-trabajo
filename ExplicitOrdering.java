package com.google.common.collect;

import defpackage.qhc;
import defpackage.y02;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class ExplicitOrdering<T> extends c2 implements Serializable {
    private static final long serialVersionUID = 0;
    final ImmutableMap<T, Integer> rankMap;

    public ExplicitOrdering(List<T> list) {
        this(qhc.D(list));
    }

    @Override // java.util.Comparator
    public int compare(final T t, final T t2) {
        Integer num = this.rankMap.get(t);
        if (num == null) {
            throw new ClassCastException(t) { // from class: com.google.common.collect.Ordering$IncomparableValueException
                private static final long serialVersionUID = 0;
                final Object value;

                {
                    super(y02.m(t, "Cannot compare value: "));
                    this.value = t;
                }
            };
        }
        int iIntValue = num.intValue();
        Integer num2 = this.rankMap.get(t2);
        if (num2 != null) {
            return iIntValue - num2.intValue();
        }
        throw new ClassCastException(t2) { // from class: com.google.common.collect.Ordering$IncomparableValueException
            private static final long serialVersionUID = 0;
            final Object value;

            {
                super(y02.m(t2, "Cannot compare value: "));
                this.value = t2;
            }
        };
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj instanceof ExplicitOrdering) {
            return this.rankMap.equals(((ExplicitOrdering) obj).rankMap);
        }
        return false;
    }

    public int hashCode() {
        return this.rankMap.hashCode();
    }

    public String toString() {
        return "Ordering.explicit(" + this.rankMap.keySet() + ")";
    }

    public ExplicitOrdering(ImmutableMap<T, Integer> immutableMap) {
        this.rankMap = immutableMap;
    }
}
