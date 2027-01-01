package com.newleaf.app.android.victor.player.view;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.w;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.wp8;
import defpackage.yz0;
import defpackage.zy5;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/newleaf/app/android/victor/player/view/SafeGridLayoutManager;", "Landroidx/recyclerview/widget/GridLayoutManager;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SafeGridLayoutManager extends GridLayoutManager {
    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final void onLayoutChildren(w wVar, wp8 wp8Var) {
        try {
            super.onLayoutChildren(wVar, wp8Var);
        } catch (Exception e) {
            zy5 zy5Var = zy5.a;
            yz0.D("onLayoutChildren exception==>", e);
        }
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final int scrollHorizontallyBy(int i2, w wVar, wp8 wp8Var) {
        try {
            return super.scrollHorizontallyBy(i2, wVar, wp8Var);
        } catch (Exception e) {
            zy5 zy5Var = zy5.a;
            yz0.D("scrollHorizontallyBy exception==>", e);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.v
    public final int scrollVerticallyBy(int i2, w wVar, wp8 wp8Var) {
        try {
            return super.scrollVerticallyBy(i2, wVar, wp8Var);
        } catch (Exception e) {
            zy5 zy5Var = zy5.a;
            yz0.D("scrollVerticallyBy exception==>", e);
            return 0;
        }
    }
}
