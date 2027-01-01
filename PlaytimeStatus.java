package io.adjoe.sdk;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0003\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lio/adjoe/sdk/PlaytimeStatus;", "", "", "isInitialized", "Lio/adjoe/sdk/PlaytimeStatusDetails;", "details", "<init>", "(ZLio/adjoe/sdk/PlaytimeStatusDetails;)V", "component1", "()Z", "component2", "()Lio/adjoe/sdk/PlaytimeStatusDetails;", "copy", "(ZLio/adjoe/sdk/PlaytimeStatusDetails;)Lio/adjoe/sdk/PlaytimeStatus;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "Lio/adjoe/sdk/PlaytimeStatusDetails;", "getDetails", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PlaytimeStatus {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean isInitialized;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PlaytimeStatusDetails details;

    public PlaytimeStatus(boolean z, @NotNull PlaytimeStatusDetails playtimeStatusDetails) {
        playtimeStatusDetails.getClass();
        this.isInitialized = z;
        this.details = playtimeStatusDetails;
    }

    public static /* synthetic */ PlaytimeStatus copy$default(PlaytimeStatus playtimeStatus, boolean z, PlaytimeStatusDetails playtimeStatusDetails, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = playtimeStatus.isInitialized;
        }
        if ((i2 & 2) != 0) {
            playtimeStatusDetails = playtimeStatus.details;
        }
        return playtimeStatus.copy(z, playtimeStatusDetails);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsInitialized() {
        return this.isInitialized;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlaytimeStatusDetails getDetails() {
        return this.details;
    }

    @NotNull
    public final PlaytimeStatus copy(boolean isInitialized, @NotNull PlaytimeStatusDetails details) {
        details.getClass();
        return new PlaytimeStatus(isInitialized, details);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaytimeStatus)) {
            return false;
        }
        PlaytimeStatus playtimeStatus = (PlaytimeStatus) other;
        return this.isInitialized == playtimeStatus.isInitialized && Intrinsics.b(this.details, playtimeStatus.details);
    }

    @NotNull
    public final PlaytimeStatusDetails getDetails() {
        return this.details;
    }

    public final int hashCode() {
        return this.details.hashCode() + (Boolean.hashCode(this.isInitialized) * 31);
    }

    public final boolean isInitialized() {
        return this.isInitialized;
    }

    @NotNull
    public final String toString() {
        return "PlaytimeStatus(isInitialized=" + this.isInitialized + ", details=" + this.details + ')';
    }
}
