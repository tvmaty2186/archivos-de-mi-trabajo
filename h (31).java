package androidx.fragment.app;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.newleaf.app.android.victor.R;
import defpackage.d7b;
import defpackage.e24;
import defpackage.hd1;
import defpackage.hr9;
import defpackage.ir9;
import defpackage.j72;
import defpackage.r6b;
import defpackage.ta2;
import defpackage.uy;
import defpackage.vy3;
import defpackage.y14;
import defpackage.yz0;
import defpackage.za2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    public final ViewGroup a;
    public final ArrayList b;
    public final ArrayList c;
    public boolean d;
    public boolean e;

    public h(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.a = viewGroup;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public static void f(uy uyVar, View view) {
        WeakHashMap weakHashMap = d7b.a;
        String strK = r6b.k(view);
        if (strK != null) {
            uyVar.put(strK, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt.getVisibility() == 0) {
                    f(uyVar, childAt);
                }
            }
        }
    }

    public static final h j(ViewGroup viewGroup, w wVar) {
        viewGroup.getClass();
        wVar.getClass();
        wVar.I().getClass();
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof h) {
            return (h) tag;
        }
        h hVar = new h(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, hVar);
        return hVar;
    }

    public final void a(d0 d0Var) {
        d0Var.getClass();
        if (d0Var.f235i) {
            SpecialEffectsController$Operation$State specialEffectsController$Operation$State = d0Var.a;
            View viewRequireView = d0Var.c.requireView();
            viewRequireView.getClass();
            specialEffectsController$Operation$State.applyState(viewRequireView, this.a);
            d0Var.f235i = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x037a A[LOOP:17: B:104:0x0378->B:105:0x037a, LOOP_END] */
    public final void b(ArrayList arrayList, boolean z) {
        Object obj;
        Object objPrevious;
        Object obj2;
        g gVar;
        ArrayList arrayList2;
        int size;
        int i2;
        ArrayList arrayList3;
        Pair pair;
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                obj = null;
                break;
            }
            obj = arrayList.get(i3);
            i3++;
            d0 d0Var = (d0) obj;
            ir9 ir9Var = SpecialEffectsController$Operation$State.Companion;
            View view = d0Var.c.mView;
            view.getClass();
            ir9Var.getClass();
            SpecialEffectsController$Operation$State specialEffectsController$Operation$StateA = ir9.a(view);
            SpecialEffectsController$Operation$State specialEffectsController$Operation$State = SpecialEffectsController$Operation$State.VISIBLE;
            if (specialEffectsController$Operation$StateA == specialEffectsController$Operation$State && d0Var.a != specialEffectsController$Operation$State) {
                break;
            }
        }
        d0 d0Var2 = (d0) obj;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            d0 d0Var3 = (d0) objPrevious;
            ir9 ir9Var2 = SpecialEffectsController$Operation$State.Companion;
            View view2 = d0Var3.c.mView;
            view2.getClass();
            ir9Var2.getClass();
            SpecialEffectsController$Operation$State specialEffectsController$Operation$StateA2 = ir9.a(view2);
            SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = SpecialEffectsController$Operation$State.VISIBLE;
            if (specialEffectsController$Operation$StateA2 != specialEffectsController$Operation$State2 && d0Var3.a == specialEffectsController$Operation$State2) {
                break;
            }
        }
        d0 d0Var4 = (d0) objPrevious;
        if (w.J(2)) {
            Objects.toString(d0Var2);
            Objects.toString(d0Var4);
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        Fragment fragment = ((d0) CollectionsKt.V(arrayList)).c;
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList.get(i4);
            i4++;
            vy3 vy3Var = ((d0) obj3).c.mAnimationInfo;
            vy3 vy3Var2 = fragment.mAnimationInfo;
            vy3Var.b = vy3Var2.b;
            vy3Var.c = vy3Var2.c;
            vy3Var.d = vy3Var2.d;
            vy3Var.e = vy3Var2.e;
        }
        int size4 = arrayList.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj4 = arrayList.get(i5);
            i5++;
            d0 d0Var5 = (d0) obj4;
            arrayList4.add(new d(d0Var5, z));
            arrayList5.add(new za2(d0Var5, z, !z ? d0Var5 != d0Var4 : d0Var5 != d0Var2));
            d0Var5.d.add(new ta2(this, d0Var5, 0));
        }
        ArrayList arrayList6 = new ArrayList();
        int size5 = arrayList5.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj5 = arrayList5.get(i6);
            i6++;
            if (!((za2) obj5).b()) {
                arrayList6.add(obj5);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        int size6 = arrayList6.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj6 = arrayList6.get(i7);
            i7++;
            if (((za2) obj6).c() != null) {
                arrayList7.add(obj6);
            }
        }
        int size7 = arrayList7.size();
        int i8 = 0;
        e24 e24Var = null;
        while (i8 < size7) {
            Object obj7 = arrayList7.get(i8);
            i8++;
            za2 za2Var = (za2) obj7;
            e24 e24VarC = za2Var.c();
            if (e24Var != null && e24VarC != e24Var) {
                StringBuilder sb = new StringBuilder("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
                sb.append(za2Var.a().c);
                Object objF = za2Var.f();
                sb.append(" returned Transition ");
                sb.append(objF);
                sb.append(" which uses a different Transition type than other Fragments.");
                throw new IllegalArgumentException(sb.toString().toString());
            }
            e24Var = e24VarC;
        }
        if (e24Var == null) {
            arrayList2 = arrayList4;
        } else {
            ArrayList arrayList8 = new ArrayList();
            ArrayList arrayList9 = new ArrayList();
            uy uyVar = new uy(0);
            ArrayList<String> arrayList10 = new ArrayList<>();
            ArrayList<String> arrayList11 = new ArrayList<>();
            uy uyVar2 = new uy(0);
            uy uyVar3 = new uy(0);
            int size8 = arrayList7.size();
            int i9 = 0;
            loop10: while (true) {
                obj2 = null;
                while (true) {
                    if (i9 >= size8) {
                        break loop10;
                    }
                    Object obj8 = arrayList7.get(i9);
                    int i10 = i9 + 1;
                    za2 za2Var2 = (za2) obj8;
                    if (!za2Var2.g() || d0Var2 == null) {
                        arrayList3 = arrayList8;
                        arrayList8 = arrayList3;
                        arrayList4 = arrayList4;
                        i9 = i10;
                        e24Var = e24Var;
                        arrayList9 = arrayList9;
                    } else {
                        arrayList3 = arrayList8;
                        Fragment fragment2 = d0Var2.c;
                        if (d0Var4 != null) {
                            Fragment fragment3 = d0Var4.c;
                            Object objY = e24Var.y(e24Var.h(za2Var2.e()));
                            ArrayList arrayList12 = arrayList4;
                            ArrayList<String> sharedElementSourceNames = fragment3.getSharedElementSourceNames();
                            sharedElementSourceNames.getClass();
                            ArrayList<String> sharedElementSourceNames2 = fragment2.getSharedElementSourceNames();
                            sharedElementSourceNames2.getClass();
                            e24 e24Var2 = e24Var;
                            ArrayList<String> sharedElementTargetNames = fragment2.getSharedElementTargetNames();
                            sharedElementTargetNames.getClass();
                            ArrayList arrayList13 = arrayList9;
                            int size9 = sharedElementTargetNames.size();
                            int i11 = 0;
                            while (i11 < size9) {
                                int i12 = size9;
                                int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i11));
                                ArrayList<String> arrayList14 = sharedElementTargetNames;
                                if (iIndexOf != -1) {
                                    sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i11));
                                }
                                i11++;
                                size9 = i12;
                                sharedElementTargetNames = arrayList14;
                            }
                            ArrayList<String> sharedElementTargetNames2 = fragment3.getSharedElementTargetNames();
                            sharedElementTargetNames2.getClass();
                            if (z) {
                                fragment2.getEnterTransitionCallback();
                                fragment3.getExitTransitionCallback();
                                pair = new Pair(null, null);
                            } else {
                                fragment2.getExitTransitionCallback();
                                fragment3.getEnterTransitionCallback();
                                pair = new Pair(null, null);
                            }
                            yz0.o(pair.component1());
                            yz0.o(pair.component2());
                            int i13 = 0;
                            for (int size10 = sharedElementSourceNames.size(); i13 < size10; size10 = size10) {
                                String str = sharedElementSourceNames.get(i13);
                                str.getClass();
                                String str2 = str;
                                String str3 = sharedElementTargetNames2.get(i13);
                                str3.getClass();
                                uyVar.put(str2, str3);
                                i13++;
                            }
                            if (w.J(2)) {
                                int size11 = sharedElementTargetNames2.size();
                                for (int i14 = 0; i14 < size11; i14++) {
                                    sharedElementTargetNames2.get(i14);
                                }
                                int size12 = sharedElementSourceNames.size();
                                for (int i15 = 0; i15 < size12; i15++) {
                                    sharedElementSourceNames.get(i15);
                                }
                            }
                            View view3 = fragment2.mView;
                            view3.getClass();
                            f(uyVar2, view3);
                            uyVar2.n(sharedElementSourceNames);
                            uyVar.n(uyVar2.keySet());
                            View view4 = fragment3.mView;
                            view4.getClass();
                            f(uyVar3, view4);
                            uyVar3.n(sharedElementTargetNames2);
                            uyVar3.n(uyVar.values());
                            y14.a(uyVar, uyVar3);
                            final Set setKeySet = uyVar.keySet();
                            hd1.u(uyVar2.entrySet(), new Function1<Map.Entry<String, View>, Boolean>() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$retainMatchingViews$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                @NotNull
                                public final Boolean invoke(@NotNull Map.Entry<String, View> entry) {
                                    entry.getClass();
                                    Collection<String> collection = setKeySet;
                                    View value = entry.getValue();
                                    WeakHashMap weakHashMap = d7b.a;
                                    return Boolean.valueOf(CollectionsKt.H(collection, r6b.k(value)));
                                }
                            }, false);
                            final Collection collectionValues = uyVar.values();
                            hd1.u(uyVar3.entrySet(), new Function1<Map.Entry<String, View>, Boolean>() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$retainMatchingViews$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                @NotNull
                                public final Boolean invoke(@NotNull Map.Entry<String, View> entry) {
                                    entry.getClass();
                                    Collection<String> collection = collectionValues;
                                    View value = entry.getValue();
                                    WeakHashMap weakHashMap = d7b.a;
                                    return Boolean.valueOf(CollectionsKt.H(collection, r6b.k(value)));
                                }
                            }, false);
                            if (uyVar.isEmpty()) {
                                Log.i("FragmentManager", "Ignoring shared elements transition " + objY + " between " + d0Var2 + " and " + d0Var4 + " as there are no matching elements in both the entering and exiting fragment. In order to run a SharedElementTransition, both fragments involved must have the element.");
                                arrayList3.clear();
                                arrayList13.clear();
                                arrayList8 = arrayList3;
                                arrayList11 = sharedElementSourceNames;
                                arrayList10 = sharedElementTargetNames2;
                                arrayList4 = arrayList12;
                                i9 = i10;
                                e24Var = e24Var2;
                                arrayList9 = arrayList13;
                            } else {
                                arrayList8 = arrayList3;
                                arrayList10 = sharedElementTargetNames2;
                                obj2 = objY;
                                i9 = i10;
                                e24Var = e24Var2;
                                arrayList9 = arrayList13;
                                arrayList11 = sharedElementSourceNames;
                                arrayList4 = arrayList12;
                            }
                        } else {
                            arrayList8 = arrayList3;
                            arrayList4 = arrayList4;
                            i9 = i10;
                            e24Var = e24Var;
                            arrayList9 = arrayList9;
                        }
                    }
                }
            }
            ArrayList arrayList15 = arrayList8;
            ArrayList arrayList16 = arrayList4;
            e24 e24Var3 = e24Var;
            ArrayList arrayList17 = arrayList9;
            if (obj2 != null) {
                arrayList2 = arrayList16;
                gVar = new g(arrayList7, d0Var2, d0Var4, e24Var3, obj2, arrayList15, arrayList17, uyVar, arrayList10, arrayList11, uyVar2, uyVar3, z);
                size = arrayList7.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj9 = arrayList7.get(i2);
                    i2++;
                    ((za2) obj9).a().j.add(gVar);
                }
            } else {
                if (!arrayList7.isEmpty()) {
                    int size13 = arrayList7.size();
                    int i16 = 0;
                    while (true) {
                        if (i16 < size13) {
                            Object obj10 = arrayList7.get(i16);
                            i16++;
                            if (((za2) obj10).f() != null) {
                                arrayList2 = arrayList16;
                                gVar = new g(arrayList7, d0Var2, d0Var4, e24Var3, obj2, arrayList15, arrayList17, uyVar, arrayList10, arrayList11, uyVar2, uyVar3, z);
                                size = arrayList7.size();
                                i2 = 0;
                                while (i2 < size) {
                                    Object obj11 = arrayList7.get(i2);
                                    i2++;
                                    ((za2) obj11).a().j.add(gVar);
                                }
                            }
                        }
                    }
                }
                arrayList2 = arrayList16;
            }
        }
        ArrayList arrayList18 = new ArrayList();
        ArrayList arrayList19 = new ArrayList();
        int size14 = arrayList2.size();
        int i17 = 0;
        while (i17 < size14) {
            Object obj12 = arrayList2.get(i17);
            i17++;
            hd1.s(((d) obj12).a().k, arrayList19);
        }
        boolean zIsEmpty = arrayList19.isEmpty();
        int size15 = arrayList2.size();
        boolean z2 = false;
        int i18 = 0;
        while (i18 < size15) {
            Object obj13 = arrayList2.get(i18);
            i18++;
            d dVar = (d) obj13;
            Context context = this.a.getContext();
            d0 d0VarA = dVar.a();
            context.getClass();
            j72 j72VarC = dVar.c(context);
            if (j72VarC != null) {
                if (((AnimatorSet) j72VarC.c) == null) {
                    arrayList18.add(dVar);
                } else {
                    Fragment fragment4 = d0VarA.c;
                    if (d0VarA.k.isEmpty()) {
                        if (d0VarA.a == SpecialEffectsController$Operation$State.GONE) {
                            d0VarA.f235i = false;
                        }
                        d0VarA.j.add(new e(dVar));
                        z2 = true;
                    } else if (w.J(2)) {
                        Objects.toString(fragment4);
                    }
                }
            }
        }
        int size16 = arrayList18.size();
        int i19 = 0;
        while (i19 < size16) {
            Object obj14 = arrayList18.get(i19);
            i19++;
            d dVar2 = (d) obj14;
            d0 d0VarA2 = dVar2.a();
            Fragment fragment5 = d0VarA2.c;
            if (zIsEmpty) {
                if (!z2) {
                    d0VarA2.j.add(new c(dVar2));
                } else if (w.J(2)) {
                    Objects.toString(fragment5);
                }
            } else if (w.J(2)) {
                Objects.toString(fragment5);
            }
        }
    }

    public final void c(List list) {
        list.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            hd1.s(((d0) it.next()).k, arrayList);
        }
        List listQ0 = CollectionsKt.q0(CollectionsKt.t0(arrayList));
        int size = listQ0.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((hr9) listQ0.get(i2)).d(this.a);
        }
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            a((d0) list.get(i3));
        }
        List listQ1 = CollectionsKt.q0(list2);
        int size3 = listQ1.size();
        for (int i4 = 0; i4 < size3; i4++) {
            d0 d0Var = (d0) listQ1.get(i4);
            if (d0Var.k.isEmpty()) {
                d0Var.b();
            }
        }
    }

    public final void d(SpecialEffectsController$Operation$State specialEffectsController$Operation$State, SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact, y yVar) {
        synchronized (this.b) {
            try {
                Fragment fragment = yVar.c;
                fragment.getClass();
                d0 d0VarG = g(fragment);
                if (d0VarG == null) {
                    Fragment fragment2 = yVar.c;
                    d0VarG = fragment2.mTransitioning ? h(fragment2) : null;
                }
                if (d0VarG != null) {
                    d0VarG.d(specialEffectsController$Operation$State, specialEffectsController$Operation$LifecycleImpact);
                    return;
                }
                final d0 d0Var = new d0(specialEffectsController$Operation$State, specialEffectsController$Operation$LifecycleImpact, yVar);
                this.b.add(d0Var);
                d0Var.d.add(new Runnable() { // from class: androidx.fragment.app.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        h hVar = this.a;
                        ArrayList arrayList = hVar.b;
                        d0 d0Var2 = d0Var;
                        if (arrayList.contains(d0Var2)) {
                            SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = d0Var2.a;
                            View view = d0Var2.c.mView;
                            view.getClass();
                            specialEffectsController$Operation$State2.applyState(view, hVar.a);
                        }
                    }
                });
                d0Var.d.add(new ta2(this, d0Var, 1));
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0133  */
    public final void e() {
        boolean z;
        boolean z2;
        if (this.e) {
            return;
        }
        int i2 = 0;
        if (!this.a.isAttachedToWindow()) {
            i();
            this.d = false;
            return;
        }
        synchronized (this.b) {
            try {
                boolean zIsEmpty = this.b.isEmpty();
                ArrayList arrayList = this.c;
                if (zIsEmpty) {
                    ArrayList arrayListR0 = CollectionsKt.r0(arrayList);
                    this.c.clear();
                    int size = arrayListR0.size();
                    while (i2 < size) {
                        Object obj = arrayListR0.get(i2);
                        i2++;
                        d0 d0Var = (d0) obj;
                        if (w.J(2)) {
                            Objects.toString(d0Var);
                        }
                        ViewGroup viewGroup = this.a;
                        d0Var.getClass();
                        viewGroup.getClass();
                        if (!d0Var.e) {
                            d0Var.a(viewGroup);
                        }
                        if (!d0Var.f) {
                            this.c.add(d0Var);
                        }
                    }
                } else {
                    ArrayList arrayListR1 = CollectionsKt.r0(arrayList);
                    this.c.clear();
                    int size2 = arrayListR1.size();
                    int i3 = 0;
                    while (true) {
                        z = true;
                        if (i3 >= size2) {
                            break;
                        }
                        Object obj2 = arrayListR1.get(i3);
                        i3++;
                        d0 d0Var2 = (d0) obj2;
                        if (w.J(2)) {
                            Objects.toString(d0Var2);
                        }
                        ViewGroup viewGroup2 = this.a;
                        boolean z3 = d0Var2.c.mTransitioning;
                        viewGroup2.getClass();
                        if (!d0Var2.e) {
                            if (z3) {
                                d0Var2.g = true;
                            }
                            d0Var2.a(viewGroup2);
                        }
                        if (!d0Var2.f) {
                            this.c.add(d0Var2);
                        }
                    }
                    m();
                    ArrayList arrayListR2 = CollectionsKt.r0(this.b);
                    if (arrayListR2.isEmpty()) {
                        return;
                    }
                    this.b.clear();
                    this.c.addAll(arrayListR2);
                    b(arrayListR2, this.d);
                    Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                    ref$BooleanRef.element = true;
                    int size3 = arrayListR2.size();
                    int i4 = 0;
                    boolean z4 = true;
                    while (i4 < size3) {
                        Object obj3 = arrayListR2.get(i4);
                        i4++;
                        d0 d0Var3 = (d0) obj3;
                        if (d0Var3.k.isEmpty()) {
                            z2 = false;
                        } else {
                            ArrayList arrayList2 = d0Var3.k;
                            if (arrayList2 == null || !arrayList2.isEmpty()) {
                                int size4 = arrayList2.size();
                                int i5 = 0;
                                while (true) {
                                    if (i5 < size4) {
                                        Object obj4 = arrayList2.get(i5);
                                        i5++;
                                        if (!((hr9) obj4).b()) {
                                            z2 = false;
                                        }
                                    }
                                }
                            }
                            z2 = true;
                        }
                        ref$BooleanRef.element = z2;
                        if (!d0Var3.c.mTransitioning) {
                            z4 = false;
                        }
                    }
                    if (ref$BooleanRef.element) {
                        ArrayList arrayList3 = new ArrayList();
                        int size5 = arrayListR2.size();
                        int i6 = 0;
                        while (i6 < size5) {
                            Object obj5 = arrayListR2.get(i6);
                            i6++;
                            hd1.s(((d0) obj5).k, arrayList3);
                        }
                        if (arrayList3.isEmpty()) {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    ref$BooleanRef.element = z;
                    if (!z4) {
                        l(arrayListR2);
                        c(arrayListR2);
                    } else if (z) {
                        l(arrayListR2);
                        int size6 = arrayListR2.size();
                        for (int i7 = 0; i7 < size6; i7++) {
                            a((d0) arrayListR2.get(i7));
                        }
                    }
                    this.d = false;
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final d0 g(Fragment fragment) {
        Object obj;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            obj = arrayList.get(i2);
            i2++;
            d0 d0Var = (d0) obj;
            if (Intrinsics.b(d0Var.c, fragment) && !d0Var.e) {
                return (d0) obj;
            }
        }
        obj = null;
        return (d0) obj;
    }

    public final d0 h(Fragment fragment) {
        Object obj;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            obj = arrayList.get(i2);
            i2++;
            d0 d0Var = (d0) obj;
            if (Intrinsics.b(d0Var.c, fragment) && !d0Var.e) {
                return (d0) obj;
            }
        }
        obj = null;
        return (d0) obj;
    }

    public final void i() {
        boolean zIsAttachedToWindow = this.a.isAttachedToWindow();
        synchronized (this.b) {
            try {
                m();
                l(this.b);
                ArrayList arrayListR0 = CollectionsKt.r0(this.c);
                int size = arrayListR0.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayListR0.get(i3);
                    i3++;
                    d0 d0Var = (d0) obj;
                    if (w.J(2)) {
                        if (!zIsAttachedToWindow) {
                            Objects.toString(this.a);
                        }
                        Objects.toString(d0Var);
                    }
                    d0Var.a(this.a);
                }
                ArrayList arrayListR1 = CollectionsKt.r0(this.b);
                int size2 = arrayListR1.size();
                while (i2 < size2) {
                    Object obj2 = arrayListR1.get(i2);
                    i2++;
                    d0 d0Var2 = (d0) obj2;
                    if (w.J(2)) {
                        if (!zIsAttachedToWindow) {
                            Objects.toString(this.a);
                        }
                        Objects.toString(d0Var2);
                    }
                    d0Var2.a(this.a);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k() {
        Object objPrevious;
        synchronized (this.b) {
            try {
                m();
                ArrayList arrayList = this.b;
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    d0 d0Var = (d0) objPrevious;
                    ir9 ir9Var = SpecialEffectsController$Operation$State.Companion;
                    View view = d0Var.c.mView;
                    view.getClass();
                    ir9Var.getClass();
                    SpecialEffectsController$Operation$State specialEffectsController$Operation$StateA = ir9.a(view);
                    SpecialEffectsController$Operation$State specialEffectsController$Operation$State = d0Var.a;
                    SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = SpecialEffectsController$Operation$State.VISIBLE;
                    if (specialEffectsController$Operation$State == specialEffectsController$Operation$State2 && specialEffectsController$Operation$StateA != specialEffectsController$Operation$State2) {
                        break;
                    }
                }
                d0 d0Var2 = (d0) objPrevious;
                Fragment fragment = d0Var2 != null ? d0Var2.c : null;
                this.e = fragment != null ? fragment.isPostponed() : false;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l(List list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            d0 d0Var = (d0) list.get(i2);
            y yVar = d0Var.l;
            if (!d0Var.f234h) {
                d0Var.f234h = true;
                SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact = d0Var.b;
                if (specialEffectsController$Operation$LifecycleImpact == SpecialEffectsController$Operation$LifecycleImpact.ADDING) {
                    Fragment fragment = yVar.c;
                    fragment.getClass();
                    View viewFindFocus = fragment.mView.findFocus();
                    if (viewFindFocus != null) {
                        fragment.setFocusedView(viewFindFocus);
                        if (w.J(2)) {
                            viewFindFocus.toString();
                            fragment.toString();
                        }
                    }
                    View viewRequireView = d0Var.c.requireView();
                    viewRequireView.getClass();
                    if (viewRequireView.getParent() == null) {
                        yVar.a();
                        viewRequireView.setAlpha(0.0f);
                    }
                    if (viewRequireView.getAlpha() == 0.0f && viewRequireView.getVisibility() == 0) {
                        viewRequireView.setVisibility(4);
                    }
                    viewRequireView.setAlpha(fragment.getPostOnViewCreatedAlpha());
                } else if (specialEffectsController$Operation$LifecycleImpact == SpecialEffectsController$Operation$LifecycleImpact.REMOVING) {
                    Fragment fragment2 = yVar.c;
                    fragment2.getClass();
                    View viewRequireView2 = fragment2.requireView();
                    viewRequireView2.getClass();
                    if (w.J(2)) {
                        Objects.toString(viewRequireView2.findFocus());
                        viewRequireView2.toString();
                        fragment2.toString();
                    }
                    viewRequireView2.clearFocus();
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hd1.s(((d0) it.next()).k, arrayList);
        }
        List listQ0 = CollectionsKt.q0(CollectionsKt.t0(arrayList));
        int size2 = listQ0.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((hr9) listQ0.get(i3)).g(this.a);
        }
    }

    public final void m() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            d0 d0Var = (d0) obj;
            if (d0Var.b == SpecialEffectsController$Operation$LifecycleImpact.ADDING) {
                View viewRequireView = d0Var.c.requireView();
                viewRequireView.getClass();
                ir9 ir9Var = SpecialEffectsController$Operation$State.Companion;
                int visibility = viewRequireView.getVisibility();
                ir9Var.getClass();
                d0Var.d(ir9.b(visibility), SpecialEffectsController$Operation$LifecycleImpact.NONE);
            }
        }
    }
}
