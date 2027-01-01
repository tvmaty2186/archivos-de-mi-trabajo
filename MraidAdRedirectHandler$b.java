package io.bidmachine.iab.mraid;

import android.graphics.Point;
import android.graphics.PointF;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
final class MraidAdRedirectHandler$b extends SuspendLambda implements Function2 {
    Object a;
    int b;
    final /* synthetic */ PointF c;
    final /* synthetic */ int d;
    final /* synthetic */ int e;
    final /* synthetic */ io.bidmachine.iab.mraid.a f;
    final /* synthetic */ h g;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a extends Lambda implements Function0 {
        final /* synthetic */ Point a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Point point, int i2, int i3) {
            super(0);
            this.a = point;
            this.b = i2;
            this.c = i3;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "SimulateClick: absolute=(" + this.a.x + ", " + this.a.y + "), view=" + this.b + 'x' + this.c;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MraidAdRedirectHandler$b(PointF pointF, int i2, int i3, io.bidmachine.iab.mraid.a aVar, h hVar, Continuation continuation) {
        super(2, continuation);
        this.c = pointF;
        this.d = i2;
        this.e = i3;
        this.f = aVar;
        this.g = hVar;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation continuation) {
        return ((MraidAdRedirectHandler$b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MraidAdRedirectHandler$b(this.c, this.d, this.e, this.f, this.g, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:30:0x00be  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c4, code lost:
    
        if (defpackage.l8c.e(150, r19) == r1) goto L32;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.iab.mraid.MraidAdRedirectHandler$b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
