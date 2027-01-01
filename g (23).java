package io.bidmachine.rendering.internal.meanbackground;

import android.os.Handler;
import android.view.View;
import defpackage.ah4;
import defpackage.b6c;
import defpackage.ki1;
import defpackage.mb0;
import defpackage.ps8;
import defpackage.v57;
import defpackage.y5c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class g {
    public final b6c a;
    public final io.bidmachine.rendering.internal.d b;
    public final Handler c;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class c extends Lambda implements Function0 {
        public static final c a = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final mb0 invoke() {
            return new mb0();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class d extends Lambda implements Function0 {
        public static final d a = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ps8 invoke() {
            return new ps8();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class e extends Lambda implements Function0 {
        final /* synthetic */ b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(b bVar) {
            super(0);
            this.a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.rendering.internal.meanbackground.f invoke() {
            return new io.bidmachine.rendering.internal.meanbackground.f((io.bidmachine.util.log.a) this.a.e.getValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class f extends Lambda implements Function0 {
        public static final f a = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final y5c invoke() {
            return new y5c();
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.meanbackground.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class C0477g extends Lambda implements Function0 {
        final /* synthetic */ b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0477g(b bVar) {
            super(0);
            this.a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g invoke() {
            IntRange intRange = this.a.b.a;
            return new g(new b6c(intRange.a, intRange.b, v57.f), io.bidmachine.rendering.internal.d.f3246i, ((ah4) this.a.d.getValue()).a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class h extends Lambda implements Function0 {
        final /* synthetic */ b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(b bVar) {
            super(0);
            this.a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.util.taskmanager.coroutine.a invoke() {
            return new io.bidmachine.util.taskmanager.coroutine.a(this.a.a);
        }
    }

    public g(b6c b6cVar, io.bidmachine.rendering.internal.d dVar, Handler handler) {
        dVar.getClass();
        handler.getClass();
        this.a = b6cVar;
        this.b = dVar;
        this.c = handler;
    }

    public final Object a(View view, ContinuationImpl continuationImpl) {
        return ki1.S(this.b.b(), new o$e(this, view, null), continuationImpl);
    }
}
