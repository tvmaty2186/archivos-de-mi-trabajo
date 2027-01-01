package io.ktor.utils.io.pool;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.dv9;
import defpackage.gha;
import defpackage.zg0;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/utils/io/pool/DefaultPool;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lio/ktor/utils/io/pool/ObjectPool;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class DefaultPool<T> implements ObjectPool<T> {
    public static final /* synthetic */ AtomicLongFieldUpdater e = AtomicLongFieldUpdater.newUpdater(DefaultPool.class, "top");
    public final int a;
    public final int b;
    public final AtomicReferenceArray c;
    public final int[] d;

    @NotNull
    private volatile /* synthetic */ long top;

    public DefaultPool(int i2) {
        if (i2 <= 0) {
            gha.i(dv9.h("capacity should be positive but it is ", i2));
            throw null;
        }
        if (i2 > 536870911) {
            gha.i(dv9.h("capacity should be less or equal to 536870911 but it is ", i2));
            throw null;
        }
        this.top = 0L;
        int iHighestOneBit = Integer.highestOneBit((i2 * 4) - 1) * 2;
        this.a = iHighestOneBit;
        this.b = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
        int i3 = iHighestOneBit + 1;
        this.c = new AtomicReferenceArray(i3);
        this.d = new int[i3];
    }

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final void L(Object obj) {
        DefaultPool<T> defaultPool;
        obj.getClass();
        i(obj);
        int iIdentityHashCode = ((System.identityHashCode(obj) * (-1640531527)) >>> this.b) + 1;
        int i2 = 0;
        while (i2 < 8) {
            AtomicReferenceArray atomicReferenceArray = this.c;
            while (true) {
                if (!atomicReferenceArray.compareAndSet(iIdentityHashCode, null, obj)) {
                    defaultPool = this;
                    if (atomicReferenceArray.get(iIdentityHashCode) != null) {
                        break;
                    } else {
                        this = defaultPool;
                    }
                } else {
                    if (iIdentityHashCode <= 0) {
                        zg0.p("index should be positive");
                        return;
                    }
                    while (true) {
                        long j = this.top;
                        long j2 = ((((j >> 32) & 4294967295L) + 1) << 32) | ((long) iIdentityHashCode);
                        this.d[iIdentityHashCode] = (int) (4294967295L & j);
                        DefaultPool<T> defaultPool2 = this;
                        if (e.compareAndSet(defaultPool2, j, j2)) {
                            return;
                        } else {
                            this = defaultPool2;
                        }
                    }
                }
            }
            iIdentityHashCode--;
            if (iIdentityHashCode == 0) {
                iIdentityHashCode = defaultPool.a;
            }
            i2++;
            this = defaultPool;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        while (h() != null) {
        }
    }

    public abstract Object d();

    public final Object h() {
        int i2;
        DefaultPool<T> defaultPool;
        while (true) {
            long j = this.top;
            if (j != 0) {
                long j2 = ((j >> 32) & 4294967295L) + 1;
                i2 = (int) (4294967295L & j);
                if (i2 != 0) {
                    defaultPool = this;
                    if (e.compareAndSet(defaultPool, j, (j2 << 32) | ((long) this.d[i2]))) {
                        break;
                    }
                    this = defaultPool;
                }
            }
            i2 = 0;
            defaultPool = this;
            break;
        }
        if (i2 == 0) {
            return null;
        }
        return defaultPool.c.getAndSet(i2, null);
    }

    public void i(Object obj) {
        obj.getClass();
    }

    @Override // io.ktor.utils.io.pool.ObjectPool
    public final Object l0() {
        Object objA;
        Object objH = h();
        return (objH == null || (objA = a(objH)) == null) ? d() : objA;
    }

    public Object a(Object obj) {
        return obj;
    }
}
