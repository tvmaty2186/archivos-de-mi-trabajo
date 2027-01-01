package io.adjoe.sdk.internal;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import defpackage.ij6;
import defpackage.v10;
import defpackage.y02;
import java.util.Date;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u0000 82\u00020\u0001:\u00029:BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0013Jf\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0011J\u0010\u0010\u001f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0013J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b+\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b-\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u0017R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u0019R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b4\u00102\u001a\u0004\b5\u0010\u0019R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b6\u0010(\u001a\u0004\b7\u0010\u0013¨\u0006;"}, d2 = {"Lio/adjoe/sdk/internal/TimedRewardMultiplierEvent;", "", "", "eventName", "", "multiplierFactorPercentage", "multiplierLevels", TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION, "Lio/adjoe/sdk/internal/TimedRewardMultiplierEvent$Status;", NotificationCompat.CATEGORY_STATUS, "Ljava/util/Date;", "activatedAt", "lastUsedAt", "usedLevels", "<init>", "(Ljava/lang/String;IILjava/lang/String;Lio/adjoe/sdk/internal/TimedRewardMultiplierEvent$Status;Ljava/util/Date;Ljava/util/Date;I)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "()Lio/adjoe/sdk/internal/TimedRewardMultiplierEvent$Status;", "component6", "()Ljava/util/Date;", "component7", "component8", "copy", "(Ljava/lang/String;IILjava/lang/String;Lio/adjoe/sdk/internal/TimedRewardMultiplierEvent$Status;Ljava/util/Date;Ljava/util/Date;I)Lio/adjoe/sdk/internal/TimedRewardMultiplierEvent;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getEventName", "b", "I", "getMultiplierFactorPercentage", "c", "getMultiplierLevels", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getDescription", "e", "Lio/adjoe/sdk/internal/TimedRewardMultiplierEvent$Status;", "getStatus", "f", "Ljava/util/Date;", "getActivatedAt", "g", "getLastUsedAt", "h", "getUsedLevels", "Companion", "io/adjoe/sdk/internal/m", "Status", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class TimedRewardMultiplierEvent {

    @NotNull
    public static final m Companion = new m();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String eventName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int multiplierFactorPercentage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int multiplierLevels;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String description;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Status status;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Date activatedAt;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Date lastUsedAt;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final int usedLevels;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 io.adjoe.sdk.internal.TimedRewardMultiplierEvent$Status[], still in use, count: 1, list:
      (r0v1 io.adjoe.sdk.internal.TimedRewardMultiplierEvent$Status[]) from 0x002a: INVOKE (r0v1 io.adjoe.sdk.internal.TimedRewardMultiplierEvent$Status[]) STATIC call: kotlin.enums.a.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m), WRAPPED] (LINE:43)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lio/adjoe/sdk/internal/TimedRewardMultiplierEvent$Status;", "", "", "a", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "value", "Companion", "io/adjoe/sdk/internal/n", "ACTIVE", "FINISHED", "PENDING", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Status {
        ACTIVE("Active"),
        FINISHED("Finished"),
        PENDING("Pending");


        @NotNull
        public static final n Companion = new n();
        public static final /* synthetic */ EnumEntries c;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String value;

        static {
            c = kotlin.enums.a.a(new Status[]{r0, r1, r2});
        }

        public Status(String str) {
            super(str, i);
            this.value = str;
        }

        @NotNull
        public static EnumEntries getEntries() {
            return c;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) b.clone();
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    public TimedRewardMultiplierEvent(@NotNull String str, int i2, int i3, @NotNull String str2, @Nullable Status status, @Nullable Date date, @Nullable Date date2, int i4) {
        str.getClass();
        str2.getClass();
        this.eventName = str;
        this.multiplierFactorPercentage = i2;
        this.multiplierLevels = i3;
        this.description = str2;
        this.status = status;
        this.activatedAt = date;
        this.lastUsedAt = date2;
        this.usedLevels = i4;
    }

    public static /* synthetic */ TimedRewardMultiplierEvent copy$default(TimedRewardMultiplierEvent timedRewardMultiplierEvent, String str, int i2, int i3, String str2, Status status, Date date, Date date2, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = timedRewardMultiplierEvent.eventName;
        }
        if ((i5 & 2) != 0) {
            i2 = timedRewardMultiplierEvent.multiplierFactorPercentage;
        }
        if ((i5 & 4) != 0) {
            i3 = timedRewardMultiplierEvent.multiplierLevels;
        }
        if ((i5 & 8) != 0) {
            str2 = timedRewardMultiplierEvent.description;
        }
        if ((i5 & 16) != 0) {
            status = timedRewardMultiplierEvent.status;
        }
        if ((i5 & 32) != 0) {
            date = timedRewardMultiplierEvent.activatedAt;
        }
        if ((i5 & 64) != 0) {
            date2 = timedRewardMultiplierEvent.lastUsedAt;
        }
        if ((i5 & 128) != 0) {
            i4 = timedRewardMultiplierEvent.usedLevels;
        }
        Date date3 = date2;
        int i6 = i4;
        Status status2 = status;
        Date date4 = date;
        return timedRewardMultiplierEvent.copy(str, i2, i3, str2, status2, date4, date3, i6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMultiplierFactorPercentage() {
        return this.multiplierFactorPercentage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMultiplierLevels() {
        return this.multiplierLevels;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Status getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Date getActivatedAt() {
        return this.activatedAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Date getLastUsedAt() {
        return this.lastUsedAt;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getUsedLevels() {
        return this.usedLevels;
    }

    @NotNull
    public final TimedRewardMultiplierEvent copy(@NotNull String eventName, int multiplierFactorPercentage, int multiplierLevels, @NotNull String description, @Nullable Status status, @Nullable Date activatedAt, @Nullable Date lastUsedAt, int usedLevels) {
        eventName.getClass();
        description.getClass();
        return new TimedRewardMultiplierEvent(eventName, multiplierFactorPercentage, multiplierLevels, description, status, activatedAt, lastUsedAt, usedLevels);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimedRewardMultiplierEvent)) {
            return false;
        }
        TimedRewardMultiplierEvent timedRewardMultiplierEvent = (TimedRewardMultiplierEvent) other;
        return Intrinsics.b(this.eventName, timedRewardMultiplierEvent.eventName) && this.multiplierFactorPercentage == timedRewardMultiplierEvent.multiplierFactorPercentage && this.multiplierLevels == timedRewardMultiplierEvent.multiplierLevels && Intrinsics.b(this.description, timedRewardMultiplierEvent.description) && this.status == timedRewardMultiplierEvent.status && Intrinsics.b(this.activatedAt, timedRewardMultiplierEvent.activatedAt) && Intrinsics.b(this.lastUsedAt, timedRewardMultiplierEvent.lastUsedAt) && this.usedLevels == timedRewardMultiplierEvent.usedLevels;
    }

    @Nullable
    public final Date getActivatedAt() {
        return this.activatedAt;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    @Nullable
    public final Date getLastUsedAt() {
        return this.lastUsedAt;
    }

    public final int getMultiplierFactorPercentage() {
        return this.multiplierFactorPercentage;
    }

    public final int getMultiplierLevels() {
        return this.multiplierLevels;
    }

    @Nullable
    public final Status getStatus() {
        return this.status;
    }

    public final int getUsedLevels() {
        return this.usedLevels;
    }

    public final int hashCode() {
        int iD = y02.d(ij6.d(this.multiplierLevels, ij6.d(this.multiplierFactorPercentage, this.eventName.hashCode() * 31, 31), 31), 31, this.description);
        Status status = this.status;
        int iHashCode = (iD + (status == null ? 0 : status.hashCode())) * 31;
        Date date = this.activatedAt;
        int iHashCode2 = (iHashCode + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.lastUsedAt;
        return Integer.hashCode(this.usedLevels) + ((iHashCode2 + (date2 != null ? date2.hashCode() : 0)) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("TimedRewardMultiplierEvent(eventName=");
        sb.append(this.eventName);
        sb.append(", multiplierFactorPercentage=");
        sb.append(this.multiplierFactorPercentage);
        sb.append(", multiplierLevels=");
        sb.append(this.multiplierLevels);
        sb.append(", description=");
        sb.append(this.description);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", activatedAt=");
        sb.append(this.activatedAt);
        sb.append(", lastUsedAt=");
        sb.append(this.lastUsedAt);
        sb.append(", usedLevels=");
        return v10.g(sb, this.usedLevels, ')');
    }
}
