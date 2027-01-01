package com.newleaf.app.android.victor.hall.discover.viewmodel;

import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import defpackage.cg4;
import defpackage.ds5;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j extends cg4 {
    public final String a() {
        SeriesCombineInfo playList = this.b.getPlayList();
        String id = playList != null ? playList.getId() : null;
        return id == null ? "" : id;
    }

    public final void b(int i2, String str, ds5 ds5Var) {
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new HallStaggeredPlantGrassSeriesItemViewModel$postPv$1(this, i2, str, ds5Var, null));
    }
}
