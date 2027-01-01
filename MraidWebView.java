package io.bidmachine.iab.mraid;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import defpackage.bxb;
import defpackage.ci2;
import defpackage.fo4;
import defpackage.fp6;
import defpackage.fra;
import defpackage.jp6;
import defpackage.l92;
import defpackage.mqb;
import defpackage.op6;
import defpackage.pp6;
import defpackage.rqb;
import defpackage.sya;
import defpackage.uu5;
import defpackage.x20;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001eJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lio/bidmachine/iab/mraid/MraidWebView;", "Landroid/webkit/WebView;", "", "muted", "", "setAudioMuted", "(Z)V", "Lio/bidmachine/iab/mraid/h;", "getController", "()Lio/bidmachine/iab/mraid/h;", "", "getClickTimeMs", "()J", "Landroid/graphics/Point;", "getClickPoint", "()Landroid/graphics/Point;", "Ljp6;", "b", "Ljp6;", "getMraidScreenMetrics", "()Ljp6;", "mraidScreenMetrics", "Lpp6;", "c", "Lpp6;", "getMraidWebViewListener", "()Lpp6;", "setMraidWebViewListener", "(Lpp6;)V", "mraidWebViewListener", "uu5", "bidmachine-android-sdk_bb_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
@SuppressLint({"SetJavaScriptEnabled"})
public final class MraidWebView extends WebView {
    public static final io.bidmachine.iab.mraid.f g = new io.bidmachine.iab.mraid.f();
    public final rqb a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final jp6 mraidScreenMetrics;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public pp6 mraidWebViewListener;
    public boolean d;
    public boolean e;
    public final WeakReference f;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class b extends Lambda implements Function0 {
        public static final b a = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "onPause";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class c extends Lambda implements Function0 {
        public static final c a = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "onResume";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class d extends Lambda implements Function0 {
        final /* synthetic */ Configuration a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Configuration configuration) {
            super(0);
            this.a = configuration;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            String str;
            int i2 = this.a.orientation;
            Handler handler = sya.a;
            if (i2 == 0) {
                str = "UNDEFINED";
            } else if (i2 != 1) {
                str = i2 != 2 ? "UNKNOWN" : "LANDSCAPE";
            } else {
                str = "PORTRAIT";
            }
            return "onConfigurationChanged: ".concat(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class e extends Lambda implements Function0 {
        final /* synthetic */ boolean a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z) {
            super(0);
            this.a = z;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "setAudioMuted: " + this.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class f extends Lambda implements Function0 {
        public static final f a = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "setAudioMuted: not supported";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MraidWebView(Context context, h hVar) {
        super(context);
        context.getClass();
        this.a = new rqb(context);
        this.mraidScreenMetrics = new jp6(context);
        this.f = new WeakReference(hVar);
        setScrollContainer(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollbarOverlay(false);
        setHorizontalScrollBarEnabled(false);
        setHorizontalScrollbarOverlay(false);
        setScrollBarStyle(33554432);
        setFocusableInTouchMode(false);
        setOnTouchListener(new uu5(this, 1));
        setWebChromeClient(g);
        WebSettings settings = getSettings();
        settings.setSupportZoom(false);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        setBackgroundColor(0);
    }

    private final void setAudioMuted(boolean muted) {
        try {
            boolean zF = bxb.F("MUTE_AUDIO");
            fp6 fp6Var = io.bidmachine.iab.mraid.e.a;
            if (zF) {
                mqb.h(this, muted);
                e eVar = new e(muted);
                fp6Var.getClass();
                l92.f(fp6Var, 3, "MraidWebView", eVar, null, 8);
                return;
            }
            f fVar = f.a;
            fVar.getClass();
            fp6Var.getClass();
            l92.f(fp6Var, 5, "MraidWebView", fVar, null, 8);
        } catch (Throwable th) {
            io.bidmachine.iab.mraid.e.d("MraidWebView", th);
        }
    }

    public final void a() {
        io.bidmachine.iab.mraid.e.b("MraidWebView", b.a);
        try {
            onPause();
        } catch (Throwable th) {
            io.bidmachine.iab.mraid.e.d("MraidWebView", th);
        }
        setAudioMuted(true);
    }

    public final void b() {
        io.bidmachine.iab.mraid.e.b("MraidWebView", c.a);
        try {
            onResume();
        } catch (Throwable th) {
            io.bidmachine.iab.mraid.e.d("MraidWebView", th);
        }
        setAudioMuted(false);
    }

    public final void c() {
        boolean z;
        pp6 pp6Var;
        if (!this.d || this.e) {
            return;
        }
        Context context = getContext();
        context.getClass();
        Object parent = getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view == null) {
            view = this;
        }
        DisplayMetrics displayMetricsE = ci2.e(context);
        int i2 = displayMetricsE.widthPixels;
        int i3 = displayMetricsE.heightPixels;
        jp6 jp6Var = this.mraidScreenMetrics;
        Rect rect = jp6Var.b;
        Rect rect2 = jp6Var.c;
        if (rect.width() == i2 && rect.height() == i3) {
            z = false;
        } else {
            rect.set(0, 0, i2, i3);
            x20.O(rect2, rect, jp6Var.a);
            z = true;
        }
        int[] iArr = new int[2];
        View viewE = io.bidmachine.iab.mraid.e.e(context, view);
        View view2 = viewE instanceof ViewGroup ? (ViewGroup) viewE : null;
        if (view2 == null) {
            view2 = view;
        }
        view2.getLocationOnScreen(iArr);
        boolean zA = jp6Var.a(jp6Var.d, jp6Var.e, iArr[0], iArr[1], view2.getWidth(), view2.getHeight()) | z;
        view.getLocationOnScreen(iArr);
        boolean zA2 = zA | jp6Var.a(jp6Var.f3416h, jp6Var.f3417i, iArr[0], iArr[1], view.getWidth(), view.getHeight());
        getLocationOnScreen(iArr);
        if ((!zA2 && !jp6Var.a(jp6Var.f, jp6Var.g, iArr[0], iArr[1], getWidth(), getHeight())) || (pp6Var = this.mraidWebViewListener) == null) {
            return;
        }
        h hVar = (h) ((fo4) pp6Var).a;
        if (!hVar.f.get() || hVar.l == MraidViewState.HIDDEN) {
            return;
        }
        Rect rect3 = jp6Var.e;
        StringBuilder sb = new StringBuilder("mraid.setScreenSize(");
        sb.append(rect2.width());
        sb.append(',');
        sb.append(rect2.height());
        sb.append(");mraid.setMaxSize(");
        sb.append(rect3.width());
        sb.append(',');
        sb.append(rect3.height());
        sb.append(");mraid.setCurrentPosition(");
        Rect rect4 = jp6Var.g;
        sb.append(sya.i(rect4));
        sb.append(");mraid.setDefaultPosition(");
        sb.append(sya.i(jp6Var.f3417i));
        sb.append(");mraid.fireSizeChangeEvent(");
        sb.append(rect4.width() + "," + rect4.height());
        sb.append(");");
        hVar.g(sb.toString());
    }

    @Override // android.webkit.WebView
    public final void destroy() {
        this.d = false;
        this.e = true;
        try {
            stopLoading();
            loadUrl("");
            a();
            removeAllViews();
            super.destroy();
        } catch (Throwable th) {
            io.bidmachine.iab.mraid.e.d("MraidWebView", th);
        }
        this.f.clear();
    }

    @Nullable
    public final Point getClickPoint() {
        return this.a.a.c;
    }

    public final long getClickTimeMs() {
        return this.a.a.b;
    }

    @Nullable
    public final h getController() {
        return (h) this.f.get();
    }

    @NotNull
    public final jp6 getMraidScreenMetrics() {
        return this.mraidScreenMetrics;
    }

    @Nullable
    public final pp6 getMraidWebViewListener() {
        return this.mraidWebViewListener;
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        d dVar = new d(configuration);
        fp6 fp6Var = io.bidmachine.iab.mraid.e.a;
        fp6Var.getClass();
        l92.f(fp6Var, 3, "MraidWebView", dVar, null, 8);
        fra.a(new op6(this, 1));
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        fra.a(new op6(this, 0));
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        if (i2 == 0) {
            b();
        } else {
            a();
        }
    }

    @Override // android.view.View
    public final boolean overScrollBy(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z) {
        return false;
    }

    public final void setMraidWebViewListener(@Nullable pp6 pp6Var) {
        this.mraidWebViewListener = pp6Var;
    }

    @Override // android.webkit.WebView, android.view.View
    public final void computeScroll() {
    }
}
