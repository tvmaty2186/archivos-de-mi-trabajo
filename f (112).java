package com.newleaf.app.android.victor.hall.discover.viewmodel;

import android.graphics.Color;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookSeries;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.cg4;
import defpackage.ds5;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f extends cg4 {
    public static final int[] o = {Color.rgb(7, 16, 28), Color.rgb(35, 75, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE)};

    public final void a(int i2, String str, ds5 ds5Var) {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new HallStaggeredGridSeriesBookListViewModel$postPv$1(this, i2, str, ds5Var, null));
    }

    public final String b() {
        String id;
        HallBookBean hallBookBean = this.b;
        HallBookSeries series = hallBookBean.getSeries();
        if (series != null && (id = series.getId()) != null) {
            if (id.length() <= 0) {
                id = null;
            }
            if (id != null) {
                return id;
            }
        }
        String seriesId = hallBookBean.getSeriesId();
        return seriesId == null ? "" : seriesId;
    }

    public final List c() {
        HallBookSeries series = this.b.getSeries();
        List<BookDetailSeriesItem> list = series != null ? series.getList() : null;
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        return CollectionsKt.l0(list, 3);
    }
}
