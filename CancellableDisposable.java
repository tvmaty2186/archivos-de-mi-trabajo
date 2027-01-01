package io.reactivex.internal.disposables;

import defpackage.j2b;
import defpackage.vz0;
import defpackage.ww2;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class CancellableDisposable extends AtomicReference<vz0> implements ww2 {
    private static final long serialVersionUID = 5718521705281392066L;

    public CancellableDisposable(vz0 vz0Var) {
        super(vz0Var);
    }

    @Override // defpackage.ww2
    public void dispose() {
        if (get() == null || getAndSet(null) == null) {
            return;
        }
        j2b.c();
    }

    public boolean isDisposed() {
        return get() == null;
    }
}
