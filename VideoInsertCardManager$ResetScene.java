package com.newleaf.app.android.victor.player.ad;

import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\u000b\u0010\nj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"com/newleaf/app/android/victor/player/ad/VideoInsertCardManager$ResetScene", "", "Lcom/newleaf/app/android/victor/player/ad/VideoInsertCardManager$ResetScene;", "", "clearVideoCardRuntime", "reloadAfterReset", "<init>", "(Ljava/lang/String;IZZ)V", "Z", "getClearVideoCardRuntime", "()Z", "getReloadAfterReset", "EXIT", "SWITCH_BOOK", "DATA_REFRESH", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum VideoInsertCardManager$ResetScene {
    EXIT(true, false),
    SWITCH_BOOK(true, false),
    DATA_REFRESH(false, true);

    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());
    private final boolean clearVideoCardRuntime;
    private final boolean reloadAfterReset;

    VideoInsertCardManager$ResetScene(boolean z, boolean z2) {
        this.clearVideoCardRuntime = z;
        this.reloadAfterReset = z2;
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final boolean getClearVideoCardRuntime() {
        return this.clearVideoCardRuntime;
    }

    public final boolean getReloadAfterReset() {
        return this.reloadAfterReset;
    }
}
