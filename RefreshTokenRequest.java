package com.crazymaple.im.core;

import com.crazymaple.im.token.CmImTokens;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.ij6;
import defpackage.v10;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b?\b\u0082\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0001\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0010\u0010\u001a\u001a\u00020\u0001HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0016J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0016J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u0018J\u0010\u0010!\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0082\u0001\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011HÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010\u0016J\u0010\u0010*\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b*\u0010\"J\u001a\u0010,\u001a\u00020\u00112\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010/\u001a\u0004\b5\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b9\u0010/\u001a\u0004\b:\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b;\u0010/\u001a\u0004\b<\u0010\u0016R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010\u001fR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u00102\u001a\u0004\bA\u0010\u0018R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010\"\"\u0004\bE\u0010FR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010$\"\u0004\bJ\u0010KR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\b\u0012\u0010&\"\u0004\bN\u0010O¨\u0006P"}, d2 = {"Lcom/crazymaple/im/core/RefreshTokenRequest;", "", "", "userKey", "", "generation", "callbackKey", "context", "sessionToken", "endpointFallback", "Lcom/crazymaple/im/token/CmImTokens;", "calculationTokens", "startedNanos", "", "networkUnavailableChecks", "Lcom/crazymaple/im/core/CmImGetTokenRetryTask;", "retryTask", "", "isRequestInFlight", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lcom/crazymaple/im/token/CmImTokens;JILcom/crazymaple/im/core/CmImGetTokenRetryTask;Z)V", "component1", "()Ljava/lang/String;", "component2", "()J", "component3", "component4", "()Ljava/lang/Object;", "component5", "component6", "component7", "()Lcom/crazymaple/im/token/CmImTokens;", "component8", "component9", "()I", "component10", "()Lcom/crazymaple/im/core/CmImGetTokenRetryTask;", "component11", "()Z", "copy", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lcom/crazymaple/im/token/CmImTokens;JILcom/crazymaple/im/core/CmImGetTokenRetryTask;Z)Lcom/crazymaple/im/core/RefreshTokenRequest;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getUserKey", "b", "J", "getGeneration", "c", "getCallbackKey", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/Object;", "getContext", "e", "getSessionToken", "f", "getEndpointFallback", "g", "Lcom/crazymaple/im/token/CmImTokens;", "getCalculationTokens", "h", "getStartedNanos", "i", "I", "getNetworkUnavailableChecks", "setNetworkUnavailableChecks", "(I)V", "j", "Lcom/crazymaple/im/core/CmImGetTokenRetryTask;", "getRetryTask", "setRetryTask", "(Lcom/crazymaple/im/core/CmImGetTokenRetryTask;)V", CampaignEx.JSON_KEY_AD_K, "Z", "setRequestInFlight", "(Z)V", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
final /* data */ class RefreshTokenRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String userKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long generation;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String callbackKey;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Object context;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String sessionToken;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String endpointFallback;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final CmImTokens calculationTokens;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final long startedNanos;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public int networkUnavailableChecks;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public CmImGetTokenRetryTask retryTask;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean isRequestInFlight;

    public /* synthetic */ RefreshTokenRequest(String str, long j, String str2, Object obj, String str3, String str4, CmImTokens cmImTokens, long j2, int i2, CmImGetTokenRetryTask cmImGetTokenRetryTask, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, str2, obj, str3, str4, cmImTokens, j2, (i3 & 256) != 0 ? 0 : i2, (i3 & 512) != 0 ? null : cmImGetTokenRetryTask, (i3 & 1024) != 0 ? false : z);
    }

    public static /* synthetic */ RefreshTokenRequest copy$default(RefreshTokenRequest refreshTokenRequest, String str, long j, String str2, Object obj, String str3, String str4, CmImTokens cmImTokens, long j2, int i2, CmImGetTokenRetryTask cmImGetTokenRetryTask, boolean z, int i3, Object obj2) {
        if ((i3 & 1) != 0) {
            str = refreshTokenRequest.userKey;
        }
        return refreshTokenRequest.copy(str, (i3 & 2) != 0 ? refreshTokenRequest.generation : j, (i3 & 4) != 0 ? refreshTokenRequest.callbackKey : str2, (i3 & 8) != 0 ? refreshTokenRequest.context : obj, (i3 & 16) != 0 ? refreshTokenRequest.sessionToken : str3, (i3 & 32) != 0 ? refreshTokenRequest.endpointFallback : str4, (i3 & 64) != 0 ? refreshTokenRequest.calculationTokens : cmImTokens, (i3 & 128) != 0 ? refreshTokenRequest.startedNanos : j2, (i3 & 256) != 0 ? refreshTokenRequest.networkUnavailableChecks : i2, (i3 & 512) != 0 ? refreshTokenRequest.retryTask : cmImGetTokenRetryTask, (i3 & 1024) != 0 ? refreshTokenRequest.isRequestInFlight : z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserKey() {
        return this.userKey;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final CmImGetTokenRetryTask getRetryTask() {
        return this.retryTask;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsRequestInFlight() {
        return this.isRequestInFlight;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getGeneration() {
        return this.generation;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCallbackKey() {
        return this.callbackKey;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Object getContext() {
        return this.context;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSessionToken() {
        return this.sessionToken;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEndpointFallback() {
        return this.endpointFallback;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CmImTokens getCalculationTokens() {
        return this.calculationTokens;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getStartedNanos() {
        return this.startedNanos;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getNetworkUnavailableChecks() {
        return this.networkUnavailableChecks;
    }

    @NotNull
    public final RefreshTokenRequest copy(@NotNull String userKey, long generation, @NotNull String callbackKey, @NotNull Object context, @NotNull String sessionToken, @NotNull String endpointFallback, @Nullable CmImTokens calculationTokens, long startedNanos, int networkUnavailableChecks, @Nullable CmImGetTokenRetryTask retryTask, boolean isRequestInFlight) {
        userKey.getClass();
        callbackKey.getClass();
        context.getClass();
        sessionToken.getClass();
        endpointFallback.getClass();
        return new RefreshTokenRequest(userKey, generation, callbackKey, context, sessionToken, endpointFallback, calculationTokens, startedNanos, networkUnavailableChecks, retryTask, isRequestInFlight);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RefreshTokenRequest)) {
            return false;
        }
        RefreshTokenRequest refreshTokenRequest = (RefreshTokenRequest) other;
        return Intrinsics.b(this.userKey, refreshTokenRequest.userKey) && this.generation == refreshTokenRequest.generation && Intrinsics.b(this.callbackKey, refreshTokenRequest.callbackKey) && Intrinsics.b(this.context, refreshTokenRequest.context) && Intrinsics.b(this.sessionToken, refreshTokenRequest.sessionToken) && Intrinsics.b(this.endpointFallback, refreshTokenRequest.endpointFallback) && Intrinsics.b(this.calculationTokens, refreshTokenRequest.calculationTokens) && this.startedNanos == refreshTokenRequest.startedNanos && this.networkUnavailableChecks == refreshTokenRequest.networkUnavailableChecks && Intrinsics.b(this.retryTask, refreshTokenRequest.retryTask) && this.isRequestInFlight == refreshTokenRequest.isRequestInFlight;
    }

    @Nullable
    public final CmImTokens getCalculationTokens() {
        return this.calculationTokens;
    }

    @NotNull
    public final String getCallbackKey() {
        return this.callbackKey;
    }

    @NotNull
    public final Object getContext() {
        return this.context;
    }

    @NotNull
    public final String getEndpointFallback() {
        return this.endpointFallback;
    }

    public final long getGeneration() {
        return this.generation;
    }

    public final int getNetworkUnavailableChecks() {
        return this.networkUnavailableChecks;
    }

    @Nullable
    public final CmImGetTokenRetryTask getRetryTask() {
        return this.retryTask;
    }

    @NotNull
    public final String getSessionToken() {
        return this.sessionToken;
    }

    public final long getStartedNanos() {
        return this.startedNanos;
    }

    @NotNull
    public final String getUserKey() {
        return this.userKey;
    }

    public int hashCode() {
        int iD = y02.d(y02.d((this.context.hashCode() + y02.d(y02.c(this.userKey.hashCode() * 31, 31, this.generation), 31, this.callbackKey)) * 31, 31, this.sessionToken), 31, this.endpointFallback);
        CmImTokens cmImTokens = this.calculationTokens;
        int iD2 = ij6.d(this.networkUnavailableChecks, y02.c((iD + (cmImTokens == null ? 0 : cmImTokens.hashCode())) * 31, 31, this.startedNanos), 31);
        CmImGetTokenRetryTask cmImGetTokenRetryTask = this.retryTask;
        return Boolean.hashCode(this.isRequestInFlight) + ((iD2 + (cmImGetTokenRetryTask != null ? cmImGetTokenRetryTask.hashCode() : 0)) * 31);
    }

    public final boolean isRequestInFlight() {
        return this.isRequestInFlight;
    }

    public final void setNetworkUnavailableChecks(int i2) {
        this.networkUnavailableChecks = i2;
    }

    public final void setRequestInFlight(boolean z) {
        this.isRequestInFlight = z;
    }

    public final void setRetryTask(@Nullable CmImGetTokenRetryTask cmImGetTokenRetryTask) {
        this.retryTask = cmImGetTokenRetryTask;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("RefreshTokenRequest(userKey=");
        sb.append(this.userKey);
        sb.append(", generation=");
        sb.append(this.generation);
        sb.append(", callbackKey=");
        sb.append(this.callbackKey);
        sb.append(", context=");
        sb.append(this.context);
        sb.append(", sessionToken=");
        sb.append(this.sessionToken);
        sb.append(", endpointFallback=");
        sb.append(this.endpointFallback);
        sb.append(", calculationTokens=");
        sb.append(this.calculationTokens);
        sb.append(", startedNanos=");
        sb.append(this.startedNanos);
        sb.append(", networkUnavailableChecks=");
        sb.append(this.networkUnavailableChecks);
        sb.append(", retryTask=");
        sb.append(this.retryTask);
        sb.append(", isRequestInFlight=");
        return v10.k(sb, this.isRequestInFlight, ')');
    }

    public RefreshTokenRequest(@NotNull String str, long j, @NotNull String str2, @NotNull Object obj, @NotNull String str3, @NotNull String str4, @Nullable CmImTokens cmImTokens, long j2, int i2, @Nullable CmImGetTokenRetryTask cmImGetTokenRetryTask, boolean z) {
        str.getClass();
        str2.getClass();
        obj.getClass();
        str3.getClass();
        str4.getClass();
        this.userKey = str;
        this.generation = j;
        this.callbackKey = str2;
        this.context = obj;
        this.sessionToken = str3;
        this.endpointFallback = str4;
        this.calculationTokens = cmImTokens;
        this.startedNanos = j2;
        this.networkUnavailableChecks = i2;
        this.retryTask = cmImGetTokenRetryTask;
        this.isRequestInFlight = z;
    }
}
