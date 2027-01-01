package io.bidmachine.iab.mraid;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.a79;
import defpackage.abc;
import defpackage.du4;
import defpackage.dw1;
import defpackage.ew1;
import defpackage.f93;
import defpackage.gl4;
import defpackage.gp6;
import defpackage.hp6;
import defpackage.ki1;
import defpackage.mq5;
import defpackage.nl1;
import defpackage.qxb;
import defpackage.s62;
import defpackage.v57;
import defpackage.wo6;
import defpackage.x20;
import defpackage.xh5;
import defpackage.xo6;
import defpackage.y81;
import defpackage.yo6;
import defpackage.yq4;
import defpackage.yt9;
import defpackage.z81;
import io.bidmachine.rendering.measurer.HtmlMeasurer;
import io.bidmachine.rendering.model.engagedclick.EngagedClickAction;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\u0018\u00002\u00020\u0001:\u0006#$%&''J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R*\u0010\u001d\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u001aR$\u0010\t\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006("}, d2 = {"Lio/bidmachine/iab/mraid/MraidAdView;", "Landroid/widget/FrameLayout;", "Landroid/webkit/WebView;", "getWebView", "()Landroid/webkit/WebView;", "Lhp6;", "getLastOrientationProperties", "()Lhp6;", "Lio/bidmachine/iab/mraid/MraidViewState;", "mraidViewState", "", "setViewState", "(Lio/bidmachine/iab/mraid/MraidViewState;)V", "Lio/bidmachine/iab/mraid/h;", "getCurrentMraidWebViewController", "()Lio/bidmachine/iab/mraid/h;", "", "b", "Ljava/lang/String;", "getBaseUrl", "()Ljava/lang/String;", "baseUrl", "v", "Lio/bidmachine/iab/mraid/h;", "getSecondaryMraidWebViewController", "setSecondaryMraidWebViewController", "(Lio/bidmachine/iab/mraid/h;)V", "getSecondaryMraidWebViewController$annotations", "()V", "secondaryMraidWebViewController", "<set-?>", "w", "Lio/bidmachine/iab/mraid/MraidViewState;", "getMraidViewState", "()Lio/bidmachine/iab/mraid/MraidViewState;", "ee6", "wo6", "xo6", "io/bidmachine/iab/mraid/c", "yo6", "bidmachine-android-sdk_bb_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MraidAdView extends FrameLayout {
    public static final /* synthetic */ int z = 0;
    public final MraidPlacementType a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String baseUrl;
    public final String c;
    public final List d;
    public final f93 e;
    public final xo6 f;
    public final gl4 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final qxb f3159h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f3160i;
    public final AtomicBoolean j;
    public final AtomicBoolean k;
    public final AtomicBoolean l;
    public final AtomicBoolean m;
    public final AtomicBoolean n;
    public final AtomicBoolean o;
    public final GestureDetector p;
    public final gp6 q;
    public final du4 r;
    public final s62 s;
    public final h t;
    public final a u;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public h secondaryMraidWebViewController;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public MraidViewState mraidViewState;
    public boolean x;
    public final io.bidmachine.rendering.internal.detector.engagedclick.b y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MraidAdView(Context context, MraidPlacementType mraidPlacementType, String str, String str2, List list, Long l, List list2, f93 f93Var, xo6 xo6Var, nl1 nl1Var, qxb qxbVar) {
        super(context);
        context.getClass();
        this.a = mraidPlacementType;
        this.baseUrl = str;
        this.c = str2;
        this.d = list2;
        this.e = f93Var;
        this.f = xo6Var;
        this.g = nl1Var;
        this.f3159h = qxbVar;
        long jLongValue = l != null ? l.longValue() : 0L;
        this.f3160i = jLongValue;
        this.j = new AtomicBoolean(false);
        this.k = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
        this.m = new AtomicBoolean(false);
        this.n = new AtomicBoolean(false);
        this.o = new AtomicBoolean(false);
        this.p = new GestureDetector(context, new wo6());
        gp6 gp6Var = new gp6(context, list);
        this.q = gp6Var;
        this.r = new du4(gp6Var);
        this.s = new s62(18);
        h hVar = new h(context, new yo6(this, 0), jLongValue, nl1Var != null ? nl1Var.a(context) : null);
        this.t = hVar;
        this.mraidViewState = MraidViewState.LOADING;
        this.u = new a(new Function0<h>() { // from class: io.bidmachine.iab.mraid.MraidAdView.1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final h invoke() {
                return MraidAdView.this.getCurrentMraidWebViewController();
            }
        }, new Function0<List<? extends a79>>() { // from class: io.bidmachine.iab.mraid.MraidAdView.2
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final List<a79> invoke() {
                return MraidAdView.this.d;
            }
        }, new b(this));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
        MraidWebView mraidWebView = hVar.d;
        addView(mraidWebView, layoutParams);
        if (f93Var != null) {
            mq5.b("MraidAdView", "EngagedClick reporting enabled", false, new Object[0]);
            io.bidmachine.rendering.internal.detector.engagedclick.b bVar = new io.bidmachine.rendering.internal.detector.engagedclick.b(f93Var);
            bVar.f3251i = new WeakReference(mraidWebView);
            this.y = bVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final h getCurrentMraidWebViewController() {
        h hVar = this.secondaryMraidWebViewController;
        return hVar == null ? this.t : hVar;
    }

    public final void a(yq4 yq4Var) {
        boolean z2 = this.j.get();
        xo6 xo6Var = this.f;
        if (!z2) {
            xo6Var.u(this, yq4Var);
        } else if (this.l.get()) {
            xo6Var.y(this, yq4Var);
        } else {
            xo6Var.I(this, yq4Var);
        }
    }

    public final void b(String str, Function1 function1) {
        boolean z2 = true;
        this.n.set(true);
        a aVar = this.u;
        yt9 yt9Var = aVar.f3164i;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        aVar.f3164i = null;
        gp6 gp6Var = (gp6) this.r.a;
        if (str != null) {
            if (str.startsWith("sms")) {
                z2 = gp6Var.a;
            } else if (str.startsWith("tel")) {
                z2 = gp6Var.b;
            } else if (str.startsWith("calendar")) {
                z2 = gp6Var.d;
            } else if (str.startsWith("storePicture")) {
                z2 = gp6Var.e;
            }
        }
        if (z2) {
            io.bidmachine.rendering.internal.detector.engagedclick.b bVar = this.y;
            if (bVar != null) {
                str.getClass();
                int i2 = 0;
                mq5.b("EngagedClick", "External navigation detected: ".concat(str), false, new Object[0]);
                yt9 yt9Var2 = bVar.m;
                if (yt9Var2 != null) {
                    yt9Var2.h(null);
                }
                bVar.m = null;
                ArrayList arrayList = bVar.d;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((xh5) obj).h(null);
                }
                arrayList.clear();
            }
            function1.invoke(str);
        }
    }

    public final void d() {
        io.bidmachine.rendering.internal.detector.engagedclick.b bVar;
        boolean z2 = this.mraidViewState == MraidViewState.EXPANDED;
        this.o.set(false);
        h hVar = this.secondaryMraidWebViewController;
        if (hVar != null) {
            hVar.f();
            this.secondaryMraidWebViewController = null;
        }
        MraidWebView mraidWebView = this.t.d;
        mraidWebView.getClass();
        if (mraidWebView.getParent() != this) {
            try {
                removeAllViews();
                Unit unit = Unit.a;
            } catch (Throwable unused) {
            }
            io.bidmachine.util.e.c(2, mraidWebView, null, this);
        }
        setViewState(MraidViewState.DEFAULT);
        f();
        if (!z2 || (bVar = this.y) == null) {
            return;
        }
        yt9 yt9Var = bVar.m;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        bVar.m = null;
        bVar.d(EngagedClickAction.COLLAPSE);
    }

    public final void e() {
        a aVar = this.u;
        yt9 yt9Var = aVar.f3164i;
        if (yt9Var != null) {
            yt9Var.h(null);
        }
        aVar.f3164i = null;
        io.bidmachine.rendering.internal.detector.engagedclick.b bVar = this.y;
        if (bVar != null) {
            abc.m(bVar.e, null);
            bVar.l = null;
            bVar.m = null;
            bVar.d.clear();
            WeakReference weakReference = bVar.f3251i;
            if (weakReference != null) {
                weakReference.clear();
            }
            bVar.f3251i = null;
        }
        this.t.f();
        h hVar = this.secondaryMraidWebViewController;
        if (hVar != null) {
            hVar.f();
        }
    }

    public final void f() {
        boolean z2 = this.x;
        h hVar = this.t;
        MraidWebView mraidWebView = hVar.d;
        if (z2) {
            mraidWebView.b();
        } else {
            mraidWebView.a();
        }
        if (hVar.f.get()) {
            hVar.d(z2);
        }
        if (this.j.get() && this.x) {
            if (this.k.compareAndSet(false, true)) {
                hVar.g("mraid.fireReadyEvent();");
            }
            if (this.m.compareAndSet(false, true)) {
                io.bidmachine.rendering.internal.detector.engagedclick.b bVar = this.y;
                if (bVar != null && io.bidmachine.rendering.internal.detector.engagedclick.b.o.contains(bVar.f3250h.a)) {
                    mq5.b("EngagedClick", "visualDetect start() PROFILE IS: " + bVar.f3250h.a, false, new Object[0]);
                    if (bVar.a.b != null) {
                        WeakReference weakReference = bVar.f3251i;
                        WebView webView = weakReference != null ? (WebView) weakReference.get() : null;
                        if (webView != null && bVar.f.compareAndSet(false, true)) {
                            mq5.b("EngagedClick", "startVisualDetect profile: " + bVar.f3250h.a, false, new Object[0]);
                            bVar.j = 0.0d;
                            bVar.k = 0.0d;
                            bVar.l = bVar.a(webView, 300L);
                        }
                    }
                }
                this.f.s(this);
            }
        }
    }

    public final void g(z81 z81Var) {
        y81 y81Var;
        Object obj;
        z81Var.getClass();
        a aVar = this.u;
        aVar.getClass();
        h hVar = (h) aVar.a.invoke();
        int measuredWidth = hVar.d.getMeasuredWidth();
        int measuredHeight = hVar.d.getMeasuredHeight();
        String str = z81Var.a;
        if (str != null) {
            try {
                LinkedHashMap linkedHashMapW = x20.W(new JSONObject(str));
                Object obj2 = linkedHashMapW.get("spread");
                Map map = obj2 instanceof Map ? (Map) obj2 : null;
                Object obj3 = linkedHashMapW.get(TtmlNode.CENTER);
                PointF pointFJ = v57.j(obj3 instanceof Map ? (Map) obj3 : null);
                if (pointFJ == null) {
                    pointFJ = y81.d;
                }
                PointF pointFJ2 = v57.j(map);
                if (pointFJ2 == null) {
                    pointFJ2 = y81.e;
                }
                y81Var = new y81(pointFJ, pointFJ2, (map == null || (obj = map.get("seed")) == null) ? null : x20.V(obj));
            } catch (Exception unused) {
                y81Var = new y81();
            }
        } else {
            Integer num = z81Var.b;
            if (num != null) {
                int iIntValue = num.intValue();
                Integer num2 = z81Var.c;
                num2.getClass();
                int iIntValue2 = num2.intValue();
                float f = 0.5f;
                float f2 = (iIntValue == 1 || (iIntValue != 5 && iIntValue == 17)) ? 0.5f : 1.0f;
                if (iIntValue2 != 16 && iIntValue2 != 17) {
                    f = iIntValue2 != 80 ? 0.0f : 1.0f;
                }
                y81Var = new y81(new PointF(f2, f), y81.e, null);
            } else {
                y81Var = new y81();
            }
        }
        y81 y81Var2 = y81Var;
        AtomicReference atomicReference = aVar.f3163h;
        MraidAdRedirectHandler$Companion$a mraidAdRedirectHandler$Companion$a = MraidAdRedirectHandler$Companion$a.a;
        MraidAdRedirectHandler$Companion$a mraidAdRedirectHandler$Companion$a2 = MraidAdRedirectHandler$Companion$a.b;
        while (!atomicReference.compareAndSet(mraidAdRedirectHandler$Companion$a, mraidAdRedirectHandler$Companion$a2)) {
            if (atomicReference.get() != mraidAdRedirectHandler$Companion$a) {
                return;
            }
        }
        aVar.f3164i = ki1.C(aVar.f, aVar.e, null, new MraidAdRedirectHandler$a(aVar, y81Var2, measuredWidth, measuredHeight, hVar, null), 2);
    }

    @Nullable
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    @Nullable
    public final hp6 getLastOrientationProperties() {
        return this.t.m;
    }

    @NotNull
    public final MraidViewState getMraidViewState() {
        return this.mraidViewState;
    }

    @Nullable
    public final h getSecondaryMraidWebViewController() {
        return this.secondaryMraidWebViewController;
    }

    @NotNull
    public final WebView getWebView() {
        return this.t.d;
    }

    public final boolean h() {
        return this.a == MraidPlacementType.INTERSTITIAL;
    }

    public final void i(String str) {
        if (str == null) {
            a(new yq4(2, "Html data are null"));
            return;
        }
        f93 f93Var = this.e;
        if (f93Var != null && f93Var.e) {
            ew1 ew1VarA = dw1.a(str);
            mq5.b("MraidAdView", "EngagedClick: reclassified - " + ew1VarA.a + ", source - " + ew1VarA.b, false, new Object[0]);
            io.bidmachine.rendering.internal.detector.engagedclick.b bVar = this.y;
            if (bVar != null) {
                bVar.f3250h = ew1VarA;
            }
        }
        this.t.h(this.baseUrl, str, this.d);
    }

    public final void j() {
        HtmlMeasurer htmlMeasurer = getCurrentMraidWebViewController().c;
        if (htmlMeasurer != null) {
            htmlMeasurer.onClicked();
        }
    }

    public final void k(boolean z2) {
        Unit unit;
        this.x = z2;
        h hVar = this.secondaryMraidWebViewController;
        if (hVar != null) {
            MraidWebView mraidWebView = hVar.d;
            if (z2) {
                mraidWebView.b();
            } else {
                mraidWebView.a();
            }
            if (hVar.f.get()) {
                hVar.d(z2);
            }
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit == null) {
            f();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (this.p.onTouchEvent(motionEvent)) {
            motionEvent.setAction(3);
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setSecondaryMraidWebViewController(@Nullable h hVar) {
        this.secondaryMraidWebViewController = hVar;
    }

    public final void setViewState(@NotNull MraidViewState mraidViewState) {
        mraidViewState.getClass();
        this.mraidViewState = mraidViewState;
        this.t.b(mraidViewState);
        h hVar = this.secondaryMraidWebViewController;
        if (hVar != null) {
            hVar.b(mraidViewState);
        }
    }

    public static /* synthetic */ void getSecondaryMraidWebViewController$annotations() {
    }
}
