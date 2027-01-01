package io.adjoe.logger;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/adjoe/logger/CommonTags;", "", "()V", "Unknown", "Lio/adjoe/logger/LogTag;", "getUnknown", "()Lio/adjoe/logger/LogTag;", "joelogger_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CommonTags {
    public static final CommonTags INSTANCE = new CommonTags();
    private static final LogTag Unknown = new LogTag("Unknown", null, 2, null);

    private CommonTags() {
    }

    public final LogTag getUnknown() {
        return Unknown;
    }
}
