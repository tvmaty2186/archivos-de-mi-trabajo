package io.bidmachine.analytics.internal.p010i;

import io.bidmachine.analytics.internal.p009h.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a extends d {

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.i.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface InterfaceC0429a {
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b {
        private final String a;
        private final io.bidmachine.analytics.internal.p009h.b b;
        private final InterfaceC0429a c;

        public b(String str, io.bidmachine.analytics.internal.p009h.b bVar, InterfaceC0429a interfaceC0429a) {
            this.a = str;
            this.b = bVar;
            this.c = interfaceC0429a;
        }

        public final io.bidmachine.analytics.internal.p009h.b a() {
            return this.b;
        }

        public final InterfaceC0429a b() {
            return this.c;
        }

        public final String c() {
            return this.a;
        }
    }
}
