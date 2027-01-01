package com.vungle.ads.internal;

import com.vungle.ads.internal.util.PathProvider;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class x1 extends t1 {
    public final /* synthetic */ ServiceLocator b;

    public x1(ServiceLocator serviceLocator) {
        this.b = serviceLocator;
    }

    @Override // com.vungle.ads.internal.t1
    public final Object a() {
        return new com.vungle.ads.internal.downloader.t((com.vungle.ads.internal.executor.a) this.b.a(com.vungle.ads.internal.executor.a.class), (PathProvider) this.b.a(PathProvider.class));
    }
}
