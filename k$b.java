package io.bidmachine.rendering.internal.meanbackground;

import android.graphics.Bitmap;
import android.graphics.Rect;
import defpackage.a0b;
import defpackage.dd1;
import defpackage.hya;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l0c;
import defpackage.l2c;
import defpackage.m55;
import defpackage.p0c;
import defpackage.ws1;
import defpackage.y0c;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
final class k$b extends SuspendLambda implements Function1 {
    int a;
    final /* synthetic */ CoroutineContext b;
    final /* synthetic */ e c;
    final /* synthetic */ Rect d;
    final /* synthetic */ Bitmap e;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a extends SuspendLambda implements Function2 {
        int a;
        private /* synthetic */ Object b;
        final /* synthetic */ e c;
        final /* synthetic */ Rect d;
        final /* synthetic */ CoroutineContext e;
        final /* synthetic */ Bitmap f;

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.meanbackground.k$b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class C0478a extends SuspendLambda implements Function2 {
            int a;
            final /* synthetic */ e b;
            final /* synthetic */ Bitmap c;
            final /* synthetic */ Rect d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0478a(e eVar, Bitmap bitmap, Rect rect, Continuation continuation) {
                super(2, continuation);
                this.b = eVar;
                this.c = bitmap;
                this.d = rect;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ws1 ws1Var, Continuation continuation) {
                return ((C0478a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C0478a(this.b, this.c, this.d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                m55.getCOROUTINE_SUSPENDED();
                if (this.a == 0) {
                    kotlin.b.b(obj);
                    return Boxing.boxInt(this.b.e.a(this.c, this.d));
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e eVar, Rect rect, CoroutineContext coroutineContext, Bitmap bitmap, Continuation continuation) {
            super(2, continuation);
            this.c = eVar;
            this.d = rect;
            this.e = coroutineContext;
            this.f = bitmap;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            a aVar = new a(this.c, this.d, this.e, this.f, continuation);
            aVar.b = obj;
            return aVar;
        }

        /* JADX WARN: Type inference failed for: r16v1, types: [kotlin.coroutines.Continuation, kotlinx.coroutines.CoroutineStart] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Iterable iterable;
            Rect rect;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            Object obj2 = null;
            if (i2 != 0) {
                if (i2 == 1) {
                    kotlin.b.b(obj);
                    return obj;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            ws1 ws1Var = (ws1) this.b;
            y0c y0cVar = this.c.d;
            Rect rect2 = this.d;
            l0c l0cVar = (l0c) y0cVar.a;
            rect2.getClass();
            if (rect2.isEmpty()) {
                iterable = EmptyList.INSTANCE;
            } else {
                b.EnumC0476b[] enumC0476bArrValues = b.EnumC0476b.values();
                ArrayList arrayList = new ArrayList(enumC0476bArrValues.length);
                int length = enumC0476bArrValues.length;
                int i3 = 0;
                while (i3 < length) {
                    b.EnumC0476b enumC0476b = enumC0476bArrValues[i3];
                    a0b a0bVar = l0cVar.c;
                    Object obj3 = obj2;
                    int iD = a0bVar.d(rect2.width(), rect2.height(), l0cVar.a);
                    int iD2 = a0bVar.d(rect2.width(), rect2.height(), l0cVar.b);
                    int i4 = p0c.a[enumC0476b.ordinal()];
                    if (i4 == 1) {
                        int i5 = rect2.left + iD;
                        int i6 = rect2.top + iD;
                        rect = new Rect(i5, i6, i5 + iD2, iD2 + i6);
                    } else if (i4 == 2) {
                        int i7 = rect2.right - iD;
                        int i8 = rect2.top + iD;
                        rect = new Rect(i7 - iD2, i8, i7, iD2 + i8);
                    } else if (i4 == 3) {
                        int i9 = rect2.left + iD;
                        int i10 = rect2.bottom - iD;
                        rect = new Rect(i9, i10 - iD2, iD2 + i9, i10);
                    } else {
                        if (i4 != 4) {
                            l2c.g();
                            return obj3;
                        }
                        int i11 = rect2.right - iD;
                        int i12 = rect2.bottom - iD;
                        rect = new Rect(i11 - iD2, i12 - iD2, i11, i12);
                    }
                    arrayList.add(rect);
                    i3++;
                    obj2 = obj3;
                }
                iterable = arrayList;
            }
            ?? r16 = obj2;
            CoroutineContext coroutineContext = this.e;
            e eVar = this.c;
            Bitmap bitmap = this.f;
            ArrayList arrayList2 = new ArrayList(dd1.o(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList2.add(ki1.g(ws1Var, coroutineContext.plus(io.bidmachine.rendering.internal.d.f3246i.a()), r16, new C0478a(eVar, bitmap, (Rect) it.next(), r16), 2));
            }
            this.a = 1;
            Object objL = hya.l(arrayList2, this);
            return objL == coroutine_suspended ? coroutine_suspended : objL;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k$b(CoroutineContext coroutineContext, e eVar, Rect rect, Bitmap bitmap, Continuation continuation) {
        super(1, continuation);
        this.b = coroutineContext;
        this.c = eVar;
        this.d = rect;
        this.e = bitmap;
    }

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Continuation continuation) {
        return ((k$b) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new k$b(this.b, this.c, this.d, this.e, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        CoroutineContext coroutineContext = this.b;
        a aVar = new a(this.c, this.d, coroutineContext, this.e, null);
        this.a = 1;
        Object objS = ki1.S(coroutineContext, aVar, this);
        return objS == coroutine_suspended ? coroutine_suspended : objS;
    }
}
