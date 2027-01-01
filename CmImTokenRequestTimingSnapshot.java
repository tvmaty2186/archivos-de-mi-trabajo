package com.crazymaple.im.client;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import defpackage.v10;
import defpackage.y02;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a\b\u0080\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019Jj\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b)\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b-\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010&\u001a\u0004\b/\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010&\u001a\u0004\b1\u0010\u0010R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010&\u001a\u0004\b3\u0010\u0010R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010&\u001a\u0004\b5\u0010\u0010R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u0010\u0019¨\u00069"}, d2 = {"Lcom/crazymaple/im/client/CmImTokenRequestTimingSnapshot;", "", "", "dispatcherQueueMs", "signMs", "dnsMs", "connectMs", "tlsMs", "requestWriteMs", "networkWaitMs", "responseCallbackMs", "", "connectionReused", "<init>", "(JJJJJJJJZ)V", "component1", "()J", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "()Z", "copy", "(JJJJJJJJZ)Lcom/crazymaple/im/client/CmImTokenRequestTimingSnapshot;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getDispatcherQueueMs", "b", "getSignMs", "c", "getDnsMs", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getConnectMs", "e", "getTlsMs", "f", "getRequestWriteMs", "g", "getNetworkWaitMs", "h", "getResponseCallbackMs", "i", "Z", "getConnectionReused", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class CmImTokenRequestTimingSnapshot {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long dispatcherQueueMs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long signMs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long dnsMs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long connectMs;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final long tlsMs;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final long requestWriteMs;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final long networkWaitMs;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final long responseCallbackMs;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final boolean connectionReused;

    public CmImTokenRequestTimingSnapshot(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, boolean z) {
        this.dispatcherQueueMs = j;
        this.signMs = j2;
        this.dnsMs = j3;
        this.connectMs = j4;
        this.tlsMs = j5;
        this.requestWriteMs = j6;
        this.networkWaitMs = j7;
        this.responseCallbackMs = j8;
        this.connectionReused = z;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getDispatcherQueueMs() {
        return this.dispatcherQueueMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getSignMs() {
        return this.signMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getDnsMs() {
        return this.dnsMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getConnectMs() {
        return this.connectMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getTlsMs() {
        return this.tlsMs;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getRequestWriteMs() {
        return this.requestWriteMs;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getNetworkWaitMs() {
        return this.networkWaitMs;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getResponseCallbackMs() {
        return this.responseCallbackMs;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getConnectionReused() {
        return this.connectionReused;
    }

    @NotNull
    public final CmImTokenRequestTimingSnapshot copy(long dispatcherQueueMs, long signMs, long dnsMs, long connectMs, long tlsMs, long requestWriteMs, long networkWaitMs, long responseCallbackMs, boolean connectionReused) {
        return new CmImTokenRequestTimingSnapshot(dispatcherQueueMs, signMs, dnsMs, connectMs, tlsMs, requestWriteMs, networkWaitMs, responseCallbackMs, connectionReused);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CmImTokenRequestTimingSnapshot)) {
            return false;
        }
        CmImTokenRequestTimingSnapshot cmImTokenRequestTimingSnapshot = (CmImTokenRequestTimingSnapshot) other;
        return this.dispatcherQueueMs == cmImTokenRequestTimingSnapshot.dispatcherQueueMs && this.signMs == cmImTokenRequestTimingSnapshot.signMs && this.dnsMs == cmImTokenRequestTimingSnapshot.dnsMs && this.connectMs == cmImTokenRequestTimingSnapshot.connectMs && this.tlsMs == cmImTokenRequestTimingSnapshot.tlsMs && this.requestWriteMs == cmImTokenRequestTimingSnapshot.requestWriteMs && this.networkWaitMs == cmImTokenRequestTimingSnapshot.networkWaitMs && this.responseCallbackMs == cmImTokenRequestTimingSnapshot.responseCallbackMs && this.connectionReused == cmImTokenRequestTimingSnapshot.connectionReused;
    }

    public final long getConnectMs() {
        return this.connectMs;
    }

    public final boolean getConnectionReused() {
        return this.connectionReused;
    }

    public final long getDispatcherQueueMs() {
        return this.dispatcherQueueMs;
    }

    public final long getDnsMs() {
        return this.dnsMs;
    }

    public final long getNetworkWaitMs() {
        return this.networkWaitMs;
    }

    public final long getRequestWriteMs() {
        return this.requestWriteMs;
    }

    public final long getResponseCallbackMs() {
        return this.responseCallbackMs;
    }

    public final long getSignMs() {
        return this.signMs;
    }

    public final long getTlsMs() {
        return this.tlsMs;
    }

    public int hashCode() {
        return Boolean.hashCode(this.connectionReused) + y02.c(y02.c(y02.c(y02.c(y02.c(y02.c(y02.c(Long.hashCode(this.dispatcherQueueMs) * 31, 31, this.signMs), 31, this.dnsMs), 31, this.connectMs), 31, this.tlsMs), 31, this.requestWriteMs), 31, this.networkWaitMs), 31, this.responseCallbackMs);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("CmImTokenRequestTimingSnapshot(dispatcherQueueMs=");
        sb.append(this.dispatcherQueueMs);
        sb.append(", signMs=");
        sb.append(this.signMs);
        sb.append(", dnsMs=");
        sb.append(this.dnsMs);
        sb.append(", connectMs=");
        sb.append(this.connectMs);
        sb.append(", tlsMs=");
        sb.append(this.tlsMs);
        sb.append(", requestWriteMs=");
        sb.append(this.requestWriteMs);
        sb.append(", networkWaitMs=");
        sb.append(this.networkWaitMs);
        sb.append(", responseCallbackMs=");
        sb.append(this.responseCallbackMs);
        sb.append(", connectionReused=");
        return v10.k(sb, this.connectionReused, ')');
    }
}
