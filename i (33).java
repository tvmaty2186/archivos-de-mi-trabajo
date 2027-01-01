package androidx.compose.runtime;

import defpackage.abc;
import defpackage.ki1;
import defpackage.sr8;
import defpackage.uq1;
import defpackage.yt9;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements sr8 {
    public final Function2 a;
    public final uq1 b;
    public yt9 c;

    public i(CoroutineContext coroutineContext, Function2 function2) {
        this.a = function2;
        this.b = abc.b(coroutineContext);
    }

    @Override // defpackage.sr8
    public final void a() {
        yt9 yt9Var = this.c;
        if (yt9Var != null) {
            kotlinx.coroutines.c.b("Old job was still running!", null, yt9Var);
        }
        this.c = ki1.C(this.b, null, null, this.a, 3);
    }

    @Override // defpackage.sr8
    public final void c() {
        yt9 yt9Var = this.c;
        if (yt9Var != null) {
            yt9Var.E(new LeftCompositionCancellationException());
        }
        this.c = null;
    }

    @Override // defpackage.sr8
    public final void d() {
        yt9 yt9Var = this.c;
        if (yt9Var != null) {
            yt9Var.E(new LeftCompositionCancellationException());
        }
        this.c = null;
    }
}
