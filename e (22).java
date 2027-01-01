package io.bidmachine.rendering.internal;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.ViewParent;
import com.tapjoy.TJAdUnitConstants;
import defpackage.cd1;
import defpackage.fra;
import defpackage.go;
import defpackage.j2b;
import defpackage.kfb;
import defpackage.m55;
import defpackage.mq5;
import defpackage.wn;
import defpackage.ws1;
import defpackage.wz1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class e {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class a extends SuspendLambda implements Function2 {
        int a;
        private /* synthetic */ Object b;
        final /* synthetic */ boolean c;
        final /* synthetic */ List d;
        final /* synthetic */ View e;
        final /* synthetic */ io.bidmachine.rendering.internal.c f;
        final /* synthetic */ go g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f3256h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function0 f3257i;

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class C0471a extends Lambda implements Function1 {
            final /* synthetic */ ws1 a;
            final /* synthetic */ List b;
            final /* synthetic */ boolean c;
            final /* synthetic */ Function0 d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0471a(ws1 ws1Var, List list, boolean z, Function0 function0) {
                super(1);
                this.a = ws1Var;
                this.b = list;
                this.c = z;
                this.d = function0;
            }

            public final void a(View view) {
                if (view != null) {
                    List list = this.b;
                    boolean z = this.c;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((wn) it.next()).d(view);
                    }
                    if (!z) {
                        fra.a(new kfb(1, view));
                    }
                }
                Function0 function0 = this.d;
                if (function0 != null) {
                    try {
                        function0.invoke();
                        Unit unit = Unit.a;
                    } catch (Throwable unused) {
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((View) obj);
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, List list, View view, io.bidmachine.rendering.internal.c cVar, go goVar, boolean z2, Function0 function0, Continuation continuation) {
            super(2, continuation);
            this.c = z;
            this.d = list;
            this.e = view;
            this.f = cVar;
            this.g = goVar;
            this.f3256h = z2;
            this.f3257i = function0;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            a aVar = new a(this.c, this.d, this.e, this.f, this.g, this.f3256h, this.f3257i, continuation);
            aVar.b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ws1 ws1Var;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            try {
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    ws1 ws1Var2 = (ws1) this.b;
                    if (this.c) {
                        List list = this.d;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                if (((wn) it.next()).c()) {
                                    View view = this.e;
                                    this.b = ws1Var2;
                                    this.a = 1;
                                    if (io.bidmachine.util.e.d(view, this) != coroutine_suspended) {
                                        break;
                                    }
                                    return coroutine_suspended;
                                }
                            }
                        }
                    }
                    ws1Var = ws1Var2;
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ws1Var = (ws1) this.b;
                    kotlin.b.b(obj);
                }
                io.bidmachine.util.e.j(this.e);
                List<wn> list2 = this.d;
                View view2 = this.e;
                boolean z = this.f3256h;
                for (wn wnVar : list2) {
                    wnVar.b(view2);
                    wnVar.f(view2, z);
                }
                io.bidmachine.rendering.internal.c cVar = this.f;
                View view3 = this.e;
                go goVar = this.g;
                List list3 = this.d;
                boolean z2 = this.f3256h;
                ArrayList arrayList = new ArrayList();
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    Animator animatorE = ((wn) it2.next()).e(view3, z2);
                    if (animatorE != null) {
                        arrayList.add(animatorE);
                    }
                }
                io.bidmachine.rendering.internal.c.d(cVar, view3, goVar, list3, arrayList, new C0471a(ws1Var, this.d, this.f3256h, this.f3257i));
            } catch (Throwable unused) {
                Function0 function0 = this.f3257i;
                if (function0 != null) {
                    try {
                        function0.invoke();
                        Unit unit = Unit.a;
                    } catch (Throwable unused2) {
                    }
                }
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class b extends SuspendLambda implements Function2 {
        Object a;
        int b;
        private /* synthetic */ Object c;
        final /* synthetic */ View d;
        final /* synthetic */ io.bidmachine.rendering.internal.c e;
        final /* synthetic */ go f;
        final /* synthetic */ List g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function0 f3258h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Function1 f3259i;

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static final class a extends Lambda implements Function1 {
            final /* synthetic */ ws1 a;
            final /* synthetic */ float b;
            final /* synthetic */ float c;
            final /* synthetic */ Function0 d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ws1 ws1Var, float f, float f2, Function0 function0) {
                super(1);
                this.a = ws1Var;
                this.b = f;
                this.c = f2;
                this.d = function0;
            }

            public final void a(View view) {
                if (view != null) {
                    float f = this.b;
                    float f2 = this.c;
                    view.setTranslationX(f);
                    view.setTranslationY(f2);
                }
                Function0 function0 = this.d;
                if (function0 != null) {
                    try {
                        function0.invoke();
                        Unit unit = Unit.a;
                    } catch (Throwable unused) {
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((View) obj);
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view, io.bidmachine.rendering.internal.c cVar, go goVar, List list, Function0 function0, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.d = view;
            this.e = cVar;
            this.f = goVar;
            this.g = list;
            this.f3258h = function0;
            this.f3259i = function1;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            b bVar = new b(this.d, this.e, this.f, this.g, this.f3258h, this.f3259i, continuation);
            bVar.c = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ws1 ws1Var;
            View view;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.b;
            try {
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    ws1Var = (ws1) this.c;
                    ViewParent parent = this.d.getParent();
                    io.bidmachine.rendering.internal.view.e eVar = parent instanceof io.bidmachine.rendering.internal.view.e ? (io.bidmachine.rendering.internal.view.e) parent : null;
                    if (eVar == null) {
                        Function0 function0 = this.f3258h;
                        if (function0 != null) {
                            try {
                                function0.invoke();
                                Unit unit = Unit.a;
                            } catch (Throwable unused) {
                            }
                        }
                        return Unit.a;
                    }
                    View view2 = new View(this.d.getContext());
                    this.f3259i.invoke(view2);
                    if (!io.bidmachine.util.e.c(6, view2, null, eVar)) {
                        Function0 function1 = this.f3258h;
                        if (function1 != null) {
                            try {
                                function1.invoke();
                                Unit unit2 = Unit.a;
                            } catch (Throwable unused2) {
                            }
                        }
                        return Unit.a;
                    }
                    this.c = ws1Var;
                    this.a = view2;
                    this.b = 1;
                    if (io.bidmachine.util.e.d(view2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    view = view2;
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    view = (View) this.a;
                    ws1Var = (ws1) this.c;
                    kotlin.b.b(obj);
                }
                Rect rectF = io.bidmachine.util.e.f(view);
                io.bidmachine.util.e.h(view);
                Rect rectF2 = io.bidmachine.util.e.f(this.d);
                float translationX = this.d.getTranslationX();
                float translationY = this.d.getTranslationY();
                ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofInt(TJAdUnitConstants.String.WIDTH, rectF2.width(), rectF.width()), PropertyValuesHolder.ofInt(TJAdUnitConstants.String.HEIGHT, rectF2.height(), rectF.height()));
                valueAnimatorOfPropertyValuesHolder.addUpdateListener(new wz1(this.d));
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this.d, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, translationX, (rectF.left - rectF2.left) + translationX), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, translationY, (rectF.top - rectF2.top) + translationY));
                objectAnimatorOfPropertyValuesHolder.getClass();
                io.bidmachine.rendering.internal.c.d(this.e, this.d, this.f, this.g, cd1.i(valueAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder), new a(ws1Var, translationX, translationY, this.f3258h));
            } catch (Throwable unused3) {
                Function0 function2 = this.f3258h;
                if (function2 != null) {
                    try {
                        function2.invoke();
                        Unit unit3 = Unit.a;
                    } catch (Throwable unused4) {
                    }
                }
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class c extends Lambda implements Function0 {
        final /* synthetic */ WeakReference a;
        final /* synthetic */ Function0 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(WeakReference weakReference, Function0 function0) {
            super(0);
            this.a = weakReference;
            this.b = function0;
        }

        public final void a() {
            View view = (View) this.a.get();
            if (view != null) {
                io.bidmachine.util.e.j(view);
            }
            Function0 function0 = this.b;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class d extends SuspendLambda implements Function2 {
        int a;
        private /* synthetic */ Object b;
        final /* synthetic */ io.bidmachine.rendering.internal.c c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(io.bidmachine.rendering.internal.c cVar, Continuation continuation) {
            super(2, continuation);
            this.c = cVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((d) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            d dVar = new d(this.c, continuation);
            dVar.b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            io.bidmachine.rendering.internal.c cVar = this.c;
            try {
                synchronized (cVar.c) {
                    Iterator it = cVar.c.values().iterator();
                    while (it.hasNext()) {
                        ((Animator) it.next()).cancel();
                        Unit unit = Unit.a;
                    }
                    cVar.c.clear();
                    Unit unit2 = Unit.a;
                }
            } catch (Throwable unused) {
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class C0472e extends SuspendLambda implements Function2 {
        int a;
        private /* synthetic */ Object b;
        final /* synthetic */ io.bidmachine.rendering.internal.c c;
        final /* synthetic */ View d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0472e(io.bidmachine.rendering.internal.c cVar, View view, Continuation continuation) {
            super(2, continuation);
            this.c = cVar;
            this.d = view;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation continuation) {
            return ((C0472e) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C0472e c0472e = new C0472e(this.c, this.d, continuation);
            c0472e.b = obj;
            return c0472e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            io.bidmachine.rendering.internal.c cVar = this.c;
            try {
                Animator animator = (Animator) cVar.c.remove(this.d);
                if (animator != null) {
                    animator.end();
                    Unit unit = Unit.a;
                }
            } catch (Throwable unused) {
            }
            return Unit.a;
        }
    }

    public static final Function0 a(final Function0 function0) {
        return new Function0() { // from class: io.bidmachine.rendering.internal.p$a
            {
                super(0);
            }

            public final void a() {
                try {
                    function0.invoke();
                } catch (Throwable th) {
                    try {
                        mq5.h(th);
                        Unit unit = Unit.a;
                    } catch (Throwable unused) {
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.a;
            }
        };
    }
}
