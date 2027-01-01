package com.newleaf.app.android.victor.hall.discover;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.wp8;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/HalfScreenExtraLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class HalfScreenExtraLayoutManager extends LinearLayoutManager {
    public final RecyclerView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HalfScreenExtraLayoutManager(RecyclerView recyclerView) {
        super(recyclerView.getContext(), 0, false);
        recyclerView.getClass();
        this.a = recyclerView;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void calculateExtraLayoutSpace(wp8 wp8Var, int[] iArr) {
        wp8Var.getClass();
        iArr.getClass();
        int width = this.a.getWidth() / 2;
        iArr[0] = width;
        iArr[1] = width;
    }
}
