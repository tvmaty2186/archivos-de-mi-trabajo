package com.google.common.primitives;

import defpackage.jna;
import defpackage.xz8;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
class Longs$LongArrayAsList extends AbstractList<Long> implements RandomAccess, Serializable {
    private static final long serialVersionUID = 0;
    final long[] array;
    final int end;
    final int start;

    public Longs$LongArrayAsList(long[] jArr, int i2, int i3) {
        this.array = jArr;
        this.start = i2;
        this.end = i3;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (!(obj instanceof Long)) {
            return false;
        }
        long[] jArr = this.array;
        long jLongValue = ((Long) obj).longValue();
        int i2 = this.start;
        int i3 = this.end;
        while (i2 < i3) {
            if (jArr[i2] == jLongValue) {
                if (i2 != -1) {
                    return true;
                }
                return false;
            }
            i2++;
        }
        i2 = -1;
        if (i2 != -1) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Longs$LongArrayAsList)) {
            return super.equals(obj);
        }
        Longs$LongArrayAsList longs$LongArrayAsList = (Longs$LongArrayAsList) obj;
        int size = size();
        if (longs$LongArrayAsList.size() != size) {
            return false;
        }
        for (int i2 = 0; i2 < size; i2++) {
            if (this.array[this.start + i2] != longs$LongArrayAsList.array[longs$LongArrayAsList.start + i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Long get(int i2) {
        xz8.m(i2, size());
        return Long.valueOf(this.array[this.start + i2]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iG = 1;
        for (int i2 = this.start; i2 < this.end; i2++) {
            iG = (iG * 31) + jna.G(this.array[i2]);
        }
        return iG;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (obj instanceof Long) {
            long[] jArr = this.array;
            long jLongValue = ((Long) obj).longValue();
            int i2 = this.start;
            int i3 = this.end;
            while (true) {
                if (i2 >= i3) {
                    i2 = -1;
                    break;
                }
                if (jArr[i2] == jLongValue) {
                    break;
                }
                i2++;
            }
            if (i2 >= 0) {
                return i2 - this.start;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        if (obj instanceof Long) {
            long[] jArr = this.array;
            long jLongValue = ((Long) obj).longValue();
            int i2 = this.start;
            int i3 = this.end - 1;
            while (true) {
                if (i3 < i2) {
                    i3 = -1;
                    break;
                }
                if (jArr[i3] == jLongValue) {
                    break;
                }
                i3--;
            }
            if (i3 >= 0) {
                return i3 - this.start;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public Long set(int i2, Long l) {
        xz8.m(i2, size());
        long[] jArr = this.array;
        int i3 = this.start + i2;
        long j = jArr[i3];
        l.getClass();
        jArr[i3] = l.longValue();
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.end - this.start;
    }

    @Override // java.util.AbstractList, java.util.List
    public List<Long> subList(int i2, int i3) {
        xz8.q(i2, i3, size());
        if (i2 == i3) {
            return Collections.EMPTY_LIST;
        }
        long[] jArr = this.array;
        int i4 = this.start;
        return new Longs$LongArrayAsList(jArr, i2 + i4, i4 + i3);
    }

    public long[] toLongArray() {
        return Arrays.copyOfRange(this.array, this.start, this.end);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder sb = new StringBuilder(size() * 10);
        sb.append('[');
        sb.append(this.array[this.start]);
        int i2 = this.start;
        while (true) {
            i2++;
            if (i2 >= this.end) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(this.array[i2]);
        }
    }

    public Longs$LongArrayAsList(long[] jArr) {
        this(jArr, 0, jArr.length);
    }
}
