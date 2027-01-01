package com.crazymaple.im.token;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\u0018\u0000 #2\u00020\u0001:\u0001#BK\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0002\u0010\fJ\u0006\u0010\u0015\u001a\u00020\nJ\u0006\u0010\u0016\u001a\u00020\nJ\u000e\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0006J \u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0006H\u0002J\u000e\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0006J'\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010 \u001a\u00020\u0006H\u0000¢\u0006\u0002\b!J\u0006\u0010\"\u001a\u00020\nR\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u001e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0010\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/crazymaple/im/token/CmImTokens;", "", "accessToken", "", "sessionToken", "accessExpUnix", "", "sessionExpUnix", "endpoint", "trackingReportEnabled", "", "maxReconnectIntervalMs", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;ZJ)V", "<set-?>", "receivedMonotonicNanos", "getReceivedMonotonicNanos$module_im_release", "()J", "receivedServerTimeAtReceiptMs", "getReceivedServerTimeAtReceiptMs$module_im_release", "receivedServerUnix", "getReceivedServerUnix$module_im_release", "hasAccessToken", "hasSessionToken", "isAccessTokenExpiringWithin", "graceSeconds", "isExpiring", "expUnix", "hasToken", "isSessionTokenExpiringWithin", "markReceived", "serverUnix", "monotonicNanos", "serverTimeAtReceiptMs", "markReceived$module_im_release", "shouldRefreshAccessToken", "Companion", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CmImTokens {
    public static final long EXPIRY_GRACE_SECONDS = 60;
    public final long accessExpUnix;

    @NotNull
    public final String accessToken;

    @NotNull
    public final String endpoint;
    public final long maxReconnectIntervalMs;
    private long receivedMonotonicNanos;
    private long receivedServerTimeAtReceiptMs;
    private long receivedServerUnix;
    public final long sessionExpUnix;

    @NotNull
    public final String sessionToken;
    public final boolean trackingReportEnabled;

    public /* synthetic */ CmImTokens(String str, String str2, long j, long j2, String str3, boolean z, long j3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, j2, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? 0L : j3);
    }

    private final boolean isExpiring(long expUnix, boolean hasToken, long graceSeconds) {
        return !hasToken || expUnix <= 0 || expUnix - (System.currentTimeMillis() / 1000) <= graceSeconds;
    }

    public static /* synthetic */ CmImTokens markReceived$module_im_release$default(CmImTokens cmImTokens, long j, long j2, long j3, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            j3 = 0;
        }
        return cmImTokens.markReceived$module_im_release(j, j2, j3);
    }

    /* JADX INFO: renamed from: getReceivedMonotonicNanos$module_im_release, reason: from getter */
    public final long getReceivedMonotonicNanos() {
        return this.receivedMonotonicNanos;
    }

    /* JADX INFO: renamed from: getReceivedServerTimeAtReceiptMs$module_im_release, reason: from getter */
    public final long getReceivedServerTimeAtReceiptMs() {
        return this.receivedServerTimeAtReceiptMs;
    }

    /* JADX INFO: renamed from: getReceivedServerUnix$module_im_release, reason: from getter */
    public final long getReceivedServerUnix() {
        return this.receivedServerUnix;
    }

    public final boolean hasAccessToken() {
        return !(this.accessToken.length() == 0);
    }

    public final boolean hasSessionToken() {
        return !(this.sessionToken.length() == 0);
    }

    public final boolean isAccessTokenExpiringWithin(long graceSeconds) {
        return isExpiring(this.accessExpUnix, hasAccessToken(), graceSeconds);
    }

    public final boolean isSessionTokenExpiringWithin(long graceSeconds) {
        return isExpiring(this.sessionExpUnix, hasSessionToken(), graceSeconds);
    }

    @NotNull
    public final CmImTokens markReceived$module_im_release(long serverUnix, long monotonicNanos, long serverTimeAtReceiptMs) {
        this.receivedServerUnix = serverUnix;
        this.receivedMonotonicNanos = monotonicNanos;
        this.receivedServerTimeAtReceiptMs = serverTimeAtReceiptMs;
        return this;
    }

    public final boolean shouldRefreshAccessToken() {
        return isAccessTokenExpiringWithin(60L);
    }

    public CmImTokens(@Nullable String str, @Nullable String str2, long j, long j2, @Nullable String str3, boolean z, long j3) {
        this.accessExpUnix = j;
        this.sessionExpUnix = j2;
        this.trackingReportEnabled = z;
        this.maxReconnectIntervalMs = j3;
        this.accessToken = str == null ? "" : str;
        this.sessionToken = str2 == null ? "" : str2;
        this.endpoint = str3 == null ? "" : str3;
    }
}
