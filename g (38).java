package androidx.fragment.app;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import defpackage.be;
import defpackage.c8;
import defpackage.cd;
import defpackage.d24;
import defpackage.d7b;
import defpackage.dd1;
import defpackage.e24;
import defpackage.e9b;
import defpackage.fb0;
import defpackage.gf7;
import defpackage.hr9;
import defpackage.im0;
import defpackage.r00;
import defpackage.r6b;
import defpackage.u81;
import defpackage.uy;
import defpackage.y14;
import defpackage.ya2;
import defpackage.za2;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends hr9 {
    public final ArrayList c;
    public final d0 d;
    public final d0 e;
    public final e24 f;
    public final Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f236h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f237i;
    public final uy j;
    public final ArrayList k;
    public final ArrayList l;
    public final uy m;
    public final uy n;
    public final boolean o;
    public final c8 p;
    public Object q;

    public g(ArrayList arrayList, d0 d0Var, d0 d0Var2, e24 e24Var, Object obj, ArrayList arrayList2, ArrayList arrayList3, uy uyVar, ArrayList arrayList4, ArrayList arrayList5, uy uyVar2, uy uyVar3, boolean z) {
        arrayList4.getClass();
        this.c = arrayList;
        this.d = d0Var;
        this.e = d0Var2;
        this.f = e24Var;
        this.g = obj;
        this.f236h = arrayList2;
        this.f237i = arrayList3;
        this.j = uyVar;
        this.k = arrayList4;
        this.l = arrayList5;
        this.m = uyVar2;
        this.n = uyVar3;
        this.o = z;
        this.p = new c8();
    }

    public static void h(View view, ArrayList arrayList) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (e9b.b(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() == 0) {
                h(childAt, arrayList);
            }
        }
    }

    @Override // defpackage.hr9
    public final boolean b() {
        Object obj;
        Object obj2;
        e24 e24Var = this.f;
        if (e24Var.l()) {
            ArrayList arrayList = this.c;
            if (arrayList.isEmpty()) {
                obj = this.g;
                if (obj != null || e24Var.m(obj)) {
                }
            } else {
                int size = arrayList.size();
                int i2 = 0;
                do {
                    if (i2 >= size) {
                        obj = this.g;
                        return obj != null ? true : true;
                    }
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    za2 za2Var = (za2) obj3;
                    if (Build.VERSION.SDK_INT < 34 || (obj2 = za2Var.b) == null) {
                        break;
                    }
                } while (e24Var.m(obj2));
            }
        }
        return false;
    }

    @Override // defpackage.hr9
    public final void c(ViewGroup viewGroup) {
        viewGroup.getClass();
        c8 c8Var = this.p;
        synchronized (c8Var) {
            try {
                if (c8Var.a) {
                    return;
                }
                c8Var.a = true;
                c8Var.b = true;
                cd cdVar = (cd) c8Var.c;
                if (cdVar != null) {
                    try {
                        Runnable runnable = (Runnable) cdVar.b;
                        Transition transition = (Transition) cdVar.c;
                        Runnable runnable2 = (Runnable) cdVar.d;
                        if (runnable == null) {
                            transition.cancel();
                            runnable2.run();
                        } else {
                            runnable.run();
                        }
                    } catch (Throwable th) {
                        synchronized (c8Var) {
                            c8Var.b = false;
                            c8Var.notifyAll();
                            throw th;
                        }
                    }
                }
                synchronized (c8Var) {
                    c8Var.b = false;
                    c8Var.notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // defpackage.hr9
    public final void d(final ViewGroup viewGroup) {
        viewGroup.getClass();
        boolean zIsLaidOut = viewGroup.isLaidOut();
        int i2 = 0;
        ArrayList arrayList = this.c;
        if (!zIsLaidOut) {
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                za2 za2Var = (za2) obj;
                d0 d0Var = za2Var.a;
                if (w.J(2)) {
                    viewGroup.toString();
                    Objects.toString(d0Var);
                }
                za2Var.a.c(this);
            }
            return;
        }
        Object obj2 = this.q;
        e24 e24Var = this.f;
        d0 d0Var2 = this.e;
        d0 d0Var3 = this.d;
        if (obj2 != null) {
            e24Var.c(obj2);
            if (w.J(2)) {
                Objects.toString(d0Var3);
                Objects.toString(d0Var2);
                return;
            }
            return;
        }
        Pair pairI = i(viewGroup, d0Var2, d0Var3);
        ArrayList arrayList2 = (ArrayList) pairI.component1();
        final Object objComponent2 = pairI.component2();
        ArrayList arrayList3 = new ArrayList(dd1.o(arrayList, 10));
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj3 = arrayList.get(i3);
            i3++;
            arrayList3.add(((za2) obj3).a);
        }
        int size3 = arrayList3.size();
        while (i2 < size3) {
            Object obj4 = arrayList3.get(i2);
            i2++;
            d0 d0Var4 = (d0) obj4;
            e24Var.u(d0Var4.c, objComponent2, this.p, new ya2(d0Var4, this, 1));
        }
        k(arrayList2, viewGroup, new Function0<Unit>() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onCommit$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m160invoke() {
                this.this$0.f.e(viewGroup, objComponent2);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m160invoke();
                return Unit.a;
            }
        });
        if (w.J(2)) {
            Objects.toString(d0Var3);
            Objects.toString(d0Var2);
        }
    }

    @Override // defpackage.hr9
    public final void e(fb0 fb0Var, ViewGroup viewGroup) {
        fb0Var.getClass();
        viewGroup.getClass();
        Object obj = this.q;
        if (obj != null) {
            this.f.r(obj, fb0Var.c);
        }
    }

    @Override // defpackage.hr9
    public final void f(final ViewGroup viewGroup) {
        Object obj;
        viewGroup.getClass();
        boolean zIsLaidOut = viewGroup.isLaidOut();
        int i2 = 0;
        ArrayList arrayList = this.c;
        if (!zIsLaidOut) {
            int size = arrayList.size();
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                d0 d0Var = ((za2) obj2).a;
                if (w.J(2)) {
                    viewGroup.toString();
                    Objects.toString(d0Var);
                }
            }
            return;
        }
        boolean zJ = j();
        d0 d0Var2 = this.e;
        d0 d0Var3 = this.d;
        if (zJ && (obj = this.g) != null && !b()) {
            Log.i("FragmentManager", "Ignoring shared elements transition " + obj + " between " + d0Var3 + " and " + d0Var2 + " as neither fragment has set a Transition. In order to run a SharedElementTransition, you must also set either an enter or exit transition on a fragment involved in the transaction. The sharedElementTransition will run after the back gesture has been committed.");
        }
        if (b() && j()) {
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            Pair pairI = i(viewGroup, d0Var2, d0Var3);
            ArrayList arrayList2 = (ArrayList) pairI.component1();
            final Object objComponent2 = pairI.component2();
            ArrayList arrayList3 = new ArrayList(dd1.o(arrayList, 10));
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj3 = arrayList.get(i3);
                i3++;
                arrayList3.add(((za2) obj3).a);
            }
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                d0 d0Var4 = (d0) obj4;
                u81 u81Var = new u81(ref$ObjectRef, 19);
                Fragment fragment = d0Var4.c;
                this.f.v(objComponent2, this.p, u81Var, new ya2(d0Var4, this, 0));
            }
            k(arrayList2, viewGroup, new Function0<Unit>() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Type inference failed for: r2v2, types: [T, androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4$2] */
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m161invoke() {
                    g gVar = this.this$0;
                    gVar.q = gVar.f.i(viewGroup, objComponent2);
                    final g gVar2 = this.this$0;
                    boolean z = gVar2.q != null;
                    Object obj5 = objComponent2;
                    final ViewGroup viewGroup2 = viewGroup;
                    if (z) {
                        ref$ObjectRef.element = new Function0<Unit>() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$TransitionEffect$onStart$4.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m162invoke() {
                                g gVar3 = gVar2;
                                e24 e24Var = gVar3.f;
                                Object obj6 = gVar3.q;
                                obj6.getClass();
                                e24Var.d(obj6, new im0(28, gVar2, viewGroup2));
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m162invoke();
                                return Unit.a;
                            }
                        };
                        if (w.J(2)) {
                            Objects.toString(this.this$0.d);
                            Objects.toString(this.this$0.e);
                            return;
                        }
                        return;
                    }
                    throw new IllegalStateException(("Unable to start transition " + obj5 + " for container " + viewGroup2 + '.').toString());
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m161invoke();
                    return Unit.a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00bf  */
    public final Pair i(ViewGroup viewGroup, d0 d0Var, d0 d0Var2) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Object obj;
        e24 e24Var;
        d0Var = d0Var;
        View view = new View(viewGroup.getContext());
        Rect rect = new Rect();
        ArrayList arrayList3 = this.c;
        int size = arrayList3.size();
        View view2 = null;
        boolean z = false;
        int i2 = 0;
        while (true) {
            arrayList = this.f237i;
            arrayList2 = this.f236h;
            obj = this.g;
            e24Var = this.f;
            if (i2 >= size) {
                break;
            }
            Object obj2 = arrayList3.get(i2);
            i2++;
            if (!((za2) obj2).g() || d0Var2 == null || d0Var == null || this.j.isEmpty() || obj == null) {
                size = size;
                z = z;
            } else {
                Fragment fragment = d0Var.c;
                int i3 = size;
                Fragment fragment2 = d0Var2.c;
                d24 d24Var = y14.a;
                fragment.getClass();
                fragment2.getClass();
                if (this.o) {
                    fragment2.getEnterTransitionCallback();
                } else {
                    fragment.getEnterTransitionCallback();
                }
                gf7.a(viewGroup, new be(d0Var, 19, d0Var2, this));
                uy uyVar = this.m;
                arrayList2.addAll(uyVar.values());
                ArrayList arrayList4 = this.l;
                boolean z2 = z;
                if (!arrayList4.isEmpty()) {
                    Object obj3 = arrayList4.get(0);
                    obj3.getClass();
                    View view3 = (View) uyVar.get((String) obj3);
                    e24Var.s(view3, obj);
                    view2 = view3;
                }
                uy uyVar2 = this.n;
                arrayList.addAll(uyVar2.values());
                ArrayList arrayList5 = this.k;
                if (arrayList5.isEmpty()) {
                    z = z2;
                } else {
                    Object obj4 = arrayList5.get(0);
                    obj4.getClass();
                    View view4 = (View) uyVar2.get((String) obj4);
                    if (view4 != null) {
                        gf7.a(viewGroup, new im0(e24Var, view4, rect));
                        z = true;
                    } else {
                        z = z2;
                    }
                }
                e24Var.w(obj, view, arrayList2);
                Object obj5 = this.g;
                e24Var.q(obj5, null, null, obj5, arrayList);
                size = i3;
            }
        }
        boolean z3 = z;
        ArrayList arrayList6 = arrayList;
        ArrayList arrayList7 = new ArrayList();
        int size2 = arrayList3.size();
        Object objO = null;
        Object objO2 = null;
        int i4 = 0;
        while (i4 < size2) {
            Object obj6 = arrayList3.get(i4);
            i4++;
            arrayList3 = arrayList3;
            za2 za2Var = (za2) obj6;
            arrayList6 = arrayList6;
            d0 d0Var3 = za2Var.a;
            size2 = size2;
            Object objH = e24Var.h(za2Var.b);
            if (objH != null) {
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = arrayList2;
                Fragment fragment3 = d0Var3.c;
                Object obj7 = obj;
                View view5 = fragment3.mView;
                view5.getClass();
                h(view5, arrayList8);
                if (obj7 != null && (d0Var3 == d0Var2 || d0Var3 == d0Var)) {
                    if (d0Var3 == d0Var2) {
                        arrayList8.removeAll(CollectionsKt.t0(arrayList9));
                    } else {
                        arrayList8.removeAll(CollectionsKt.t0(arrayList6));
                    }
                }
                if (arrayList8.isEmpty()) {
                    e24Var.a(view, objH);
                } else {
                    e24Var.b(objH, arrayList8);
                    e24Var.q(objH, objH, arrayList8, null, null);
                    if (d0Var3.a == SpecialEffectsController$Operation$State.GONE) {
                        d0Var3.f235i = false;
                        ArrayList arrayList10 = new ArrayList(arrayList8);
                        arrayList10.remove(fragment3.mView);
                        e24Var.p(objH, fragment3.mView, arrayList10);
                        gf7.a(viewGroup, new u81(arrayList8, 20));
                    }
                }
                if (d0Var3.a == SpecialEffectsController$Operation$State.VISIBLE) {
                    arrayList7.addAll(arrayList8);
                    if (z3) {
                        e24Var.t(objH, rect);
                    }
                    if (w.J(2)) {
                        objH.toString();
                        int size3 = arrayList8.size();
                        int i5 = 0;
                        while (i5 < size3) {
                            Object obj8 = arrayList8.get(i5);
                            i5++;
                            obj8.getClass();
                            Objects.toString((View) obj8);
                        }
                    }
                } else {
                    e24Var.s(view2, objH);
                    if (w.J(2)) {
                        objH.toString();
                        int size4 = arrayList8.size();
                        int i6 = 0;
                        while (i6 < size4) {
                            Object obj9 = arrayList8.get(i6);
                            i6++;
                            obj9.getClass();
                            Objects.toString((View) obj9);
                        }
                    }
                }
                if (za2Var.c) {
                    objO = e24Var.o(objO, objH);
                } else {
                    objO2 = e24Var.o(objO2, objH);
                }
                i4 = i4;
                arrayList2 = arrayList9;
                obj = obj7;
            }
        }
        Object objN = e24Var.n(objO, objO2, obj);
        if (w.J(2)) {
            Objects.toString(objN);
        }
        return new Pair(arrayList7, objN);
    }

    public final boolean j() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return true;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (!((za2) obj).a.c.mTransitioning) {
                return false;
            }
        }
        return true;
    }

    public final void k(ArrayList arrayList, ViewGroup viewGroup, Function0 function0) {
        y14.b(4, arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f237i;
        int size = arrayList3.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = (View) arrayList3.get(i2);
            WeakHashMap weakHashMap = d7b.a;
            arrayList2.add(r6b.k(view));
            r6b.v(view, null);
        }
        boolean zJ = w.J(2);
        ArrayList arrayList4 = this.f236h;
        if (zJ) {
            int size2 = arrayList4.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList4.get(i3);
                i3++;
                obj.getClass();
                View view2 = (View) obj;
                Objects.toString(view2);
                WeakHashMap weakHashMap2 = d7b.a;
                r6b.k(view2);
            }
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                obj2.getClass();
                View view3 = (View) obj2;
                Objects.toString(view3);
                WeakHashMap weakHashMap3 = d7b.a;
                r6b.k(view3);
            }
        }
        function0.invoke();
        int size4 = arrayList3.size();
        ArrayList arrayList5 = new ArrayList();
        for (int i5 = 0; i5 < size4; i5++) {
            View view4 = (View) arrayList4.get(i5);
            WeakHashMap weakHashMap4 = d7b.a;
            String strK = r6b.k(view4);
            arrayList5.add(strK);
            if (strK != null) {
                r6b.v(view4, null);
                String str = (String) this.j.get(strK);
                for (int i6 = 0; i6 < size4; i6++) {
                    if (str.equals(arrayList2.get(i6))) {
                        r6b.v((View) arrayList3.get(i6), strK);
                        break;
                    }
                }
            }
        }
        gf7.a(viewGroup, new r00(size4, arrayList3, arrayList2, arrayList4, arrayList5));
        y14.b(0, arrayList);
        this.f.x(this.g, arrayList4, arrayList3);
    }
}
