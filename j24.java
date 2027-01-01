package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.Fragment;
import androidx.transition.Transition;
import androidx.transition.TransitionSet;
import com.newleaf.app.android.victor.R;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class j24 extends e24 {
    @Override // defpackage.e24
    public final void a(View view, Object obj) {
        ((Transition) obj).b(view);
    }

    @Override // defpackage.e24
    public final void b(Object obj, ArrayList arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i2 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int size = transitionSet.F.size();
            while (i2 < size) {
                b(transitionSet.O(i2), arrayList);
                i2++;
            }
            return;
        }
        if (e24.k(transition.e) && e24.k(transition.f)) {
            int size2 = arrayList.size();
            while (i2 < size2) {
                transition.b((View) arrayList.get(i2));
                i2++;
            }
        }
    }

    @Override // defpackage.e24
    public final void c(Object obj) {
        ija ijaVar = (ija) obj;
        ijaVar.h();
        ijaVar.d.a(ijaVar.g.y + 1);
    }

    @Override // defpackage.e24
    public final void d(Object obj, im0 im0Var) {
        ija ijaVar = (ija) obj;
        ijaVar.f = im0Var;
        ijaVar.h();
        ijaVar.d.a(0.0f);
    }

    @Override // defpackage.e24
    public final void e(ViewGroup viewGroup, Object obj) {
        rja.a(viewGroup, (Transition) obj);
    }

    @Override // defpackage.e24
    public final boolean g(Object obj) {
        return obj instanceof Transition;
    }

    @Override // defpackage.e24
    public final Object h(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // defpackage.e24
    public final Object i(ViewGroup viewGroup, Object obj) {
        Transition transition = (Transition) obj;
        ArrayList arrayList = rja.c;
        if (!arrayList.contains(viewGroup) && viewGroup.isLaidOut() && Build.VERSION.SDK_INT >= 34) {
            if (transition.t()) {
                arrayList.add(viewGroup);
                Transition transitionClone = transition.clone();
                TransitionSet transitionSet = new TransitionSet();
                transitionSet.N(transitionClone);
                rja.c(viewGroup, transitionSet);
                viewGroup.setTag(R.id.transition_current_scene, null);
                qja qjaVar = new qja();
                qjaVar.a = transitionSet;
                qjaVar.b = viewGroup;
                viewGroup.addOnAttachStateChangeListener(qjaVar);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(qjaVar);
                viewGroup.invalidate();
                ija ijaVar = new ija(transitionSet);
                transitionSet.z = ijaVar;
                transitionSet.a(ijaVar);
                return transitionSet.z;
            }
            zg0.p("The Transition must support seeking.");
        }
        return null;
    }

    @Override // defpackage.e24
    public final boolean l() {
        return true;
    }

    @Override // defpackage.e24
    public final boolean m(Object obj) {
        boolean zT = ((Transition) obj).t();
        if (!zT) {
            Objects.toString(obj);
        }
        return zT;
    }

    @Override // defpackage.e24
    public final Object n(Object obj, Object obj2, Object obj3) {
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        Transition transition3 = (Transition) obj3;
        if (transition != null && transition2 != null) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.N(transition);
            transitionSet.N(transition2);
            transitionSet.R(1);
            transition = transitionSet;
        } else if (transition == null) {
            transition = transition2 != null ? transition2 : null;
        }
        if (transition3 == null) {
            return transition;
        }
        TransitionSet transitionSet2 = new TransitionSet();
        if (transition != null) {
            transitionSet2.N(transition);
        }
        transitionSet2.N(transition3);
        return transitionSet2;
    }

    @Override // defpackage.e24
    public final Object o(Object obj, Object obj2) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.N((Transition) obj);
        }
        transitionSet.N((Transition) obj2);
        return transitionSet;
    }

    @Override // defpackage.e24
    public final void p(Object obj, View view, ArrayList arrayList) {
        ((Transition) obj).a(new g24(view, arrayList));
    }

    @Override // defpackage.e24
    public final void q(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((Transition) obj).a(new h24(this, obj2, arrayList, obj3, arrayList2));
    }

    @Override // defpackage.e24
    public final void r(Object obj, float f) {
        ija ijaVar = (ija) obj;
        boolean z = ijaVar.b;
        if (z) {
            TransitionSet transitionSet = ijaVar.g;
            long j = transitionSet.y;
            long j2 = (long) (f * j);
            if (j2 == 0) {
                j2 = 1;
            }
            if (j2 == j) {
                j2 = j - 1;
            }
            if (ijaVar.d != null) {
                j2b.h("setCurrentPlayTimeMillis() called after animation has been started");
                return;
            }
            long j3 = ijaVar.a;
            if (j2 == j3 || !z) {
                return;
            }
            if (!ijaVar.c) {
                if (j2 == 0 && j3 > 0) {
                    j2 = -1;
                } else if (j2 == j && j3 < j) {
                    j2 = j + 1;
                }
                if (j2 != j3) {
                    transitionSet.E(j2, j3);
                    ijaVar.a = j2;
                }
            }
            wj1 wj1Var = ijaVar.e;
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            int i2 = (wj1Var.b + 1) % 20;
            wj1Var.b = i2;
            ((long[]) wj1Var.c)[i2] = jCurrentAnimationTimeMillis;
            ((float[]) wj1Var.d)[i2] = j2;
        }
    }

    @Override // defpackage.e24
    public final void s(View view, Object obj) {
        if (view != null) {
            Rect rect = new Rect();
            e24.j(rect, view);
            ((Transition) obj).G(new f24(0, rect));
        }
    }

    @Override // defpackage.e24
    public final void t(Object obj, Rect rect) {
        ((Transition) obj).G(new f24(1, rect));
    }

    @Override // defpackage.e24
    public final void u(Fragment fragment, Object obj, c8 c8Var, ya2 ya2Var) {
        v(obj, c8Var, null, ya2Var);
    }

    @Override // defpackage.e24
    public final void v(Object obj, c8 c8Var, u81 u81Var, Runnable runnable) {
        Transition transition = (Transition) obj;
        cd cdVar = new cd(u81Var, 9, transition, runnable);
        synchronized (c8Var) {
            while (c8Var.b) {
                try {
                    try {
                        c8Var.wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (((cd) c8Var.c) != cdVar) {
                c8Var.c = cdVar;
                if (c8Var.a) {
                    Runnable runnable2 = (Runnable) cdVar.b;
                    Transition transition2 = (Transition) cdVar.c;
                    Runnable runnable3 = (Runnable) cdVar.d;
                    if (runnable2 == null) {
                        transition2.cancel();
                        runnable3.run();
                    } else {
                        runnable2.run();
                    }
                }
            }
        }
        transition.a(new i24(runnable));
    }

    @Override // defpackage.e24
    public final void w(Object obj, View view, ArrayList arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        ArrayList arrayList2 = transitionSet.f;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            e24.f((View) arrayList.get(i2), arrayList2);
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(transitionSet, arrayList);
    }

    @Override // defpackage.e24
    public final void x(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            ArrayList arrayList3 = transitionSet.f;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            z(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // defpackage.e24
    public final Object y(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.N((Transition) obj);
        return transitionSet;
    }

    public final void z(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        Transition transition = (Transition) obj;
        int i2 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int size = transitionSet.F.size();
            while (i2 < size) {
                z(transitionSet.O(i2), arrayList, arrayList2);
                i2++;
            }
            return;
        }
        if (e24.k(transition.e)) {
            ArrayList arrayList3 = transition.f;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i2 < size2) {
                    transition.b((View) arrayList2.get(i2));
                    i2++;
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    transition.B((View) arrayList.get(size3));
                }
            }
        }
    }
}
