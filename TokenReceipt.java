package com.crazymaple.im.core;

import defpackage.js1;
import defpackage.y02;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\t¨\u0006\u001f"}, d2 = {"Lcom/crazymaple/im/core/TokenReceipt;", "", "", "serverUnix", "monotonicNanos", "serverTimeAtReceiptMs", "<init>", "(JJJ)V", "component1", "()J", "component2", "component3", "copy", "(JJJ)Lcom/crazymaple/im/core/TokenReceipt;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getServerUnix", "b", "getMonotonicNanos", "c", "getServerTimeAtReceiptMs", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
final /* data */ class TokenReceipt {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long serverUnix;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long monotonicNanos;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long serverTimeAtReceiptMs;

    public TokenReceipt(long j, long j2, long j3) {
        this.serverUnix = j;
        this.monotonicNanos = j2;
        this.serverTimeAtReceiptMs = j3;
    }

    public static /* synthetic */ TokenReceipt copy$default(TokenReceipt tokenReceipt, long j, long j2, long j3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = tokenReceipt.serverUnix;
        }
        long j4 = j;
        if ((i2 & 2) != 0) {
            j2 = tokenReceipt.monotonicNanos;
        }
        long j5 = j2;
        if ((i2 & 4) != 0) {
            j3 = tokenReceipt.serverTimeAtReceiptMs;
        }
        return tokenReceipt.copy(j4, j5, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getServerUnix() {
        return this.serverUnix;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getMonotonicNanos() {
        return this.monotonicNanos;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getServerTimeAtReceiptMs() {
        return this.serverTimeAtReceiptMs;
    }

    @NotNull
    public final TokenReceipt copy(long serverUnix, long monotonicNanos, long serverTimeAtReceiptMs) {
        return new TokenReceipt(serverUnix, monotonicNanos, serverTimeAtReceiptMs);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenReceipt)) {
            return false;
        }
        TokenReceipt tokenReceipt = (TokenReceipt) other;
        return this.serverUnix == tokenReceipt.serverUnix && this.monotonicNanos == tokenReceipt.monotonicNanos && this.serverTimeAtReceiptMs == tokenReceipt.serverTimeAtReceiptMs;
    }

    public final long getMonotonicNanos() {
        return this.monotonicNanos;
    }

    public final long getServerTimeAtReceiptMs() {
        return this.serverTimeAtReceiptMs;
    }

    public final long getServerUnix() {
        return this.serverUnix;
    }

    public int hashCode() {
        return Long.hashCode(this.serverTimeAtReceiptMs) + y02.c(Long.hashCode(this.serverUnix) * 31, 31, this.monotonicNanos);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("TokenReceipt(serverUnix=");
        sb.append(this.serverUnix);
        sb.append(", monotonicNanos=");
        sb.append(this.monotonicNanos);
        sb.append(", serverTimeAtReceiptMs=");
        return js1.j(sb, this.serverTimeAtReceiptMs, ')');
    }
}
