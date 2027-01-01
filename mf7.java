package defpackage;

import com.google.common.collect.ImmutableList;
import io.opencensus.trace.MessageEvent$Type;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class mf7 {
    public static final Logger a = Logger.getLogger(mf7.class.getName());
    public static final String b = "Sent." + jm4.class.getName() + ".execute";
    public static final k53 c;
    public static final AtomicLong d;
    public static volatile gb1 e;
    public static volatile k53 f;

    static {
        nga.a.getClass();
        c = k53.d;
        d = new AtomicLong();
        e = null;
        f = null;
        try {
            e = new gb1();
            f = new k53(14);
        } catch (Exception e2) {
            a.log(Level.WARNING, "Cannot initialize default OpenCensus HTTP propagation text format.", (Throwable) e2);
        }
        try {
            y49 y49Var = (y49) nga.a.a.b;
            ImmutableList immutableListOf = ImmutableList.of(b);
            y49Var.getClass();
            gf8.m(immutableListOf, "spanNames");
            synchronized (y49Var.a) {
                y49Var.a.addAll(immutableListOf);
            }
        } catch (Exception e3) {
            a.log(Level.WARNING, "Cannot register default OpenCensus span names for collection.", (Throwable) e3);
        }
    }

    public static t80 a(Integer num) {
        hw9 hw9Var;
        if (num == null) {
            hw9Var = hw9.d;
        } else if (d94.F(num.intValue())) {
            hw9Var = hw9.c;
        } else {
            int iIntValue = num.intValue();
            if (iIntValue == 400) {
                hw9Var = hw9.e;
            } else if (iIntValue == 401) {
                hw9Var = hw9.f2965h;
            } else if (iIntValue == 403) {
                hw9Var = hw9.g;
            } else if (iIntValue == 404) {
                hw9Var = hw9.f;
            } else if (iIntValue != 412) {
                hw9Var = iIntValue != 500 ? hw9.d : hw9.j;
            } else {
                hw9Var = hw9.f2966i;
            }
        }
        return new t80(false, hw9Var);
    }

    public static void b(sq9 sq9Var, MessageEvent$Type messageEvent$Type) {
        xz8.j(sq9Var != null, "span should not be null.");
        d.getAndIncrement();
        gf8.m(messageEvent$Type, "type");
        ((rn0) sq9Var).getClass();
    }
}
