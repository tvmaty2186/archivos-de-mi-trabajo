package com.facebook;

import android.content.Context;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h0 implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        Context context = j0.f921i;
        if (context != null) {
            return context.getCacheDir();
        }
        Intrinsics.h("applicationContext");
        throw null;
    }
}
