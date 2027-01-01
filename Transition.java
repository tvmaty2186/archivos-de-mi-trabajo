package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.annotation.NonNull;
import defpackage.d7b;
import defpackage.dja;
import defpackage.eja;
import defpackage.f6c;
import defpackage.gha;
import defpackage.gja;
import defpackage.i5;
import defpackage.ija;
import defpackage.kd4;
import defpackage.l13;
import defpackage.lb0;
import defpackage.mja;
import defpackage.n39;
import defpackage.r6b;
import defpackage.uy;
import defpackage.ve9;
import defpackage.w06;
import defpackage.wja;
import defpackage.yk7;
import defpackage.yz0;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.StringTokenizer;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Transition implements Cloneable {
    public static final Animator[] B = new Animator[0];
    public static final int[] C = {2, 1, 3, 4};
    public static final dja D = new dja();
    public static final ThreadLocal E = new ThreadLocal();
    public long A;
    public final String a;
    public long b;
    public long c;
    public TimeInterpolator d;
    public final ArrayList e;
    public final ArrayList f;
    public ve9 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ve9 f273h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TransitionSet f274i;
    public final int[] j;
    public ArrayList k;
    public ArrayList l;
    public mja[] m;
    public final ArrayList n;
    public Animator[] o;
    public int p;
    public boolean q;
    public boolean r;
    public Transition s;
    public ArrayList t;
    public ArrayList u;
    public lb0 v;
    public yk7 w;
    public PathMotion x;
    public long y;
    public ija z;

    public Transition(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        this.a = getClass().getName();
        this.b = -1L;
        this.c = -1L;
        this.d = null;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ve9(25);
        this.f273h = new ve9(25);
        this.f274i = null;
        int[] iArr = C;
        this.j = iArr;
        this.n = new ArrayList();
        this.o = B;
        this.p = 0;
        this.q = false;
        this.r = false;
        this.s = null;
        this.t = null;
        this.u = new ArrayList();
        this.x = D;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n39.c);
        XmlResourceParser xmlResourceParser = (XmlResourceParser) attributeSet;
        long jV = f6c.v(typedArrayObtainStyledAttributes, xmlResourceParser, "duration", 1, -1);
        if (jV >= 0) {
            F(jV);
        }
        long j = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "startDelay") != null ? typedArrayObtainStyledAttributes.getInt(2, -1) : -1;
        if (j > 0) {
            K(j);
        }
        int resourceId = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "interpolator") != null ? typedArrayObtainStyledAttributes.getResourceId(0, 0) : 0;
        if (resourceId > 0) {
            H(AnimationUtils.loadInterpolator(context, resourceId));
        }
        String string = !f6c.x(xmlResourceParser, "matchOrder") ? null : typedArrayObtainStyledAttributes.getString(3);
        if (string != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(string, ",");
            int[] iArr2 = new int[stringTokenizer.countTokens()];
            int i2 = 0;
            while (stringTokenizer.hasMoreTokens()) {
                String strTrim = stringTokenizer.nextToken().trim();
                if ("id".equalsIgnoreCase(strTrim)) {
                    iArr2[i2] = 3;
                } else if ("instance".equalsIgnoreCase(strTrim)) {
                    iArr2[i2] = 1;
                } else if ("name".equalsIgnoreCase(strTrim)) {
                    iArr2[i2] = 2;
                } else if ("itemId".equalsIgnoreCase(strTrim)) {
                    iArr2[i2] = 4;
                } else {
                    if (!strTrim.isEmpty()) {
                        throw new InflateException(yz0.h("Unknown match type in matchOrder: '", strTrim, "'"));
                    }
                    int[] iArr3 = new int[iArr2.length - 1];
                    System.arraycopy(iArr2, 0, iArr3, 0, i2);
                    i2--;
                    iArr2 = iArr3;
                }
                i2++;
            }
            if (iArr2.length == 0) {
                this.j = iArr;
            } else {
                for (int i3 = 0; i3 < iArr2.length; i3++) {
                    int i4 = iArr2[i3];
                    if (i4 < 1 || i4 > 4) {
                        zg0.p("matches contains invalid value");
                        throw null;
                    }
                    for (int i5 = 0; i5 < i3; i5++) {
                        if (iArr2[i5] == i4) {
                            zg0.p("matches contains a duplicate value");
                            throw null;
                        }
                    }
                }
                this.j = (int[]) iArr2.clone();
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void c(ve9 ve9Var, View view, wja wjaVar) {
        uy uyVar = (uy) ve9Var.b;
        uy uyVar2 = (uy) ve9Var.e;
        SparseArray sparseArray = (SparseArray) ve9Var.c;
        w06 w06Var = (w06) ve9Var.d;
        uyVar.put(view, wjaVar);
        int id = view.getId();
        if (id >= 0) {
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = d7b.a;
        String strK = r6b.k(view);
        if (strK != null) {
            if (uyVar2.containsKey(strK)) {
                uyVar2.put(strK, null);
            } else {
                uyVar2.put(strK, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (w06Var.c(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    w06Var.e(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) w06Var.b(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    w06Var.e(itemIdAtPosition, null);
                }
            }
        }
    }

    public static uy p() {
        ThreadLocal threadLocal = E;
        uy uyVar = (uy) threadLocal.get();
        if (uyVar != null) {
            return uyVar;
        }
        uy uyVar2 = new uy(0);
        threadLocal.set(uyVar2);
        return uyVar2;
    }

    public static boolean w(wja wjaVar, wja wjaVar2, String str) {
        Object obj = wjaVar.a.get(str);
        Object obj2 = wjaVar2.a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public Transition A(mja mjaVar) {
        Transition transition;
        ArrayList arrayList = this.t;
        if (arrayList != null) {
            if (!arrayList.remove(mjaVar) && (transition = this.s) != null) {
                transition.A(mjaVar);
            }
            if (this.t.size() == 0) {
                this.t = null;
            }
        }
        return this;
    }

    public void B(View view) {
        this.f.remove(view);
    }

    public void C(View view) {
        if (this.q) {
            if (!this.r) {
                ArrayList arrayList = this.n;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.o);
                this.o = B;
                for (int i2 = size - 1; i2 >= 0; i2--) {
                    Animator animator = animatorArr[i2];
                    animatorArr[i2] = null;
                    animator.resume();
                }
                this.o = animatorArr;
                x(this, gha.f, false);
            }
            this.q = false;
        }
    }

    public void D() {
        L();
        uy uyVarP = p();
        ArrayList arrayList = this.u;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Animator animator = (Animator) obj;
            if (uyVarP.containsKey(animator)) {
                L();
                if (animator != null) {
                    animator.addListener(new l13(this, uyVarP));
                    long j = this.c;
                    if (j >= 0) {
                        animator.setDuration(j);
                    }
                    long j2 = this.b;
                    if (j2 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j2);
                    }
                    TimeInterpolator timeInterpolator = this.d;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new i5(this, 19));
                    animator.start();
                }
            }
        }
        this.u.clear();
        m();
    }

    public void E(long j, long j2) {
        long j3 = this.y;
        int i2 = 0;
        boolean z = j < j2;
        if ((j2 < 0 && j >= 0) || (j2 > j3 && j <= j3)) {
            this.r = false;
            x(this, gha.b, z);
        }
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.o);
        this.o = B;
        while (i2 < size) {
            Animator animator = animatorArr[i2];
            animatorArr[i2] = null;
            gja.b(animator, Math.min(Math.max(0L, j), gja.a(animator)));
            i2++;
            j3 = j3;
        }
        long j4 = j3;
        this.o = animatorArr;
        if ((j <= j4 || j2 > j4) && (j >= 0 || j2 < 0)) {
            return;
        }
        if (j > j4) {
            this.r = true;
        }
        x(this, gha.c, z);
    }

    public void F(long j) {
        this.c = j;
    }

    public void G(yk7 yk7Var) {
        this.w = yk7Var;
    }

    public void H(TimeInterpolator timeInterpolator) {
        this.d = timeInterpolator;
    }

    public void I(PathMotion pathMotion) {
        if (pathMotion == null) {
            this.x = D;
        } else {
            this.x = pathMotion;
        }
    }

    public void J(lb0 lb0Var) {
        this.v = lb0Var;
    }

    public void K(long j) {
        this.b = j;
    }

    public final void L() {
        if (this.p == 0) {
            x(this, gha.b, false);
            this.r = false;
        }
        this.p++;
    }

    public String M(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.c != -1) {
            sb.append("dur(");
            sb.append(this.c);
            sb.append(") ");
        }
        if (this.b != -1) {
            sb.append("dly(");
            sb.append(this.b);
            sb.append(") ");
        }
        if (this.d != null) {
            sb.append("interp(");
            sb.append(this.d);
            sb.append(") ");
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f;
        if (size > 0 || arrayList2.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i2));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i3));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public void a(mja mjaVar) {
        if (this.t == null) {
            this.t = new ArrayList();
        }
        this.t.add(mjaVar);
    }

    public void b(View view) {
        this.f.add(view);
    }

    public void cancel() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.o);
        this.o = B;
        for (int i2 = size - 1; i2 >= 0; i2--) {
            Animator animator = animatorArr[i2];
            animatorArr[i2] = null;
            animator.cancel();
        }
        this.o = animatorArr;
        x(this, gha.d, false);
    }

    public abstract void d(wja wjaVar);

    public final void e(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            wja wjaVar = new wja(view);
            if (z) {
                g(wjaVar);
            } else {
                d(wjaVar);
            }
            wjaVar.c.add(this);
            f(wjaVar);
            if (z) {
                c(this.g, view, wjaVar);
            } else {
                c(this.f273h, view, wjaVar);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), z);
            }
        }
    }

    public void f(wja wjaVar) {
        if (this.v != null) {
            HashMap map = wjaVar.a;
            if (map.isEmpty()) {
                return;
            }
            this.v.getClass();
            String[] strArr = lb0.e;
            for (int i2 = 0; i2 < 2; i2++) {
                if (!map.containsKey(strArr[i2])) {
                    this.v.getClass();
                    View view = wjaVar.b;
                    Integer numValueOf = (Integer) map.get("android:visibility:visibility");
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(view.getVisibility());
                    }
                    map.put("android:visibilityPropagation:visibility", numValueOf);
                    int[] iArr = {iRound, 0};
                    view.getLocationOnScreen(iArr);
                    int iRound = Math.round(view.getTranslationX()) + iArr[0];
                    iArr[0] = (view.getWidth() / 2) + iRound;
                    int iRound2 = Math.round(view.getTranslationY()) + iArr[1];
                    iArr[1] = iRound2;
                    iArr[1] = (view.getHeight() / 2) + iRound2;
                    map.put("android:visibilityPropagation:center", iArr);
                    return;
                }
            }
        }
    }

    public abstract void g(wja wjaVar);

    public final void h(ViewGroup viewGroup, boolean z) {
        i(z);
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f;
        if (size <= 0 && arrayList2.size() <= 0) {
            e(viewGroup, z);
            return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i2)).intValue());
            if (viewFindViewById != null) {
                wja wjaVar = new wja(viewFindViewById);
                if (z) {
                    g(wjaVar);
                } else {
                    d(wjaVar);
                }
                wjaVar.c.add(this);
                f(wjaVar);
                if (z) {
                    c(this.g, viewFindViewById, wjaVar);
                } else {
                    c(this.f273h, viewFindViewById, wjaVar);
                }
            }
        }
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            View view = (View) arrayList2.get(i3);
            wja wjaVar2 = new wja(view);
            if (z) {
                g(wjaVar2);
            } else {
                d(wjaVar2);
            }
            wjaVar2.c.add(this);
            f(wjaVar2);
            if (z) {
                c(this.g, view, wjaVar2);
            } else {
                c(this.f273h, view, wjaVar2);
            }
        }
    }

    public final void i(boolean z) {
        if (z) {
            ((uy) this.g.b).clear();
            ((SparseArray) this.g.c).clear();
            ((w06) this.g.d).a();
        } else {
            ((uy) this.f273h.b).clear();
            ((SparseArray) this.f273h.c).clear();
            ((w06) this.f273h.d).a();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: j */
    public Transition clone() {
        try {
            Transition transition = (Transition) super.clone();
            transition.u = new ArrayList();
            transition.g = new ve9(25);
            transition.f273h = new ve9(25);
            transition.k = null;
            transition.l = null;
            transition.z = null;
            transition.s = this;
            transition.t = null;
            return transition;
        } catch (CloneNotSupportedException e) {
            kd4.k(e);
            return null;
        }
    }

    public Animator k(ViewGroup viewGroup, wja wjaVar, wja wjaVar2) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:59:0x0111  */
    /* JADX WARN: Code duplicated, block: B:72:0x0122 A[SYNTHETIC] */
    public void l(ViewGroup viewGroup, ve9 ve9Var, ve9 ve9Var2, ArrayList arrayList, ArrayList arrayList2) {
        Animator animatorK;
        int i2;
        boolean z;
        View view;
        wja wjaVar;
        lb0 lb0Var;
        Object obj;
        uy uyVarP = p();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        boolean z2 = o().z != null;
        long jMin = Long.MAX_VALUE;
        int i3 = 0;
        while (i3 < size) {
            wja wjaVar2 = (wja) arrayList.get(i3);
            wja wjaVar3 = (wja) arrayList2.get(i3);
            if (wjaVar2 != null && !wjaVar2.c.contains(this)) {
                wjaVar2 = null;
            }
            if (wjaVar3 != null && !wjaVar3.c.contains(this)) {
                wjaVar3 = null;
            }
            if (!(wjaVar2 == null && wjaVar3 == null) && ((wjaVar2 == null || wjaVar3 == null || u(wjaVar2, wjaVar3)) && (animatorK = k(viewGroup, wjaVar2, wjaVar3)) != null)) {
                String str = this.a;
                if (wjaVar3 != null) {
                    view = wjaVar3.b;
                    i2 = size;
                    String[] strArrQ = q();
                    z = z2;
                    if (strArrQ != null && strArrQ.length > 0) {
                        wjaVar = new wja(view);
                        i3 = i3;
                        wja wjaVar4 = (wja) ((uy) ve9Var2.b).get(view);
                        if (wjaVar4 != null) {
                            int i4 = 0;
                            while (i4 < strArrQ.length) {
                                String str2 = strArrQ[i4];
                                wjaVar.a.put(str2, wjaVar4.a.get(str2));
                                i4++;
                                strArrQ = strArrQ;
                            }
                        }
                        int i5 = uyVarP.c;
                        for (int i6 = 0; i6 < i5; i6++) {
                            eja ejaVar = (eja) uyVarP.get((Animator) uyVarP.f(i6));
                            if (ejaVar.c != null && ejaVar.a == view && ejaVar.b.equals(str) && ejaVar.c.equals(wjaVar)) {
                                animatorK = null;
                                break;
                            }
                        }
                    }
                    if (animatorK == null) {
                        lb0Var = this.v;
                        if (lb0Var != null) {
                            long jC = lb0Var.C(viewGroup, this, wjaVar2, wjaVar3);
                            sparseIntArray.put(this.u.size(), (int) jC);
                            jMin = Math.min(jC, jMin);
                        }
                        WindowId windowId = viewGroup.getWindowId();
                        eja ejaVar2 = new eja();
                        ejaVar2.a = view;
                        ejaVar2.b = str;
                        ejaVar2.c = wjaVar;
                        ejaVar2.d = windowId;
                        ejaVar2.e = this;
                        ejaVar2.f = animatorK;
                        obj = animatorK;
                        if (z) {
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.play(animatorK);
                            obj = animatorSet;
                        }
                        uyVarP.put(obj, ejaVar2);
                        this.u.add(obj);
                    }
                } else {
                    i2 = size;
                    z = z2;
                    view = wjaVar2.b;
                }
                wjaVar = null;
                if (animatorK == null) {
                    lb0Var = this.v;
                    if (lb0Var != null) {
                        long jC2 = lb0Var.C(viewGroup, this, wjaVar2, wjaVar3);
                        sparseIntArray.put(this.u.size(), (int) jC2);
                        jMin = Math.min(jC2, jMin);
                    }
                    WindowId windowId2 = viewGroup.getWindowId();
                    eja ejaVar3 = new eja();
                    ejaVar3.a = view;
                    ejaVar3.b = str;
                    ejaVar3.c = wjaVar;
                    ejaVar3.d = windowId2;
                    ejaVar3.e = this;
                    ejaVar3.f = animatorK;
                    obj = animatorK;
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        animatorSet2.play(animatorK);
                        obj = animatorSet2;
                    }
                    uyVarP.put(obj, ejaVar3);
                    this.u.add(obj);
                }
            } else {
                i2 = size;
                z = z2;
                i3 = i3;
            }
            i3++;
            size = i2;
            z2 = z;
        }
        if (sparseIntArray.size() != 0) {
            for (int i7 = 0; i7 < sparseIntArray.size(); i7++) {
                eja ejaVar4 = (eja) uyVarP.get((Animator) this.u.get(sparseIntArray.keyAt(i7)));
                ejaVar4.f.setStartDelay(ejaVar4.f.getStartDelay() + (((long) sparseIntArray.valueAt(i7)) - jMin));
            }
        }
    }

    public final void m() {
        int i2 = this.p - 1;
        this.p = i2;
        if (i2 == 0) {
            x(this, gha.c, false);
            for (int i3 = 0; i3 < ((w06) this.g.d).g(); i3++) {
                View view = (View) ((w06) this.g.d).h(i3);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i4 = 0; i4 < ((w06) this.f273h.d).g(); i4++) {
                View view2 = (View) ((w06) this.f273h.d).h(i4);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.r = true;
        }
    }

    public final wja n(View view, boolean z) {
        TransitionSet transitionSet = this.f274i;
        if (transitionSet != null) {
            return transitionSet.n(view, z);
        }
        ArrayList arrayList = z ? this.k : this.l;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            }
            wja wjaVar = (wja) arrayList.get(i2);
            if (wjaVar == null) {
                return null;
            }
            if (wjaVar.b == view) {
                break;
            }
            i2++;
        }
        if (i2 >= 0) {
            return (wja) (z ? this.l : this.k).get(i2);
        }
        return null;
    }

    public final Transition o() {
        TransitionSet transitionSet = this.f274i;
        return transitionSet != null ? transitionSet.o() : this;
    }

    public String[] q() {
        return null;
    }

    public final wja r(View view, boolean z) {
        TransitionSet transitionSet = this.f274i;
        if (transitionSet != null) {
            return transitionSet.r(view, z);
        }
        return (wja) ((uy) (z ? this.g : this.f273h).b).get(view);
    }

    public boolean s() {
        return !this.n.isEmpty();
    }

    public boolean t() {
        return this instanceof ChangeBounds;
    }

    public final String toString() {
        return M("");
    }

    public boolean u(wja wjaVar, wja wjaVar2) {
        if (wjaVar != null && wjaVar2 != null) {
            String[] strArrQ = q();
            if (strArrQ != null) {
                for (String str : strArrQ) {
                    if (w(wjaVar, wjaVar2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = wjaVar.a.keySet().iterator();
                while (it.hasNext()) {
                    if (w(wjaVar, wjaVar2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean v(View view) {
        int id = view.getId();
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    public final void x(Transition transition, gha ghaVar, boolean z) {
        Transition transition2 = this.s;
        if (transition2 != null) {
            transition2.x(transition, ghaVar, z);
        }
        ArrayList arrayList = this.t;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.t.size();
        mja[] mjaVarArr = this.m;
        if (mjaVarArr == null) {
            mjaVarArr = new mja[size];
        }
        this.m = null;
        mja[] mjaVarArr2 = (mja[]) this.t.toArray(mjaVarArr);
        for (int i2 = 0; i2 < size; i2++) {
            mja mjaVar = mjaVarArr2[i2];
            switch (ghaVar.a) {
                case 2:
                    mjaVar.b(transition);
                    break;
                case 3:
                    mjaVar.d(transition);
                    break;
                case 4:
                    mjaVar.g(transition);
                    break;
                case 5:
                    mjaVar.a();
                    break;
                default:
                    mjaVar.c();
                    break;
            }
            mjaVarArr2[i2] = null;
        }
        this.m = mjaVarArr2;
    }

    public void y(View view) {
        if (this.r) {
            return;
        }
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.o);
        this.o = B;
        for (int i2 = size - 1; i2 >= 0; i2--) {
            Animator animator = animatorArr[i2];
            animatorArr[i2] = null;
            animator.pause();
        }
        this.o = animatorArr;
        x(this, gha.e, false);
        this.q = true;
    }

    public void z() {
        uy uyVarP = p();
        this.y = 0L;
        int i2 = 0;
        while (true) {
            int size = this.u.size();
            ArrayList arrayList = this.u;
            if (i2 >= size) {
                arrayList.clear();
                return;
            }
            Animator animator = (Animator) arrayList.get(i2);
            eja ejaVar = (eja) uyVarP.get(animator);
            if (animator != null && ejaVar != null) {
                Animator animator2 = ejaVar.f;
                long j = this.c;
                if (j >= 0) {
                    animator2.setDuration(j);
                }
                long j2 = this.b;
                if (j2 >= 0) {
                    animator2.setStartDelay(animator2.getStartDelay() + j2);
                }
                TimeInterpolator timeInterpolator = this.d;
                if (timeInterpolator != null) {
                    animator2.setInterpolator(timeInterpolator);
                }
                this.n.add(animator);
                this.y = Math.max(this.y, gja.a(animator));
            }
            i2++;
        }
    }

    public Transition() {
        this.a = getClass().getName();
        this.b = -1L;
        this.c = -1L;
        this.d = null;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new ve9(25);
        this.f273h = new ve9(25);
        this.f274i = null;
        this.j = C;
        this.n = new ArrayList();
        this.o = B;
        this.p = 0;
        this.q = false;
        this.r = false;
        this.s = null;
        this.t = null;
        this.u = new ArrayList();
        this.x = D;
    }
}
