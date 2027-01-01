package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.appcompat.widget.AppCompatEditText;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.newleaf.app.android.victor.R;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d7b {
    public static WeakHashMap a = null;
    public static Field b = null;
    public static boolean c = false;
    public static final int[] d = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
    public static final m6b e = new ue7() { // from class: m6b
        @Override // defpackage.ue7
        public final rp1 a(rp1 rp1Var) {
            return rp1Var;
        }
    };
    public static final o6b f = new o6b();

    public static hdb a(View view) {
        if (a == null) {
            a = new WeakHashMap();
        }
        hdb hdbVar = (hdb) a.get(view);
        if (hdbVar != null) {
            return hdbVar;
        }
        hdb hdbVar2 = new hdb(view);
        a.put(view, hdbVar2);
        return hdbVar2;
    }

    public static ktb b(View view, ktb ktbVar) {
        WindowInsets windowInsetsG = ktbVar.g();
        if (windowInsetsG != null) {
            WindowInsets windowInsetsA = p6b.a(view, windowInsetsG);
            if (!windowInsetsA.equals(windowInsetsG)) {
                return ktb.h(windowInsetsA, view);
            }
        }
        return ktbVar;
    }

    public static r3 c(View view) {
        View.AccessibilityDelegate accessibilityDelegateD = d(view);
        if (accessibilityDelegateD == null) {
            return null;
        }
        return accessibilityDelegateD instanceof q3 ? ((q3) accessibilityDelegateD).a : new r3(accessibilityDelegateD);
    }

    public static View.AccessibilityDelegate d(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return x6b.a(view);
        }
        if (c) {
            return null;
        }
        if (b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                c = true;
                return null;
            }
        }
        try {
            Object obj = b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            c = true;
            return null;
        }
    }

    public static CharSequence e(View view) {
        return (CharSequence) new n6b(1).d(view);
    }

    public static ArrayList f(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static String[] g(AppCompatEditText appCompatEditText) {
        return Build.VERSION.SDK_INT >= 31 ? z6b.a(appCompatEditText) : (String[]) appCompatEditText.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static otb h(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return y6b.c(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return new otb(window, view);
                }
                return null;
            }
        }
        return null;
    }

    public static void i(int i2, View view) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = e(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z ? 32 : VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
                accessibilityEventObtain.setContentChangeTypes(i2);
                if (z) {
                    accessibilityEventObtain.getText().add(e(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i2 != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i2);
                        return;
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e2);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i2);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(e(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    public static ktb j(View view, ktb ktbVar) {
        WindowInsets windowInsetsG = ktbVar.g();
        if (windowInsetsG != null) {
            WindowInsets windowInsetsB = p6b.b(view, windowInsetsG);
            if (!windowInsetsB.equals(windowInsetsG)) {
                return ktb.h(windowInsetsB, view);
            }
        }
        return ktbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static rp1 k(View view, rp1 rp1Var) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Objects.toString(rp1Var);
            view.getClass();
            view.getId();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return z6b.b(view, rp1Var);
        }
        te7 te7Var = (te7) view.getTag(R.id.tag_on_receive_content_listener);
        ue7 ue7Var = e;
        if (te7Var == null) {
            if (view instanceof ue7) {
                ue7Var = (ue7) view;
            }
            return ue7Var.a(rp1Var);
        }
        rp1 rp1VarA = ((lba) te7Var).a(view, rp1Var);
        if (rp1VarA == null) {
            return null;
        }
        if (view instanceof ue7) {
            ue7Var = (ue7) view;
        }
        return ue7Var.a(rp1VarA);
    }

    public static void l(int i2, View view) {
        ArrayList arrayListF = f(view);
        for (int i3 = 0; i3 < arrayListF.size(); i3++) {
            if (((f4) arrayListF.get(i3)).b() == i2) {
                arrayListF.remove(i3);
                return;
            }
        }
    }

    public static void m(View view, f4 f4Var, String str, w4 w4Var) {
        if (w4Var == null && str == null) {
            l(f4Var.b(), view);
            i(0, view);
            return;
        }
        f4 f4VarA = f4Var.a(str, w4Var);
        r3 r3VarC = c(view);
        if (r3VarC == null) {
            r3VarC = new r3();
        }
        o(view, r3VarC);
        l(f4VarA.b(), view);
        f(view).add(f4VarA);
        i(0, view);
    }

    public static void n(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i2, int i3) {
        if (Build.VERSION.SDK_INT >= 29) {
            x6b.d(view, context, iArr, attributeSet, typedArray, i2, i3);
        }
    }

    public static void o(View view, r3 r3Var) {
        if (r3Var == null && (d(view) instanceof q3)) {
            r3Var = new r3();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(r3Var == null ? null : r3Var.c());
    }

    public static void p(View view, CharSequence charSequence) {
        new n6b(1).e(view, charSequence);
        o6b o6bVar = f;
        if (charSequence == null) {
            o6bVar.a.remove(view);
            view.removeOnAttachStateChangeListener(o6bVar);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(o6bVar);
        } else {
            o6bVar.a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(o6bVar);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(o6bVar);
            }
        }
    }
}
