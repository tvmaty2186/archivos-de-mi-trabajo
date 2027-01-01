package com.crazymaple.reelshort.comic.read.adapter;

import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"com/crazymaple/reelshort/comic/read/adapter/ComicListAdapter$PayloadType", "", "Lcom/crazymaple/reelshort/comic/read/adapter/ComicListAdapter$PayloadType;", "<init>", "(Ljava/lang/String;I)V", "LOAD_IMAGE_NETWORK", "STATUS_CHANGE", "SET_AUTO_UNLOCK", "UPDATE_UNLOCK_PANEL", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum ComicListAdapter$PayloadType {
    LOAD_IMAGE_NETWORK,
    STATUS_CHANGE,
    SET_AUTO_UNLOCK,
    UPDATE_UNLOCK_PANEL;

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
