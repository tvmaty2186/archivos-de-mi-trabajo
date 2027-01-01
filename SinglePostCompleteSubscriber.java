package io.reactivex.internal.subscribers;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.bh7;
import defpackage.e1a;
import defpackage.ju1;
import defpackage.y02;
import defpackage.z0a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class SinglePostCompleteSubscriber<T, R> extends AtomicLong implements z0a, e1a {
    static final long COMPLETE_MASK = Long.MIN_VALUE;
    static final long REQUEST_MASK = Long.MAX_VALUE;
    private static final long serialVersionUID = 7917814472626990048L;
    protected final z0a downstream;
    protected long produced;
    protected e1a upstream;
    protected R value;

    public SinglePostCompleteSubscriber(z0a z0aVar) {
        this.downstream = z0aVar;
    }

    @Override // defpackage.e1a
    public void cancel() {
        this.upstream.cancel();
    }

    public final void complete(R r) {
        long j;
        long j2;
        long j3 = this.produced;
        if (j3 != 0) {
            do {
                j = get();
                if (j == Long.MAX_VALUE) {
                    break;
                }
                j2 = j - j3;
                if (j2 < 0) {
                    bh7.C(new IllegalStateException(y02.i(j2, "More produced than requested: ")));
                    j2 = 0;
                }
            } while (!compareAndSet(j, j2));
        }
        while (true) {
            long j4 = get();
            if ((j4 & Long.MIN_VALUE) != 0) {
                onDrop(r);
                return;
            }
            if ((j4 & Long.MAX_VALUE) != 0) {
                lazySet(C.TIME_UNSET);
                this.downstream.onNext(r);
                this.downstream.onComplete();
                return;
            } else {
                this.value = r;
                if (compareAndSet(0L, Long.MIN_VALUE)) {
                    return;
                } else {
                    this.value = null;
                }
            }
        }
    }

    @Override // defpackage.z0a
    public abstract /* synthetic */ void onComplete();

    @Override // defpackage.z0a
    public abstract /* synthetic */ void onError(Throwable th);

    @Override // defpackage.z0a
    public abstract /* synthetic */ void onNext(Object obj);

    @Override // defpackage.z0a
    public void onSubscribe(e1a e1aVar) {
        if (SubscriptionHelper.validate(this.upstream, e1aVar)) {
            this.upstream = e1aVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // defpackage.e1a
    public final void request(long j) {
        long j2;
        if (SubscriptionHelper.validate(j)) {
            do {
                j2 = get();
                if ((j2 & Long.MIN_VALUE) != 0) {
                    if (compareAndSet(Long.MIN_VALUE, C.TIME_UNSET)) {
                        this.downstream.onNext(this.value);
                        this.downstream.onComplete();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(j2, ju1.d(j2, j)));
            this.upstream.request(j);
        }
    }

    public void onDrop(R r) {
    }
}
