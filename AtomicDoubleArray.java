package com.google.common.util.concurrent;

import com.applovin.shadow.okhttp3.HttpUrl;
import com.google.common.primitives.ImmutableLongArray;
import defpackage.jv4;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class AtomicDoubleArray implements Serializable {
    private static final long serialVersionUID = 0;
    private transient AtomicLongArray longs;

    public AtomicDoubleArray(double[] dArr) {
        int length = dArr.length;
        long[] jArr = new long[length];
        for (int i2 = 0; i2 < length; i2++) {
            jArr[i2] = Double.doubleToRawLongBits(dArr[i2]);
        }
        this.longs = new AtomicLongArray(jArr);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i2 = objectInputStream.readInt();
        jv4 jv4VarBuilder = ImmutableLongArray.builder();
        for (int i3 = 0; i3 < i2; i3++) {
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(objectInputStream.readDouble());
            jv4VarBuilder.a(1);
            long[] jArr = jv4VarBuilder.a;
            int i4 = jv4VarBuilder.b;
            jArr[i4] = jDoubleToRawLongBits;
            jv4VarBuilder.b = i4 + 1;
        }
        this.longs = new AtomicLongArray((jv4VarBuilder.b == 0 ? ImmutableLongArray.EMPTY : new ImmutableLongArray(jv4VarBuilder.a, 0, jv4VarBuilder.b)).toArray());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        int length = length();
        objectOutputStream.writeInt(length);
        for (int i2 = 0; i2 < length; i2++) {
            objectOutputStream.writeDouble(get(i2));
        }
    }

    public double addAndGet(int i2, double d) {
        while (true) {
            long j = this.longs.get(i2);
            double dLongBitsToDouble = Double.longBitsToDouble(j) + d;
            int i3 = i2;
            if (this.longs.compareAndSet(i3, j, Double.doubleToRawLongBits(dLongBitsToDouble))) {
                return dLongBitsToDouble;
            }
            i2 = i3;
        }
    }

    public final boolean compareAndSet(int i2, double d, double d2) {
        return this.longs.compareAndSet(i2, Double.doubleToRawLongBits(d), Double.doubleToRawLongBits(d2));
    }

    public final double get(int i2) {
        return Double.longBitsToDouble(this.longs.get(i2));
    }

    public final double getAndAdd(int i2, double d) {
        while (true) {
            long j = this.longs.get(i2);
            double dLongBitsToDouble = Double.longBitsToDouble(j);
            int i3 = i2;
            if (this.longs.compareAndSet(i3, j, Double.doubleToRawLongBits(dLongBitsToDouble + d))) {
                return dLongBitsToDouble;
            }
            i2 = i3;
        }
    }

    public final double getAndSet(int i2, double d) {
        return Double.longBitsToDouble(this.longs.getAndSet(i2, Double.doubleToRawLongBits(d)));
    }

    public final void lazySet(int i2, double d) {
        this.longs.lazySet(i2, Double.doubleToRawLongBits(d));
    }

    public final int length() {
        return this.longs.length();
    }

    public final void set(int i2, double d) {
        this.longs.set(i2, Double.doubleToRawLongBits(d));
    }

    public String toString() {
        int length = length();
        int i2 = length - 1;
        if (i2 == -1) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb = new StringBuilder(length * 19);
        sb.append('[');
        int i3 = 0;
        while (true) {
            sb.append(Double.longBitsToDouble(this.longs.get(i3)));
            if (i3 == i2) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            i3++;
        }
    }

    public final boolean weakCompareAndSet(int i2, double d, double d2) {
        return this.longs.weakCompareAndSet(i2, Double.doubleToRawLongBits(d), Double.doubleToRawLongBits(d2));
    }

    public AtomicDoubleArray(int i2) {
        this.longs = new AtomicLongArray(i2);
    }
}
