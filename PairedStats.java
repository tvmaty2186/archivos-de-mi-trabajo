package com.google.common.math;

import defpackage.ft5;
import defpackage.gt5;
import defpackage.ht5;
import defpackage.i93;
import defpackage.it5;
import defpackage.l55;
import defpackage.tv;
import defpackage.xz8;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class PairedStats implements Serializable {
    private static final int BYTES = 88;
    private static final long serialVersionUID = 0;
    private final double sumOfProductsOfDeltas;
    private final Stats xStats;
    private final Stats yStats;

    public PairedStats(Stats stats, Stats stats2, double d) {
        this.xStats = stats;
        this.yStats = stats2;
        this.sumOfProductsOfDeltas = d;
    }

    private static double ensureInUnitRange(double d) {
        if (d >= 1.0d) {
            return 1.0d;
        }
        if (d <= -1.0d) {
            return -1.0d;
        }
        return d;
    }

    private static double ensurePositive(double d) {
        if (d > 0.0d) {
            return d;
        }
        return Double.MIN_VALUE;
    }

    public static PairedStats fromByteArray(byte[] bArr) {
        bArr.getClass();
        xz8.f(88, bArr.length, "Expected PairedStats.BYTES = %s, got %s", bArr.length == 88);
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        return new PairedStats(Stats.readFrom(byteBufferOrder), Stats.readFrom(byteBufferOrder), byteBufferOrder.getDouble());
    }

    public long count() {
        return this.xStats.count();
    }

    public boolean equals(Object obj) {
        if (obj == null || PairedStats.class != obj.getClass()) {
            return false;
        }
        PairedStats pairedStats = (PairedStats) obj;
        return this.xStats.equals(pairedStats.xStats) && this.yStats.equals(pairedStats.yStats) && Double.doubleToLongBits(this.sumOfProductsOfDeltas) == Double.doubleToLongBits(pairedStats.sumOfProductsOfDeltas);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.xStats, this.yStats, Double.valueOf(this.sumOfProductsOfDeltas)});
    }

    public it5 leastSquaresFit() {
        boolean z = false;
        xz8.t(count() > 1);
        if (Double.isNaN(this.sumOfProductsOfDeltas)) {
            return ft5.a;
        }
        double dSumOfSquaresOfDeltas = this.xStats.sumOfSquaresOfDeltas();
        Stats stats = this.yStats;
        if (dSumOfSquaresOfDeltas <= 0.0d) {
            xz8.t(stats.sumOfSquaresOfDeltas() > 0.0d);
            double dMean = this.xStats.mean();
            xz8.i(l55.N(dMean));
            return new ht5(dMean);
        }
        if (stats.sumOfSquaresOfDeltas() <= 0.0d) {
            double dMean2 = this.yStats.mean();
            xz8.i(l55.N(dMean2));
            return new gt5(0.0d, dMean2);
        }
        double dMean3 = this.xStats.mean();
        double dMean4 = this.yStats.mean();
        if (l55.N(dMean3) && l55.N(dMean4)) {
            z = true;
        }
        xz8.i(z);
        double d = this.sumOfProductsOfDeltas / dSumOfSquaresOfDeltas;
        xz8.i(!Double.isNaN(d));
        return l55.N(d) ? new gt5(d, dMean4 - (dMean3 * d)) : new ht5(dMean3);
    }

    public double pearsonsCorrelationCoefficient() {
        xz8.t(count() > 1);
        if (Double.isNaN(this.sumOfProductsOfDeltas)) {
            return Double.NaN;
        }
        double dSumOfSquaresOfDeltas = xStats().sumOfSquaresOfDeltas();
        double dSumOfSquaresOfDeltas2 = yStats().sumOfSquaresOfDeltas();
        xz8.t(dSumOfSquaresOfDeltas > 0.0d);
        xz8.t(dSumOfSquaresOfDeltas2 > 0.0d);
        return ensureInUnitRange(this.sumOfProductsOfDeltas / Math.sqrt(ensurePositive(dSumOfSquaresOfDeltas * dSumOfSquaresOfDeltas2)));
    }

    public double populationCovariance() {
        xz8.t(count() != 0);
        return this.sumOfProductsOfDeltas / count();
    }

    public double sampleCovariance() {
        xz8.t(count() > 1);
        return this.sumOfProductsOfDeltas / (count() - 1);
    }

    public double sumOfProductsOfDeltas() {
        return this.sumOfProductsOfDeltas;
    }

    public byte[] toByteArray() {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(88).order(ByteOrder.LITTLE_ENDIAN);
        this.xStats.writeTo(byteBufferOrder);
        this.yStats.writeTo(byteBufferOrder);
        byteBufferOrder.putDouble(this.sumOfProductsOfDeltas);
        return byteBufferOrder.array();
    }

    public String toString() {
        if (count() <= 0) {
            i93 i93VarI0 = tv.i0(this);
            i93VarI0.w(this.xStats, "xStats");
            i93VarI0.w(this.yStats, "yStats");
            return i93VarI0.toString();
        }
        i93 i93VarI1 = tv.i0(this);
        i93VarI1.w(this.xStats, "xStats");
        i93VarI1.w(this.yStats, "yStats");
        i93VarI1.A("populationCovariance", String.valueOf(populationCovariance()));
        return i93VarI1.toString();
    }

    public Stats xStats() {
        return this.xStats;
    }

    public Stats yStats() {
        return this.yStats;
    }
}
