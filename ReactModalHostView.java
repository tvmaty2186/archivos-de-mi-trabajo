package com.facebook.react.views.modal;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.view.ReactViewGroup;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.newleaf.app.android.victor.R;
import com.tapjoy.TJAdUnitConstants;
import defpackage.abc;
import defpackage.cd1;
import defpackage.dub;
import defpackage.h09;
import defpackage.j2b;
import defpackage.jr0;
import defpackage.ktb;
import defpackage.ltb;
import defpackage.mh5;
import defpackage.mtb;
import defpackage.nj8;
import defpackage.ntb;
import defpackage.oj8;
import defpackage.ph5;
import defpackage.pk1;
import defpackage.pv9;
import defpackage.qba;
import defpackage.qp9;
import defpackage.qv7;
import defpackage.rv;
import defpackage.sd0;
import defpackage.xi3;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002(RJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R(\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118G@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010'\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010/\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u00103\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00188F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010\u001a\u001a\u0004\b1\u0010\u001c\"\u0004\b2\u0010\u001eR*\u00107\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00188F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010\u001a\u001a\u0004\b5\u0010\u001c\"\u0004\b6\u0010\u001eR.\u0010=\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010\rR*\u0010A\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00188\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010\u001a\u001a\u0004\b?\u0010\u001c\"\u0004\b@\u0010\u001eR(\u0010C\u001a\u0004\u0018\u00010B2\b\u0010C\u001a\u0004\u0018\u00010B8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR(\u0010I\u001a\u0004\u0018\u00010H2\b\u0010I\u001a\u0004\u0018\u00010H8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0014\u0010Q\u001a\u00020N8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006S"}, d2 = {"Lcom/facebook/react/views/modal/ReactModalHostView;", "Landroid/view/ViewGroup;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "", "id", "", "setId", "(I)V", "getChildCount", "()I", "", "testId", "setDialogRootViewGroupTestId", "(Ljava/lang/String;)V", "Landroid/app/Activity;", "getCurrentActivity", "()Landroid/app/Activity;", "Lpk1;", "value", "a", "Lpk1;", "getDialog", "()Lpk1;", "dialog", "", "b", "Z", "getTransparent", "()Z", "setTransparent", "(Z)V", TJAdUnitConstants.String.TRANSPARENT, "Landroid/content/DialogInterface$OnShowListener;", "c", "Landroid/content/DialogInterface$OnShowListener;", "getOnShowListener", "()Landroid/content/DialogInterface$OnShowListener;", "setOnShowListener", "(Landroid/content/DialogInterface$OnShowListener;)V", "onShowListener", "Lnj8;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lnj8;", "getOnRequestCloseListener", "()Lnj8;", "setOnRequestCloseListener", "(Lnj8;)V", "onRequestCloseListener", "e", "getStatusBarTranslucent", "setStatusBarTranslucent", "statusBarTranslucent", "f", "getNavigationBarTranslucent", "setNavigationBarTranslucent", "navigationBarTranslucent", "g", "Ljava/lang/String;", "getAnimationType", "()Ljava/lang/String;", "setAnimationType", "animationType", "h", "getHardwareAccelerated", "setHardwareAccelerated", "hardwareAccelerated", "Lpv9;", "stateWrapper", "getStateWrapper", "()Lpv9;", "setStateWrapper", "(Lpv9;)V", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "eventDispatcher", "getEventDispatcher", "()Lcom/facebook/react/uimanager/events/EventDispatcher;", "setEventDispatcher", "(Lcom/facebook/react/uimanager/events/EventDispatcher;)V", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "contentView", "DialogRootViewGroup", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
public final class ReactModalHostView extends ViewGroup implements LifecycleEventListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public pk1 dialog;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean transparent;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DialogInterface.OnShowListener onShowListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public nj8 onRequestCloseListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean statusBarTranslucent;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean navigationBarTranslucent;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String animationType;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public boolean hardwareAccelerated;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DialogRootViewGroup f942i;
    public boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactModalHostView(qba qbaVar) {
        super(qbaVar);
        qbaVar.getClass();
        this.f942i = new DialogRootViewGroup(qbaVar);
    }

    private final View getContentView() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.addView(this.f942i);
        if (!getStatusBarTranslucent()) {
            frameLayout.setFitsSystemWindows(true);
        }
        return frameLayout;
    }

    private final Activity getCurrentActivity() {
        Context context = getContext();
        context.getClass();
        return ((qba) context).a.getCurrentActivity();
    }

    public final void a() {
        Context baseContext;
        UiThreadUtil.assertOnUiThread();
        pk1 pk1Var = this.dialog;
        if (pk1Var != null) {
            if (pk1Var.isShowing()) {
                Context context = pk1Var.getContext();
                while (!Activity.class.isInstance(context)) {
                    if (!(context instanceof ContextWrapper) || context == (baseContext = ((ContextWrapper) context).getBaseContext())) {
                        context = null;
                        break;
                    }
                    context = baseContext;
                }
                Activity activity = (Activity) context;
                if (activity == null || !activity.isFinishing()) {
                    pk1Var.dismiss();
                }
            }
            this.dialog = null;
            this.j = true;
            ViewParent parent = this.f942i.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeViewAt(0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addChildrenForAccessibility(ArrayList arrayList) {
        arrayList.getClass();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i2) {
        UiThreadUtil.assertOnUiThread();
        this.f942i.addView(view, i2);
    }

    public final void b() {
        Context context = getContext();
        context.getClass();
        ((qba) context).a.removeLifecycleEventListener(this);
        a();
    }

    public final void c() {
        int i2;
        rv mtbVar;
        rv mtbVar2;
        UiThreadUtil.assertOnUiThread();
        if (this.j) {
            a();
        } else if (this.dialog != null) {
            d();
            return;
        }
        this.j = false;
        String str = this.animationType;
        if (Intrinsics.b(str, "fade")) {
            i2 = R.style.Theme_FullScreenDialogAnimatedFade;
        } else {
            i2 = Intrinsics.b(str, "slide") ? R.style.Theme_FullScreenDialogAnimatedSlide : R.style.Theme_FullScreenDialog;
        }
        Activity currentActivity = getCurrentActivity();
        Context context = currentActivity != null ? currentActivity : getContext();
        context.getClass();
        pk1 pk1Var = new pk1(context, i2);
        this.dialog = pk1Var;
        Window window = pk1Var.getWindow();
        if (window == null) {
            zg0.p("Required value was null.");
            return;
        }
        window.setFlags(8, 8);
        pk1Var.setContentView(getContentView());
        d();
        pk1Var.setOnShowListener(this.onShowListener);
        qv7 qv7Var = new qv7(13, this, pk1Var);
        pk1Var.c.a(pk1Var, new sd0(qv7Var, 8));
        pk1Var.setOnKeyListener(new oj8(qv7Var, this));
        window.setSoftInputMode(16);
        if (this.hardwareAccelerated) {
            window.addFlags(16777216);
        }
        if (currentActivity != null && (currentActivity.getWindow().getAttributes().flags & 8192) != 0) {
            window.setFlags(8192, 8192);
        }
        if (currentActivity == null || currentActivity.isFinishing()) {
            return;
        }
        pk1Var.show();
        Activity currentActivity2 = getCurrentActivity();
        if (currentActivity2 != null) {
            pk1 pk1Var2 = this.dialog;
            if (pk1Var2 == null) {
                j2b.h("dialog must exist when we call updateProperties");
                return;
            }
            Window window2 = pk1Var2.getWindow();
            if (window2 == null) {
                j2b.h("dialog must have window when we call updateProperties");
                return;
            }
            Window window3 = currentActivity2.getWindow();
            if (Build.VERSION.SDK_INT > 30) {
                qp9 qp9Var = new qp9(window3.getDecorView());
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 30) {
                    mtbVar = new ntb(window3, qp9Var);
                } else {
                    mtbVar = i3 >= 26 ? new mtb(window3, qp9Var) : new ltb(window3, qp9Var);
                }
                qp9 qp9Var2 = new qp9(window2.getDecorView());
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 30) {
                    mtbVar2 = new ntb(window2, qp9Var2);
                } else {
                    mtbVar2 = i4 >= 26 ? new mtb(window2, qp9Var2) : new ltb(window2, qp9Var2);
                }
                if (dub.c) {
                    mtbVar.m0();
                    mtbVar2.m0();
                }
                mtbVar2.k0(mtbVar.T());
                WindowInsets rootWindowInsets = window3.getDecorView().getRootWindowInsets();
                if (rootWindowInsets != null) {
                    ktb ktbVarH = ktb.h(rootWindowInsets, null);
                    Iterator it = cd1.i(1, 2).iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        if (ktbVarH.a.p(iIntValue)) {
                            mtbVar2.n0(iIntValue);
                        } else {
                            mtbVar2.R(iIntValue);
                        }
                    }
                }
            } else {
                window2.getDecorView().setSystemUiVisibility(window3.getDecorView().getSystemUiVisibility());
            }
        }
        window.clearFlags(8);
    }

    public final void d() {
        pk1 pk1Var = this.dialog;
        if (pk1Var == null) {
            j2b.h("dialog must exist when we call updateProperties");
            return;
        }
        Window window = pk1Var.getWindow();
        if (window == null) {
            j2b.h("dialog must have window when we call updateProperties");
            return;
        }
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null || currentActivity.isFinishing() || currentActivity.isDestroyed()) {
            return;
        }
        try {
            Window window2 = currentActivity.getWindow();
            if (window2 != null) {
                if ((window2.getAttributes().flags & 1024) != 0) {
                    window.addFlags(1024);
                } else {
                    window.clearFlags(1024);
                }
            }
            if (getNavigationBarTranslucent()) {
                dub.a(window);
            } else {
                int i2 = dub.a;
                abc.H(window, true);
                dub.b(window, getStatusBarTranslucent());
            }
            if (this.transparent) {
                window.clearFlags(2);
            } else {
                window.setDimAmount(0.5f);
                window.setFlags(2, 2);
            }
        } catch (IllegalArgumentException e) {
            xi3.h("ReactModalHost", "ReactModalHostView: error while setting window flags: ", e.getMessage());
        }
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        accessibilityEvent.getClass();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        viewStructure.getClass();
        this.f942i.dispatchProvideStructure(viewStructure);
    }

    @Nullable
    public final String getAnimationType() {
        return this.animationType;
    }

    @Override // android.view.ViewGroup
    public final View getChildAt(int i2) {
        return this.f942i.getChildAt(i2);
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        return this.f942i.getChildCount();
    }

    @Nullable
    public final pk1 getDialog() {
        return this.dialog;
    }

    @Nullable
    public final EventDispatcher getEventDispatcher() {
        return this.f942i.getEventDispatcher();
    }

    public final boolean getHardwareAccelerated() {
        return this.hardwareAccelerated;
    }

    public final boolean getNavigationBarTranslucent() {
        return this.navigationBarTranslucent || dub.c;
    }

    @Nullable
    public final nj8 getOnRequestCloseListener() {
        return this.onRequestCloseListener;
    }

    @Nullable
    public final DialogInterface.OnShowListener getOnShowListener() {
        return this.onShowListener;
    }

    @Nullable
    public final pv9 getStateWrapper() {
        return this.f942i.getStateWrapper();
    }

    public final boolean getStatusBarTranslucent() {
        return this.statusBarTranslucent || dub.c;
    }

    public final boolean getTransparent() {
        return this.transparent;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Context context = getContext();
        context.getClass();
        ((qba) context).a.addLifecycleEventListener(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        b();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        c();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        UiThreadUtil.assertOnUiThread();
        if (view != null) {
            this.f942i.removeView(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i2) {
        UiThreadUtil.assertOnUiThread();
        DialogRootViewGroup dialogRootViewGroup = this.f942i;
        dialogRootViewGroup.removeView(dialogRootViewGroup.getChildAt(i2));
    }

    public final void setAnimationType(@Nullable String str) {
        this.animationType = str;
        this.j = true;
    }

    public final void setDialogRootViewGroupTestId(@Nullable String testId) {
        this.f942i.setTag(R.id.react_test_id, testId);
    }

    public final void setEventDispatcher(@Nullable EventDispatcher eventDispatcher) {
        this.f942i.setEventDispatcher$ReactAndroid_release(eventDispatcher);
    }

    public final void setHardwareAccelerated(boolean z) {
        this.hardwareAccelerated = z;
        this.j = true;
    }

    @Override // android.view.View
    public void setId(int id) {
        super.setId(id);
        this.f942i.setId(id);
    }

    public final void setNavigationBarTranslucent(boolean z) {
        this.navigationBarTranslucent = z;
        this.j = this.j || !dub.c;
    }

    public final void setOnRequestCloseListener(@Nullable nj8 nj8Var) {
        this.onRequestCloseListener = nj8Var;
    }

    public final void setOnShowListener(@Nullable DialogInterface.OnShowListener onShowListener) {
        this.onShowListener = onShowListener;
    }

    public final void setStateWrapper(@Nullable pv9 pv9Var) {
        this.f942i.setStateWrapper$ReactAndroid_release(pv9Var);
    }

    public final void setStatusBarTranslucent(boolean z) {
        this.statusBarTranslucent = z;
        this.j = this.j || !dub.c;
    }

    public final void setTransparent(boolean z) {
        this.transparent = z;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002R$\u0010\n\u001a\u0004\u0018\u00010\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/facebook/react/views/modal/ReactModalHostView$DialogRootViewGroup;", "Lcom/facebook/react/views/view/ReactViewGroup;", "Lh09;", "Lpv9;", "v", "Lpv9;", "getStateWrapper$ReactAndroid_release", "()Lpv9;", "setStateWrapper$ReactAndroid_release", "(Lpv9;)V", "stateWrapper", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "w", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "getEventDispatcher$ReactAndroid_release", "()Lcom/facebook/react/uimanager/events/EventDispatcher;", "setEventDispatcher$ReactAndroid_release", "(Lcom/facebook/react/uimanager/events/EventDispatcher;)V", "eventDispatcher", "Lqba;", "getReactContext", "()Lqba;", "reactContext", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DialogRootViewGroup extends ReactViewGroup implements h09 {
        public final mh5 A;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata */
        public pv9 stateWrapper;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata */
        public EventDispatcher eventDispatcher;
        public int x;
        public int y;
        public final ph5 z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DialogRootViewGroup(qba qbaVar) {
            super(qbaVar);
            qbaVar.getClass();
            this.z = new ph5(this);
            if (ReactFeatureFlags.dispatchPointerEvents) {
                this.A = new mh5(this);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final qba getReactContext() {
            Context context = getContext();
            context.getClass();
            return (qba) context;
        }

        @Override // defpackage.h09
        public final void a(ViewGroup viewGroup, MotionEvent motionEvent) {
            motionEvent.getClass();
            EventDispatcher eventDispatcher = this.eventDispatcher;
            if (eventDispatcher != null) {
                this.z.c(motionEvent, eventDispatcher, getReactContext());
                mh5 mh5Var = this.A;
                if (mh5Var != null) {
                    mh5Var.f(viewGroup, motionEvent, eventDispatcher);
                }
            }
        }

        @Override // defpackage.h09
        public final void b(ViewGroup viewGroup, MotionEvent motionEvent) {
            if (this.eventDispatcher != null) {
                ph5 ph5Var = this.z;
                ph5Var.getClass();
                ph5Var.d = false;
            }
            mh5 mh5Var = this.A;
            if (mh5Var != null) {
                mh5Var.a = -1;
            }
        }

        @Nullable
        /* JADX INFO: renamed from: getEventDispatcher$ReactAndroid_release, reason: from getter */
        public final EventDispatcher getEventDispatcher() {
            return this.eventDispatcher;
        }

        @Nullable
        /* JADX INFO: renamed from: getStateWrapper$ReactAndroid_release, reason: from getter */
        public final pv9 getStateWrapper() {
            return this.stateWrapper;
        }

        @Override // com.facebook.react.views.view.ReactViewGroup, android.view.View
        public final boolean onHoverEvent(MotionEvent motionEvent) {
            mh5 mh5Var;
            motionEvent.getClass();
            EventDispatcher eventDispatcher = this.eventDispatcher;
            if (eventDispatcher != null && (mh5Var = this.A) != null) {
                mh5Var.d(motionEvent, eventDispatcher, false);
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            accessibilityNodeInfo.getClass();
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            String str = (String) getTag(R.id.react_test_id);
            if (str != null) {
                accessibilityNodeInfo.setViewIdResourceName(str);
            }
        }

        @Override // android.view.ViewGroup
        public final boolean onInterceptHoverEvent(MotionEvent motionEvent) {
            mh5 mh5Var;
            motionEvent.getClass();
            EventDispatcher eventDispatcher = this.eventDispatcher;
            if (eventDispatcher != null && (mh5Var = this.A) != null) {
                mh5Var.d(motionEvent, eventDispatcher, true);
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            motionEvent.getClass();
            EventDispatcher eventDispatcher = this.eventDispatcher;
            if (eventDispatcher != null) {
                this.z.b(motionEvent, eventDispatcher, getReactContext());
                mh5 mh5Var = this.A;
                if (mh5Var != null) {
                    mh5Var.d(motionEvent, eventDispatcher, true);
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // com.facebook.react.views.view.ReactViewGroup, android.view.View
        public final void onSizeChanged(int i2, int i3, int i4, int i5) {
            super.onSizeChanged(i2, i3, i4, i5);
            this.x = i2;
            this.y = i3;
            float fS = jr0.S(i2);
            float fS2 = jr0.S(i3);
            pv9 pv9Var = this.stateWrapper;
            if (pv9Var == null) {
                getReactContext().runOnNativeModulesQueueThread(new a(this, getReactContext()));
                return;
            }
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putDouble("screenWidth", fS);
            writableNativeMap.putDouble("screenHeight", fS2);
            pv9Var.updateState(writableNativeMap);
        }

        @Override // com.facebook.react.views.view.ReactViewGroup, android.view.View
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            motionEvent.getClass();
            EventDispatcher eventDispatcher = this.eventDispatcher;
            if (eventDispatcher != null) {
                this.z.b(motionEvent, eventDispatcher, getReactContext());
                mh5 mh5Var = this.A;
                if (mh5Var != null) {
                    mh5Var.d(motionEvent, eventDispatcher, false);
                }
            }
            super.onTouchEvent(motionEvent);
            return true;
        }

        public final void setEventDispatcher$ReactAndroid_release(@Nullable EventDispatcher eventDispatcher) {
            this.eventDispatcher = eventDispatcher;
        }

        public final void setStateWrapper$ReactAndroid_release(@Nullable pv9 pv9Var) {
            this.stateWrapper = pv9Var;
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public final void requestDisallowInterceptTouchEvent(boolean z) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
    }
}
