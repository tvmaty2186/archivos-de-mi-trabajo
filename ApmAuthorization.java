package com.crazymaple.eventtracking.internal;

import com.facebook.AuthenticationTokenClaims;
import defpackage.ij6;
import defpackage.qub;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/crazymaple/eventtracking/internal/ApmAuthorization;", "", "", "timestamp", AuthenticationTokenClaims.JSON_KEY_NONCE, "authorization", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/crazymaple/eventtracking/internal/ApmAuthorization;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getTimestamp", "b", "getNonce", "c", "getAuthorization", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ApmAuthorization {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String timestamp;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String nonce;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String authorization;

    public ApmAuthorization(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        qub.D(str, str2, str3);
        this.timestamp = str;
        this.nonce = str2;
        this.authorization = str3;
    }

    public static /* synthetic */ ApmAuthorization copy$default(ApmAuthorization apmAuthorization, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = apmAuthorization.timestamp;
        }
        if ((i2 & 2) != 0) {
            str2 = apmAuthorization.nonce;
        }
        if ((i2 & 4) != 0) {
            str3 = apmAuthorization.authorization;
        }
        return apmAuthorization.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNonce() {
        return this.nonce;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAuthorization() {
        return this.authorization;
    }

    @NotNull
    public final ApmAuthorization copy(@NotNull String timestamp, @NotNull String nonce, @NotNull String authorization) {
        timestamp.getClass();
        nonce.getClass();
        authorization.getClass();
        return new ApmAuthorization(timestamp, nonce, authorization);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApmAuthorization)) {
            return false;
        }
        ApmAuthorization apmAuthorization = (ApmAuthorization) other;
        return Intrinsics.b(this.timestamp, apmAuthorization.timestamp) && Intrinsics.b(this.nonce, apmAuthorization.nonce) && Intrinsics.b(this.authorization, apmAuthorization.authorization);
    }

    @NotNull
    public final String getAuthorization() {
        return this.authorization;
    }

    @NotNull
    public final String getNonce() {
        return this.nonce;
    }

    @NotNull
    public final String getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return this.authorization.hashCode() + y02.d(this.timestamp.hashCode() * 31, 31, this.nonce);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ApmAuthorization(timestamp=");
        sb.append(this.timestamp);
        sb.append(", nonce=");
        sb.append(this.nonce);
        sb.append(", authorization=");
        return ij6.i(')', this.authorization, sb);
    }
}
