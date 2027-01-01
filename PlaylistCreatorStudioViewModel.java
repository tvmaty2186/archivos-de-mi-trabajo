package com.newleaf.app.android.victor.profile.ugcPlayList.creatorstudio;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import defpackage.cp3;
import defpackage.hr7;
import defpackage.l2c;
import defpackage.mr6;
import defpackage.ql4;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class PlaylistCreatorStudioViewModel extends com.newleaf.app.android.victor.base.mvvm.a {
    public final ObservableArrayList g = new ObservableArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2296h = new mr6(UIStatus.STATE_HIDE_LOADING);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f2297i;
    public final mr6 j;
    public final cp3 k;
    public volatile boolean l;
    public int m;
    public final LinkedHashSet n;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/profile/ugcPlayList/creatorstudio/PlaylistCreatorStudioViewModel$RefreshType;", "", "<init>", "(Ljava/lang/String;I)V", "STANDARD_REFRESH", "PULL_DOWN_REFRESH", "LOAD_MORE", "SILENT_REFRESH", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum RefreshType {
        STANDARD_REFRESH,
        PULL_DOWN_REFRESH,
        LOAD_MORE,
        SILENT_REFRESH;

        private static final /* synthetic */ EnumEntries $ENTRIES = kotlin.enums.a.a(values());

        @NotNull
        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    public PlaylistCreatorStudioViewModel() {
        Boolean bool = Boolean.FALSE;
        this.f2297i = new mr6(bool);
        this.j = new mr6(bool);
        this.k = new cp3(1);
        this.m = 1;
        this.n = new LinkedHashSet();
    }

    public final void j(RefreshType refreshType) {
        int i2 = b.$EnumSwitchMapping$0[refreshType.ordinal()];
        cp3 cp3Var = this.k;
        if (i2 == 1) {
            cp3Var.setValue(UIStatus.STATE_REFRESH_FINISH);
            return;
        }
        if (i2 == 2) {
            cp3Var.setValue(UIStatus.STATE_LOAD_MORE_FINISH);
        } else {
            if (i2 == 3 || i2 == 4) {
                return;
            }
            l2c.g();
        }
    }

    public final void k(String str, hr7 hr7Var) {
        hr7Var.getClass();
        SeriesCombineInfo seriesCombineInfo = hr7Var.f2952h;
        String id = seriesCombineInfo.getId();
        if (id == null) {
            id = "";
        }
        String string = StringsKt.x0(id).toString();
        if (string.length() == 0) {
            return;
        }
        if (!str.equals("show") || this.n.add(string)) {
            ql4.K(str, 0, 0, 0, 50021, "wl_creator_studio", string, seriesCombineInfo.getAuditStatus(), null, 624, null);
        }
    }
}
