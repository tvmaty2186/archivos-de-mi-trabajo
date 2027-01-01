package com.newleaf.app.android.victor.ad.cmsAd;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.config.ExtrasKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"com/newleaf/app/android/victor/ad/cmsAd/CmsAdSdkConst$CmsAdPageName", "", "Lcom/newleaf/app/android/victor/ad/cmsAd/CmsAdSdkConst$CmsAdPageName;", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "PLAY_REWARD_UNLOCK", "CHACK_IN_REWARD_COIN", "WELFARE_REWARD_COIN", "ENTER_PLAY_PAGE", "CHACK_IN_REWARD_COIN_CHECKED", "WELFARE_REWARD_COIN_CHECKED", "PLAY_REWARD_UNLOCK_LIMIT", "NOVEL_REWARD_UNLOCK", "NOVEL_REWARD_UNLOCK_LIMIT", "INTERACT_REWARD_UNLOCK", "INTERACT_REWARD_UNLOCK_LIMIT", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum CmsAdSdkConst$CmsAdPageName {
    PLAY_REWARD_UNLOCK("1"),
    CHACK_IN_REWARD_COIN("2"),
    WELFARE_REWARD_COIN(ExtrasKt.KISS_TYPE_COMIC_STR),
    ENTER_PLAY_PAGE("4"),
    CHACK_IN_REWARD_COIN_CHECKED("5"),
    WELFARE_REWARD_COIN_CHECKED("6"),
    PLAY_REWARD_UNLOCK_LIMIT("7"),
    NOVEL_REWARD_UNLOCK("8"),
    NOVEL_REWARD_UNLOCK_LIMIT("9"),
    INTERACT_REWARD_UNLOCK("12"),
    INTERACT_REWARD_UNLOCK_LIMIT("13");

    private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

    @NotNull
    private final String value;

    CmsAdSdkConst$CmsAdPageName(String str) {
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
