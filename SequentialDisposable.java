package io.reactivex.internal.disposables;

import defpackage.ww2;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class SequentialDisposable extends AtomicReference<ww2> implements ww2 {
    private static final long serialVersionUID = -754898800686245608L;

    public SequentialDisposable(ww2 ww2Var) {
        lazySet(ww2Var);
    }

    @Override // defpackage.ww2
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    public boolean replace(ww2 ww2Var) {
        return DisposableHelper.replace(this, ww2Var);
    }

    public boolean update(ww2 ww2Var) {
        return DisposableHelper.set(this, ww2Var);
    }

    public SequentialDisposable() {
    }
}
