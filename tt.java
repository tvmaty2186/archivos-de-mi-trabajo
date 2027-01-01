package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.newleaf.app.android.victor.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class tt implements ud7, kp1 {
    public final /* synthetic */ du a;

    public /* synthetic */ tt(du duVar) {
        this.a = duVar;
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        boolean z;
        boolean z2;
        int iD = ktbVar.d();
        du duVar = this.a;
        Context context = duVar.k;
        int iD2 = ktbVar.d();
        ActionBarContextView actionBarContextView = duVar.v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) duVar.v.getLayoutParams();
            boolean z3 = true;
            if (duVar.v.isShown()) {
                if (duVar.c0 == null) {
                    duVar.c0 = new Rect();
                    duVar.d0 = new Rect();
                }
                Rect rect = duVar.c0;
                Rect rect2 = duVar.d0;
                rect.set(ktbVar.b(), ktbVar.d(), ktbVar.c(), ktbVar.a());
                ViewGroup viewGroup = duVar.A;
                if (Build.VERSION.SDK_INT >= 29) {
                    boolean z4 = cfb.a;
                    zeb.a(viewGroup, rect, rect2);
                } else {
                    if (!cfb.a) {
                        cfb.a = true;
                        try {
                            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                            cfb.b = declaredMethod;
                            if (!declaredMethod.isAccessible()) {
                                cfb.b.setAccessible(true);
                            }
                        } catch (NoSuchMethodException unused) {
                        }
                    }
                    Method method = cfb.b;
                    if (method != null) {
                        try {
                            method.invoke(viewGroup, rect, rect2);
                        } catch (Exception unused2) {
                        }
                    }
                }
                int i2 = rect.top;
                int i3 = rect.left;
                int i4 = rect.right;
                ViewGroup viewGroup2 = duVar.A;
                WeakHashMap weakHashMap = d7b.a;
                ktb ktbVarA = s6b.a(viewGroup2);
                int iB = ktbVarA == null ? 0 : ktbVarA.b();
                int iC = ktbVarA == null ? 0 : ktbVarA.c();
                if (marginLayoutParams.topMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.leftMargin = i3;
                    marginLayoutParams.rightMargin = i4;
                    z2 = true;
                }
                if (i2 <= 0 || duVar.C != null) {
                    View view2 = duVar.C;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i5 = marginLayoutParams2.height;
                        int i6 = marginLayoutParams.topMargin;
                        if (i5 != i6 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            duVar.C.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    duVar.C = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    duVar.A.addView(duVar.C, -1, layoutParams);
                }
                View view4 = duVar.C;
                z3 = view4 != null;
                if (z3 && view4.getVisibility() != 0) {
                    View view5 = duVar.C;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & 8192) != 0 ? pq1.getColor(context, R.color.abc_decor_view_status_guard_light) : pq1.getColor(context, R.color.abc_decor_view_status_guard));
                }
                if (!duVar.H && z3) {
                    iD2 = 0;
                }
                z = z3;
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                duVar.v.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = duVar.C;
        if (view6 != null) {
            view6.setVisibility(z ? 0 : 8);
        }
        return d7b.j(view, iD != iD2 ? ktbVar.f(ktbVar.b(), iD2, ktbVar.c(), ktbVar.a()) : ktbVar);
    }
}
