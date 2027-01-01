package defpackage;

import androidx.core.util.Pools$SimplePool;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class q9b {
    public static final Pools$SimplePool d = new Pools$SimplePool(20);
    public int a;
    public mp8 b;
    public mp8 c;

    public static q9b a() {
        q9b q9bVar = (q9b) d.e();
        return q9bVar == null ? new q9b() : q9bVar;
    }
}
