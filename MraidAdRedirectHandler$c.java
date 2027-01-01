package io.bidmachine.iab.mraid;

import android.graphics.Point;
import android.os.SystemClock;
import android.view.MotionEvent;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
final class MraidAdRedirectHandler$c extends SuspendLambda implements Function2 {
    int a;
    final /* synthetic */ h b;
    final /* synthetic */ Point c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MraidAdRedirectHandler$c(h hVar, Point point, Continuation continuation) {
        super(2, continuation);
        this.b = hVar;
        this.c = point;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation continuation) {
        return ((MraidAdRedirectHandler$c) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MraidAdRedirectHandler$c(this.b, this.c, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        MraidWebView mraidWebView = this.b.d;
        Point point = this.c;
        Integer[] numArr = {Boxing.boxInt(0), Boxing.boxInt(1)};
        for (int i2 = 0; i2 < 2; i2++) {
            int iIntValue = numArr[i2].intValue();
            point.getClass();
            MotionEvent motionEventObtain = MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), iIntValue, point.x, point.y, 0);
            motionEventObtain.setSource(2);
            mraidWebView.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
        return Unit.a;
    }
}
