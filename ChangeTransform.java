package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.newleaf.app.android.victor.R;
import defpackage.bfb;
import defpackage.cf;
import defpackage.d7b;
import defpackage.e41;
import defpackage.f41;
import defpackage.f6c;
import defpackage.g41;
import defpackage.h41;
import defpackage.j2b;
import defpackage.j9b;
import defpackage.kd4;
import defpackage.kq3;
import defpackage.lu0;
import defpackage.m84;
import defpackage.n39;
import defpackage.n84;
import defpackage.o84;
import defpackage.p84;
import defpackage.q96;
import defpackage.r6b;
import defpackage.u31;
import defpackage.ua8;
import defpackage.wja;
import defpackage.zg0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ChangeTransform extends Transition {
    public static final String[] I = {"android:changeTransform:matrix", "android:changeTransform:transforms", "android:changeTransform:parentMatrix"};
    public static final u31 J = new u31("nonTranslations", 6, float[].class);
    public static final u31 K = new u31("translations", 7, PointF.class);
    public static final boolean L = true;
    public final boolean F;
    public final boolean G;
    public final Matrix H;

    public ChangeTransform(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        this.F = true;
        this.G = true;
        this.H = new Matrix();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n39.g);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        this.F = !f6c.x(xmlPullParser, "reparentWithOverlay") ? true : typedArrayObtainStyledAttributes.getBoolean(1, true);
        this.G = f6c.x(xmlPullParser, "reparent") ? typedArrayObtainStyledAttributes.getBoolean(0, true) : true;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void N(wja wjaVar) {
        View view = wjaVar.b;
        HashMap map = wjaVar.a;
        if (view.getVisibility() == 8) {
            return;
        }
        map.put("android:changeTransform:parent", view.getParent());
        map.put("android:changeTransform:transforms", new h41(view));
        Matrix matrix = view.getMatrix();
        map.put("android:changeTransform:matrix", (matrix == null || matrix.isIdentity()) ? null : new Matrix(matrix));
        if (this.G) {
            Matrix matrix2 = new Matrix();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            bfb.a.e0(viewGroup, matrix2);
            matrix2.preTranslate(-viewGroup.getScrollX(), -viewGroup.getScrollY());
            map.put("android:changeTransform:parentMatrix", matrix2);
            map.put("android:changeTransform:intermediateMatrix", view.getTag(R.id.transition_transform));
            map.put("android:changeTransform:intermediateParentMatrix", view.getTag(R.id.parent_matrix));
        }
    }

    @Override // androidx.transition.Transition
    public final void d(wja wjaVar) {
        N(wjaVar);
    }

    @Override // androidx.transition.Transition
    public final void g(wja wjaVar) {
        N(wjaVar);
        View view = wjaVar.b;
        if (L) {
            return;
        }
        ((ViewGroup) view.getParent()).startViewTransition(view);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // androidx.transition.Transition
    public final Animator k(ViewGroup viewGroup, wja wjaVar, wja wjaVar2) {
        int i2;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder;
        Object obj;
        ObjectAnimator objectAnimator;
        int i3;
        p84 p84Var;
        boolean z;
        p84 p84Var2;
        o84 o84Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        ObjectAnimator objectAnimator2;
        boolean z2;
        int i4;
        int i5;
        int i6;
        int iIntValue;
        o84 o84Var2;
        m84 m84Var;
        cf cfVar;
        wja wjaVarN;
        if (wjaVar == null) {
            return null;
        }
        View view = wjaVar.b;
        HashMap map = wjaVar.a;
        if (wjaVar2 == null) {
            return null;
        }
        View view2 = wjaVar2.b;
        HashMap map2 = wjaVar2.a;
        if (!map.containsKey("android:changeTransform:parent") || !map2.containsKey("android:changeTransform:parent")) {
            return null;
        }
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeTransform:parent");
        View view3 = (ViewGroup) map2.get("android:changeTransform:parent");
        boolean z3 = this.G && (!(v(viewGroup2) && v(view3)) ? viewGroup2 == view3 : !((wjaVarN = n(viewGroup2, true)) == null || view3 != wjaVarN.b));
        Matrix matrix = (Matrix) map.get("android:changeTransform:intermediateMatrix");
        if (matrix != null) {
            map.put("android:changeTransform:matrix", matrix);
        }
        Matrix matrix2 = (Matrix) map.get("android:changeTransform:intermediateParentMatrix");
        if (matrix2 != null) {
            map.put("android:changeTransform:parentMatrix", matrix2);
        }
        if (z3) {
            Matrix matrix3 = (Matrix) map2.get("android:changeTransform:parentMatrix");
            view2.setTag(R.id.parent_matrix, matrix3);
            Matrix matrix4 = this.H;
            matrix4.reset();
            matrix3.invert(matrix4);
            Matrix matrix5 = (Matrix) map.get("android:changeTransform:matrix");
            if (matrix5 == null) {
                matrix5 = new Matrix();
                map.put("android:changeTransform:matrix", matrix5);
            }
            matrix5.postConcat((Matrix) map.get("android:changeTransform:parentMatrix"));
            matrix5.postConcat(matrix4);
        }
        Matrix matrix6 = (Matrix) map.get("android:changeTransform:matrix");
        Matrix matrix7 = (Matrix) map2.get("android:changeTransform:matrix");
        if (matrix6 == null) {
            matrix6 = q96.a;
        }
        if (matrix7 == null) {
            matrix7 = q96.a;
        }
        if (matrix6.equals(matrix7)) {
            obj = "android:changeTransform:parentMatrix";
            objectAnimatorOfPropertyValuesHolder = null;
            i2 = 2;
        } else {
            h41 h41Var = (h41) map2.get("android:changeTransform:transforms");
            view2.setTranslationX(0.0f);
            view2.setTranslationY(0.0f);
            WeakHashMap weakHashMap = d7b.a;
            r6b.w(view2, 0.0f);
            view2.setScaleX(1.0f);
            view2.setScaleY(1.0f);
            view2.setRotationX(0.0f);
            view2.setRotationY(0.0f);
            view2.setRotation(0.0f);
            float[] fArr = new float[9];
            matrix6.getValues(fArr);
            float[] fArr2 = new float[9];
            matrix7.getValues(fArr2);
            g41 g41Var = new g41(view2, fArr);
            i2 = 2;
            kq3 kq3Var = new kq3(0);
            kq3Var.b = new float[9];
            objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(g41Var, PropertyValuesHolder.ofObject(J, kq3Var, fArr, fArr2), ua8.a(K, this.x.a(fArr[2], fArr[5], fArr2[2], fArr2[5])));
            obj = "android:changeTransform:parentMatrix";
            view2 = view2;
            f41 f41Var = new f41(view2, h41Var, g41Var, matrix7, z3, this.F);
            objectAnimatorOfPropertyValuesHolder.addListener(f41Var);
            objectAnimatorOfPropertyValuesHolder.addPauseListener(f41Var);
        }
        boolean z4 = L;
        if (z3 && objectAnimatorOfPropertyValuesHolder != null && this.F) {
            Matrix matrix8 = new Matrix((Matrix) map2.get(obj));
            bfb.a.f0(viewGroup, matrix8);
            if (Build.VERSION.SDK_INT == 28) {
                if (!cf.f) {
                    try {
                        cf.g();
                        Method declaredMethod = cf.c.getDeclaredMethod("addGhost", View.class, ViewGroup.class, Matrix.class);
                        cf.e = declaredMethod;
                        declaredMethod.setAccessible(true);
                    } catch (NoSuchMethodException e) {
                        Log.i("GhostViewApi21", "Failed to retrieve addGhost method", e);
                    }
                    cf.f = true;
                }
                Method method = cf.e;
                if (method != null) {
                    try {
                        cfVar = new cf((View) method.invoke(null, view2, viewGroup, matrix8), 5);
                    } catch (IllegalAccessException unused) {
                        cfVar = null;
                    } catch (InvocationTargetException e2) {
                        kd4.k(e2.getCause());
                        return null;
                    }
                } else {
                    cfVar = null;
                }
                objectAnimator = objectAnimatorOfPropertyValuesHolder;
                z = z4;
                m84Var = cfVar;
            } else {
                int i7 = p84.g;
                if (!(view2.getParent() instanceof ViewGroup)) {
                    zg0.p("Ghosted views must be parented by a ViewGroup");
                    return null;
                }
                int i8 = o84.c;
                o84 o84Var3 = (o84) viewGroup.getTag(R.id.ghost_view_holder);
                p84 p84Var3 = (p84) view2.getTag(R.id.ghost_view);
                if (p84Var3 == null || (o84Var2 = (o84) p84Var3.getParent()) == o84Var3) {
                    i3 = 0;
                    p84Var = p84Var3;
                } else {
                    i3 = p84Var3.d;
                    o84Var2.removeView(p84Var3);
                    p84Var = null;
                }
                if (p84Var == null) {
                    p84 p84Var4 = new p84(view2);
                    p84Var4.e = matrix8;
                    if (o84Var3 == null) {
                        o84 o84Var4 = new o84(viewGroup.getContext());
                        o84Var4.setClipChildren(false);
                        o84Var4.a = viewGroup;
                        viewGroup.setTag(R.id.ghost_view_holder, o84Var4);
                        viewGroup.getOverlay().add(o84Var4);
                        o84Var4.b = true;
                        o84Var = o84Var4;
                    } else {
                        ViewGroup viewGroup3 = o84Var3.a;
                        if (!o84Var3.b) {
                            j2b.h("This GhostViewHolder is detached!");
                            return null;
                        }
                        viewGroup3.getOverlay().remove(o84Var3);
                        viewGroup3.getOverlay().add(o84Var3);
                        o84Var = o84Var3;
                    }
                    bfb.a(o84Var, o84Var.getLeft(), o84Var.getTop(), viewGroup.getWidth() + o84Var.getLeft(), viewGroup.getHeight() + o84Var.getTop());
                    bfb.a(p84Var4, p84Var4.getLeft(), p84Var4.getTop(), viewGroup.getWidth() + p84Var4.getLeft(), viewGroup.getHeight() + p84Var4.getTop());
                    ArrayList arrayList3 = new ArrayList();
                    o84.a(p84Var4.c, arrayList3);
                    ArrayList arrayList4 = new ArrayList();
                    int childCount = o84Var.getChildCount() - 1;
                    int i9 = 0;
                    while (i9 <= childCount) {
                        int i10 = (i9 + childCount) / 2;
                        o84.a(((p84) o84Var.getChildAt(i10)).c, arrayList4);
                        if (arrayList3.isEmpty() || arrayList4.isEmpty()) {
                            arrayList = arrayList3;
                            arrayList2 = arrayList4;
                            objectAnimator2 = objectAnimatorOfPropertyValuesHolder;
                            z2 = z4;
                        } else {
                            objectAnimator2 = objectAnimatorOfPropertyValuesHolder;
                            z2 = z4;
                            if (arrayList3.get(0) != arrayList4.get(0)) {
                                arrayList = arrayList3;
                            } else {
                                int iMin = Math.min(arrayList3.size(), arrayList4.size());
                                int i11 = 1;
                                while (true) {
                                    if (i11 < iMin) {
                                        View view4 = (View) arrayList3.get(i11);
                                        arrayList = arrayList3;
                                        View view5 = (View) arrayList4.get(i11);
                                        if (view4 != view5) {
                                            ViewGroup viewGroup4 = (ViewGroup) view4.getParent();
                                            int childCount2 = viewGroup4.getChildCount();
                                            if (n84.a(view4) == n84.a(view5)) {
                                                arrayList2 = arrayList4;
                                                int i12 = 0;
                                                while (true) {
                                                    if (i12 < childCount2) {
                                                        int i13 = childCount2;
                                                        i6 = childCount;
                                                        if (Build.VERSION.SDK_INT >= 29) {
                                                            iIntValue = j9b.a(viewGroup4, i12);
                                                            i12 = i12;
                                                            i5 = i2;
                                                        } else {
                                                            if (!lu0.o) {
                                                                try {
                                                                    Class[] clsArr = new Class[i2];
                                                                    Class cls = Integer.TYPE;
                                                                    clsArr[0] = cls;
                                                                    clsArr[1] = cls;
                                                                    Method declaredMethod2 = ViewGroup.class.getDeclaredMethod("getChildDrawingOrder", clsArr);
                                                                    lu0.n = declaredMethod2;
                                                                    declaredMethod2.setAccessible(true);
                                                                } catch (NoSuchMethodException unused2) {
                                                                }
                                                                lu0.o = true;
                                                            }
                                                            Method method2 = lu0.n;
                                                            if (method2 != null) {
                                                                i5 = 2;
                                                                try {
                                                                    Object[] objArr = new Object[2];
                                                                    try {
                                                                        objArr[0] = Integer.valueOf(viewGroup4.getChildCount());
                                                                        objArr[1] = Integer.valueOf(i12);
                                                                        iIntValue = ((Integer) method2.invoke(viewGroup4, objArr)).intValue();
                                                                    } catch (IllegalAccessException | InvocationTargetException unused3) {
                                                                        iIntValue = i12;
                                                                    }
                                                                } catch (IllegalAccessException | InvocationTargetException unused4) {
                                                                }
                                                            } else {
                                                                i5 = 2;
                                                            }
                                                            iIntValue = i12;
                                                        }
                                                        View childAt = viewGroup4.getChildAt(iIntValue);
                                                        if (childAt != view4) {
                                                            if (childAt != view5) {
                                                                i12++;
                                                                i2 = i5;
                                                                childCount2 = i13;
                                                                childCount = i6;
                                                            }
                                                        }
                                                    }
                                                    i9 = i10 + 1;
                                                    i4 = i6;
                                                }
                                            } else if (n84.a(view4) <= n84.a(view5)) {
                                                arrayList2 = arrayList4;
                                                i5 = i2;
                                            }
                                            i4 = i10 - 1;
                                        } else {
                                            i11++;
                                            arrayList3 = arrayList;
                                            childCount = childCount;
                                        }
                                    } else {
                                        arrayList = arrayList3;
                                        arrayList2 = arrayList4;
                                        i6 = childCount;
                                        i5 = i2;
                                        if (arrayList2.size() == iMin) {
                                            i9 = i10 + 1;
                                            i4 = i6;
                                        } else {
                                            i4 = i10 - 1;
                                        }
                                    }
                                    arrayList2.clear();
                                    arrayList3 = arrayList;
                                    i2 = i5;
                                    childCount = i4;
                                    arrayList4 = arrayList2;
                                    objectAnimatorOfPropertyValuesHolder = objectAnimator2;
                                    z4 = z2;
                                }
                            }
                            arrayList2 = arrayList4;
                        }
                        i6 = childCount;
                        i5 = i2;
                        i9 = i10 + 1;
                        i4 = i6;
                        arrayList2.clear();
                        arrayList3 = arrayList;
                        i2 = i5;
                        childCount = i4;
                        arrayList4 = arrayList2;
                        objectAnimatorOfPropertyValuesHolder = objectAnimator2;
                        z4 = z2;
                    }
                    objectAnimator = objectAnimatorOfPropertyValuesHolder;
                    z = z4;
                    if (i9 < 0 || i9 >= o84Var.getChildCount()) {
                        o84Var.addView(p84Var4);
                    } else {
                        o84Var.addView(p84Var4, i9);
                    }
                    p84Var4.d = i3;
                    p84Var2 = p84Var4;
                } else {
                    objectAnimator = objectAnimatorOfPropertyValuesHolder;
                    z = z4;
                    p84Var.e = matrix8;
                    p84Var2 = p84Var;
                }
                p84Var2.d++;
                m84Var = p84Var2;
            }
            if (m84Var != null) {
                m84Var.f((ViewGroup) map.get("android:changeTransform:parent"), view);
                Transition transition = this;
                while (true) {
                    Transition transition2 = transition.f274i;
                    if (transition2 == null) {
                        break;
                    }
                    transition = transition2;
                }
                e41 e41Var = new e41();
                e41Var.b = view2;
                e41Var.c = m84Var;
                transition.a(e41Var);
                if (z) {
                    if (view != view2) {
                        bfb.b(view, 0.0f);
                    }
                    bfb.b(view2, 1.0f);
                }
            }
        } else {
            objectAnimator = objectAnimatorOfPropertyValuesHolder;
            if (!z4) {
                viewGroup2.endViewTransition(view);
            }
        }
        return objectAnimator;
    }

    @Override // androidx.transition.Transition
    public final String[] q() {
        return I;
    }
}
