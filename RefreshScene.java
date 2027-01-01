package com.newleaf.app.android.victor.hall.bean;

import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000ej\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u000f"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/RefreshScene;", "", "str", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "DROP_DOWN", "CLICK_TAB", "EXIT_PLAYER", "SWITCH_TAB", "SWITCH_USER", "OTHER", "value", "getValue", "()Ljava/lang/String;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum RefreshScene {
    DROP_DOWN("drop_down"),
    CLICK_TAB("click_home_button"),
    EXIT_PLAYER("exit_player"),
    SWITCH_TAB("switch_tab"),
    SWITCH_USER("switch_user"),
    OTHER("other");

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

    @NotNull
    private final String str;

    RefreshScene(String str) {
        this.str = str;
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    @NotNull
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public final String getStr() {
        return this.str;
    }
}
