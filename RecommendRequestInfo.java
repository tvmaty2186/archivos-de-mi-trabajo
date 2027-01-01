package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.config.ModuleConfig;
import defpackage.ij6;
import defpackage.qub;
import defpackage.v10;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003Jc\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0083\u0004J\n\u0010*\u001a\u00020\nHÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006,"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/RecommendRequestInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "localRequestId", "", "requestTimeMs", "", "responseTimeMs", "requestUid", "requestBookId", ModuleConfig.REQUEST_TYPE, "", "api", "serverTime", "clientTraceId", "<init>", "(Ljava/lang/String;JJJLjava/lang/String;ILjava/lang/String;ILjava/lang/String;)V", "getLocalRequestId", "()Ljava/lang/String;", "getRequestTimeMs", "()J", "getResponseTimeMs", "getRequestUid", "getRequestBookId", "getRequestType", "()I", "getApi", "getServerTime", "getClientTraceId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RecommendRequestInfo extends BaseBean {

    @NotNull
    private final String api;

    @NotNull
    private final String clientTraceId;

    @NotNull
    private final String localRequestId;

    @NotNull
    private final String requestBookId;
    private final long requestTimeMs;
    private final int requestType;
    private final long requestUid;
    private final long responseTimeMs;
    private final int serverTime;

    public /* synthetic */ RecommendRequestInfo(String str, long j, long j2, long j3, String str2, int i2, String str3, int i3, String str4, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, j2, j3, str2, i2, (i4 & 64) != 0 ? "api/video/book/getPlayerRecommendV2" : str3, (i4 & 128) != 0 ? 0 : i3, (i4 & 256) != 0 ? "" : str4);
    }

    public static /* synthetic */ RecommendRequestInfo copy$default(RecommendRequestInfo recommendRequestInfo, String str, long j, long j2, long j3, String str2, int i2, String str3, int i3, String str4, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = recommendRequestInfo.localRequestId;
        }
        if ((i4 & 2) != 0) {
            j = recommendRequestInfo.requestTimeMs;
        }
        if ((i4 & 4) != 0) {
            j2 = recommendRequestInfo.responseTimeMs;
        }
        if ((i4 & 8) != 0) {
            j3 = recommendRequestInfo.requestUid;
        }
        if ((i4 & 16) != 0) {
            str2 = recommendRequestInfo.requestBookId;
        }
        if ((i4 & 32) != 0) {
            i2 = recommendRequestInfo.requestType;
        }
        if ((i4 & 64) != 0) {
            str3 = recommendRequestInfo.api;
        }
        if ((i4 & 128) != 0) {
            i3 = recommendRequestInfo.serverTime;
        }
        if ((i4 & 256) != 0) {
            str4 = recommendRequestInfo.clientTraceId;
        }
        String str5 = str4;
        String str6 = str3;
        String str7 = str2;
        long j4 = j3;
        long j5 = j2;
        return recommendRequestInfo.copy(str, j, j5, j4, str7, i2, str6, i3, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLocalRequestId() {
        return this.localRequestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getRequestTimeMs() {
        return this.requestTimeMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getResponseTimeMs() {
        return this.responseTimeMs;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getRequestUid() {
        return this.requestUid;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRequestBookId() {
        return this.requestBookId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getRequestType() {
        return this.requestType;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getApi() {
        return this.api;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getServerTime() {
        return this.serverTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getClientTraceId() {
        return this.clientTraceId;
    }

    @NotNull
    public final RecommendRequestInfo copy(@NotNull String localRequestId, long requestTimeMs, long responseTimeMs, long requestUid, @NotNull String requestBookId, int requestType, @NotNull String api, int serverTime, @NotNull String clientTraceId) {
        localRequestId.getClass();
        requestBookId.getClass();
        api.getClass();
        clientTraceId.getClass();
        return new RecommendRequestInfo(localRequestId, requestTimeMs, responseTimeMs, requestUid, requestBookId, requestType, api, serverTime, clientTraceId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendRequestInfo)) {
            return false;
        }
        RecommendRequestInfo recommendRequestInfo = (RecommendRequestInfo) other;
        return Intrinsics.b(this.localRequestId, recommendRequestInfo.localRequestId) && this.requestTimeMs == recommendRequestInfo.requestTimeMs && this.responseTimeMs == recommendRequestInfo.responseTimeMs && this.requestUid == recommendRequestInfo.requestUid && Intrinsics.b(this.requestBookId, recommendRequestInfo.requestBookId) && this.requestType == recommendRequestInfo.requestType && Intrinsics.b(this.api, recommendRequestInfo.api) && this.serverTime == recommendRequestInfo.serverTime && Intrinsics.b(this.clientTraceId, recommendRequestInfo.clientTraceId);
    }

    @NotNull
    public final String getApi() {
        return this.api;
    }

    @NotNull
    public final String getClientTraceId() {
        return this.clientTraceId;
    }

    @NotNull
    public final String getLocalRequestId() {
        return this.localRequestId;
    }

    @NotNull
    public final String getRequestBookId() {
        return this.requestBookId;
    }

    public final long getRequestTimeMs() {
        return this.requestTimeMs;
    }

    public final int getRequestType() {
        return this.requestType;
    }

    public final long getRequestUid() {
        return this.requestUid;
    }

    public final long getResponseTimeMs() {
        return this.responseTimeMs;
    }

    public final int getServerTime() {
        return this.serverTime;
    }

    public int hashCode() {
        return this.clientTraceId.hashCode() + ij6.d(this.serverTime, y02.d(ij6.d(this.requestType, y02.d(y02.c(y02.c(y02.c(this.localRequestId.hashCode() * 31, 31, this.requestTimeMs), 31, this.responseTimeMs), 31, this.requestUid), 31, this.requestBookId), 31), 31, this.api), 31);
    }

    @NotNull
    public String toString() {
        String str = this.localRequestId;
        long j = this.requestTimeMs;
        long j2 = this.responseTimeMs;
        long j3 = this.requestUid;
        String str2 = this.requestBookId;
        int i2 = this.requestType;
        String str3 = this.api;
        int i3 = this.serverTime;
        String str4 = this.clientTraceId;
        StringBuilder sb = new StringBuilder("RecommendRequestInfo(localRequestId=");
        sb.append(str);
        sb.append(", requestTimeMs=");
        sb.append(j);
        ij6.y(sb, j2, ", responseTimeMs=", ", requestUid=");
        qub.w(sb, j3, ", requestBookId=", str2);
        v10.r(i2, ", requestType=", ", api=", str3, sb);
        v10.r(i3, ", serverTime=", ", clientTraceId=", str4, sb);
        sb.append(")");
        return sb.toString();
    }

    public RecommendRequestInfo(@NotNull String str, long j, long j2, long j3, @NotNull String str2, int i2, @NotNull String str3, int i3, @NotNull String str4) {
        ij6.w(str, str2, str3, str4);
        this.localRequestId = str;
        this.requestTimeMs = j;
        this.responseTimeMs = j2;
        this.requestUid = j3;
        this.requestBookId = str2;
        this.requestType = i2;
        this.api = str3;
        this.serverTime = i3;
        this.clientTraceId = str4;
    }
}
