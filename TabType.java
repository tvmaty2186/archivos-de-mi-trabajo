package com.newleaf.app.android.victor.hall;

import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\t\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/newleaf/app/android/victor/hall/TabType;", "", "itemId", "", "<init>", "(Ljava/lang/String;IJ)V", "getItemId", "()J", "HOME", "FOR_YOU", "LIBRARY", "REWARDS", "PROFILE", "STORE", "H5_ACTIVITY", "PAYWALL", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum TabType {
    HOME(1001),
    FOR_YOU(1002),
    LIBRARY(1003),
    REWARDS(1004),
    PROFILE(1005),
    STORE(1006),
    H5_ACTIVITY(1007),
    PAYWALL(1008);

    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());
    private final long itemId;

    TabType(long j) {
        this.itemId = j;
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final long getItemId() {
        return this.itemId;
    }
}
