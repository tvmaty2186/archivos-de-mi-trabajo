package com.crazymaple.eventtracking.internal.db;

import com.crazymaple.eventtracking.UploadEvent;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.ij6;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0080\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0013J\u0010\u0010\u0019\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJf\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b \u0010\u0015J\u0010\u0010!\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b!\u0010\u0017J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010'\u001a\u0004\b0\u0010\u0013R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b1\u0010-\u001a\u0004\b2\u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b3\u0010*\u001a\u0004\b4\u0010\u0015R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b5\u0010*\u001a\u0004\b6\u0010\u0015R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010\u001d¨\u0006:"}, d2 = {"Lcom/crazymaple/eventtracking/internal/db/QueuedEvent;", "", "", "id", "", "payloadJson", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "createdAtMillis", "retryCount", "legacyDatabase", "legacyTable", "legacyId", "<init>", "(JLjava/lang/String;IJILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "Lcom/crazymaple/eventtracking/UploadEvent;", "toUploadEvent", "()Lcom/crazymaple/eventtracking/UploadEvent;", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()I", "component4", "component5", "component6", "component7", "component8", "()Ljava/lang/Long;", "copy", "(JLjava/lang/String;IJILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/crazymaple/eventtracking/internal/db/QueuedEvent;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "b", "Ljava/lang/String;", "getPayloadJson", "c", "I", "getPriority", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getCreatedAtMillis", "e", "getRetryCount", "f", "getLegacyDatabase", "g", "getLegacyTable", "h", "Ljava/lang/Long;", "getLegacyId", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class QueuedEvent {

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

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String legacyDatabase;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String legacyTable;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final Long legacyId;

    public /* synthetic */ QueuedEvent(long j, String str, int i2, long j2, int i3, String str2, String str3, Long l, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0L : j, str, i2, j2, (i4 & 16) != 0 ? 0 : i3, (i4 & 32) != 0 ? null : str2, (i4 & 64) != 0 ? null : str3, (i4 & 128) != 0 ? null : l);
    }

    public static /* synthetic */ QueuedEvent copy$default(QueuedEvent queuedEvent, long j, String str, int i2, long j2, int i3, String str2, String str3, Long l, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            j = queuedEvent.id;
        }
        long j3 = j;
        if ((i4 & 2) != 0) {
            str = queuedEvent.payloadJson;
        }
        String str4 = str;
        if ((i4 & 4) != 0) {
            i2 = queuedEvent.priority;
        }
        return queuedEvent.copy(j3, str4, i2, (i4 & 8) != 0 ? queuedEvent.createdAtMillis : j2, (i4 & 16) != 0 ? queuedEvent.retryCount : i3, (i4 & 32) != 0 ? queuedEvent.legacyDatabase : str2, (i4 & 64) != 0 ? queuedEvent.legacyTable : str3, (i4 & 128) != 0 ? queuedEvent.legacyId : l);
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

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLegacyDatabase() {
        return this.legacyDatabase;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLegacyTable() {
        return this.legacyTable;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Long getLegacyId() {
        return this.legacyId;
    }

    @NotNull
    public final QueuedEvent copy(long id, @NotNull String payloadJson, int priority, long createdAtMillis, int retryCount, @Nullable String legacyDatabase, @Nullable String legacyTable, @Nullable Long legacyId) {
        payloadJson.getClass();
        return new QueuedEvent(id, payloadJson, priority, createdAtMillis, retryCount, legacyDatabase, legacyTable, legacyId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueuedEvent)) {
            return false;
        }
        QueuedEvent queuedEvent = (QueuedEvent) other;
        return this.id == queuedEvent.id && Intrinsics.b(this.payloadJson, queuedEvent.payloadJson) && this.priority == queuedEvent.priority && this.createdAtMillis == queuedEvent.createdAtMillis && this.retryCount == queuedEvent.retryCount && Intrinsics.b(this.legacyDatabase, queuedEvent.legacyDatabase) && Intrinsics.b(this.legacyTable, queuedEvent.legacyTable) && Intrinsics.b(this.legacyId, queuedEvent.legacyId);
    }

    public final long getCreatedAtMillis() {
        return this.createdAtMillis;
    }

    public final long getId() {
        return this.id;
    }

    @Nullable
    public final String getLegacyDatabase() {
        return this.legacyDatabase;
    }

    @Nullable
    public final Long getLegacyId() {
        return this.legacyId;
    }

    @Nullable
    public final String getLegacyTable() {
        return this.legacyTable;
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
        int iD = ij6.d(this.retryCount, y02.c(ij6.d(this.priority, y02.d(Long.hashCode(this.id) * 31, 31, this.payloadJson), 31), 31, this.createdAtMillis), 31);
        String str = this.legacyDatabase;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.legacyTable;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.legacyId;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "QueuedEvent(id=" + this.id + ", payloadJson=" + this.payloadJson + ", priority=" + this.priority + ", createdAtMillis=" + this.createdAtMillis + ", retryCount=" + this.retryCount + ", legacyDatabase=" + this.legacyDatabase + ", legacyTable=" + this.legacyTable + ", legacyId=" + this.legacyId + ')';
    }

    @NotNull
    public final UploadEvent toUploadEvent() {
        return new UploadEvent(this.id, this.payloadJson, this.priority, this.createdAtMillis, this.retryCount);
    }

    public QueuedEvent(long j, @NotNull String str, int i2, long j2, int i3, @Nullable String str2, @Nullable String str3, @Nullable Long l) {
        str.getClass();
        this.id = j;
        this.payloadJson = str;
        this.priority = i2;
        this.createdAtMillis = j2;
        this.retryCount = i3;
        this.legacyDatabase = str2;
        this.legacyTable = str3;
        this.legacyId = l;
    }
}
