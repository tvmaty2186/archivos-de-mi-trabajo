package com.newleaf.app.android.victor.interackPlayer.viewmodel;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractOptionInfo;
import defpackage.mr6;
import defpackage.nd4;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class InteractPlayerOptionsViewModel extends com.newleaf.app.android.victor.base.mvvm.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public InteractOptionInfo f2098i;
    public a j;
    public final mr6 g = new mr6();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2097h = new mr6();
    public UnlockClipType k = UnlockClipType.Coins;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/viewmodel/InteractPlayerOptionsViewModel$UnlockClipType;", "", "<init>", "(Ljava/lang/String;I)V", "OptionCard", "Coins", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum UnlockClipType {
        OptionCard,
        Coins;

        private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    public final void j(int i2, int i3, String str, String str2, String str3) {
        this.g.setValue(UIStatus.STATE_SHOW_LOADING);
        h(null, new nd4(this, 14), new InteractPlayerOptionsViewModel$unlockClipOption$2(this, i3, str, str2, str3, i2, null));
    }
}
