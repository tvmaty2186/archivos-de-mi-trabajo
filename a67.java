package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.a;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a67 extends a implements xh5 {
    public static final a67 a = new a67(xj6.f4567h);

    @Override // defpackage.xh5
    public final Sequence U() {
        return m83.a;
    }

    @Override // defpackage.xh5
    public final dx2 Y(boolean z, boolean z2, Function1 function1) {
        return b67.a;
    }

    @Override // defpackage.xh5
    public final CancellationException Z() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // defpackage.xh5
    public final c61 d0(d dVar) {
        return b67.a;
    }

    @Override // defpackage.xh5
    public final boolean g0() {
        return false;
    }

    @Override // defpackage.xh5
    public final boolean isActive() {
        return true;
    }

    @Override // defpackage.xh5
    public final boolean isCancelled() {
        return false;
    }

    @Override // defpackage.xh5
    public final Object m0(Continuation continuation) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // defpackage.xh5
    public final dx2 r(Function1 function1) {
        return b67.a;
    }

    @Override // defpackage.xh5
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // defpackage.xh5
    public final void h(CancellationException cancellationException) {
    }
}
