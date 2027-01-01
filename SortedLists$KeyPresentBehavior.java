package com.google.common.collect;

import defpackage.zp9;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
enum SortedLists$KeyPresentBehavior {
    ANY_PRESENT { // from class: com.google.common.collect.SortedLists$KeyPresentBehavior.1
        @Override // com.google.common.collect.SortedLists$KeyPresentBehavior
        public <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i2) {
            return i2;
        }
    },
    LAST_PRESENT { // from class: com.google.common.collect.SortedLists$KeyPresentBehavior.2
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.SortedLists$KeyPresentBehavior
        public <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i2) {
            int size = list.size() - 1;
            while (i2 < size) {
                int i3 = ((i2 + size) + 1) >>> 1;
                if (comparator.compare(list.get(i3), e) > 0) {
                    size = i3 - 1;
                } else {
                    i2 = i3;
                }
            }
            return i2;
        }
    },
    FIRST_PRESENT { // from class: com.google.common.collect.SortedLists$KeyPresentBehavior.3
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.SortedLists$KeyPresentBehavior
        public <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i2) {
            int i3 = 0;
            while (i3 < i2) {
                int i4 = (i3 + i2) >>> 1;
                if (comparator.compare(list.get(i4), e) < 0) {
                    i3 = i4 + 1;
                } else {
                    i2 = i4;
                }
            }
            return i3;
        }
    },
    FIRST_AFTER { // from class: com.google.common.collect.SortedLists$KeyPresentBehavior.4
        @Override // com.google.common.collect.SortedLists$KeyPresentBehavior
        public <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i2) {
            return SortedLists$KeyPresentBehavior.LAST_PRESENT.resultIndex(comparator, e, list, i2) + 1;
        }
    },
    LAST_BEFORE { // from class: com.google.common.collect.SortedLists$KeyPresentBehavior.5
        @Override // com.google.common.collect.SortedLists$KeyPresentBehavior
        public <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i2) {
            return SortedLists$KeyPresentBehavior.FIRST_PRESENT.resultIndex(comparator, e, list, i2) - 1;
        }
    };

    SortedLists$KeyPresentBehavior(zp9 zp9Var) {
    }

    public abstract <E> int resultIndex(Comparator<? super E> comparator, E e, List<? extends E> list, int i2);
}
