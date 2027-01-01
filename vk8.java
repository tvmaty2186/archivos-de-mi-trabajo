package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableNativeMap;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.scroll.ScrollEventType;
import com.facebook.react.views.virtual.view.ReactVirtualView;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class vk8 {
    public static final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public static final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public static int c = 250;
    public static boolean d;

    public static final void a(FrameLayout frameLayout) {
        Iterator it = b.iterator();
        it.getClass();
        while (it.hasNext()) {
            ReactVirtualView reactVirtualView = (ReactVirtualView) ((WeakReference) it.next()).get();
            if (reactVirtualView != null && frameLayout.equals(reactVirtualView.C)) {
                reactVirtualView.J = true;
                reactVirtualView.r(false);
            }
        }
    }

    public static final void b(FrameLayout frameLayout) {
        Iterator it = a.iterator();
        it.getClass();
        while (it.hasNext()) {
            ReactVirtualView reactVirtualView = (ReactVirtualView) ((WeakReference) it.next()).get();
            if (reactVirtualView != null && frameLayout.equals(reactVirtualView.C)) {
                reactVirtualView.r(false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(ViewGroup viewGroup, ScrollEventType scrollEventType, float f, float f2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (scrollEventType == ScrollEventType.SCROLL) {
            ok8 ok8Var = (ok8) viewGroup;
            if (ok8Var.getScrollEventThrottle() >= Math.max(17L, jCurrentTimeMillis - ok8Var.getLastScrollDispatchTime())) {
                return;
            }
        }
        View childAt = viewGroup.getChildAt(0);
        if (childAt == null) {
            return;
        }
        Iterator it = CollectionsKt.q0(a).iterator();
        while (it.hasNext()) {
            ReactVirtualView reactVirtualView = (ReactVirtualView) ((WeakReference) it.next()).get();
            if (reactVirtualView != null && viewGroup.equals(reactVirtualView.C)) {
                reactVirtualView.r(false);
            }
        }
        Context context = viewGroup.getContext();
        context.getClass();
        ReactContext reactContext = (ReactContext) context;
        int iX = jr0.x(reactContext);
        EventDispatcher eventDispatcherS = jr0.s(reactContext, viewGroup.getId());
        if (eventDispatcherS != null) {
            n38 n38Var = g79.r;
            eventDispatcherS.d(tv.N(iX, viewGroup.getId(), scrollEventType, viewGroup.getScrollX(), viewGroup.getScrollY(), f, f2, childAt.getWidth(), childAt.getHeight(), viewGroup.getWidth(), viewGroup.getHeight()));
            if (scrollEventType == ScrollEventType.SCROLL) {
                ((ok8) viewGroup).setLastScrollDispatchTime(jCurrentTimeMillis);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final View d(FrameLayout frameLayout, View view, int i2) {
        FabricUIManager fabricUIManager;
        Integer numFindNextFocusableElement;
        int iIntValue;
        int[] relativeAncestorList;
        view.getClass();
        Context context = frameLayout.getContext();
        context.getClass();
        UIManager uIManagerZ = jr0.z((ReactContext) context, 2, true);
        if (uIManagerZ == null || (numFindNextFocusableElement = (fabricUIManager = (FabricUIManager) uIManagerZ).findNextFocusableElement(frameLayout.getId(), view.getId(), i2)) == null || (relativeAncestorList = fabricUIManager.getRelativeAncestorList(frameLayout.getChildAt(0).getId(), (iIntValue = numFindNextFocusableElement.intValue()))) == null) {
            return null;
        }
        LinkedHashSet linkedHashSetP = oz.P(relativeAncestorList);
        linkedHashSetP.add(numFindNextFocusableElement);
        ((hh8) frameLayout).g(linkedHashSetP);
        return frameLayout.findViewById(iIntValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void e(ViewGroup viewGroup) {
        tk8 reactScrollViewScrollState = ((pk8) viewGroup).getReactScrollViewScrollState();
        int i2 = reactScrollViewScrollState.b;
        Point point = reactScrollViewScrollState.c;
        int i3 = point.x;
        int i4 = point.y;
        pv9 stateWrapper = ((rk8) viewGroup).getStateWrapper();
        if (stateWrapper != null) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putDouble("contentOffsetLeft", jr0.S(i3));
            writableNativeMap.putDouble("contentOffsetTop", jr0.S(i4));
            writableNativeMap.putDouble("scrollAwayPaddingTop", jr0.S(i2));
            stateWrapper.updateState(writableNativeMap);
        }
    }

    public static final int f(Context context) {
        if (!d) {
            d = true;
            try {
                sk8 sk8Var = new sk8(context);
                sk8Var.a = 250;
                sk8Var.startScroll(0, 0, 0, 0);
                c = sk8Var.a;
            } catch (Throwable unused) {
            }
        }
        return c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int g(FrameLayout frameLayout, int i2, int i3, int i4) {
        tk8 reactScrollViewScrollState = ((pk8) frameLayout).getReactScrollViewScrollState();
        return (!reactScrollViewScrollState.e || (reactScrollViewScrollState.d && ((i3 - i2) * (i4 != 0 ? i4 / Math.abs(i4) : 0) > 0))) ? i3 : i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void h(FrameLayout frameLayout, pv9 pv9Var) {
        ReadableNativeMap stateData;
        pv9Var.getClass();
        pk8 pk8Var = (pk8) frameLayout;
        if (pk8Var.getReactScrollViewScrollState().g || (stateData = pv9Var.getStateData()) == null) {
            return;
        }
        int iU = (int) jr0.U((float) stateData.getDouble("contentOffsetLeft"));
        int iU2 = (int) jr0.U((float) stateData.getDouble("contentOffsetTop"));
        int iU3 = (int) jr0.U((float) stateData.getDouble("scrollAwayPaddingTop"));
        tk8 reactScrollViewScrollState = pk8Var.getReactScrollViewScrollState();
        Point point = reactScrollViewScrollState.a;
        Point point2 = reactScrollViewScrollState.c;
        boolean z = reactScrollViewScrollState.d;
        boolean z2 = reactScrollViewScrollState.e;
        float f = reactScrollViewScrollState.f;
        boolean z3 = reactScrollViewScrollState.g;
        point.getClass();
        point2.getClass();
        tk8 tk8Var = new tk8(point, iU3, point2, z, z2, f, z3);
        point2.set(iU, iU2);
        pk8Var.setReactScrollViewScrollState(tk8Var);
    }

    public static final void i(ViewGroup viewGroup) {
        NativeAnimatedModule nativeAnimatedModule;
        Context context = viewGroup.getContext();
        ReactContext reactContext = context instanceof ReactContext ? (ReactContext) context : null;
        if (reactContext == null || (nativeAnimatedModule = (NativeAnimatedModule) reactContext.getNativeModule(NativeAnimatedModule.class)) == null) {
            return;
        }
        nativeAnimatedModule.userDrivenScrollEnded(viewGroup.getId());
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0028, code lost:
    
        if (r3.equals(com.tiktok.util.TTConst.TRACK_TYPE_AUTO) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int j(java.lang.String r3) {
        /*
            r0 = 1
            if (r3 == 0) goto L41
            int r1 = r3.hashCode()
            r2 = -1414557169(0xffffffffabaf920f, float:-1.2475037E-12)
            if (r1 == r2) goto L2b
            r2 = 3005871(0x2dddaf, float:4.212122E-39)
            if (r1 == r2) goto L22
            r2 = 104712844(0x63dca8c, float:3.5695757E-35)
            if (r1 == r2) goto L17
            goto L33
        L17:
            java.lang.String r1 = "never"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L20
            goto L33
        L20:
            r3 = 2
            return r3
        L22:
            java.lang.String r1 = "auto"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L33
            goto L41
        L2b:
            java.lang.String r1 = "always"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L3f
        L33:
            java.lang.String r1 = "wrong overScrollMode: "
            java.lang.String r3 = r1.concat(r3)
            java.lang.String r1 = "ReactNative"
            defpackage.xi3.o(r1, r3)
            return r0
        L3f:
            r3 = 0
            return r3
        L41:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk8.j(java.lang.String):int");
    }

    public static final int k(String str) {
        if (str == null) {
            return 0;
        }
        if ("start".equalsIgnoreCase(str)) {
            return 1;
        }
        if (TtmlNode.CENTER.equalsIgnoreCase(str)) {
            return 2;
        }
        if (TtmlNode.END.equals(str)) {
            return 3;
        }
        xi3.o("ReactNative", "wrong snap alignment value: ".concat(str));
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Point l(FrameLayout frameLayout, int i2, int i3, int i4, int i5) {
        tk8 reactScrollViewScrollState = ((pk8) frameLayout).getReactScrollViewScrollState();
        OverScroller overScroller = new OverScroller(frameLayout.getContext());
        overScroller.setFriction(1.0f - reactScrollViewScrollState.f);
        int width = (frameLayout.getWidth() - frameLayout.getPaddingStart()) - frameLayout.getPaddingEnd();
        int height = (frameLayout.getHeight() - frameLayout.getPaddingBottom()) - frameLayout.getPaddingTop();
        Point point = reactScrollViewScrollState.a;
        overScroller.fling(g(frameLayout, frameLayout.getScrollX(), point.x, i2), g(frameLayout, frameLayout.getScrollY(), point.y, i3), i2, i3, 0, i4, 0, i5, width / 2, height / 2);
        return new Point(overScroller.getFinalX(), overScroller.getFinalY());
    }

    public static final void m(ReactVirtualView reactVirtualView) {
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = b;
        Iterator it = copyOnWriteArrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            ReactVirtualView reactVirtualView2 = (ReactVirtualView) weakReference.get();
            if (reactVirtualView2 == null || reactVirtualView2 == reactVirtualView) {
                arrayList.add(weakReference);
            }
        }
        copyOnWriteArrayList.removeAll(arrayList);
    }

    public static final void n(ReactVirtualView reactVirtualView) {
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = a;
        Iterator it = copyOnWriteArrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            ReactVirtualView reactVirtualView2 = (ReactVirtualView) weakReference.get();
            if (reactVirtualView2 == null || reactVirtualView2 == reactVirtualView) {
                arrayList.add(weakReference);
            }
        }
        copyOnWriteArrayList.removeAll(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void o(FrameLayout frameLayout, int i2, int i3) {
        nk8 nk8Var = (nk8) frameLayout;
        ValueAnimator flingAnimator = nk8Var.getFlingAnimator();
        if (flingAnimator.getListeners() == null || flingAnimator.getListeners().size() == 0) {
            nk8Var.getFlingAnimator().addListener(new uk8(frameLayout, 1));
        }
        ((pk8) frameLayout).getReactScrollViewScrollState().a.set(i2, i3);
        int scrollX = frameLayout.getScrollX();
        int scrollY = frameLayout.getScrollY();
        if (scrollX != i2) {
            nk8Var.d(scrollX, i2);
        }
        if (scrollY != i3) {
            nk8Var.d(scrollY, i3);
        }
    }

    public static final void p(ViewGroup viewGroup) {
        q(viewGroup, viewGroup.getScrollX(), viewGroup.getScrollY());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void q(ViewGroup viewGroup, int i2, int i3) {
        if (e94.x(viewGroup.getId()) == 1 || ((rk8) viewGroup).getStateWrapper() == null) {
            return;
        }
        tk8 reactScrollViewScrollState = ((pk8) viewGroup).getReactScrollViewScrollState();
        reactScrollViewScrollState.g = true;
        Point point = reactScrollViewScrollState.c;
        if (point.equals(i2, i3)) {
            return;
        }
        point.set(i2, i3);
        e(viewGroup);
    }
}
