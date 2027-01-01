package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.coordinatorlayout.widget.c;
import com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout;
import com.google.android.material.snackbar.Snackbar$SnackbarLayout;
import com.newleaf.app.android.victor.manager.k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class rea {
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static WeakReference b = new WeakReference(null);

    public static void a(ViewGroup viewGroup, View view, ktb ktbVar, int i2, int i3) {
        float f;
        float f2;
        WeakHashMap weakHashMap = d7b.a;
        ktb ktbVarA = s6b.a(viewGroup);
        if (ktbVarA != null) {
            ktbVar = ktbVarA;
        }
        itb itbVar = ktbVar.a;
        wy4 wy4VarF = itbVar.f(135);
        wy4 wy4VarF2 = itbVar.p(8) ? itbVar.f(8) : wy4.e;
        View rootView = viewGroup.getRootView();
        if (rootView.getWidth() <= 0 || rootView.getHeight() <= 0 || viewGroup.getWidth() <= 0 || viewGroup.getHeight() <= 0) {
            return;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        rootView.getLocationOnScreen(iArr);
        viewGroup.getLocationOnScreen(iArr2);
        int paddingLeft = viewGroup.getPaddingLeft() + (iArr2[0] - iArr[0]);
        int paddingTop = viewGroup.getPaddingTop() + (iArr2[1] - iArr[1]);
        int width = (viewGroup.getWidth() + (iArr2[0] - iArr[0])) - viewGroup.getPaddingRight();
        int height = (viewGroup.getHeight() + (iArr2[1] - iArr[1])) - viewGroup.getPaddingBottom();
        int iMax = Math.max(paddingLeft, wy4VarF.a);
        int iMax2 = Math.max(paddingTop, wy4VarF.b);
        int iMin = Math.min(width, rootView.getWidth() - wy4VarF.c);
        int iMin2 = Math.min(height, rootView.getHeight() - Math.max(wy4VarF.d, wy4VarF2.d));
        if (iMin <= iMax || iMin2 <= iMax2) {
            return;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i2, viewGroup.getLayoutDirection()) & 7;
        if (absoluteGravity == 3) {
            f = iMax - paddingLeft;
        } else if (absoluteGravity == 5) {
            f = iMin - width;
        } else {
            f = absoluteGravity == 1 ? ((((iMax + iMin) - paddingLeft) - width) / 2.0f) + 0.0f : 0.0f;
        }
        int i4 = i2 & 112;
        if (i4 == 48) {
            f2 = (iMax2 - paddingTop) + i3;
        } else {
            f2 = i4 == 80 ? (iMin2 - height) - i3 : ((((iMax2 + iMin2) - paddingTop) - height) / 2.0f) + i3;
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }

    public static ViewGroup b(Activity activity) {
        ViewGroup viewGroup;
        ArrayList arrayList = ro9.c;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                viewGroup = null;
                break;
            }
            Dialog dialog = (Dialog) ((WeakReference) arrayList.get(size)).get();
            if (dialog == null) {
                arrayList.remove(size);
            } else {
                Window window = dialog.getWindow();
                if (ro9.a(dialog) == activity && dialog.isShowing() && window != null) {
                    View viewFindViewById = window.findViewById(R.id.content);
                    if ((viewFindViewById instanceof ViewGroup) && viewFindViewById.isShown()) {
                        WeakHashMap weakHashMap = d7b.a;
                        if (viewFindViewById.isAttachedToWindow()) {
                            viewGroup = (ViewGroup) viewFindViewById;
                            break;
                        }
                    }
                }
            }
        }
        if (viewGroup != null) {
            return viewGroup;
        }
        View viewFindViewById2 = activity.findViewById(R.id.content);
        if (viewFindViewById2 instanceof ViewGroup) {
            return (ViewGroup) viewFindViewById2;
        }
        return null;
    }

    public static void c(String str) {
        d(os6.a.d(), str, 2000, 80, z69.a(63.0f), "showBottomToast");
    }

    public static void d(Activity activity, String str, int i2, int i3, int i4, String str2) {
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 31 ? activity.isInPictureInPictureMode() : false) {
            return;
        }
        if (k.k.r().getSnackbar_toast_switch()) {
            if (str == null) {
                return;
            }
            f(com.newleaf.app.android.victor.R.layout.toast_custom_layout, i3, i4, i2, new qf(str, 12), activity, null, str2);
            return;
        }
        mwb mwbVar = new mwb(activity);
        mwbVar.c(com.newleaf.app.android.victor.R.layout.toast_custom_layout);
        mwbVar.f = i2;
        if (mwbVar.e && i2 != 0) {
            Handler handler = mwb.f3677h;
            handler.removeCallbacksAndMessages(mwbVar);
            jea jeaVar = new jea(mwbVar);
            long j = mwbVar.f;
            if (j < 0) {
                j = 0;
            }
            handler.postAtTime(jeaVar, mwbVar, SystemClock.uptimeMillis() + j);
        }
        View view = mwbVar.b;
        if (view == null) {
            j2b.h("Please setup view");
            return;
        }
        ((TextView) view.findViewById(R.id.message)).setText(str);
        mwbVar.b(i3);
        WindowManager.LayoutParams layoutParams = mwbVar.d;
        layoutParams.x = 0;
        if (mwbVar.e) {
            mwbVar.d();
        }
        layoutParams.y = i4;
        if (mwbVar.e) {
            mwbVar.d();
        }
        abc.E("xtoast_window_show", "ToastUtils", str2, new rz9(mwbVar, 8));
    }

    public static void e(Activity activity, int i2, int i3, int i4, qea qeaVar) {
        if (activity == null || activity.isDestroyed() || activity.isFinishing() || i2 <= 0) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 31 ? activity.isInPictureInPictureMode() : false) {
            return;
        }
        if (k.k.r().getSnackbar_toast_switch()) {
            f(i2, i3, i4, 3000, qeaVar, activity, null, "showCustomToast");
            return;
        }
        mwb mwbVar = new mwb(activity);
        mwbVar.c(i2);
        mwbVar.f = 3000;
        if (mwbVar.e) {
            Handler handler = mwb.f3677h;
            handler.removeCallbacksAndMessages(mwbVar);
            jea jeaVar = new jea(mwbVar);
            long j = mwbVar.f;
            if (j < 0) {
                j = 0;
            }
            handler.postAtTime(jeaVar, mwbVar, SystemClock.uptimeMillis() + j);
        }
        mwbVar.b(i3);
        WindowManager.LayoutParams layoutParams = mwbVar.d;
        layoutParams.x = 0;
        if (mwbVar.e) {
            mwbVar.d();
        }
        layoutParams.y = i4;
        if (mwbVar.e) {
            mwbVar.d();
        }
        qeaVar.c(mwbVar.b);
        abc.E("xtoast_window_show", "ToastUtils", "showCustomToast", new rz9(mwbVar, 8));
    }

    public static void f(final int i2, final int i3, final int i4, final int i5, final qea qeaVar, final Activity activity, final Dialog dialog, final String str) {
        if (activity == null || i2 <= 0) {
            return;
        }
        a.post(new Runnable() { // from class: oea
            /* JADX WARN: Code duplicated, block: B:96:0x01b5  */
            @Override // java.lang.Runnable
            public final void run() {
                Dialog dialog2;
                int i6;
                Toast toast;
                ViewGroup viewGroupB;
                Activity activity2 = activity;
                Dialog dialog3 = dialog;
                int i7 = i5;
                int i8 = i2;
                qea qeaVar2 = qeaVar;
                int i9 = i3;
                int i10 = i4;
                String str2 = str;
                try {
                    if (activity2.isDestroyed() || activity2.isFinishing()) {
                        return;
                    }
                    if (!(Build.VERSION.SDK_INT >= 31 ? activity2.isInPictureInPictureMode() : false) && os6.a.d() == activity2) {
                        if (dialog3 != null) {
                            Window window = dialog3.getWindow();
                            View viewFindViewById = window != null ? window.findViewById(R.id.content) : null;
                            if (dialog3.isShowing() && (viewFindViewById instanceof ViewGroup)) {
                                viewGroupB = (ViewGroup) viewFindViewById;
                            }
                            return;
                        }
                        viewGroupB = rea.b(activity2);
                        if (viewGroupB == null) {
                            return;
                        }
                        WeakHashMap weakHashMap = d7b.a;
                        if (!viewGroupB.isAttachedToWindow()) {
                            return;
                        }
                        po9 po9Var = (po9) rea.b.get();
                        if (po9Var != null) {
                            po9Var.a(3);
                        }
                        po9 po9VarG = po9.g("", i7, viewGroupB);
                        BaseTransientBottomBar$SnackbarBaseLayout baseTransientBottomBar$SnackbarBaseLayout = po9VarG.f3636i;
                        Snackbar$SnackbarLayout snackbar$SnackbarLayout = (Snackbar$SnackbarLayout) baseTransientBottomBar$SnackbarBaseLayout;
                        snackbar$SnackbarLayout.setBackgroundColor(0);
                        int i11 = 0;
                        float fMax = 0.0f;
                        while (i11 < viewGroupB.getChildCount()) {
                            View childAt = viewGroupB.getChildAt(i11);
                            dialog2 = dialog3;
                            try {
                                if (!(childAt instanceof Snackbar$SnackbarLayout)) {
                                    fMax = Math.max(fMax, childAt.getZ());
                                }
                                i11++;
                                dialog3 = dialog2;
                            } catch (Exception e) {
                                e = e;
                            }
                        }
                        dialog2 = dialog3;
                        snackbar$SnackbarLayout.setElevation(fMax + z69.a(1.0f));
                        snackbar$SnackbarLayout.setPadding(0, 0, 0, 0);
                        snackbar$SnackbarLayout.setMinimumWidth(0);
                        snackbar$SnackbarLayout.setMinimumHeight(0);
                        View viewInflate = LayoutInflater.from(activity2).inflate(i8, (ViewGroup) snackbar$SnackbarLayout, false);
                        qeaVar2.c(viewInflate);
                        snackbar$SnackbarLayout.removeAllViews();
                        snackbar$SnackbarLayout.addView(viewInflate, new FrameLayout.LayoutParams(-2, -2, 17));
                        ViewGroup.LayoutParams layoutParams = snackbar$SnackbarLayout.getLayoutParams();
                        layoutParams.width = -2;
                        layoutParams.height = -2;
                        int i12 = (8388615 & i9) == 0 ? i9 | 1 : i9;
                        if ((i12 & 112) == 0) {
                            i12 |= 16;
                        }
                        if (layoutParams instanceof c) {
                            ((c) layoutParams).c = i12;
                        } else if (layoutParams instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams).gravity = i12;
                        }
                        snackbar$SnackbarLayout.setLayoutParams(layoutParams);
                        if ((i12 & 112) == 48) {
                            snackbar$SnackbarLayout.setTranslationY(i10);
                        }
                        i6 = 1;
                        try {
                            baseTransientBottomBar$SnackbarBaseLayout.setAnimationMode(1);
                            po9VarG.l = true;
                            r6b.u(snackbar$SnackbarLayout, new xv7(i12, i10, 2, viewGroupB));
                            ktb ktbVarA = s6b.a(viewGroupB);
                            if (ktbVarA != null) {
                                rea.a(viewGroupB, snackbar$SnackbarLayout, ktbVarA, i12, i10);
                            }
                            pea peaVar = new pea();
                            if (po9VarG.t == null) {
                                po9VarG.t = new ArrayList();
                            }
                            po9VarG.t.add(peaVar);
                            rea.b = new WeakReference(po9VarG);
                            abc.E("snackbar_window_show", "ToastUtils", str2, new rz9(po9VarG, 10));
                            return;
                        } catch (Exception e2) {
                            e = e2;
                        }
                    }
                    return;
                } catch (Exception e3) {
                    e = e3;
                    dialog2 = dialog3;
                }
                i6 = 1;
                rea.b.clear();
                rv.C("ToastUtils", "show Snackbar failed: " + e);
                if (dialog2 != null) {
                    return;
                }
                int i13 = i7 > 2000 ? i6 : 0;
                if (activity2 != null) {
                    try {
                        if (activity2.isDestroyed() || activity2.isFinishing() || i8 <= 0) {
                            toast = null;
                        } else {
                            if (Build.VERSION.SDK_INT >= 31 ? activity2.isInPictureInPictureMode() : false) {
                                toast = null;
                            } else {
                                View viewInflate2 = View.inflate(activity2, i8, null);
                                toast = new Toast(activity2);
                                toast.setDuration(i13);
                                toast.setGravity(i9, 0, i10);
                                toast.setView(viewInflate2);
                                qeaVar2.c(viewInflate2);
                            }
                        }
                    } catch (Exception e4) {
                        yz0.n(e4, "fallback system Toast failed: ", "ToastUtils");
                        return;
                    }
                } else {
                    toast = null;
                }
                if (toast != null) {
                    abc.E("toast_window_show", "ToastUtils", str2, new rz9(toast, 9));
                }
            }
        });
    }

    public static void g(int i2) {
        h(os6.a.d(), i2);
    }

    public static void h(Activity activity, int i2) {
        i(activity, ji1.o(i2));
    }

    public static void i(Activity activity, String str) {
        d(activity, str, 2000, 17, 0, "showToast");
    }

    public static void j(String str) {
        i(os6.a.d(), str);
    }

    public static void k(String str) {
        d(os6.a.d(), str, 5000, 17, 0, "showToastByTime");
    }

    public static void l(int i2) {
        String strO = ji1.o(i2);
        Activity activityD = os6.a.d();
        Toast toast = null;
        if (activityD != null && !activityD.isDestroyed() && !activityD.isFinishing()) {
            if (!(Build.VERSION.SDK_INT >= 31 ? activityD.isInPictureInPictureMode() : false)) {
                View viewInflate = View.inflate(activityD, com.newleaf.app.android.victor.R.layout.toast_custom_layout, null);
                Toast toast2 = new Toast(activityD);
                toast2.setDuration(0);
                toast2.setGravity(17, 0, 0);
                toast2.setView(viewInflate);
                ((TextView) viewInflate.findViewById(R.id.message)).setText(strO);
                toast = toast2;
            }
        }
        if (toast != null) {
            abc.E("toast_window_show", "ToastUtils", "showToastApp", new rz9(toast, 9));
        }
    }
}
