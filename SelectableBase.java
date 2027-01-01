package io.ktor.network.selector;

import defpackage.px8;
import defpackage.xz0;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/network/selector/SelectableBase;", "Lio/ktor/network/selector/Selectable;", "<init>", "()V", "ktor-network"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SelectableBase implements Selectable {
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(SelectableBase.class, "_interestedOps");
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final InterestSuspensionsMap b = new InterestSuspensionsMap();

    @NotNull
    private volatile /* synthetic */ int _interestedOps = 0;

    @Override // io.ktor.network.selector.Selectable
    /* JADX INFO: renamed from: T, reason: from getter */
    public final InterestSuspensionsMap getB() {
        return this.b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.a.compareAndSet(false, true)) {
            this._interestedOps = 0;
            InterestSuspensionsMap interestSuspensionsMap = this.b;
            SelectInterest.INSTANCE.getClass();
            for (SelectInterest selectInterest : SelectInterest.AllInterests) {
                interestSuspensionsMap.getClass();
                selectInterest.getClass();
                InterestSuspensionsMap.a.getClass();
                xz0 xz0Var = (xz0) InterestSuspensionsMap.b[selectInterest.ordinal()].getAndSet(interestSuspensionsMap, null);
                if (xz0Var != null) {
                    px8 px8Var = Result.Companion;
                    xz0Var.resumeWith(Result.m806constructorimpl(new Result.Failure(new ClosedChannelCancellationException())));
                }
            }
        }
    }

    @Override // defpackage.dx2
    public void dispose() {
        close();
    }

    @Override // io.ktor.network.selector.Selectable
    /* JADX INFO: renamed from: e0, reason: from getter */
    public final int get_interestedOps() {
        return this._interestedOps;
    }

    @Override // io.ktor.network.selector.Selectable
    public final boolean isClosed() {
        return this.a.get();
    }

    @Override // io.ktor.network.selector.Selectable
    public final void o(SelectInterest selectInterest, boolean z) {
        int i2;
        selectInterest.getClass();
        int flag = selectInterest.getFlag();
        do {
            i2 = this._interestedOps;
        } while (!c.compareAndSet(this, i2, z ? i2 | flag : (~flag) & i2));
    }
}
