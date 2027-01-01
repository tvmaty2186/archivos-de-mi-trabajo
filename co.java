package defpackage;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.e;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class co {
    public final Object a;
    public final long b;
    public final Function0 c;
    public final ParcelableSnapshotMutableState d;
    public lo e;
    public long f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ParcelableSnapshotMutableState f464h;

    public co(Object obj, ah6 ah6Var, lo loVar, long j, Object obj2, long j2, Function0 function0) {
        ah6Var.getClass();
        loVar.getClass();
        this.a = obj2;
        this.b = j2;
        this.c = function0;
        ck6 ck6Var = ck6.e;
        this.d = e.f(obj, ck6Var);
        this.e = sa2.j(loVar);
        this.f = j;
        this.g = Long.MIN_VALUE;
        this.f464h = e.f(Boolean.TRUE, ck6Var);
    }
}
