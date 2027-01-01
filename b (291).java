package com.newleaf.app.android.victor.player.view;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.v;
import defpackage.rp8;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b extends rp8 {
    public final /* synthetic */ CatalogView a;

    public b(CatalogView catalogView) {
        this.a = catalogView;
    }

    @Override // defpackage.rp8
    public final void onScrolled(RecyclerView recyclerView, int i2, int i3) {
        v layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            int iFindFirstCompletelyVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition();
            CatalogView catalogView = this.a;
            CatalogView.GroupName groupName = (CatalogView.GroupName) CollectionsKt.R(catalogView.g, catalogView.e);
            if (groupName == null || CatalogView.b(catalogView, iFindFirstCompletelyVisibleItemPosition, groupName)) {
                return;
            }
            catalogView.c = iFindFirstCompletelyVisibleItemPosition;
            q adapter = catalogView.getMBinding().r.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        }
    }
}
