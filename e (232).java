package com.mbridge.msdk.config.component.load.downloader.core;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class e implements p {
    long a;
    com.mbridge.msdk.config.component.load.downloader.b b;
    int c = 1;
    com.mbridge.msdk.config.component.load.downloader.f d;
    Map<String, String> e;
    HashMap<String, List<String>> f;
    long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f1224h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    long f1225i;
    String j;
    long k;

    public e(com.mbridge.msdk.config.component.load.downloader.b bVar) {
        this.b = bVar;
    }

    public e a(long j) {
        this.a = j;
        return this;
    }

    public e b(long j) {
        this.g = j;
        return this;
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.core.p
    public d build() {
        return d.a(this);
    }

    public p c(long j) {
        this.k = j;
        return this;
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.core.p
    public p withTimeout(long j) {
        this.f1225i = j;
        return this;
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.core.p
    public p a(com.mbridge.msdk.config.component.load.downloader.f fVar) {
        this.d = fVar;
        return this;
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.core.p
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e withHttpRetryCounter(int i2) {
        this.f1224h = i2;
        return this;
    }

    @Override // com.mbridge.msdk.config.component.load.downloader.core.p
    public p a(int i2) {
        this.c = i2;
        return this;
    }
}
