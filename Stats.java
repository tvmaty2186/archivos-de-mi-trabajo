package com.google.common.math;

import com.applovin.sdk.AppLovinMediationProvider;
import defpackage.fy2;
import defpackage.i93;
import defpackage.l55;
import defpackage.tv;
import defpackage.xz8;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class Stats implements Serializable {
    static final int BYTES = 40;
    private static final long serialVersionUID = 0;
    private final long count;
    private final double max;
    private final double mean;
    private final double min;
    private final double sumOfSquaresOfDeltas;

    public Stats(long j, double d, double d2, double d3, double d4) {
        this.count = j;
        this.mean = d;
        this.sumOfSquaresOfDeltas = d2;
        this.min = d3;
        this.max = d4;
    }

    public static Stats fromByteArray(byte[] bArr) {
        bArr.getClass();
        xz8.f(40, bArr.length, "Expected Stats.BYTES = %s remaining , got %s", bArr.length == 40);
        return readFrom(ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN));
    }

    public static double meanOf(Iterator<? extends Number> it) {
        xz8.i(it.hasNext());
        double dDoubleValue = it.next().doubleValue();
        long j = 1;
        while (it.hasNext()) {
            double dDoubleValue2 = it.next().doubleValue();
            j++;
            dDoubleValue = (fy2.a(dDoubleValue2) && fy2.a(dDoubleValue)) ? ((dDoubleValue2 - dDoubleValue) / j) + dDoubleValue : l55.r(dDoubleValue, dDoubleValue2);
        }
        return dDoubleValue;
    }

    public static Stats of(Iterable<? extends Number> iterable) {
        double dR;
        double d;
        Iterator<? extends Number> it = iterable.iterator();
        double d2 = 0.0d;
        double d3 = 0.0d;
        double dMax = Double.NaN;
        long j = 0;
        double d4 = Double.NaN;
        while (it.hasNext()) {
            double dDoubleValue = it.next().doubleValue();
            if (j != 0) {
                j++;
                if (fy2.a(dDoubleValue) && fy2.a(d2)) {
                    double d5 = dDoubleValue - d2;
                    dR = (d5 / j) + d2;
                    d = ((dDoubleValue - dR) * d5) + d3;
                } else {
                    dR = l55.r(d2, dDoubleValue);
                    d = Double.NaN;
                }
                double dMin = Math.min(d4, dDoubleValue);
                dMax = Math.max(dMax, dDoubleValue);
                d4 = dMin;
                d3 = d;
                d2 = dR;
            } else if (fy2.a(dDoubleValue)) {
                dMax = dDoubleValue;
                d2 = dMax;
                d4 = d2;
                j = 1;
            } else {
                dMax = dDoubleValue;
                d2 = dMax;
                d4 = d2;
                j = 1;
                d3 = Double.NaN;
            }
        }
        return new Stats(j, d2, d3, d4, dMax);
    }

    public static Stats readFrom(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        xz8.f(40, byteBuffer.remaining(), "Expected at least Stats.BYTES = %s remaining , got %s", byteBuffer.remaining() >= 40);
        return new Stats(byteBuffer.getLong(), byteBuffer.getDouble(), byteBuffer.getDouble(), byteBuffer.getDouble(), byteBuffer.getDouble());
    }

    public long count() {
        return this.count;
    }

    public boolean equals(Object obj) {
        if (obj == null || Stats.class != obj.getClass()) {
            return false;
        }
        Stats stats = (Stats) obj;
        return this.count == stats.count && Double.doubleToLongBits(this.mean) == Double.doubleToLongBits(stats.mean) && Double.doubleToLongBits(this.sumOfSquaresOfDeltas) == Double.doubleToLongBits(stats.sumOfSquaresOfDeltas) && Double.doubleToLongBits(this.min) == Double.doubleToLongBits(stats.min) && Double.doubleToLongBits(this.max) == Double.doubleToLongBits(stats.max);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.count), Double.valueOf(this.mean), Double.valueOf(this.sumOfSquaresOfDeltas), Double.valueOf(this.min), Double.valueOf(this.max)});
    }

    public double max() {
        xz8.t(this.count != 0);
        return this.max;
    }

    public double mean() {
        xz8.t(this.count != 0);
        return this.mean;
    }

    public double min() {
        xz8.t(this.count != 0);
        return this.min;
    }

    public double populationStandardDeviation() {
        return Math.sqrt(populationVariance());
    }

    public double populationVariance() {
        xz8.t(this.count > 0);
        if (Double.isNaN(this.sumOfSquaresOfDeltas)) {
            return Double.NaN;
        }
        if (this.count == 1) {
            return 0.0d;
        }
        double d = this.sumOfSquaresOfDeltas;
        xz8.i(!Double.isNaN(d));
        return Math.max(d, 0.0d) / count();
    }

    public double sampleStandardDeviation() {
        return Math.sqrt(sampleVariance());
    }

    public double sampleVariance() {
        xz8.t(this.count > 1);
        if (Double.isNaN(this.sumOfSquaresOfDeltas)) {
            return Double.NaN;
        }
        double d = this.sumOfSquaresOfDeltas;
        xz8.i(!Double.isNaN(d));
        return Math.max(d, 0.0d) / (this.count - 1);
    }

    public double sum() {
        return this.mean * this.count;
    }

    public double sumOfSquaresOfDeltas() {
        return this.sumOfSquaresOfDeltas;
    }

    public byte[] toByteArray() {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(40).order(ByteOrder.LITTLE_ENDIAN);
        writeTo(byteBufferOrder);
        return byteBufferOrder.array();
    }

    public String toString() {
        if (count() <= 0) {
            i93 i93VarI0 = tv.i0(this);
            i93VarI0.A("count", String.valueOf(this.count));
            return i93VarI0.toString();
        }
        i93 i93VarI1 = tv.i0(this);
        i93VarI1.A("count", String.valueOf(this.count));
        i93VarI1.A("mean", String.valueOf(this.mean));
        i93VarI1.A("populationStandardDeviation", String.valueOf(populationStandardDeviation()));
        i93VarI1.A("min", String.valueOf(this.min));
        i93VarI1.A(AppLovinMediationProvider.MAX, String.valueOf(this.max));
        return i93VarI1.toString();
    }

    public void writeTo(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        xz8.f(40, byteBuffer.remaining(), "Expected at least Stats.BYTES = %s remaining , got %s", byteBuffer.remaining() >= 40);
        byteBuffer.putLong(this.count).putDouble(this.mean).putDouble(this.sumOfSquaresOfDeltas).putDouble(this.min).putDouble(this.max);
    }

    public static double meanOf(Iterable<? extends Number> iterable) {
        return meanOf(iterable.iterator());
    }

    public static double meanOf(double... dArr) {
        xz8.i(dArr.length > 0);
        double dR = dArr[0];
        for (int i2 = 1; i2 < dArr.length; i2++) {
            double d = dArr[i2];
            dR = (fy2.a(d) && fy2.a(dR)) ? ((d - dR) / ((double) (i2 + 1))) + dR : l55.r(dR, d);
        }
        return dR;
    }

    public static double meanOf(int... iArr) {
        xz8.i(iArr.length > 0);
        double dR = iArr[0];
        for (int i2 = 1; i2 < iArr.length; i2++) {
            double d = iArr[i2];
            dR = (fy2.a(d) && fy2.a(dR)) ? ((d - dR) / ((double) (i2 + 1))) + dR : l55.r(dR, d);
        }
        return dR;
    }

    public static double meanOf(long... jArr) {
        xz8.i(jArr.length > 0);
        double dR = jArr[0];
        for (int i2 = 1; i2 < jArr.length; i2++) {
            double d = jArr[i2];
            dR = (fy2.a(d) && fy2.a(dR)) ? ((d - dR) / ((double) (i2 + 1))) + dR : l55.r(dR, d);
        }
        return dR;
    }

    public static Stats of(Iterator<? extends Number> it) {
        double dR;
        double d;
        double d2 = 0.0d;
        double d3 = 0.0d;
        double dMax = Double.NaN;
        long j = 0;
        double d4 = Double.NaN;
        while (it.hasNext()) {
            double dDoubleValue = it.next().doubleValue();
            if (j == 0) {
                if (fy2.a(dDoubleValue)) {
                    dMax = dDoubleValue;
                    d2 = dMax;
                    d4 = d2;
                    j = 1;
                } else {
                    dMax = dDoubleValue;
                    d2 = dMax;
                    d4 = d2;
                    j = 1;
                    d3 = Double.NaN;
                }
            } else {
                j++;
                if (fy2.a(dDoubleValue) && fy2.a(d2)) {
                    double d5 = dDoubleValue - d2;
                    dR = (d5 / j) + d2;
                    d = ((dDoubleValue - dR) * d5) + d3;
                } else {
                    dR = l55.r(d2, dDoubleValue);
                    d = Double.NaN;
                }
                double dMin = Math.min(d4, dDoubleValue);
                dMax = Math.max(dMax, dDoubleValue);
                d4 = dMin;
                d3 = d;
                d2 = dR;
            }
        }
        return new Stats(j, d2, d3, d4, dMax);
    }

    public static Stats of(double... dArr) {
        double dR;
        double d;
        double[] dArr2 = dArr;
        int length = dArr2.length;
        int i2 = 0;
        double d2 = 0.0d;
        double d3 = 0.0d;
        double dMax = Double.NaN;
        double dMin = Double.NaN;
        long j = 0;
        while (i2 < length) {
            double d4 = dArr2[i2];
            if (j == 0) {
                if (fy2.a(d4)) {
                    length = length;
                    dMax = d4;
                    dMin = dMax;
                    d2 = dMin;
                    j = 1;
                } else {
                    length = length;
                    dMax = d4;
                    dMin = dMax;
                    d2 = dMin;
                    j = 1;
                    d3 = Double.NaN;
                }
            } else {
                j++;
                if (fy2.a(d4) && fy2.a(d2)) {
                    double d5 = d4 - d2;
                    dR = (d5 / j) + d2;
                    d = ((d4 - dR) * d5) + d3;
                } else {
                    dR = l55.r(d2, d4);
                    d = Double.NaN;
                }
                dMin = Math.min(dMin, d4);
                dMax = Math.max(dMax, d4);
                d3 = d;
                d2 = dR;
            }
            i2++;
            dArr2 = dArr;
            length = length;
        }
        return new Stats(j, d2, d3, dMin, dMax);
    }

    public static Stats of(int... iArr) {
        double dR;
        double d;
        int[] iArr2 = iArr;
        int length = iArr2.length;
        int i2 = 0;
        double d2 = 0.0d;
        double d3 = 0.0d;
        double dMax = Double.NaN;
        double dMin = Double.NaN;
        long j = 0;
        while (i2 < length) {
            double d4 = iArr2[i2];
            if (j == 0) {
                if (fy2.a(d4)) {
                    length = length;
                    dMax = d4;
                    dMin = dMax;
                    d2 = dMin;
                    j = 1;
                } else {
                    length = length;
                    dMax = d4;
                    dMin = dMax;
                    d2 = dMin;
                    j = 1;
                    d3 = Double.NaN;
                }
            } else {
                j++;
                if (fy2.a(d4) && fy2.a(d2)) {
                    double d5 = d4 - d2;
                    dR = (d5 / j) + d2;
                    d = ((d4 - dR) * d5) + d3;
                } else {
                    dR = l55.r(d2, d4);
                    d = Double.NaN;
                }
                dMin = Math.min(dMin, d4);
                dMax = Math.max(dMax, d4);
                d3 = d;
                d2 = dR;
            }
            i2++;
            iArr2 = iArr;
            length = length;
        }
        return new Stats(j, d2, d3, dMin, dMax);
    }

    public static Stats of(long... jArr) {
        double dR;
        double d;
        long[] jArr2 = jArr;
        int length = jArr2.length;
        int i2 = 0;
        double d2 = 0.0d;
        double d3 = 0.0d;
        double dMax = Double.NaN;
        double dMin = Double.NaN;
        long j = 0;
        while (i2 < length) {
            double d4 = jArr2[i2];
            if (j == 0) {
                if (fy2.a(d4)) {
                    length = length;
                    dMax = d4;
                    dMin = dMax;
                    d2 = dMin;
                    j = 1;
                } else {
                    length = length;
                    dMax = d4;
                    dMin = dMax;
                    d2 = dMin;
                    j = 1;
                    d3 = Double.NaN;
                }
            } else {
                j++;
                if (fy2.a(d4) && fy2.a(d2)) {
                    double d5 = d4 - d2;
                    dR = (d5 / j) + d2;
                    d = ((d4 - dR) * d5) + d3;
                } else {
                    dR = l55.r(d2, d4);
                    d = Double.NaN;
                }
                dMin = Math.min(dMin, d4);
                dMax = Math.max(dMax, d4);
                d3 = d;
                d2 = dR;
            }
            i2++;
            jArr2 = jArr;
            length = length;
        }
        return new Stats(j, d2, d3, dMin, dMax);
    }
}
