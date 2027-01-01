package com.newleaf.app.android.victor.player.report;

import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lcom/newleaf/app/android/victor/player/report/PopPosition;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "UNLOCK_PANEL", "FAST_PAY", "UNLOCK_PANEL_CLOSE", "FAST_PAY_CLOSE", "FIRST_PANE", "FIRST_PANEL_CLOSE", "STORE", "MY_VIP", "DISCOVER", "SUB_FAST_PAY", "IAA_SUB_PANEL", "VIP_RETAIN", "VIP_DISCOUNT", "UPGRADE_NOAD_VIP_PAY", "RETURN_GIFT_PACK_POPUP", "IAA_UNLOCK_PAGE", "TRANSITION_FREE_AD", "FULL_SCREEN_CARD", "PLAYER", "DEFAULT", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum PopPosition {
    UNLOCK_PANEL("unlock_panel"),
    FAST_PAY("fast_pay"),
    UNLOCK_PANEL_CLOSE("unlock_panel_close"),
    FAST_PAY_CLOSE("fast_pay_close"),
    FIRST_PANE("first_panel"),
    FIRST_PANEL_CLOSE("first_panel_close"),
    STORE("store"),
    MY_VIP("my_vip"),
    DISCOVER("discover"),
    SUB_FAST_PAY("sub_fast_pay"),
    IAA_SUB_PANEL("iaa_sub_unlock_panel"),
    VIP_RETAIN("vip_retain"),
    VIP_DISCOUNT("vip_discount"),
    UPGRADE_NOAD_VIP_PAY("upgrade_noad_vip_pay"),
    RETURN_GIFT_PACK_POPUP("return_gift_pack_popup"),
    IAA_UNLOCK_PAGE("iaa_unlock_page"),
    TRANSITION_FREE_AD("unlock_page_new_free_ad"),
    FULL_SCREEN_CARD("full_screen_card"),
    PLAYER("player"),
    DEFAULT("");

    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

    @NotNull
    private final String value;

    PopPosition(String str) {
        this.value = str;
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
