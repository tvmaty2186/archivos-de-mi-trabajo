package com.crazymaple.im.client;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u0005J\u0015\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\u0005J\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u0005J\u0015\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u0015\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u0015\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0015\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u0015\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0005J\u0015\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/crazymaple/im/client/CmImTokenRequestTiming;", "", "", "enqueueStartedNanos", "<init>", "(J)V", "nowNanos", "", "markDispatcherStarted", "durationNanos", "addSignDuration", "markDnsStarted", "markDnsEnded", "markConnectStarted", "markSecureConnectStarted", "markSecureConnectEnded", "markConnectEnded", "markRequestHeadersStarted", "markRequestHeadersEnded", "markRequestBodyEnded", "markResponseHeadersStarted", "callbackNanos", "Lcom/crazymaple/im/client/CmImTokenRequestTimingSnapshot;", "snapshot", "(J)Lcom/crazymaple/im/client/CmImTokenRequestTimingSnapshot;", "Companion", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CmImTokenRequestTiming {
    public final long a;
    public long b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f768i;
    public int j;
    public long k;
    public long l;
    public long m;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/crazymaple/im/client/CmImTokenRequestTiming$Companion;", "", "", "UNAVAILABLE_DURATION_MS", "J", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new Companion(null);
    }

    public CmImTokenRequestTiming(long j) {
        this.a = j;
    }

    public static long a(long j, long j2) {
        if (1 > j || j > j2) {
            return -1L;
        }
        return b(j2 - j);
    }

    public static long b(long j) {
        if (j < 0) {
            j = 0;
        }
        return j / 1000000;
    }

    public final synchronized void addSignDuration(long durationNanos) {
        long j = this.c;
        if (durationNanos < 0) {
            durationNanos = 0;
        }
        this.c = j + durationNanos;
    }

    public final synchronized void markConnectEnded(long nowNanos) {
        try {
            long j = this.f;
            if (j > 0) {
                long j2 = this.g;
                long j3 = nowNanos - j;
                if (j3 < 0) {
                    j3 = 0;
                }
                this.g = j2 + j3;
                this.f = 0L;
            }
            long j4 = this.f767h;
            if (j4 > 0) {
                long j5 = this.f768i;
                long j6 = nowNanos - j4;
                if (j6 < 0) {
                    j6 = 0;
                }
                this.f768i = j5 + j6;
                this.f767h = 0L;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void markConnectStarted(long nowNanos) {
        this.j++;
        this.f = nowNanos;
        this.f767h = 0L;
    }

    public final synchronized void markDispatcherStarted(long nowNanos) {
        if (this.b == 0) {
            this.b = nowNanos;
        }
    }

    public final synchronized void markDnsEnded(long nowNanos) {
        long j = this.d;
        if (j > 0) {
            long j2 = this.e;
            long j3 = nowNanos - j;
            if (j3 < 0) {
                j3 = 0;
            }
            this.e = j2 + j3;
            this.d = 0L;
        }
    }

    public final synchronized void markDnsStarted(long nowNanos) {
        this.d = nowNanos;
    }

    public final synchronized void markRequestBodyEnded(long nowNanos) {
        this.l = nowNanos;
    }

    public final synchronized void markRequestHeadersEnded(long nowNanos) {
        this.l = nowNanos;
    }

    public final synchronized void markRequestHeadersStarted(long nowNanos) {
        if (this.k == 0) {
            this.k = nowNanos;
        }
    }

    public final synchronized void markResponseHeadersStarted(long nowNanos) {
        this.m = nowNanos;
    }

    public final synchronized void markSecureConnectEnded(long nowNanos) {
        long j = this.f767h;
        if (j > 0) {
            long j2 = this.f768i;
            long j3 = nowNanos - j;
            if (j3 < 0) {
                j3 = 0;
            }
            this.f768i = j2 + j3;
            this.f767h = 0L;
        }
    }

    public final synchronized void markSecureConnectStarted(long nowNanos) {
        try {
            long j = this.f;
            if (j > 0) {
                long j2 = this.g;
                long j3 = nowNanos - j;
                if (j3 < 0) {
                    j3 = 0;
                }
                this.g = j2 + j3;
                this.f = 0L;
            }
            this.f767h = nowNanos;
        } catch (Throwable th) {
            throw th;
        }
    }

    @NotNull
    public final synchronized CmImTokenRequestTimingSnapshot snapshot(long callbackNanos) {
        return new CmImTokenRequestTimingSnapshot(a(this.a, this.b), b(this.c), b(this.e), b(this.g), b(this.f768i), a(this.k, this.l), a(this.l, this.m), a(this.m, callbackNanos), this.j == 0);
    }
}
