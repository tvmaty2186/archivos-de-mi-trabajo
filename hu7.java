package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class hu7 {
    public static final sx o = new sx(2);
    public final Context a;
    public final dda b = new dda(0);
    public final gu7 c;
    public final SparseArray d;
    public final ImmutableList e;
    public final jc2 f;
    public final h5a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CopyOnWriteArraySet f2961h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m5a f2962i;
    public Pair j;
    public int k;
    public long l;
    public long m;
    public int n;

    public hu7(yh2 yh2Var) {
        this.a = (Context) yh2Var.b;
        gu7 gu7Var = (gu7) yh2Var.e;
        bxb.n(gu7Var);
        this.c = gu7Var;
        this.d = new SparseArray();
        this.e = (ImmutableList) yh2Var.f;
        h5a h5aVar = (h5a) yh2Var.f4631h;
        this.g = h5aVar;
        this.f = new jc2((j4b) yh2Var.c, h5aVar);
        this.f2961h = new CopyOnWriteArraySet();
        new mx3().a();
        this.l = C.TIME_UNSET;
        this.n = -1;
        this.k = 0;
    }
}
