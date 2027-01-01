package io.ktor.utils.io.pool;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.j2b;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/utils/io/pool/SingleInstancePool;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lio/ktor/utils/io/pool/ObjectPool;", "<init>", "()V", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SingleInstancePool<T> implements ObjectPool<T> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater a = AtomicIntegerFieldUpdater.newUpdater(SingleInstancePool.class, "borrowed");
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(SingleInstancePool.class, "disposed");

    @NotNull
    private volatile /* synthetic */ int borrowed = 0;

    @NotNull
    private volatile /* synthetic */ int disposed = 0;

    @NotNull
    private volatile /* synthetic */ Object instance = null;

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final void L(Object obj) {
        obj.getClass();
        if (this.instance != obj) {
            if (this.instance != null || this.borrowed == 0) {
                j2b.h("Unable to recycle irrelevant instance");
                return;
            } else {
                j2b.h("Already recycled or an irrelevant instance tried to be recycled");
                return;
            }
        }
        this.instance = null;
        if (b.compareAndSet(this, 0, 1)) {
            d();
        } else {
            j2b.h("An instance is already disposed");
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (!b.compareAndSet(this, 0, 1) || this.instance == null) {
            return;
        }
        this.instance = null;
        d();
    }

    public abstract void d();

    public abstract Object h();

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final Object l0() {
        int i2;
        do {
            i2 = this.borrowed;
            if (i2 != 0) {
                j2b.h("Instance is already consumed");
                return null;
            }
        } while (!a.compareAndSet(this, i2, 1));
        Object objH = h();
        this.instance = objH;
        return objH;
    }
}
