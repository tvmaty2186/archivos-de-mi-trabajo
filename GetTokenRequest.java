package com.crazymaple.im.core;

import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.token.CmImTokens;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.v10;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\bA\b\u0082\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0001HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u001c\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0010\u0010 \u001a\u00020\tHÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0010\u0010!\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0012\u0010$\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b(\u0010'J\u008c\u0001\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0012HÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b+\u0010\u001aJ\u0010\u0010,\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b,\u0010\"J\u001a\u0010.\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b.\u0010/R\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010\u001aR#\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u0010\u001cR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010\u001eR\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b<\u0010:\u001a\u0004\b=\u0010\u001eR\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b>\u0010:\u001a\u0004\b?\u0010\u001eR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010\"\"\u0004\bC\u0010DR\"\u0010\u000f\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010A\u001a\u0004\bF\u0010\"\"\u0004\bG\u0010DR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010%\"\u0004\bK\u0010LR\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\b\u0013\u0010'\"\u0004\bO\u0010PR\"\u0010\u0014\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010N\u001a\u0004\b\u0014\u0010'\"\u0004\bR\u0010P¨\u0006S"}, d2 = {"Lcom/crazymaple/im/core/GetTokenRequest;", "", "context", "", "userKey", "", "Lcom/crazymaple/im/callback/ResultCallback;", "Lcom/crazymaple/im/token/CmImTokens;", "callbacks", "", "startedNanos", "initialDelayMillis", "maxIntervalMillis", "", "retryStep", "networkUnavailableChecks", "Lcom/crazymaple/im/core/CmImGetTokenRetryTask;", "retryTask", "", "isPaused", "isRequestInFlight", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Ljava/util/List;JJJIILcom/crazymaple/im/core/CmImGetTokenRetryTask;ZZ)V", "component1", "()Ljava/lang/Object;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/util/List;", "component4", "()J", "component5", "component6", "component7", "()I", "component8", "component9", "()Lcom/crazymaple/im/core/CmImGetTokenRetryTask;", "component10", "()Z", "component11", "copy", "(Ljava/lang/Object;Ljava/lang/String;Ljava/util/List;JJJIILcom/crazymaple/im/core/CmImGetTokenRetryTask;ZZ)Lcom/crazymaple/im/core/GetTokenRequest;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "getContext", "b", "Ljava/lang/String;", "getUserKey", "c", "Ljava/util/List;", "getCallbacks", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "getStartedNanos", "e", "getInitialDelayMillis", "f", "getMaxIntervalMillis", "g", "I", "getRetryStep", "setRetryStep", "(I)V", "h", "getNetworkUnavailableChecks", "setNetworkUnavailableChecks", "i", "Lcom/crazymaple/im/core/CmImGetTokenRetryTask;", "getRetryTask", "setRetryTask", "(Lcom/crazymaple/im/core/CmImGetTokenRetryTask;)V", "j", "Z", "setPaused", "(Z)V", CampaignEx.JSON_KEY_AD_K, "setRequestInFlight", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
final /* data */ class GetTokenRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Object context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String userKey;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List callbacks;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long startedNanos;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final long initialDelayMillis;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final long maxIntervalMillis;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int retryStep;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int networkUnavailableChecks;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public CmImGetTokenRetryTask retryTask;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean isPaused;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean isRequestInFlight;

    public /* synthetic */ GetTokenRequest(Object obj, String str, List list, long j, long j2, long j3, int i2, int i3, CmImGetTokenRetryTask cmImGetTokenRetryTask, boolean z, boolean z2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, str, list, j, j2, j3, (i4 & 64) != 0 ? 0 : i2, (i4 & 128) != 0 ? 0 : i3, (i4 & 256) != 0 ? null : cmImGetTokenRetryTask, (i4 & 512) != 0 ? false : z, (i4 & 1024) != 0 ? false : z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Object getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsPaused() {
        return this.isPaused;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsRequestInFlight() {
        return this.isRequestInFlight;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserKey() {
        return this.userKey;
    }

    @NotNull
    public final List<ResultCallback<CmImTokens>> component3() {
        return this.callbacks;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getStartedNanos() {
        return this.startedNanos;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getInitialDelayMillis() {
        return this.initialDelayMillis;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getMaxIntervalMillis() {
        return this.maxIntervalMillis;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getRetryStep() {
        return this.retryStep;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getNetworkUnavailableChecks() {
        return this.networkUnavailableChecks;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CmImGetTokenRetryTask getRetryTask() {
        return this.retryTask;
    }

    @NotNull
    public final GetTokenRequest copy(@NotNull Object context, @NotNull String userKey, @NotNull List<ResultCallback<CmImTokens>> callbacks, long startedNanos, long initialDelayMillis, long maxIntervalMillis, int retryStep, int networkUnavailableChecks, @Nullable CmImGetTokenRetryTask retryTask, boolean isPaused, boolean isRequestInFlight) {
        context.getClass();
        userKey.getClass();
        callbacks.getClass();
        return new GetTokenRequest(context, userKey, callbacks, startedNanos, initialDelayMillis, maxIntervalMillis, retryStep, networkUnavailableChecks, retryTask, isPaused, isRequestInFlight);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetTokenRequest)) {
            return false;
        }
        GetTokenRequest getTokenRequest = (GetTokenRequest) other;
        return Intrinsics.b(this.context, getTokenRequest.context) && Intrinsics.b(this.userKey, getTokenRequest.userKey) && Intrinsics.b(this.callbacks, getTokenRequest.callbacks) && this.startedNanos == getTokenRequest.startedNanos && this.initialDelayMillis == getTokenRequest.initialDelayMillis && this.maxIntervalMillis == getTokenRequest.maxIntervalMillis && this.retryStep == getTokenRequest.retryStep && this.networkUnavailableChecks == getTokenRequest.networkUnavailableChecks && Intrinsics.b(this.retryTask, getTokenRequest.retryTask) && this.isPaused == getTokenRequest.isPaused && this.isRequestInFlight == getTokenRequest.isRequestInFlight;
    }

    @NotNull
    public final List<ResultCallback<CmImTokens>> getCallbacks() {
        return this.callbacks;
    }

    @NotNull
    public final Object getContext() {
        return this.context;
    }

    public final long getInitialDelayMillis() {
        return this.initialDelayMillis;
    }

    public final long getMaxIntervalMillis() {
        return this.maxIntervalMillis;
    }

    public final int getNetworkUnavailableChecks() {
        return this.networkUnavailableChecks;
    }

    public final int getRetryStep() {
        return this.retryStep;
    }

    @Nullable
    public final CmImGetTokenRetryTask getRetryTask() {
        return this.retryTask;
    }

    public final long getStartedNanos() {
        return this.startedNanos;
    }

    @NotNull
    public final String getUserKey() {
        return this.userKey;
    }

    public int hashCode() {
        int iD = ij6.d(this.networkUnavailableChecks, ij6.d(this.retryStep, y02.c(y02.c(y02.c(dv9.a(y02.d(this.context.hashCode() * 31, 31, this.userKey), 31, this.callbacks), 31, this.startedNanos), 31, this.initialDelayMillis), 31, this.maxIntervalMillis), 31), 31);
        CmImGetTokenRetryTask cmImGetTokenRetryTask = this.retryTask;
        return Boolean.hashCode(this.isRequestInFlight) + qub.a((iD + (cmImGetTokenRetryTask == null ? 0 : cmImGetTokenRetryTask.hashCode())) * 31, 31, this.isPaused);
    }

    public final boolean isPaused() {
        return this.isPaused;
    }

    public final boolean isRequestInFlight() {
        return this.isRequestInFlight;
    }

    public final void setNetworkUnavailableChecks(int i2) {
        this.networkUnavailableChecks = i2;
    }

    public final void setPaused(boolean z) {
        this.isPaused = z;
    }

    public final void setRequestInFlight(boolean z) {
        this.isRequestInFlight = z;
    }

    public final void setRetryStep(int i2) {
        this.retryStep = i2;
    }

    public final void setRetryTask(@Nullable CmImGetTokenRetryTask cmImGetTokenRetryTask) {
        this.retryTask = cmImGetTokenRetryTask;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("GetTokenRequest(context=");
        sb.append(this.context);
        sb.append(", userKey=");
        sb.append(this.userKey);
        sb.append(", callbacks=");
        sb.append(this.callbacks);
        sb.append(", startedNanos=");
        sb.append(this.startedNanos);
        sb.append(", initialDelayMillis=");
        sb.append(this.initialDelayMillis);
        sb.append(", maxIntervalMillis=");
        sb.append(this.maxIntervalMillis);
        sb.append(", retryStep=");
        sb.append(this.retryStep);
        sb.append(", networkUnavailableChecks=");
        sb.append(this.networkUnavailableChecks);
        sb.append(", retryTask=");
        sb.append(this.retryTask);
        sb.append(", isPaused=");
        sb.append(this.isPaused);
        sb.append(", isRequestInFlight=");
        return v10.k(sb, this.isRequestInFlight, ')');
    }

    public GetTokenRequest(@NotNull Object obj, @NotNull String str, @NotNull List<ResultCallback<CmImTokens>> list, long j, long j2, long j3, int i2, int i3, @Nullable CmImGetTokenRetryTask cmImGetTokenRetryTask, boolean z, boolean z2) {
        obj.getClass();
        str.getClass();
        list.getClass();
        this.context = obj;
        this.userKey = str;
        this.callbacks = list;
        this.startedNanos = j;
        this.initialDelayMillis = j2;
        this.maxIntervalMillis = j3;
        this.retryStep = i2;
        this.networkUnavailableChecks = i3;
        this.retryTask = cmImGetTokenRetryTask;
        this.isPaused = z;
        this.isRequestInFlight = z2;
    }
}
