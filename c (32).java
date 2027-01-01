package io.bidmachine.rendering.internal;

import android.animation.AnimatorSet;
import android.view.View;
import android.widget.FrameLayout;
import defpackage.abc;
import defpackage.ao;
import defpackage.d33;
import defpackage.go;
import defpackage.hw6;
import defpackage.i5;
import defpackage.ki1;
import defpackage.l13;
import defpackage.ns1;
import defpackage.p53;
import defpackage.rv;
import defpackage.uq1;
import defpackage.v0c;
import defpackage.wn;
import defpackage.yi3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.coroutines.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class c {
    public final ns1 a;
    public final uq1 b;
    public final Map c;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class b extends Lambda implements Function0 {
        final /* synthetic */ Function1 a;
        final /* synthetic */ View b;
        final /* synthetic */ Function0 c;
        final /* synthetic */ Function0 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function1 function1, View view, Function0 function0, Function0 function2) {
            super(0);
            this.a = function1;
            this.b = view;
            this.c = function0;
            this.d = function2;
        }

        public final void a() {
            this.a.invoke(this.b);
            this.c.invoke();
            this.d.invoke();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class C0469c extends Lambda implements Function1 {
        final /* synthetic */ p53 a;
        final /* synthetic */ v0c b;
        final /* synthetic */ List c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0469c(p53 p53Var, v0c v0cVar, List list) {
            super(1);
            this.a = p53Var;
            this.b = v0cVar;
            this.c = list;
        }

        public final void a(View view) {
            view.getClass();
            hw6.I(this.a, this.b, view, this.c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((View) obj);
            return Unit.a;
        }
    }

    public c() {
        d dVar = d.f3246i;
        dVar.getClass();
        ns1 ns1Var = (ns1) dVar.f.getValue();
        this.a = ns1Var;
        this.b = abc.b(f.plus(rv.b(), ns1Var));
        Map mapSynchronizedMap = Collections.synchronizedMap(new WeakHashMap());
        mapSynchronizedMap.getClass();
        this.c = mapSynchronizedMap;
    }

    public static final void d(c cVar, View view, go goVar, List list, List list2, Function1 function1) {
        Map map = cVar.c;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(goVar.a.x());
        animatorSet.setDuration(d33.f(goVar.b));
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    view.getClass();
                    animatorSet.addListener(new i5(view));
                    break;
                }
            } while (((wn) it.next()).a());
        } else {
            view.getClass();
            animatorSet.addListener(new i5(view));
            break;
        }
        animatorSet.playTogether(list2);
        animatorSet.addListener(new l13(view, map));
        animatorSet.addListener(new yi3(function1, view));
        map.put(view, animatorSet);
        animatorSet.start();
    }

    public final void a(View view) {
        if (view == null) {
            return;
        }
        ki1.C(this.b, this.a, null, new e.C0472e(this, view, null), 2);
    }

    public final void b(View view, boolean z, boolean z2, ao aoVar, Function0 function0) {
        go goVar = aoVar.a;
        ArrayList arrayList = aoVar.b;
        if (!arrayList.isEmpty()) {
            ki1.C(this.b, this.a, null, new e.a(z2, arrayList, view, this, goVar, z, function0, null), 2);
        } else if (function0 != null) {
            function0.invoke();
        }
    }

    public final void c(FrameLayout frameLayout, ao aoVar, Function0 function0) {
        a(frameLayout);
        if (frameLayout == null || aoVar == null) {
            function0.invoke();
        } else {
            b(frameLayout, false, false, aoVar, new e.c(new WeakReference(frameLayout), function0));
        }
    }

    public final void e() {
        abc.m(this.b, null);
        ki1.C(abc.b(this.a), null, null, new e.d(this, null), 3);
    }

    public final void f(View view, ao aoVar, Function0 function0) {
        a(view);
        if (view == null || aoVar == null) {
            function0.invoke();
        } else {
            b(view, false, false, aoVar, function0);
        }
    }
}
