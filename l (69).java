package com.vungle.ads.internal.task;

import android.content.Context;
import android.os.Bundle;
import com.vungle.ads.internal.util.PathProvider;
import kotlin.LazyThreadSafetyMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class l implements c {
    public final Context a;

    public l(Context context, PathProvider pathProvider) {
        context.getClass();
        pathProvider.getClass();
        this.a = context;
    }

    @Override // com.vungle.ads.internal.task.c
    public final int a(Bundle bundle, g gVar) {
        bundle.getClass();
        gVar.getClass();
        ((com.vungle.ads.internal.network.r) kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, new k(this.a)).getValue()).b();
        return 0;
    }
}
