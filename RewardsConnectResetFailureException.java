package io.adjoe.sdk.connect;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/adjoe/sdk/connect/RewardsConnectResetFailureException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "(Ljava/lang/String;)V", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RewardsConnectResetFailureException extends Exception {
    public /* synthetic */ RewardsConnectResetFailureException(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str);
    }

    public RewardsConnectResetFailureException(@Nullable String str) {
        super(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RewardsConnectResetFailureException() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
