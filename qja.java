package defpackage;

import android.animation.Animator;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import androidx.transition.Transition;
import androidx.transition.TransitionSet;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class qja implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public Transition a;
    public ViewGroup b;

    /* JADX WARN: Code duplicated, block: B:101:0x0218  */
    /* JADX WARN: Code duplicated, block: B:102:0x0224  */
    /* JADX WARN: Code duplicated, block: B:106:0x0236  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:140:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:142:0x02de  */
    /* JADX WARN: Code duplicated, block: B:144:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:146:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:149:0x0302 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x004e  */
    /* JADX WARN: Code duplicated, block: B:152:0x01e2 A[EDGE_INSN: B:152:0x01e2->B:89:0x01e2 BREAK  A[LOOP:1: B:18:0x0086->B:88:0x01db], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0055 A[LOOP:0: B:15:0x0053->B:16:0x0055, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:184:0x0202 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x008b  */
    /* JADX WARN: Code duplicated, block: B:22:0x008f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0092  */
    /* JADX WARN: Code duplicated, block: B:26:0x0095  */
    /* JADX WARN: Code duplicated, block: B:29:0x009c  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:48:0x010d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0150  */
    /* JADX WARN: Code duplicated, block: B:63:0x015f  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:78:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:99:0x020a  */
    /* JADX WARN: Instruction removed from duplicated block: B:144:0x02e4, please report this as an issue */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ArrayList arrayList;
        int i2;
        ve9 ve9Var;
        ve9 ve9Var2;
        uy uyVar;
        uy uyVar2;
        int i3;
        int[] iArr;
        boolean z;
        int i4;
        int i5;
        uy uyVarP;
        int i6;
        Animator animator;
        eja ejaVar;
        wja wjaVar;
        wja wjaVar2;
        int i7;
        boolean z2;
        int i8;
        View view;
        wja wjaVar3;
        uy uyVar3;
        int i9;
        int i10;
        View view2;
        View view3;
        SparseArray sparseArray;
        int size;
        int i11;
        View view4;
        View view5;
        w06 w06Var;
        int iG;
        int i12;
        View view6;
        boolean z3;
        int size2;
        int i13;
        Transition transition = this.a;
        ViewGroup viewGroup = this.b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        boolean z4 = true;
        if (!rja.c.remove(viewGroup)) {
            return true;
        }
        uy uyVarB = rja.b();
        ArrayList arrayList2 = (ArrayList) uyVarB.get(viewGroup);
        if (arrayList2 != null) {
            arrayList = arrayList2.size() > 0 ? new ArrayList(arrayList2) : null;
            arrayList2.add(transition);
            transition.a(new e41(this, uyVarB));
            i2 = 0;
            transition.h(viewGroup, false);
            if (arrayList != null) {
                size2 = arrayList.size();
                i13 = 0;
                while (i13 < size2) {
                    Object obj = arrayList.get(i13);
                    i13++;
                    ((Transition) obj).C(viewGroup);
                }
            }
            transition.k = new ArrayList();
            transition.l = new ArrayList();
            ve9Var = transition.g;
            ve9Var2 = transition.f273h;
            uyVar = new uy((uy) ve9Var.b);
            uyVar2 = new uy((uy) ve9Var2.b);
            i3 = 0;
            while (true) {
                iArr = transition.j;
                if (i3 < iArr.length) {
                    break;
                }
                i7 = iArr[i3];
                if (i7 != z4) {
                    z2 = z4;
                    for (i8 = uyVar.c - 1; i8 >= 0; i8--) {
                        view = (View) uyVar.f(i8);
                        if (view == null && transition.v(view) && (wjaVar3 = (wja) uyVar2.remove(view)) != null && transition.v(wjaVar3.b)) {
                            transition.k.add((wja) uyVar.i(i8));
                            transition.l.add(wjaVar3);
                        }
                    }
                } else if (i7 != 2) {
                    z2 = z4;
                    uyVar3 = (uy) ve9Var.e;
                    uy uyVar4 = (uy) ve9Var2.e;
                    i9 = uyVar3.c;
                    for (i10 = 0; i10 < i9; i10++) {
                        view2 = (View) uyVar3.k(i10);
                        if (view2 == null && transition.v(view2) && (view3 = (View) uyVar4.get(uyVar3.f(i10))) != null && transition.v(view3)) {
                            wja wjaVar4 = (wja) uyVar.get(view2);
                            wja wjaVar5 = (wja) uyVar2.get(view3);
                            if (wjaVar4 != null && wjaVar5 != null) {
                                transition.k.add(wjaVar4);
                                transition.l.add(wjaVar5);
                                uyVar.remove(view2);
                                uyVar2.remove(view3);
                            }
                        }
                    }
                } else if (i7 != 3) {
                    if (i7 == 4) {
                        w06Var = (w06) ve9Var.d;
                        w06 w06Var2 = (w06) ve9Var2.d;
                        iG = w06Var.g();
                        i12 = i2;
                        while (i12 < iG) {
                            view6 = (View) w06Var.h(i12);
                            if (view6 == null && transition.v(view6)) {
                                boolean z5 = z4;
                                View view7 = (View) w06Var2.b(w06Var.d(i12));
                                if (view7 == null || !transition.v(view7)) {
                                    z3 = z5;
                                } else {
                                    wja wjaVar6 = (wja) uyVar.get(view6);
                                    z3 = z5;
                                    wja wjaVar7 = (wja) uyVar2.get(view7);
                                    if (wjaVar6 != null && wjaVar7 != null) {
                                        transition.k.add(wjaVar6);
                                        transition.l.add(wjaVar7);
                                        uyVar.remove(view6);
                                        uyVar2.remove(view7);
                                    }
                                }
                            } else {
                                z3 = z4;
                            }
                            i12++;
                            z4 = z3;
                        }
                    }
                    z2 = z4;
                } else {
                    z2 = z4;
                    sparseArray = (SparseArray) ve9Var.c;
                    SparseArray sparseArray2 = (SparseArray) ve9Var2.c;
                    size = sparseArray.size();
                    for (i11 = 0; i11 < size; i11++) {
                        view4 = (View) sparseArray.valueAt(i11);
                        if (view4 == null && transition.v(view4) && (view5 = (View) sparseArray2.get(sparseArray.keyAt(i11))) != null && transition.v(view5)) {
                            wja wjaVar8 = (wja) uyVar.get(view4);
                            wja wjaVar9 = (wja) uyVar2.get(view5);
                            if (wjaVar8 != null && wjaVar9 != null) {
                                transition.k.add(wjaVar8);
                                transition.l.add(wjaVar9);
                                uyVar.remove(view4);
                                uyVar2.remove(view5);
                            }
                        }
                    }
                }
                i3++;
                i2 = 0;
                z4 = z2;
            }
            z = z4;
            for (i4 = 0; i4 < uyVar.c; i4++) {
                wjaVar2 = (wja) uyVar.k(i4);
                if (transition.v(wjaVar2.b)) {
                    transition.k.add(wjaVar2);
                    transition.l.add(null);
                }
            }
            for (i5 = 0; i5 < uyVar2.c; i5++) {
                wjaVar = (wja) uyVar2.k(i5);
                if (transition.v(wjaVar.b)) {
                    transition.l.add(wjaVar);
                    transition.k.add(null);
                }
            }
            uyVarP = Transition.p();
            int i14 = uyVarP.c;
            WindowId windowId = viewGroup.getWindowId();
            i6 = i14 - 1;
            while (i6 >= 0) {
                animator = (Animator) uyVarP.f(i6);
                if (animator == null && (ejaVar = (eja) uyVarP.get(animator)) != null) {
                    Transition transition2 = ejaVar.e;
                    View view8 = ejaVar.a;
                    if (view8 != null && windowId.equals(ejaVar.d)) {
                        wja wjaVar10 = ejaVar.c;
                        boolean z6 = z;
                        wja wjaVarR = transition.r(view8, z6);
                        wja wjaVarN = transition.n(view8, z6);
                        if (wjaVarR == null && wjaVarN == null) {
                            wjaVarN = (wja) ((uy) transition.f273h.b).get(view8);
                        }
                        if ((wjaVarR != null || wjaVarN != null) && transition2.u(wjaVar10, wjaVarN)) {
                            Transition transitionO = transition2.o();
                            ArrayList arrayList3 = transition2.n;
                            if (transitionO.z != null) {
                                animator.cancel();
                                arrayList3.remove(animator);
                                uyVarP.remove(animator);
                                if (arrayList3.size() == 0) {
                                    transition2.x(transition2, gha.d, false);
                                    if (!transition2.r) {
                                        transition2.r = true;
                                        transition2.x(transition2, gha.c, false);
                                    }
                                }
                            } else if (animator.isRunning() || animator.isStarted()) {
                                animator.cancel();
                            } else {
                                uyVarP.remove(animator);
                            }
                        }
                    }
                }
                i6--;
                z = true;
            }
            transition.l(viewGroup, transition.g, transition.f273h, transition.k, transition.l);
            if (transition.z == null) {
                transition.D();
                return true;
            }
            if (Build.VERSION.SDK_INT >= 34) {
                return true;
            }
            transition.z();
            ija ijaVar = transition.z;
            TransitionSet transitionSet = ijaVar.g;
            long j = transitionSet.y == 0 ? 1L : 0L;
            transitionSet.E(j, ijaVar.a);
            ijaVar.a = j;
            transition.z.b = true;
            return true;
        }
        arrayList2 = new ArrayList();
        uyVarB.put(viewGroup, arrayList2);
        arrayList2.add(transition);
        transition.a(new e41(this, uyVarB));
        i2 = 0;
        transition.h(viewGroup, false);
        if (arrayList != null) {
            size2 = arrayList.size();
            i13 = 0;
            while (i13 < size2) {
                Object obj2 = arrayList.get(i13);
                i13++;
                ((Transition) obj2).C(viewGroup);
            }
        }
        transition.k = new ArrayList();
        transition.l = new ArrayList();
        ve9Var = transition.g;
        ve9Var2 = transition.f273h;
        uyVar = new uy((uy) ve9Var.b);
        uyVar2 = new uy((uy) ve9Var2.b);
        i3 = 0;
        while (true) {
            iArr = transition.j;
            if (i3 < iArr.length) {
                break;
                break;
            }
            i7 = iArr[i3];
            if (i7 != z4) {
                z2 = z4;
                while (i8 >= 0) {
                    view = (View) uyVar.f(i8);
                    if (view == null) {
                    }
                }
            } else if (i7 != 2) {
                z2 = z4;
                uyVar3 = (uy) ve9Var.e;
                uy uyVar5 = (uy) ve9Var2.e;
                i9 = uyVar3.c;
                while (i10 < i9) {
                    view2 = (View) uyVar3.k(i10);
                    if (view2 == null) {
                    }
                }
            } else if (i7 != 3) {
                if (i7 == 4) {
                    w06Var = (w06) ve9Var.d;
                    w06 w06Var3 = (w06) ve9Var2.d;
                    iG = w06Var.g();
                    i12 = i2;
                    while (i12 < iG) {
                        view6 = (View) w06Var.h(i12);
                        if (view6 == null) {
                            z3 = z4;
                        } else {
                            z3 = z4;
                        }
                        i12++;
                        z4 = z3;
                    }
                }
                z2 = z4;
            } else {
                z2 = z4;
                sparseArray = (SparseArray) ve9Var.c;
                SparseArray sparseArray3 = (SparseArray) ve9Var2.c;
                size = sparseArray.size();
                while (i11 < size) {
                    view4 = (View) sparseArray.valueAt(i11);
                    if (view4 == null) {
                    }
                }
            }
            i3++;
            i2 = 0;
            z4 = z2;
        }
        z = z4;
        while (i4 < uyVar.c) {
            wjaVar2 = (wja) uyVar.k(i4);
            if (transition.v(wjaVar2.b)) {
                transition.k.add(wjaVar2);
                transition.l.add(null);
            }
        }
        while (i5 < uyVar2.c) {
            wjaVar = (wja) uyVar2.k(i5);
            if (transition.v(wjaVar.b)) {
                transition.l.add(wjaVar);
                transition.k.add(null);
            }
        }
        uyVarP = Transition.p();
        int i15 = uyVarP.c;
        WindowId windowId2 = viewGroup.getWindowId();
        i6 = i15 - 1;
        while (i6 >= 0) {
            animator = (Animator) uyVarP.f(i6);
            if (animator == null) {
            }
            i6--;
            z = true;
        }
        transition.l(viewGroup, transition.g, transition.f273h, transition.k, transition.l);
        if (transition.z == null) {
            transition.D();
            return true;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            return true;
        }
        transition.z();
        ija ijaVar2 = transition.z;
        TransitionSet transitionSet2 = ijaVar2.g;
        if (transitionSet2.y == 0) {
        }
        transitionSet2.E(j, ijaVar2.a);
        ijaVar2.a = j;
        transition.z.b = true;
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewGroup viewGroup = this.b;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        rja.c.remove(viewGroup);
        ArrayList arrayList = (ArrayList) rja.b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((Transition) obj).C(viewGroup);
            }
        }
        this.a.i(true);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
