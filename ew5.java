package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ew5 {
    public static final AtomicLong c = new AtomicLong();
    public final Map a;
    public final long b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ew5(e22 e22Var) {
        this(0L, Collections.EMPTY_MAP);
        Uri uri = e22Var.a;
    }

    public ew5(long j, Map map) {
        this.a = map;
        this.b = j;
    }
}
