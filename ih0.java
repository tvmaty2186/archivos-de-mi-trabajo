package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Message;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.coordinatorlayout.widget.c;
import com.google.android.material.snackbar.BaseTransientBottomBar$Behavior;
import com.google.android.material.snackbar.BaseTransientBottomBar$SnackbarBaseLayout;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ih0 implements Handler.Callback {
    public final /* synthetic */ int a;

    public /* synthetic */ ih0(int i2) {
        this.a = i2;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        byte b = 0;
        switch (this.a) {
            case 0:
                int i2 = message.what;
                if (i2 == 0) {
                    mh0 mh0Var = (mh0) message.obj;
                    BaseTransientBottomBar$SnackbarBaseLayout baseTransientBottomBar$SnackbarBaseLayout = mh0Var.f3636i;
                    if (baseTransientBottomBar$SnackbarBaseLayout.getParent() == null) {
                        ViewGroup.LayoutParams layoutParams = baseTransientBottomBar$SnackbarBaseLayout.getLayoutParams();
                        if (layoutParams instanceof c) {
                            c cVar = (c) layoutParams;
                            BaseTransientBottomBar$Behavior baseTransientBottomBar$Behavior = new BaseTransientBottomBar$Behavior();
                            ab6 ab6Var = baseTransientBottomBar$Behavior.f1062i;
                            ab6Var.getClass();
                            ab6Var.b = mh0Var.v;
                            baseTransientBottomBar$Behavior.b = new h9c(mh0Var, 9);
                            cVar.b(baseTransientBottomBar$Behavior);
                            cVar.g = 80;
                        }
                        ViewGroup viewGroup = mh0Var.g;
                        baseTransientBottomBar$SnackbarBaseLayout.k = true;
                        viewGroup.addView(baseTransientBottomBar$SnackbarBaseLayout);
                        baseTransientBottomBar$SnackbarBaseLayout.k = false;
                        mh0Var.f();
                        baseTransientBottomBar$SnackbarBaseLayout.setVisibility(4);
                    }
                    WeakHashMap weakHashMap = d7b.a;
                    if (baseTransientBottomBar$SnackbarBaseLayout.isLaidOut()) {
                        mh0Var.e();
                        return true;
                    }
                    mh0Var.s = true;
                    return true;
                }
                if (i2 != 1) {
                    return false;
                }
                mh0 mh0Var2 = (mh0) message.obj;
                int i3 = message.arg1;
                BaseTransientBottomBar$SnackbarBaseLayout baseTransientBottomBar$SnackbarBaseLayout2 = mh0Var2.f3636i;
                AccessibilityManager accessibilityManager = mh0Var2.u;
                if ((accessibilityManager != null && ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) || baseTransientBottomBar$SnackbarBaseLayout2.getVisibility() != 0) {
                    mh0Var2.c();
                    return true;
                }
                int i4 = 2;
                if (baseTransientBottomBar$SnackbarBaseLayout2.getAnimationMode() == 1) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    valueAnimatorOfFloat.setInterpolator(mh0Var2.d);
                    valueAnimatorOfFloat.addUpdateListener(new hh0(mh0Var2, b, b));
                    valueAnimatorOfFloat.setDuration(mh0Var2.b);
                    valueAnimatorOfFloat.addListener(new gh0(mh0Var2, i3, b));
                    valueAnimatorOfFloat.start();
                    return true;
                }
                ValueAnimator valueAnimator = new ValueAnimator();
                BaseTransientBottomBar$SnackbarBaseLayout baseTransientBottomBar$SnackbarBaseLayout3 = mh0Var2.f3636i;
                int height = baseTransientBottomBar$SnackbarBaseLayout3.getHeight();
                ViewGroup.LayoutParams layoutParams2 = baseTransientBottomBar$SnackbarBaseLayout3.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    height += ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                }
                valueAnimator.setIntValues(0, height);
                valueAnimator.setInterpolator(mh0Var2.e);
                valueAnimator.setDuration(mh0Var2.c);
                valueAnimator.addListener(new gh0(mh0Var2, i3, i4));
                valueAnimator.addUpdateListener(new hh0(mh0Var2, 3, b));
                valueAnimator.start();
                return true;
            case 1:
                if (message.what != 1) {
                    return false;
                }
                y58 y58Var = (y58) message.obj;
                y58Var.d.l(y58Var);
                return true;
            default:
                if (message.what != 1) {
                    return false;
                }
                ((fw8) message.obj).recycle();
                return true;
        }
    }
}
