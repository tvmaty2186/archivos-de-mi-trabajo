package com.newleaf.app.android.victor.profile.ugcPlayList.remove;

import android.content.Context;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.profile.ugcPlayList.bean.UgcDraftBook;
import com.newleaf.app.android.victor.util.c;
import defpackage.b27;
import defpackage.l7a;
import defpackage.w17;
import java.util.LinkedHashSet;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b implements b27 {
    public final /* synthetic */ UgcRemoveSeriesFragment a;

    public b(UgcRemoveSeriesFragment ugcRemoveSeriesFragment) {
        this.a = ugcRemoveSeriesFragment;
    }

    @Override // defpackage.b27
    public final void D() {
        Lazy lazy = c.a;
        UgcRemoveSeriesFragment ugcRemoveSeriesFragment = this.a;
        c.a(new UgcRemoveSeriesFragment$reportPageClick$1("remove_click", ugcRemoveSeriesFragment, null));
        if (ugcRemoveSeriesFragment.f2301i.isEmpty()) {
            return;
        }
        Context contextRequireContext = ugcRemoveSeriesFragment.requireContext();
        contextRequireContext.getClass();
        new w17(contextRequireContext, new l7a(ugcRemoveSeriesFragment, 2)).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.b27
    public final void c(boolean z) {
        UgcRemoveSeriesFragment ugcRemoveSeriesFragment = this.a;
        LinkedHashSet linkedHashSet = ugcRemoveSeriesFragment.f2301i;
        linkedHashSet.clear();
        if (z) {
            ObservableArrayList observableArrayList = ugcRemoveSeriesFragment.f2300h;
            int size = observableArrayList.size();
            int i2 = 0;
            while (i2 < size) {
                T t = observableArrayList.get(i2);
                i2++;
                linkedHashSet.add(((UgcDraftBook) t).getBookId());
            }
        }
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = ugcRemoveSeriesFragment.j;
        if (observableListMultiTypeAdapter != null) {
            observableListMultiTypeAdapter.notifyDataSetChanged();
        }
        ugcRemoveSeriesFragment.v();
    }
}
