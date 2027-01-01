package com.mbridge.msdk.config.component.load.downloader.core;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class i {
    private j a;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b {
        private static final i a = new i();
    }

    public static i b() {
        return b.a;
    }

    public j a() {
        if (this.a == null) {
            this.a = new com.mbridge.msdk.config.component.load.downloader.core.a(10);
        }
        return this.a;
    }

    private i() {
    }

    public void a(int i2) {
        this.a = new com.mbridge.msdk.config.component.load.downloader.core.a(i2);
    }
}
