package com.crazymaple.apm;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/crazymaple/apm/ApmScene;", "", "<init>", "(Ljava/lang/String;I)V", "STARTUP", "PAGE", "PLAYER", "AD", "NETWORK", "MEMORY", "FRAME", "SDK", "CUSTOM", "observability-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ApmScene {
    STARTUP,
    PAGE,
    PLAYER,
    AD,
    NETWORK,
    MEMORY,
    FRAME,
    SDK,
    CUSTOM;

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
