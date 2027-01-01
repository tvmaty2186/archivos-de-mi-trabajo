package defpackage;

import io.opencensus.trace.Span$Options;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class sq9 {
    public static final Map b = Collections.EMPTY_MAP;
    public final tq9 a;

    static {
        Collections.unmodifiableSet(EnumSet.noneOf(Span$Options.class));
    }

    public sq9(tq9 tq9Var) {
        gf8.m(tq9Var, "context");
        this.a = tq9Var;
    }
}
