package com.mbridge.msdk.config.component.load.downloader;

import com.cms.ad.sdk.api.Const;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class d {
    private long a;
    private long b;
    private long c;
    private long d;
    private int e;
    private int f;
    private int g;

    private d(b bVar) {
        this.a = bVar.a;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.b = bVar.b;
        this.g = bVar.g;
    }

    public long a() {
        return this.a;
    }

    public long b() {
        return this.b;
    }

    public long c() {
        return this.c;
    }

    public long d() {
        return this.d;
    }

    public int e() {
        return this.g;
    }

    public int f() {
        return this.e;
    }

    public int g() {
        return this.f;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b {
        private long a;
        private long b;
        private long c;
        private long d;
        private int e;
        private int f;
        private int g;

        public b(d dVar) {
            this.a = Const.REPORT_TIME_INTERVAL;
            this.b = 10L;
            this.c = Const.REPORT_TIME_INTERVAL;
            this.d = Const.REPORT_TIME_INTERVAL;
            this.e = 64;
            this.f = 20;
            this.g = 10;
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.a(dVar)) {
                this.c = dVar.c();
                this.a = dVar.a();
                this.e = dVar.f();
                this.d = dVar.d();
                this.f = dVar.g();
                this.b = dVar.b();
                this.g = dVar.e();
            }
        }

        public d a() {
            return new d(this);
        }

        public b a(int i2) {
            this.g = i2;
            return this;
        }

        public b() {
            this(null);
        }
    }
}
