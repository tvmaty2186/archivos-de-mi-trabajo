package com.newleaf.app.android.victor.performance;

import com.newleaf.app.android.victor.util.c;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static final AtomicBoolean a = new AtomicBoolean(false);

    public static void a() {
        if (a.compareAndSet(false, true)) {
            Lazy lazy = c.a;
            c.a(new ReelShortBusinessLogUploader$upload$1(null));
        }
    }
}
