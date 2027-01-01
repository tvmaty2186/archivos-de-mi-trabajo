package io.adjoe.foundation;

import io.adjoe.logger.LogTag;

/* JADX INFO: renamed from: io.adjoe.foundation.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC3010b0 {
    public static final LogTag a;
    public static final LogTag b;
    public static final LogTag c;

    static {
        LogTag logTag = new LogTag("Passkey", null, 2, null);
        a = new LogTag("Registration", logTag);
        b = new LogTag("Login", logTag);
        c = new LogTag("Repository", null, 2, null);
    }
}
