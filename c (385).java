package com.mbridge.msdk.config.component.load.downloader.core;

import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class c extends FutureTask<h> implements Comparable<c> {
    private final h a;

    public c(h hVar) {
        super(hVar, null);
        this.a = hVar;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(c cVar) {
        h hVar = this.a;
        int i2 = hVar.a;
        h hVar2 = cVar.a;
        int i3 = hVar2.a;
        return i2 == i3 ? hVar.b - hVar2.b : i3 - i2;
    }
}
