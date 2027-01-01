package com.google.common.primitives;

import defpackage.fy2;
import defpackage.xz8;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
class Doubles$DoubleArrayAsList extends AbstractList<Double> implements RandomAccess, Serializable {
    private static final long serialVersionUID = 0;
    final double[] array;
    final int end;
    final int start;

    public Doubles$DoubleArrayAsList(double[] dArr, int i2, int i3) {
        this.array = dArr;
        this.start = i2;
        this.end = i3;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (!(obj instanceof Double)) {
            return false;
        }
        double[] dArr = this.array;
        double dDoubleValue = ((Double) obj).doubleValue();
        int i2 = this.start;
        int i3 = this.end;
        int i4 = fy2.a;
        while (i2 < i3) {
            if (dArr[i2] == dDoubleValue) {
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
        if (!(obj instanceof Doubles$DoubleArrayAsList)) {
            return super.equals(obj);
        }
        Doubles$DoubleArrayAsList doubles$DoubleArrayAsList = (Doubles$DoubleArrayAsList) obj;
        int size = size();
        if (doubles$DoubleArrayAsList.size() != size) {
            return false;
        }
        for (int i2 = 0; i2 < size; i2++) {
            if (this.array[this.start + i2] != doubles$DoubleArrayAsList.array[doubles$DoubleArrayAsList.start + i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Double get(int i2) {
        xz8.m(i2, size());
        return Double.valueOf(this.array[this.start + i2]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iHashCode = 1;
        for (int i2 = this.start; i2 < this.end; i2++) {
            double d = this.array[i2];
            int i3 = fy2.a;
            iHashCode = (iHashCode * 31) + Double.valueOf(d).hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (obj instanceof Double) {
            double[] dArr = this.array;
            double dDoubleValue = ((Double) obj).doubleValue();
            int i2 = this.start;
            int i3 = this.end;
            int i4 = fy2.a;
            while (true) {
                if (i2 >= i3) {
                    i2 = -1;
                    break;
                }
                if (dArr[i2] == dDoubleValue) {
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
        if (obj instanceof Double) {
            double[] dArr = this.array;
            double dDoubleValue = ((Double) obj).doubleValue();
            int i2 = this.start;
            int i3 = this.end;
            int i4 = fy2.a;
            int i5 = i3 - 1;
            while (true) {
                if (i5 < i2) {
                    i5 = -1;
                    break;
                }
                if (dArr[i5] == dDoubleValue) {
                    break;
                }
                i5--;
            }
            if (i5 >= 0) {
                return i5 - this.start;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public Double set(int i2, Double d) {
        xz8.m(i2, size());
        double[] dArr = this.array;
        int i3 = this.start + i2;
        double d2 = dArr[i3];
        d.getClass();
        dArr[i3] = d.doubleValue();
        return Double.valueOf(d2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.end - this.start;
    }

    @Override // java.util.AbstractList, java.util.List
    public List<Double> subList(int i2, int i3) {
        xz8.q(i2, i3, size());
        if (i2 == i3) {
            return Collections.EMPTY_LIST;
        }
        double[] dArr = this.array;
        int i4 = this.start;
        return new Doubles$DoubleArrayAsList(dArr, i2 + i4, i4 + i3);
    }

    public double[] toDoubleArray() {
        return Arrays.copyOfRange(this.array, this.start, this.end);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder sb = new StringBuilder(size() * 12);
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

    public Doubles$DoubleArrayAsList(double[] dArr) {
        this(dArr, 0, dArr.length);
    }
}
