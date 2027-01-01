package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class cb extends PlaytimeException {
    public static final /* synthetic */ int d = 0;

    public cb(Exception exc, String str) {
        super(str, exc, null, false, null, 28, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(String str, Exception exc, PlaytimeException.ErrorType errorType, boolean z, String str2) {
        super(str, exc, errorType, z, str2);
        errorType.getClass();
        str2.getClass();
    }
}
