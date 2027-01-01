package com.mbridge.msdk.config.component.load.downloader;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class c {
    private a a;
    private boolean b;
    private boolean c;

    public void a(Exception exc) {
        a(new a(exc));
    }

    public boolean b() {
        return this.b;
    }

    public boolean c() {
        return this.c;
    }

    public void b(boolean z) {
        this.c = z;
    }

    public void a(a aVar) {
        this.a = aVar;
        b(false);
    }

    public a a() {
        return this.a;
    }

    public void a(boolean z) {
        this.b = z;
    }
}
