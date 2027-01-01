package androidx.transition;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import defpackage.f6c;
import defpackage.n39;
import defpackage.os8;
import defpackage.wja;
import defpackage.zg0;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Visibility extends Transition {
    public static final String[] G = {"android:visibility:visibility", "android:visibility:parent"};
    public int F;

    public Visibility(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        this.F = 3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n39.e);
        int iV = f6c.v(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionVisibilityMode", 0, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (iV != 0) {
            R(iV);
        }
    }

    public static void N(wja wjaVar) {
        View view = wjaVar.b;
        int visibility = view.getVisibility();
        HashMap map = wjaVar.a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    public static os8 O(wja wjaVar, wja wjaVar2) {
        os8 os8Var = new os8();
        os8Var.a = false;
        os8Var.b = false;
        if (wjaVar != null) {
            HashMap map = wjaVar.a;
            if (map.containsKey("android:visibility:visibility")) {
                os8Var.c = ((Integer) map.get("android:visibility:visibility")).intValue();
                os8Var.e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                os8Var.c = -1;
                os8Var.e = null;
            }
        } else {
            os8Var.c = -1;
            os8Var.e = null;
        }
        if (wjaVar2 != null) {
            HashMap map2 = wjaVar2.a;
            if (map2.containsKey("android:visibility:visibility")) {
                os8Var.d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                os8Var.f = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                os8Var.d = -1;
                os8Var.f = null;
            }
        } else {
            os8Var.d = -1;
            os8Var.f = null;
        }
        if (wjaVar != null && wjaVar2 != null) {
            int i2 = os8Var.c;
            int i3 = os8Var.d;
            if (i2 != i3 || ((ViewGroup) os8Var.e) != ((ViewGroup) os8Var.f)) {
                if (i2 != i3) {
                    if (i2 == 0) {
                        os8Var.b = false;
                        os8Var.a = true;
                        return os8Var;
                    }
                    if (i3 == 0) {
                        os8Var.b = true;
                        os8Var.a = true;
                        return os8Var;
                    }
                } else {
                    if (((ViewGroup) os8Var.f) == null) {
                        os8Var.b = false;
                        os8Var.a = true;
                        return os8Var;
                    }
                    if (((ViewGroup) os8Var.e) == null) {
                        os8Var.b = true;
                        os8Var.a = true;
                        return os8Var;
                    }
                }
            }
        } else {
            if (wjaVar == null && os8Var.d == 0) {
                os8Var.b = true;
                os8Var.a = true;
                return os8Var;
            }
            if (wjaVar2 == null && os8Var.c == 0) {
                os8Var.b = false;
                os8Var.a = true;
            }
        }
        return os8Var;
    }

    public Animator P(ViewGroup viewGroup, View view, wja wjaVar, wja wjaVar2) {
        return null;
    }

    public Animator Q(ViewGroup viewGroup, View view, wja wjaVar, wja wjaVar2) {
        return null;
    }

    public final void R(int i2) {
        if ((i2 & (-4)) == 0) {
            this.F = i2;
        } else {
            zg0.p("Only MODE_IN and MODE_OUT flags are allowed");
        }
    }

    @Override // androidx.transition.Transition
    public void d(wja wjaVar) {
        N(wjaVar);
    }

    @Override // androidx.transition.Transition
    public void g(wja wjaVar) {
        N(wjaVar);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0096  */
    /* JADX WARN: Code duplicated, block: B:51:0x009c  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:58:0x012a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0133  */
    /* JADX WARN: Code duplicated, block: B:63:0x0137 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0139  */
    /* JADX WARN: Code duplicated, block: B:65:0x0141  */
    /* JADX WARN: Code duplicated, block: B:66:0x015e  */
    /* JADX WARN: Code duplicated, block: B:69:0x017a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:78:0x01de  */
    /* JADX WARN: Code duplicated, block: B:81:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:83:0x020f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0216  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        if (O(n(r5, false), r(r5, false)).a != false) goto L9;
     */
    @Override // androidx.transition.Transition
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.animation.Animator k(android.view.ViewGroup r24, defpackage.wja r25, defpackage.wja r26) {
        /*
            Method dump skipped, instruction units count: 688
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Visibility.k(android.view.ViewGroup, wja, wja):android.animation.Animator");
    }

    @Override // androidx.transition.Transition
    public final String[] q() {
        return G;
    }

    @Override // androidx.transition.Transition
    public final boolean u(wja wjaVar, wja wjaVar2) {
        if (wjaVar == null && wjaVar2 == null) {
            return false;
        }
        if (wjaVar != null && wjaVar2 != null && wjaVar2.a.containsKey("android:visibility:visibility") != wjaVar.a.containsKey("android:visibility:visibility")) {
            return false;
        }
        os8 os8VarO = O(wjaVar, wjaVar2);
        if (os8VarO.a) {
            return os8VarO.c == 0 || os8VarO.d == 0;
        }
        return false;
    }

    public Visibility() {
        this.F = 3;
    }
}
