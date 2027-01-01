package io.bidmachine.analytics.internal.p002a;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b {
    private final Lazy a;
    private final Lazy b = kotlin.a.b(a.a);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a extends Lambda implements Function0 {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.q.a invoke() {
            return new io.bidmachine.analytics.internal.q.a();
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.a.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0425b extends Lambda implements Function0 {
        final /* synthetic */ io.bidmachine.analytics.internal.J.b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0425b(io.bidmachine.analytics.internal.J.b bVar) {
            super(0);
            this.a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.q.b invoke() {
            return new io.bidmachine.analytics.internal.q.b(this.a);
        }
    }

    public b(io.bidmachine.analytics.internal.J.b bVar) {
        this.a = kotlin.a.b(new C0425b(bVar));
    }

    public final io.bidmachine.analytics.internal.q.a a() {
        return (io.bidmachine.analytics.internal.q.a) this.b.getValue();
    }

    public final io.bidmachine.analytics.internal.q.b b() {
        return (io.bidmachine.analytics.internal.q.b) this.a.getValue();
    }
}
