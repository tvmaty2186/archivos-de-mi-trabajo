package com.newleaf.app.android.victor.cmsrn;

import com.newleaf.app.android.victor.util.c;
import defpackage.dx0;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        AtomicBoolean atomicBoolean = dx0.a;
        Lazy lazy = c.a;
        c.a(new CMSReactStartupPrefetch$launchPrefetch$1(null));
    }
}
