package com.bykv.vk.openvk.preload.geckox.a.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    final int a;
    final c b;
    private final b c;

    private a(C0040a c0040a) {
        this.a = c0040a.a;
        this.c = c0040a.b;
        this.b = c0040a.c;
    }

    public final b a() {
        return this.c;
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.a.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0040a {
        private int a;
        private b b = b.a;
        private c c;

        public final C0040a a(b bVar) {
            if (bVar == null) {
                bVar = b.a;
            }
            this.b = bVar;
            return this;
        }

        public final a b() {
            return new a(this, (byte) 0);
        }

        public final C0040a a() {
            this.a = 20;
            return this;
        }
    }

    public /* synthetic */ a(C0040a c0040a, byte b) {
        this(c0040a);
    }
}
