package defpackage;

import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ad1 {
    public static final Collector a = Collector.of(new qc1(1), new tc1(0), new rc1(2), new sc1(2), new Collector.Characteristics[0]);
    public static final Collector b = Collector.of(new qc1(2), new tc1(1), new rc1(3), new sc1(3), new Collector.Characteristics[0]);
    public static final Collector c = Collector.of(new qc1(3), new tc1(2), new rc1(1), new sc1(1), new Collector.Characteristics[0]);

    public static Collector a() {
        return a;
    }

    public static Collector b(Function function, ToIntFunction toIntFunction) {
        function.getClass();
        toIntFunction.getClass();
        qc1 qc1Var = new qc1(4);
        wc1 wc1Var = new wc1(function, toIntFunction, 0);
        int i2 = 5;
        return Collector.of(qc1Var, wc1Var, new rc1(i2), new sc1(i2), new Collector.Characteristics[0]);
    }

    public static Collector c() {
        return b;
    }
}
