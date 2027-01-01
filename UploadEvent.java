package com.crazymaple.eventtracking;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.ij6;
import defpackage.v10;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011JB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0011J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010\rR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010\u0011¨\u0006)"}, d2 = {"Lcom/crazymaple/eventtracking/UploadEvent;", "", "", "id", "", "payloadJson", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "createdAtMillis", "retryCount", "<init>", "(JLjava/lang/String;IJI)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()I", "component4", "component5", "copy", "(JLjava/lang/String;IJI)Lcom/crazymaple/eventtracking/UploadEvent;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getPayloadJson", "c", "I", "getPriority", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getCreatedAtMillis", "e", "getRetryCount", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class UploadEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String payloadJson;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int priority;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long createdAtMillis;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int retryCount;

    public UploadEvent(long j, @NotNull String str, int i2, long j2, int i3) {
        str.getClass();
        this.id = j;
        this.payloadJson = str;
        this.priority = i2;
        this.createdAtMillis = j2;
        this.retryCount = i3;
    }

    public static /* synthetic */ UploadEvent copy$default(UploadEvent uploadEvent, long j, String str, int i2, long j2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            j = uploadEvent.id;
        }
        long j3 = j;
        if ((i4 & 2) != 0) {
            str = uploadEvent.payloadJson;
        }
        String str2 = str;
        if ((i4 & 4) != 0) {
            i2 = uploadEvent.priority;
        }
        int i5 = i2;
        if ((i4 & 8) != 0) {
            j2 = uploadEvent.createdAtMillis;
        }
        long j4 = j2;
        if ((i4 & 16) != 0) {
            i3 = uploadEvent.retryCount;
        }
        return uploadEvent.copy(j3, str2, i5, j4, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPayloadJson() {
        return this.payloadJson;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getCreatedAtMillis() {
        return this.createdAtMillis;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getRetryCount() {
        return this.retryCount;
    }

    @NotNull
    public final UploadEvent copy(long id, @NotNull String payloadJson, int priority, long createdAtMillis, int retryCount) {
        payloadJson.getClass();
        return new UploadEvent(id, payloadJson, priority, createdAtMillis, retryCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadEvent)) {
            return false;
        }
        UploadEvent uploadEvent = (UploadEvent) other;
        return this.id == uploadEvent.id && Intrinsics.b(this.payloadJson, uploadEvent.payloadJson) && this.priority == uploadEvent.priority && this.createdAtMillis == uploadEvent.createdAtMillis && this.retryCount == uploadEvent.retryCount;
    }

    public final long getCreatedAtMillis() {
        return this.createdAtMillis;
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final String getPayloadJson() {
        return this.payloadJson;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final int getRetryCount() {
        return this.retryCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.retryCount) + y02.c(ij6.d(this.priority, y02.d(Long.hashCode(this.id) * 31, 31, this.payloadJson), 31), 31, this.createdAtMillis);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("UploadEvent(id=");
        sb.append(this.id);
        sb.append(", payloadJson=");
        sb.append(this.payloadJson);
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append(", createdAtMillis=");
        sb.append(this.createdAtMillis);
        sb.append(", retryCount=");
        return v10.g(sb, this.retryCount, ')');
    }
}
