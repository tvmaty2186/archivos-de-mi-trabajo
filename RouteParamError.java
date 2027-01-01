package com.newleaf.app.android.victor.cmsrn.route;

import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/newleaf/app/android/victor/cmsrn/route/RouteParamError;", "", "code", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "SCHEME_MISMATCH", "MISSING_BIZ", "MISSING_ENTRY", "MISSING_COMP", "EMPTY_URI", "MALFORMED_URI", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum RouteParamError {
    SCHEME_MISMATCH("ROUTE_PARAM_INVALID"),
    MISSING_BIZ("ROUTE_PARAM_INVALID"),
    MISSING_ENTRY("ROUTE_PARAM_INVALID"),
    MISSING_COMP("ROUTE_PARAM_INVALID"),
    EMPTY_URI("ROUTE_PARAM_INVALID"),
    MALFORMED_URI("ROUTE_PARAM_INVALID");

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

    @NotNull
    private final String code;

    RouteParamError(String str) {
        this.code = str;
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }
}
