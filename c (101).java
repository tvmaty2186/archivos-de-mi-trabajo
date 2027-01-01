package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import defpackage.a53;
import defpackage.ab6;
import defpackage.bxb;
import defpackage.do1;
import defpackage.dv9;
import defpackage.eo1;
import defpackage.fn6;
import defpackage.fo1;
import defpackage.gn6;
import defpackage.go1;
import defpackage.m10;
import defpackage.my5;
import defpackage.teb;
import defpackage.tl5;
import defpackage.ueb;
import defpackage.un6;
import defpackage.vn1;
import defpackage.vn6;
import defpackage.we8;
import defpackage.x72;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public final MotionLayout a;
    public final m10 b;
    public vn6 c;
    public final ArrayList d;
    public final vn6 e;
    public final ArrayList f;
    public final SparseArray g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f180h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SparseIntArray f181i;
    public int j;
    public int k;
    public MotionEvent l;
    public boolean m;
    public boolean n;
    public ab6 o;
    public boolean p;
    public final x72 q;
    public float r;
    public float s;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public c(Context context, MotionLayout motionLayout, int i2) {
        this.b = null;
        this.c = null;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.e = null;
        this.f = new ArrayList();
        this.g = new SparseArray();
        this.f180h = new HashMap();
        this.f181i = new SparseIntArray();
        this.j = 400;
        this.k = 0;
        this.m = false;
        this.n = false;
        this.a = motionLayout;
        this.q = new x72(motionLayout);
        XmlResourceParser xml = context.getResources().getXml(i2);
        try {
            vn6 vn6Var = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                i(context, xml);
                            }
                            break;
                        case -1239391468:
                            if (name.equals("KeyFrameSet")) {
                                tl5 tl5Var = new tl5(context, xml);
                                if (vn6Var != null) {
                                    vn6Var.k.add(tl5Var);
                                }
                            }
                            break;
                        case -687739768:
                            if (name.equals("Include")) {
                                k(context, xml);
                            }
                            break;
                        case 61998586:
                            if (name.equals("ViewTransition")) {
                                teb tebVar = new teb(context, xml);
                                x72 x72Var = this.q;
                                ((ArrayList) x72Var.c).add(tebVar);
                                x72Var.d = null;
                                int i3 = tebVar.b;
                                if (i3 == 4) {
                                    ConstraintLayout.getSharedValues().a(tebVar.u, new ueb());
                                } else if (i3 == 5) {
                                    ConstraintLayout.getSharedValues().a(tebVar.u, new ueb());
                                }
                            }
                            break;
                        case 269306229:
                            if (name.equals("Transition")) {
                                vn6Var = new vn6(this, context, xml);
                                boolean z = vn6Var.b;
                                arrayList.add(vn6Var);
                                if (this.c == null && !z) {
                                    this.c = vn6Var;
                                    d dVar = vn6Var.l;
                                    if (dVar != null) {
                                        dVar.c(this.p);
                                    }
                                }
                                if (z) {
                                    if (vn6Var.c == -1) {
                                        this.e = vn6Var;
                                    } else {
                                        this.f.add(vn6Var);
                                    }
                                    arrayList.remove(vn6Var);
                                }
                            }
                            break;
                        case 312750793:
                            if (name.equals("OnClick") && vn6Var != null) {
                                vn6Var.m.add(new un6(context, vn6Var, xml));
                            }
                            break;
                        case 327855227:
                            if (name.equals("OnSwipe")) {
                                if (vn6Var == null) {
                                    context.getResources().getResourceEntryName(i2);
                                    xml.getLineNumber();
                                }
                                if (vn6Var != null) {
                                    vn6Var.l = new d(context, this.a, xml);
                                }
                            }
                            break;
                        case 793277014:
                            if (name.equals("MotionScene")) {
                                l(context, xml);
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                this.b = new m10(context, xml);
                            }
                            break;
                        case 1942574248:
                            if (name.equals("include")) {
                                k(context, xml);
                            }
                            break;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
        this.g.put(R.id.motion_base, new androidx.constraintlayout.widget.d());
        this.f180h.put("motion_base", Integer.valueOf(R.id.motion_base));
    }

    public final boolean a(int i2, MotionLayout motionLayout) {
        vn6 vn6Var;
        if (this.o == null) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                vn6 vn6Var2 = (vn6) obj;
                int i4 = vn6Var2.n;
                if (i4 != 0 && ((vn6Var = this.c) != vn6Var2 || (vn6Var.r & 2) == 0)) {
                    if (i2 == vn6Var2.d && (i4 == 4 || i4 == 2)) {
                        MotionLayout.TransitionState transitionState = MotionLayout.TransitionState.FINISHED;
                        motionLayout.setState(transitionState);
                        motionLayout.setTransition(vn6Var2);
                        if (vn6Var2.n == 4) {
                            motionLayout.H();
                            motionLayout.setState(MotionLayout.TransitionState.SETUP);
                            motionLayout.setState(MotionLayout.TransitionState.MOVING);
                            return true;
                        }
                        motionLayout.setProgress(1.0f);
                        motionLayout.t(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(transitionState);
                        motionLayout.A();
                        return true;
                    }
                    if (i2 == vn6Var2.c && (i4 == 3 || i4 == 1)) {
                        MotionLayout.TransitionState transitionState2 = MotionLayout.TransitionState.FINISHED;
                        motionLayout.setState(transitionState2);
                        motionLayout.setTransition(vn6Var2);
                        if (vn6Var2.n == 3) {
                            motionLayout.r(0.0f);
                            motionLayout.setState(MotionLayout.TransitionState.SETUP);
                            motionLayout.setState(MotionLayout.TransitionState.MOVING);
                            return true;
                        }
                        motionLayout.setProgress(0.0f);
                        motionLayout.t(true);
                        motionLayout.setState(MotionLayout.TransitionState.SETUP);
                        motionLayout.setState(MotionLayout.TransitionState.MOVING);
                        motionLayout.setState(transitionState2);
                        motionLayout.A();
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final androidx.constraintlayout.widget.d b(int i2) {
        int iY;
        m10 m10Var = this.b;
        if (m10Var != null && (iY = m10Var.y(i2)) != -1) {
            i2 = iY;
        }
        SparseArray sparseArray = this.g;
        if (sparseArray.get(i2) != null) {
            return (androidx.constraintlayout.widget.d) sparseArray.get(i2);
        }
        Log.e("MotionScene", "Warning could not find ConstraintSet id/" + bxb.B(i2, this.a.getContext()) + " In MotionScene");
        return (androidx.constraintlayout.widget.d) sparseArray.get(sparseArray.keyAt(0));
    }

    public final int c() {
        vn6 vn6Var = this.c;
        return vn6Var != null ? vn6Var.f4398h : this.j;
    }

    public final int d(Context context, String str) {
        int identifier;
        if (str.contains("/")) {
            identifier = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
        } else {
            identifier = -1;
        }
        if (identifier == -1) {
            if (str.length() > 1) {
                return Integer.parseInt(str.substring(1));
            }
            Log.e("MotionScene", "error in parsing id");
        }
        return identifier;
    }

    public final Interpolator e() {
        vn6 vn6Var = this.c;
        int i2 = vn6Var.e;
        if (i2 == -2) {
            return AnimationUtils.loadInterpolator(this.a.getContext(), this.c.g);
        }
        if (i2 == -1) {
            return new fn6(a53.f(vn6Var.f), 1);
        }
        if (i2 == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i2 == 1) {
            return new AccelerateInterpolator();
        }
        if (i2 == 2) {
            return new DecelerateInterpolator();
        }
        if (i2 == 4) {
            return new BounceInterpolator();
        }
        if (i2 == 5) {
            return new OvershootInterpolator();
        }
        if (i2 != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    public final void f(gn6 gn6Var) {
        vn6 vn6Var = this.c;
        int i2 = 0;
        if (vn6Var != null) {
            ArrayList arrayList = vn6Var.k;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((tl5) obj).a(gn6Var);
            }
            return;
        }
        vn6 vn6Var2 = this.e;
        if (vn6Var2 != null) {
            ArrayList arrayList2 = vn6Var2.k;
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                ((tl5) obj2).a(gn6Var);
            }
        }
    }

    public final float g() {
        d dVar;
        vn6 vn6Var = this.c;
        if (vn6Var == null || (dVar = vn6Var.l) == null) {
            return 0.0f;
        }
        return dVar.t;
    }

    public final int h() {
        vn6 vn6Var = this.c;
        if (vn6Var == null) {
            return -1;
        }
        return vn6Var.d;
    }

    public final int i(Context context, XmlResourceParser xmlResourceParser) {
        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
        dVar.e = false;
        int attributeCount = xmlResourceParser.getAttributeCount();
        int iD = -1;
        int iD2 = -1;
        for (int i2 = 0; i2 < attributeCount; i2++) {
            String attributeName = xmlResourceParser.getAttributeName(i2);
            String attributeValue = xmlResourceParser.getAttributeValue(i2);
            attributeName.getClass();
            switch (attributeName) {
                case "deriveConstraintsFrom":
                    iD2 = d(context, attributeValue);
                    break;
                case "constraintRotate":
                    try {
                        dVar.c = Integer.parseInt(attributeValue);
                        break;
                    } catch (NumberFormatException unused) {
                        attributeValue.getClass();
                        switch (attributeValue) {
                            case "x_left":
                                dVar.c = 4;
                                break;
                            case "left":
                                dVar.c = 2;
                                break;
                            case "none":
                                dVar.c = 0;
                                break;
                            case "right":
                                dVar.c = 1;
                                break;
                            case "x_right":
                                dVar.c = 3;
                                break;
                        }
                    }
                    break;
                case "id":
                    iD = d(context, attributeValue);
                    int iIndexOf = attributeValue.indexOf(47);
                    if (iIndexOf >= 0) {
                        attributeValue = attributeValue.substring(iIndexOf + 1);
                    }
                    this.f180h.put(attributeValue, Integer.valueOf(iD));
                    dVar.a = bxb.B(iD, context);
                    break;
            }
        }
        if (iD != -1) {
            int i3 = this.a.M;
            dVar.n(context, xmlResourceParser);
            if (iD2 != -1) {
                this.f181i.put(iD, iD2);
            }
            this.g.put(iD, dVar);
        }
        return iD;
    }

    public final int j(int i2, Context context) {
        XmlResourceParser xml = context.getResources().getXml(i2);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return i(context, xml);
                }
            }
            return -1;
        } catch (IOException e) {
            e.printStackTrace();
            return -1;
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    public final void k(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), we8.D);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == 0) {
                j(typedArrayObtainStyledAttributes.getResourceId(index, -1), context);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void l(Context context, XmlResourceParser xmlResourceParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), we8.s);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == 0) {
                int i3 = typedArrayObtainStyledAttributes.getInt(index, this.j);
                this.j = i3;
                if (i3 < 8) {
                    this.j = 8;
                }
            } else if (index == 1) {
                this.k = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void m(int i2, MotionLayout motionLayout) {
        SparseArray sparseArray = this.g;
        androidx.constraintlayout.widget.d dVar = (androidx.constraintlayout.widget.d) sparseArray.get(i2);
        String str = dVar.a;
        HashMap map = dVar.f;
        dVar.b = str;
        int i3 = this.f181i.get(i2);
        if (i3 > 0) {
            m(i3, motionLayout);
            androidx.constraintlayout.widget.d dVar2 = (androidx.constraintlayout.widget.d) sparseArray.get(i3);
            if (dVar2 == null) {
                Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + bxb.B(i3, this.a.getContext()));
                return;
            }
            HashMap map2 = dVar2.f;
            dVar.b += "/" + dVar2.b;
            for (Integer num : map2.keySet()) {
                num.getClass();
                androidx.constraintlayout.widget.c cVar = (androidx.constraintlayout.widget.c) map2.get(num);
                if (!map.containsKey(num)) {
                    map.put(num, new androidx.constraintlayout.widget.c());
                }
                androidx.constraintlayout.widget.c cVar2 = (androidx.constraintlayout.widget.c) map.get(num);
                if (cVar2 != null) {
                    do1 do1Var = cVar2.e;
                    if (!do1Var.b) {
                        do1Var.a(cVar.e);
                    }
                    fo1 fo1Var = cVar2.c;
                    if (!fo1Var.a) {
                        fo1 fo1Var2 = cVar.c;
                        fo1Var.a = fo1Var2.a;
                        fo1Var.b = fo1Var2.b;
                        fo1Var.d = fo1Var2.d;
                        fo1Var.e = fo1Var2.e;
                        fo1Var.c = fo1Var2.c;
                    }
                    go1 go1Var = cVar2.f;
                    if (!go1Var.a) {
                        go1Var.a(cVar.f);
                    }
                    eo1 eo1Var = cVar2.d;
                    if (!eo1Var.a) {
                        eo1Var.a(cVar.d);
                    }
                    for (String str2 : cVar.g.keySet()) {
                        if (!cVar2.g.containsKey(str2)) {
                            cVar2.g.put(str2, (vn1) cVar.g.get(str2));
                        }
                    }
                }
            }
        } else {
            dVar.b = dv9.l(new StringBuilder(), dVar.b, "  layout");
            int childCount = motionLayout.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = motionLayout.getChildAt(i4);
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                int id = childAt.getId();
                if (dVar.e && id == -1) {
                    my5.h("All children of ConstraintLayout must have ids to use ConstraintSet");
                    return;
                }
                if (!map.containsKey(Integer.valueOf(id))) {
                    map.put(Integer.valueOf(id), new androidx.constraintlayout.widget.c());
                }
                androidx.constraintlayout.widget.c cVar3 = (androidx.constraintlayout.widget.c) map.get(Integer.valueOf(id));
                if (cVar3 != null) {
                    fo1 fo1Var3 = cVar3.c;
                    do1 do1Var2 = cVar3.e;
                    go1 go1Var2 = cVar3.f;
                    if (!do1Var2.b) {
                        cVar3.c(id, layoutParams);
                        if (childAt instanceof ConstraintHelper) {
                            do1Var2.j0 = ((ConstraintHelper) childAt).getReferencedIds();
                            if (childAt instanceof Barrier) {
                                Barrier barrier = (Barrier) childAt;
                                do1Var2.o0 = barrier.getAllowsGoneWidget();
                                do1Var2.g0 = barrier.getType();
                                do1Var2.h0 = barrier.getMargin();
                            }
                        }
                        do1Var2.b = true;
                    }
                    if (!fo1Var3.a) {
                        fo1Var3.b = childAt.getVisibility();
                        fo1Var3.d = childAt.getAlpha();
                        fo1Var3.a = true;
                    }
                    if (!go1Var2.a) {
                        go1Var2.a = true;
                        go1Var2.b = childAt.getRotation();
                        go1Var2.c = childAt.getRotationX();
                        go1Var2.d = childAt.getRotationY();
                        go1Var2.e = childAt.getScaleX();
                        go1Var2.f = childAt.getScaleY();
                        float pivotX = childAt.getPivotX();
                        float pivotY = childAt.getPivotY();
                        if (pivotX != 0.0d || pivotY != 0.0d) {
                            go1Var2.g = pivotX;
                            go1Var2.f2873h = pivotY;
                        }
                        go1Var2.j = childAt.getTranslationX();
                        go1Var2.k = childAt.getTranslationY();
                        go1Var2.l = childAt.getTranslationZ();
                        if (go1Var2.m) {
                            go1Var2.n = childAt.getElevation();
                        }
                    }
                }
            }
        }
        for (androidx.constraintlayout.widget.c cVar4 : map.values()) {
            if (cVar4.f201h != null) {
                if (cVar4.b != null) {
                    Iterator it = map.keySet().iterator();
                    while (it.hasNext()) {
                        androidx.constraintlayout.widget.c cVarL = dVar.l(((Integer) it.next()).intValue());
                        String str3 = cVarL.e.l0;
                        if (str3 != null && cVar4.b.matches(str3)) {
                            cVar4.f201h.e(cVarL);
                            cVarL.g.putAll((HashMap) cVar4.g.clone());
                        }
                    }
                } else {
                    cVar4.f201h.e(dVar.l(cVar4.a));
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x002f  */
    /* JADX WARN: Code duplicated, block: B:31:0x004b  */
    /* JADX WARN: Code duplicated, block: B:35:0x005b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    public final void n(int i2, int i3) {
        int iY;
        int iY2;
        vn6 vn6Var;
        ArrayList arrayList;
        int size;
        int i4;
        int i5;
        ArrayList arrayList2;
        int size2;
        vn6 vn6Var2;
        vn6 vn6Var3;
        vn6 vn6Var4;
        vn6 vn6Var5;
        int i6;
        d dVar;
        m10 m10Var = this.b;
        if (m10Var != null) {
            iY = m10Var.y(i2);
            if (iY == -1) {
                iY = i2;
            }
            iY2 = m10Var.y(i3);
            if (iY2 == -1) {
            }
            vn6Var = this.c;
            if (vn6Var == null && vn6Var.c == i3 && vn6Var.d == i2) {
                return;
            }
            arrayList = this.d;
            size = arrayList.size();
            i4 = 0;
            i5 = 0;
            while (true) {
                if (i5 < size) {
                    arrayList2 = this.f;
                    size2 = arrayList2.size();
                    vn6Var2 = this.e;
                    while (i4 < size2) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        vn6Var4 = (vn6) obj;
                        if (vn6Var4.c == i3) {
                            vn6Var2 = vn6Var4;
                        }
                    }
                    vn6Var3 = new vn6(this, vn6Var2);
                    vn6Var3.d = iY;
                    vn6Var3.c = iY2;
                    if (iY != -1) {
                        arrayList.add(vn6Var3);
                    }
                    this.c = vn6Var3;
                    return;
                }
                Object obj2 = arrayList.get(i5);
                i5++;
                vn6Var5 = (vn6) obj2;
                i6 = vn6Var5.c;
                if ((i6 != iY2 && vn6Var5.d == iY) || (i6 == i3 && vn6Var5.d == i2)) {
                    break;
                }
            }
            this.c = vn6Var5;
            dVar = vn6Var5.l;
            if (dVar != null) {
                dVar.c(this.p);
            }
        }
        iY = i2;
        iY2 = i3;
        vn6Var = this.c;
        if (vn6Var == null) {
        }
        arrayList = this.d;
        size = arrayList.size();
        i4 = 0;
        i5 = 0;
        while (true) {
            if (i5 < size) {
                arrayList2 = this.f;
                size2 = arrayList2.size();
                vn6Var2 = this.e;
                while (i4 < size2) {
                    Object obj3 = arrayList2.get(i4);
                    i4++;
                    vn6Var4 = (vn6) obj3;
                    if (vn6Var4.c == i3) {
                        vn6Var2 = vn6Var4;
                    }
                }
                vn6Var3 = new vn6(this, vn6Var2);
                vn6Var3.d = iY;
                vn6Var3.c = iY2;
                if (iY != -1) {
                    arrayList.add(vn6Var3);
                }
                this.c = vn6Var3;
                return;
            }
            Object obj4 = arrayList.get(i5);
            i5++;
            vn6Var5 = (vn6) obj4;
            i6 = vn6Var5.c;
            if (i6 != iY2) {
            }
        }
        this.c = vn6Var5;
        dVar = vn6Var5.l;
        if (dVar != null) {
            dVar.c(this.p);
        }
    }

    public final boolean o() {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((vn6) obj).l != null) {
                return true;
            }
        }
        vn6 vn6Var = this.c;
        return (vn6Var == null || vn6Var.l == null) ? false : true;
    }
}
