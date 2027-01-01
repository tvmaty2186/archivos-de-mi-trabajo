package com.newleaf.app.android.victor.manager;

import com.newleaf.app.android.victor.hall.bean.ForYouResp;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelResp;
import defpackage.w58;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i {
    public static final i e = w58.a;
    public ForYouResp a;
    public ForYouChannelResp b;
    public boolean c;
    public String d;

    public final void a() {
        if (this.c) {
            return;
        }
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, new PreloadDataManager$getForYouNetData$1(this, null), new PreloadDataManager$getForYouNetData$2(this, null));
    }

    public final void b() {
        try {
            this.c = false;
            this.a = null;
            this.b = null;
            this.d = "";
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
