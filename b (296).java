package com.newleaf.app.android.victor.manager;

import java.util.TimerTask;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b extends TimerTask {
    public final /* synthetic */ int a;

    public /* synthetic */ b(int i2) {
        this.a = i2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.c(null, null, null, new ComebackTimeDiscountManager$checkAndStartCountDownTask$1$1(null));
                break;
            default:
                Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.c(null, null, null, new VipLimitTimeDiscountManager$checkAndStartCountDownTask$1$1(null));
                break;
        }
    }
}
