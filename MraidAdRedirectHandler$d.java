package io.bidmachine.iab.mraid;

import android.graphics.Point;
import android.graphics.PointF;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.m55;
import defpackage.pm1;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
final class MraidAdRedirectHandler$d extends SuspendLambda implements Function2 {
    int a;
    final /* synthetic */ h b;
    final /* synthetic */ Point c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MraidAdRedirectHandler$d(h hVar, Point point, Continuation continuation) {
        super(2, continuation);
        this.b = hVar;
        this.c = point;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation continuation) {
        return ((MraidAdRedirectHandler$d) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MraidAdRedirectHandler$d(this.b, this.c, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strP;
        m55.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        h hVar = this.b;
        Point point = this.c;
        hVar.getClass();
        point.getClass();
        pm1 pm1Var = hVar.f3168i;
        pm1Var.getClass();
        Object obj2 = new Object[]{point}[0];
        PointF pointF = obj2 instanceof PointF ? (PointF) obj2 : null;
        if (pointF == null) {
            strP = "";
        } else {
            boolean z = pm1Var.b;
            float f = pointF.x;
            if (z) {
                StringBuilder sb = new StringBuilder("window.sclck(");
                sb.append(f);
                sb.append(", ");
                strP = ij6.p(sb, pointF.y, ')');
            } else {
                StringBuilder sb2 = new StringBuilder("(function click(x, y) {var ev = new MouseEvent('click', {    'view': window,    'bubbles': true,    'cancelable': true,    'screenX': x,    'screenY': y});var el = document.elementFromPoint(x, y);if (el !== null) {     el.dispatchEvent(ev);}})(");
                sb2.append(f);
                sb2.append(", ");
                strP = ij6.p(sb2, pointF.y, ')');
            }
        }
        hVar.g(strP);
        return Unit.a;
    }
}
