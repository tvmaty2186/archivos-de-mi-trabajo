package com.newleaf.app.android.victor.lottery;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.view.floatview.BaseFloatView;
import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import com.newleaf.app.android.victor.webReward.FloatingBoxActionParams;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import defpackage.an5;
import defpackage.b16;
import defpackage.c16;
import defpackage.cd1;
import defpackage.d7b;
import defpackage.e15;
import defpackage.f16;
import defpackage.fo4;
import defpackage.gab;
import defpackage.h16;
import defpackage.i16;
import defpackage.j2b;
import defpackage.jg8;
import defpackage.ktb;
import defpackage.le;
import defpackage.ns;
import defpackage.qc4;
import defpackage.s6b;
import defpackage.t76;
import defpackage.u8b;
import defpackage.vk;
import defpackage.wy4;
import defpackage.xxa;
import defpackage.z02;
import defpackage.z69;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nR$\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/newleaf/app/android/victor/lottery/LotteryFloatingView;", "Lcom/newleaf/app/android/victor/view/floatview/BaseFloatView;", "Landroid/view/View;", "getChildView", "()Landroid/view/View;", "", "getIsCanDrag", "()Z", "", "getAdsorbType", "()I", "value", "N", "Z", "getCloseRequestSent", "closeRequestSent", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class LotteryFloatingView extends BaseFloatView {
    public static final /* synthetic */ int T = 0;
    public float A;
    public float B;
    public final b16 C;
    public final le D;
    public final c16 E;
    public final an5 F;
    public WebFragment2 G;
    public WebPageParams H;
    public EarnRewardWebView I;
    public final ns J;
    public final Handler K;
    public final Handler L;
    public boolean M;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public boolean closeRequestSent;
    public boolean O;
    public int P;
    public ViewTreeObserver Q;
    public final vk R;
    public boolean S;

    public LotteryFloatingView(Activity activity, float f, float f2, b16 b16Var, le leVar, c16 c16Var, an5 an5Var) {
        int dimensionPixelSize;
        super(activity, null);
        this.A = f;
        this.B = f2;
        this.C = b16Var;
        this.D = leVar;
        this.E = c16Var;
        this.F = an5Var;
        this.J = new ns(this, 1);
        this.K = new Handler(Looper.getMainLooper());
        this.L = new Handler(Looper.getMainLooper());
        this.R = new vk(this, 5);
        super.h();
        if (getContext() instanceof EpisodePlayerActivity) {
            dimensionPixelSize = e(160.0f);
        } else {
            dimensionPixelSize = activity.getResources().getDimensionPixelSize(xxa.a.Y() ? R.dimen.main_bottom_navigation_floating_occupied_height : R.dimen.main_bottom_navigation_height) + e(12.0f);
        }
        setMBottomAvoidHeight(dimensionPixelSize);
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public final float c() {
        if (!q()) {
            return 2.0f;
        }
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return 2.0f;
        }
        return (s(viewGroup).left + 0.5f) / getResources().getDisplayMetrics().density;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public final float d() {
        if (!q()) {
            return 2.0f;
        }
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return 2.0f;
        }
        Rect rectS = s(viewGroup);
        int i2 = rectS.left;
        int width = rectS.right - getWidth();
        if (width >= i2) {
            i2 = width;
        }
        boolean z = z69.a;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) AppConfig.INSTANCE.getApplication().getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        return (((displayMetrics.widthPixels - getWidth()) - i2) + 0.5f) / getResources().getDisplayMetrics().density;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public final void f() {
        setLayoutParams(new FrameLayout.LayoutParams(e(this.A + 8.0f), e(this.B + 20.0f), 51));
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public int getAdsorbType() {
        return 1002;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    @NotNull
    public View getChildView() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i2 = gab.r;
        gab gabVar = (gab) z02.c(layoutInflaterFrom, R.layout.view_lottery_floating, this, false);
        gabVar.getClass();
        gabVar.q.setOnClickListener(new e15(this, 3));
        View view = gabVar.d;
        view.getClass();
        return view;
    }

    public final boolean getCloseRequestSent() {
        return this.closeRequestSent;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public boolean getIsCanDrag() {
        return true;
    }

    public final void m() {
        Object obj;
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null || this.M || getWidth() == 0 || viewGroup.getWidth() == 0) {
            return;
        }
        int iE = e(12.0f);
        Rect rectS = s(viewGroup);
        int i2 = rectS.top;
        int height = rectS.bottom - getHeight();
        if (height < i2) {
            height = i2;
        }
        int iE2 = q() ? 0 : e(2.0f);
        int i3 = rectS.left + iE2;
        int width = (rectS.right - getWidth()) - iE2;
        if (width < i3) {
            width = i3;
        }
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        ArrayList arrayList = new ArrayList();
        o(viewGroup, arrayList, iArr);
        if ((getContext() instanceof EpisodePlayerActivity) && !q()) {
            arrayList.add(new Rect(viewGroup.getWidth() - e(72.0f), viewGroup.getHeight() / 3, viewGroup.getWidth(), viewGroup.getHeight() - e(96.0f)));
        }
        int i4 = getResources().getConfiguration().orientation;
        boolean z = i4 == 2 && this.P != 2;
        this.P = i4;
        int i5 = (!z && getX() + ((float) (getWidth() / 2)) < ((float) (viewGroup.getWidth() / 2))) ? i3 : width;
        int iD = jg8.d((int) getY(), i2, height);
        List listI0 = CollectionsKt.i0(CollectionsKt.q0(CollectionsKt.s0(CollectionsKt.b0(jg8.i(new IntRange(i2, height, 1), getHeight() + iE), cd1.i(Integer.valueOf(iD), Integer.valueOf(i2), Integer.valueOf(height))))), new i16(iD));
        Integer numValueOf = Integer.valueOf(i5);
        if (i5 != width) {
            i3 = width;
        }
        Iterator it = cd1.i(numValueOf, Integer.valueOf(i3)).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Iterator it2 = listI0.iterator();
            while (it2.hasNext()) {
                int iIntValue2 = ((Number) it2.next()).intValue();
                Rect rect = new Rect(iIntValue - iE, iIntValue2 - iE, getWidth() + iIntValue + iE, getHeight() + iIntValue2 + iE);
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i6 = 0;
                    do {
                        if (i6 < size) {
                            obj = arrayList.get(i6);
                            i6++;
                        }
                    } while (!Rect.intersects(rect, (Rect) obj));
                }
                setX(iIntValue);
                setY(iIntValue2);
                return;
            }
        }
        setX(i5);
        setY(iD);
    }

    public final void n(boolean z) {
        if (this.M) {
            return;
        }
        this.D.invoke(Boolean.valueOf(z));
    }

    public final void o(ViewGroup viewGroup, ArrayList arrayList, int[] iArr) {
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt != this && childAt.isShown()) {
                if (childAt instanceof BaseFloatView) {
                    Rect rect = new Rect();
                    if (((BaseFloatView) childAt).getGlobalVisibleRect(rect)) {
                        rect.offset(-iArr[0], -iArr[1]);
                        arrayList.add(rect);
                    }
                } else if (childAt instanceof ViewGroup) {
                    o((ViewGroup) childAt, arrayList, iArr);
                }
            }
        }
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setOnFloatClickListener(new fo4(this));
        ViewTreeObserver viewTreeObserver = getRootView().getViewTreeObserver();
        viewTreeObserver.addOnGlobalLayoutListener(this.R);
        this.Q = viewTreeObserver;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver = this.Q;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                viewTreeObserver = null;
            }
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this.R);
            }
        }
        this.Q = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        setMViewWidth(i2);
        setMViewHeight(i3);
        post(new f16(this, 0));
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView, android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        view.getClass();
        motionEvent.getClass();
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            s(viewGroup);
        }
        int i2 = 1;
        if (motionEvent.getActionMasked() == 0) {
            this.O = true;
        }
        boolean zOnTouch = super.onTouch(view, motionEvent);
        if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
            return zOnTouch;
        }
        this.K.postDelayed(new f16(this, i2), 350L);
        return zOnTouch;
    }

    public final void p() {
        if (this.M) {
            return;
        }
        this.M = true;
        setVisibility(8);
        this.K.removeCallbacksAndMessages(null);
        this.L.removeCallbacksAndMessages(null);
        l();
        WebFragment2 webFragment2 = this.G;
        this.G = null;
        this.H = null;
        Context context = getContext();
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        w supportFragmentManager = fragmentActivity != null ? fragmentActivity.getSupportFragmentManager() : null;
        if (supportFragmentManager != null) {
            supportFragmentManager.h0(this.J);
        }
        EarnRewardWebView earnRewardWebView = this.I;
        if (earnRewardWebView != null) {
            earnRewardWebView.setOnReceiveJsMsg(null);
        }
        this.I = null;
        if (webFragment2 == null || supportFragmentManager == null || supportFragmentManager.J) {
            ViewParent parent = getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(this);
                return;
            }
            return;
        }
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
        aVar.k(webFragment2);
        f16 f16Var = new f16(this, 2);
        if (aVar.g) {
            j2b.h("This transaction is already being added to the back stack");
            return;
        }
        aVar.f4534h = false;
        if (aVar.q == null) {
            aVar.q = new ArrayList();
        }
        aVar.q.add(f16Var);
        aVar.f(true);
    }

    public final boolean q() {
        if (!(getContext() instanceof EpisodePlayerActivity)) {
            return false;
        }
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        return activity != null && u8b.n(activity);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    public final void r(String str) {
        Integer num;
        if (this.M || this.closeRequestSent) {
            return;
        }
        if (!this.S) {
            n(false);
            return;
        }
        WebFragment2 webFragment2 = this.G;
        if (webFragment2 == null) {
            return;
        }
        int iHashCode = str.hashCode();
        int i2 = 1;
        if (iHashCode != -1565006896) {
            if (iHashCode != -1530089740) {
                if (iHashCode == -1066831526 && str.equals("vip_valid")) {
                    num = 2;
                } else {
                    num = null;
                }
            } else if (str.equals("gashapon_status")) {
                num = 1;
            } else {
                num = null;
            }
        } else if (str.equals("native_close")) {
            num = 5;
        } else {
            num = null;
        }
        Map mapC = num != null ? t76.c(new Pair("floating_disappears_reason", Integer.valueOf(num.intValue()))) : null;
        this.closeRequestSent = true;
        setVisibility(8);
        this.K.postDelayed(new h16(this, str, i2), 10000L);
        String json = qc4.a.toJson(new NativeProtocol(null, 0, null, "floatingBoxAction", new FloatingBoxActionParams("close", null, mapC, 2, null), 7, null));
        json.getClass();
        webFragment2.w(json);
    }

    public final Rect s(ViewGroup viewGroup) {
        int dimensionPixelSize;
        if (!q()) {
            setMTopAvoidHeight(getTopAvoidHeight());
            if (getContext() instanceof EpisodePlayerActivity) {
                dimensionPixelSize = e(160.0f);
            } else {
                Context context = getContext();
                context.getClass();
                dimensionPixelSize = context.getResources().getDimensionPixelSize(xxa.a.Y() ? R.dimen.main_bottom_navigation_floating_occupied_height : R.dimen.main_bottom_navigation_height) + e(12.0f);
            }
            setMBottomAvoidHeight(dimensionPixelSize);
            return new Rect(0, getMTopAvoidHeight(), viewGroup.getWidth(), viewGroup.getHeight() - getMBottomAvoidHeight());
        }
        WeakHashMap weakHashMap = d7b.a;
        ktb ktbVarA = s6b.a(viewGroup);
        wy4 wy4VarF = ktbVarA != null ? ktbVarA.a.f(135) : null;
        View rootView = viewGroup.getRootView();
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        rootView.getLocationOnScreen(iArr);
        viewGroup.getLocationOnScreen(iArr2);
        int i2 = iArr[0] - iArr2[0];
        int i3 = iArr[1] - iArr2[1];
        int iE = e(2.0f) + (wy4VarF != null ? wy4VarF.a : 0);
        int iD = jg8.d(i2 + iE, 0, viewGroup.getWidth());
        int iD2 = jg8.d(i3 + iE, 0, viewGroup.getHeight());
        Rect rect = new Rect(iD, iD2, jg8.d((rootView.getWidth() + i2) - iE, iD, viewGroup.getWidth()), jg8.d((rootView.getHeight() + i3) - iE, iD2, viewGroup.getHeight()));
        setMTopAvoidHeight(rect.top);
        setMBottomAvoidHeight(viewGroup.getBottom() - rect.bottom);
        return rect;
    }

    @Override // com.newleaf.app.android.victor.view.floatview.BaseFloatView
    public final void h() {
    }
}
