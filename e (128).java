package com.newleaf.app.android.victor.hall.discover.viewmodel;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import defpackage.cg4;
import defpackage.ds5;
import java.util.ArrayList;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e extends cg4 {
    public ArrayList o;

    public final String a() {
        HallBookBean hallBookBean = this.b;
        String static_pic = hallBookBean.getStatic_pic();
        if (static_pic == null || static_pic.length() == 0) {
            static_pic = null;
        }
        return static_pic == null ? hallBookBean.getBook_pic() : static_pic;
    }

    public final void b(int i2, String str, ArrayList arrayList, ds5 ds5Var) {
        this.o = arrayList;
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new HallStaggeredGridRecommendViewModel$postPv$1(this, i2, str, ds5Var, null));
    }
}
