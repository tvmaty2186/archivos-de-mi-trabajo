package com.newleaf.app.android.victor;

import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.util.c;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        Boolean ali_ipa_sdk_init = k.k.r().getAli_ipa_sdk_init();
        if (ali_ipa_sdk_init != null ? ali_ipa_sdk_init.booleanValue() : false) {
            Lazy lazy = c.a;
            c.c(null, null, null, new MainActivity$enqueueInitByDelayTasksOnce$6$1$run$1(null));
        }
    }
}
