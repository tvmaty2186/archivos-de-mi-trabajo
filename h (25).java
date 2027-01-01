package io.bidmachine.iab.mraid;

import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.util.Base64;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.tapjoy.TJAdUnitConstants;
import defpackage.a79;
import defpackage.cd1;
import defpackage.dv9;
import defpackage.eb3;
import defpackage.ee6;
import defpackage.fo4;
import defpackage.fp6;
import defpackage.gb6;
import defpackage.gl4;
import defpackage.gp6;
import defpackage.hp6;
import defpackage.hx6;
import defpackage.hya;
import defpackage.ij6;
import defpackage.l92;
import defpackage.lu0;
import defpackage.mq5;
import defpackage.pm1;
import defpackage.qqb;
import defpackage.qxb;
import defpackage.syb;
import defpackage.wwa;
import defpackage.x20;
import defpackage.xi5;
import defpackage.xo6;
import defpackage.yo6;
import defpackage.yq4;
import defpackage.zo6;
import io.bidmachine.rendering.measurer.HtmlMeasurer;
import io.bidmachine.rendering.model.ScriptConfig$Type;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h {
    public final c a;
    public final long b;
    public final HtmlMeasurer c;
    public final MraidWebView d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final AtomicBoolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final io.bidmachine.iab.script.b f3167h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final pm1 f3168i;
    public boolean j;
    public boolean k;
    public MraidViewState l;
    public hp6 m;

    public h(Context context, c cVar, long j, HtmlMeasurer htmlMeasurer) {
        context.getClass();
        this.a = cVar;
        this.b = j;
        this.c = htmlMeasurer;
        MraidWebView mraidWebView = new MraidWebView(context, this);
        this.d = mraidWebView;
        this.e = new AtomicBoolean(false);
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.f3167h = new io.bidmachine.iab.script.b(mraidWebView);
        this.f3168i = new pm1(3);
        this.l = MraidViewState.LOADING;
        mraidWebView.setWebViewClient(new g(this));
        mraidWebView.setMraidWebViewListener(new fo4(this));
        if (htmlMeasurer != null) {
            htmlMeasurer.onViewCreated(mraidWebView);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(String str, Map map) {
        h hVar;
        HtmlMeasurer htmlMeasurerA;
        boolean z;
        c cVar = this.a;
        final MraidAdView mraidAdView = cVar.a;
        int iHashCode = str.hashCode();
        fp6 fp6Var = e.a;
        Unit unit = null;
        String string = null;
        String string2 = null;
        switch (iHashCode) {
            case -1886160473:
                if (str.equals("playVideo")) {
                    final String str2 = (String) map.get("url");
                    Function0<String> function0 = new Function0<String>() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$onPlayVideo$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "Callback - onPlayVideo: " + str2;
                        }
                    };
                    fp6Var.getClass();
                    l92.f(fp6Var, 3, "MraidAdView", function0, null, 8);
                    if (str2 != null && str2.length() != 0) {
                        try {
                            xo6 xo6Var = mraidAdView.f;
                            String strDecode = URLDecoder.decode(str2, C.UTF8_NAME);
                            strDecode.getClass();
                            xo6Var.J(mraidAdView, strDecode);
                        } catch (UnsupportedEncodingException e) {
                            e.d("MraidAdView", e);
                            return;
                        }
                        break;
                    }
                }
                break;
            case -1700226527:
                if (str.equals("openPrivacySheet")) {
                    String str3 = (String) map.get("data");
                    if (str3 == null || str3.length() == 0) {
                        MraidWebViewController$h mraidWebViewController$h = new Function0() { // from class: io.bidmachine.iab.mraid.MraidWebViewController$h
                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public final String invoke() {
                                return "data is null or empty";
                            }
                        };
                        mraidWebViewController$h.getClass();
                        fp6Var.getClass();
                        l92.f(fp6Var, 6, "MraidWebViewController", mraidWebViewController$h, null, 8);
                    } else {
                        try {
                            byte[] bArrDecode = Base64.decode(str3, 2);
                            bArrDecode.getClass();
                            cVar.b(new String(bArrDecode, Charsets.UTF_8));
                        } catch (Throwable unused) {
                            MraidWebViewController$i mraidWebViewController$i = new Function0() { // from class: io.bidmachine.iab.mraid.MraidWebViewController$i
                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                                public final String invoke() {
                                    return "data must be base64 encoded json";
                                }
                            };
                            mraidWebViewController$i.getClass();
                            fp6Var.getClass();
                            l92.f(fp6Var, 6, "MraidWebViewController", mraidWebViewController$i, null, 8);
                            return;
                        }
                    }
                    break;
                }
                break;
            case -1289167206:
                if (str.equals("expand")) {
                    final String strDecode2 = (String) map.get("url");
                    long j = this.b;
                    if (j != 0 && System.currentTimeMillis() - this.d.getClickTimeMs() <= j) {
                        Function0<String> function1 = new Function0<String>() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$onExpand$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            @NotNull
                            public final String invoke() {
                                return "Callback - onExpand: " + strDecode2;
                            }
                        };
                        fp6Var.getClass();
                        l92.f(fp6Var, 3, "MraidAdView", function1, null, 8);
                        AtomicBoolean atomicBoolean = mraidAdView.o;
                        xo6 xo6Var2 = mraidAdView.f;
                        if (!mraidAdView.h()) {
                            MraidViewState mraidViewState = mraidAdView.mraidViewState;
                            if (mraidViewState == MraidViewState.DEFAULT || mraidViewState == MraidViewState.RESIZED) {
                                boolean z2 = false;
                                int i2 = 1;
                                if (atomicBoolean.compareAndSet(false, true)) {
                                    xo6Var2.q(mraidAdView);
                                    if (strDecode2 == null || StringsKt.V(strDecode2)) {
                                        hVar = mraidAdView.t;
                                    } else {
                                        try {
                                            strDecode2 = URLDecoder.decode(strDecode2, C.UTF8_NAME);
                                            if (!x20.C(strDecode2)) {
                                                strDecode2 = dv9.l(new StringBuilder(), mraidAdView.baseUrl, strDecode2);
                                            }
                                            Context context = mraidAdView.getContext();
                                            context.getClass();
                                            yo6 yo6Var = new yo6(mraidAdView, i2);
                                            long j2 = mraidAdView.f3160i;
                                            gl4 gl4Var = mraidAdView.g;
                                            if (gl4Var != null) {
                                                Context context2 = mraidAdView.getContext();
                                                context2.getClass();
                                                htmlMeasurerA = gl4Var.a(context2);
                                            } else {
                                                htmlMeasurerA = null;
                                            }
                                            hVar = new h(context, yo6Var, j2, htmlMeasurerA);
                                            mraidAdView.secondaryMraidWebViewController = hVar;
                                        } catch (UnsupportedEncodingException unused2) {
                                            atomicBoolean.set(false);
                                            return;
                                        }
                                    }
                                    if (!xo6Var2.R(mraidAdView, hVar.d, hVar.m, hVar.j)) {
                                        atomicBoolean.set(false);
                                    } else if (strDecode2 == null || StringsKt.V(strDecode2)) {
                                        xo6Var2.K(mraidAdView);
                                    } else {
                                        xo6Var2.n(mraidAdView);
                                        qxb qxbVar = mraidAdView.f3159h;
                                        if (qxbVar != null) {
                                            ee6 ee6Var = new ee6(mraidAdView, 3, hVar, z2);
                                            wwa wwaVarA = io.bidmachine.rendering.model.b.a(kotlin.collections.a.b(strDecode2));
                                            syb sybVar = qxbVar.a;
                                            if (wwaVarA == null) {
                                                mq5.b(sybVar.f.m, ij6.h(')', "Invalid adm url (", strDecode2), true, new Object[0]);
                                            } else {
                                                ((io.bidmachine.rendering.internal.repository.b) sybVar.e).l(wwaVarA, sybVar.d, new gb6(ee6Var));
                                            }
                                            unit = Unit.a;
                                        }
                                        if (unit == null) {
                                            hVar.e.set(false);
                                            hVar.f.set(false);
                                            hVar.d.loadUrl(strDecode2);
                                        }
                                    }
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case -1097519099:
                if (str.equals("loaded")) {
                    e.b("MraidAdView", new Function0<String>() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$onLoaded$1
                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "Callback - onLoaded";
                        }
                    });
                    mraidAdView.f.H(mraidAdView);
                    break;
                }
                break;
            case -1041060124:
                if (str.equals("noFill")) {
                    yq4 yq4Var = new yq4(7, "Fired noFill event from mraid.js");
                    HtmlMeasurer htmlMeasurer = this.c;
                    if (htmlMeasurer != null) {
                        htmlMeasurer.onError(new eb3("Fired noFill event from mraid.js"));
                    }
                    cVar.a(yq4Var);
                    break;
                }
                break;
            case -934437708:
                if (str.equals("resize")) {
                    e.b("MraidWebViewController", new Function0() { // from class: io.bidmachine.iab.mraid.MraidWebViewController$g
                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final String invoke() {
                            return "mraid.resize is not supported";
                        }
                    });
                    break;
                }
                break;
            case -733616544:
                if (str.equals("createCalendarEvent")) {
                    final String str4 = (String) map.get("eventJSON");
                    Function0<String> function2 = new Function0<String>() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$onCalendarEvent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "Callback - onCalendarEvent: " + str4;
                        }
                    };
                    fp6Var.getClass();
                    l92.f(fp6Var, 3, "MraidAdView", function2, null, 8);
                    mraidAdView.s.getClass();
                    try {
                        string = new Uri.Builder().scheme("calendar").authority(CampaignEx.JSON_KEY_MRAID).appendQueryParameter("eventJson", str4).build().toString();
                    } catch (Exception e2) {
                        e.d("MraidNativeFeatureUrlFactory", e2);
                    }
                    if (string != null && string.length() != 0) {
                        mraidAdView.b(string, new Function1<String, Unit>() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$onCalendarEvent$2
                            {
                                super(1);
                            }

                            public final void invoke(@NotNull String str5) {
                                str5.getClass();
                                MraidAdView mraidAdView2 = mraidAdView;
                                mraidAdView2.f.M(mraidAdView2, str5);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((String) obj);
                                return Unit.a;
                            }
                        });
                        break;
                    }
                    break;
                }
                break;
            case 3417674:
                if (str.equals("open")) {
                    String str5 = (String) map.get("url");
                    if (str5 == null || str5.length() == 0) {
                        MraidWebViewController$f mraidWebViewController$f = new Function0() { // from class: io.bidmachine.iab.mraid.MraidWebViewController$f
                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public final String invoke() {
                                return "url is null or empty";
                            }
                        };
                        mraidWebViewController$f.getClass();
                        fp6Var.getClass();
                        l92.f(fp6Var, 6, "MraidWebViewController", mraidWebViewController$f, null, 8);
                    } else {
                        e(str5);
                    }
                    break;
                }
                break;
            case 94756344:
                if (str.equals("close")) {
                    e.b("MraidAdView", new Function0<String>() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$onClose$1
                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "Callback - onClose";
                        }
                    });
                    mraidAdView.f.t(mraidAdView);
                    break;
                }
                break;
            case 133423073:
                if (str.equals("setOrientationProperties")) {
                    boolean z3 = Boolean.parseBoolean((String) map.get("allowOrientationChange"));
                    int iIndexOf = Arrays.asList(TJAdUnitConstants.String.PORTRAIT, TJAdUnitConstants.String.LANDSCAPE, "none").indexOf((String) map.get("forceOrientation"));
                    int i3 = iIndexOf != -1 ? iIndexOf : 2;
                    final hp6 hp6Var = new hp6();
                    hp6Var.a = z3;
                    hp6Var.b = i3;
                    this.m = hp6Var;
                    Function0<String> function3 = new Function0<String>() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$onOrientation$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "Callback - onOrientation: " + hp6Var;
                        }
                    };
                    fp6Var.getClass();
                    l92.f(fp6Var, 3, "MraidAdView", function3, null, 8);
                    if (mraidAdView.h() || mraidAdView.getMraidViewState() == MraidViewState.EXPANDED) {
                        mraidAdView.f.O(mraidAdView, hp6Var);
                    }
                    break;
                }
                break;
            case 459238621:
                if (str.equals("storePicture")) {
                    final String str6 = (String) map.get("url");
                    Function0<String> function4 = new Function0<String>() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$onStorePicture$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final String invoke() {
                            return "Callback - onStorePicture: " + str6;
                        }
                    };
                    fp6Var.getClass();
                    l92.f(fp6Var, 3, "MraidAdView", function4, null, 8);
                    mraidAdView.s.getClass();
                    try {
                        string2 = new Uri.Builder().scheme("storePicture").authority(CampaignEx.JSON_KEY_MRAID).appendQueryParameter("url", str6).build().toString();
                    } catch (Exception e3) {
                        e.d("MraidNativeFeatureUrlFactory", e3);
                    }
                    if (string2 != null && string2.length() != 0) {
                        mraidAdView.b(string2, new Function1<String, Unit>() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$onStorePicture$2
                            {
                                super(1);
                            }

                            public final void invoke(@NotNull String str7) {
                                str7.getClass();
                                MraidAdView mraidAdView2 = mraidAdView;
                                mraidAdView2.f.x(mraidAdView2, str7);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((String) obj);
                                return Unit.a;
                            }
                        });
                        break;
                    }
                    break;
                }
                break;
            case 1614272768:
                if (str.equals("useCustomClose") && this.j != (z = Boolean.parseBoolean((String) map.get("useCustomClose")))) {
                    this.j = z;
                    cVar.e();
                }
                break;
        }
    }

    public final void b(MraidViewState mraidViewState) {
        mraidViewState.getClass();
        this.l = mraidViewState;
        g("mraid.fireStateChangeEvent('" + mraidViewState.toJsString() + "');");
    }

    public final void c(gp6 gp6Var) {
        gp6Var.getClass();
        g("mraid.setSupports(mraid.SUPPORTED_FEATURES.CALENDAR, " + gp6Var.d + ");mraid.setSupports(mraid.SUPPORTED_FEATURES.INLINEVIDEO, " + gp6Var.c + ");mraid.setSupports(mraid.SUPPORTED_FEATURES.SMS, " + gp6Var.a + ");mraid.setSupports(mraid.SUPPORTED_FEATURES.STOREPICTURE, " + gp6Var.e + ");mraid.setSupports(mraid.SUPPORTED_FEATURES.TEL, " + gp6Var.b + ");");
    }

    public final void d(boolean z) {
        g("mraid.fireViewableChangeEvent(" + z + ");");
    }

    public final void e(final String str) {
        MraidWebView mraidWebView = this.d;
        if (!mraidWebView.a.a.a) {
            e.b("MraidWebViewController", new Function0() { // from class: io.bidmachine.iab.mraid.MraidWebViewController$e
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "Can't open url because webView wasn't clicked";
                }
            });
            return;
        }
        c cVar = this.a;
        Point clickPoint = mraidWebView.getClickPoint();
        Function0<String> function0 = new Function0<String>() { // from class: io.bidmachine.iab.mraid.MraidAdView$MraidWebViewControllerCallback$onOpen$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Callback - onOpen: " + str;
            }
        };
        fp6 fp6Var = e.a;
        fp6Var.getClass();
        l92.f(fp6Var, 3, "MraidAdView", function0, null, 8);
        MraidAdView mraidAdView = cVar.a;
        int i2 = MraidAdView.z;
        mraidAdView.b(str, new MraidAdView$handleOpenUrl$1(mraidAdView, clickPoint));
        qqb qqbVar = this.d.a.a;
        qqbVar.a = false;
        qqbVar.c = null;
    }

    public final void f() {
        Unit unit;
        this.g.set(true);
        this.f3167h.a();
        HtmlMeasurer htmlMeasurer = this.c;
        if (htmlMeasurer != null) {
            htmlMeasurer.destroy(new zo6(this, 2));
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit == null) {
            MraidWebView mraidWebView = this.d;
            io.bidmachine.util.e.h(mraidWebView);
            mraidWebView.destroy();
        }
    }

    public final void g(String str) {
        this.f3167h.b(str);
    }

    public final void h(String str, String str2, List list) {
        String strPrepareCreativeForMeasure;
        str2.getClass();
        this.e.set(false);
        this.f.set(false);
        io.bidmachine.iab.script.b bVar = this.f3167h;
        if (list != null) {
            bVar.d(str, list);
        }
        pm1 pm1Var = this.f3168i;
        pm1Var.getClass();
        pm1Var.b = lu0.J(list);
        String strU = e.c;
        if ((strU == null || strU.length() == 0) && (strU = e.d) == null) {
            byte[] bArrDecode = Base64.decode("J3VzZSBzdHJpY3QnOyhmdW5jdGlvbigpe2Z1bmN0aW9uIGsoYSl7aWYoIWMuaXNOYXRpdmVTZGtSZWFkeSl7Y29uc29sZS5sb2coInJlamVjdGluZyAiK2ErIiBiZWNhdXNlIG1yYWlkIGlzIG5vdCByZWFkeSIpO2MuZmlyZUVycm9yRXZlbnQoIm1yYWlkIGlzIG5vdCByZWFkeSIsYSk7cmV0dXJufXZhciBiPSJtcmFpZDovLyIrYTtpZihjLm5hdGl2ZUNhbGxSdW5uaW5nKWMubmF0aXZlQ2FsbFF1ZXVlLnB1c2goYik7ZWxzZXtjLm5hdGl2ZUNhbGxSdW5uaW5nPXRydWU7d2luZG93LmxvY2F0aW9uPWJ9fWZ1bmN0aW9uIHcoYSl7dmFyIGI9QXJyYXkucHJvdG90eXBlLnNsaWNlLmNhbGwoYXJndW1lbnRzKTtiLnNoaWZ0KCk7ZC5pKCJmaXJlRXZlbnQgIithKyIgWyIrYi50b1N0cmluZygpKyJdIik7dmFyIGU9cVthXTtpZihlKXt2YXIgZj1lLnNsaWNlKCk7dmFyIGc9Zi5sZW5ndGg7ZC5pKGcrIiBsaXN0ZW5lcihzKSBmb3VuZCIpO2Zvcih2YXIgbD0wO2w8ZztsKyspZltsXS5hcHBseShudWxsLApiKX1lbHNlIGQuaSgibm8gbGlzdGVuZXJzIGZvdW5kIGZvciAiK2EpfWZ1bmN0aW9uIEooYSxiKXtmb3IodmFyIGUgaW4gYilpZihiW2VdPT09YSlyZXR1cm4gdHJ1ZTtyZXR1cm4gZmFsc2V9ZnVuY3Rpb24gRihhLGIpe3ZhciBlPXRydWU7dmFyIGY9TltiXTtmb3IodmFyIGcgaW4gYSl7dmFyIGw9ZltnXTt2YXIgdT1hW2ddO2lmKGwmJiFsKHUpKXtjLmZpcmVFcnJvckV2ZW50KCJWYWx1ZSBvZiBwcm9wZXJ0eSAiK2crIiAoIit1KyIpIGlzIGludmFsaWQiLCJtcmFpZC4iK2IpO2U9ZmFsc2V9fXJldHVybiBlfWZ1bmN0aW9uIE8oYSl7ZC5kKCJpc0Nsb3NlUmVnaW9uT25TY3JlZW4iKTtkLmQoImRlZmF1bHRQb3NpdGlvbiAiK20ueCsiICIrbS55KTtkLmQoIm9mZnNldCAiK2Eub2Zmc2V0WCsiICIrYS5vZmZzZXRZKTt2YXIgYj17fTtiLng9bS54K2Eub2Zmc2V0WDtiLnk9bS55K2Eub2Zmc2V0WTtiLndpZHRoPWEud2lkdGg7Yi5oZWlnaHQ9YS5oZWlnaHQ7eCgicmVzaXplUmVjdCIsCmIpO3ZhciBlPWEuaGFzT3duUHJvcGVydHkoImN1c3RvbUNsb3NlUG9zaXRpb24iKT9hLmN1c3RvbUNsb3NlUG9zaXRpb246aC5jdXN0b21DbG9zZVBvc2l0aW9uO2QuZCgiY3VzdG9tQ2xvc2VQb3NpdGlvbiAiK2UpO3ZhciBmPXsid2lkdGgiOjUwLCJoZWlnaHQiOjUwfTtpZihlLnNlYXJjaCgibGVmdCIpIT09LTEpZi54PWIueDtlbHNlIGlmKGUuc2VhcmNoKCJjZW50ZXIiKSE9PS0xKWYueD1iLngrYi53aWR0aC8yLTI1O2Vsc2UgaWYoZS5zZWFyY2goInJpZ2h0IikhPT0tMSlmLng9Yi54K2Iud2lkdGgtNTA7aWYoZS5zZWFyY2goInRvcCIpIT09LTEpZi55PWIueTtlbHNlIGlmKGU9PT0iY2VudGVyIilmLnk9Yi55K2IuaGVpZ2h0LzItMjU7ZWxzZSBpZihlLnNlYXJjaCgiYm90dG9tIikhPT0tMSlmLnk9Yi55K2IuaGVpZ2h0LTUwO3ZhciBnPXsieCI6MCwieSI6MH07Zy53aWR0aD1yLndpZHRoO2cuaGVpZ2h0PXIuaGVpZ2h0O3JldHVybiBLKGcsZil9ZnVuY3Rpb24gUChhKXtkLmQoImZpdFJlc2l6ZVZpZXdPblNjcmVlbiIpOwpkLmQoImRlZmF1bHRQb3NpdGlvbiAiK20ueCsiICIrbS55KTtkLmQoIm9mZnNldCAiK2Eub2Zmc2V0WCsiICIrYS5vZmZzZXRZKTt2YXIgYj17fTtiLng9bS54K2Eub2Zmc2V0WDtiLnk9bS55K2Eub2Zmc2V0WTtiLndpZHRoPWEud2lkdGg7Yi5oZWlnaHQ9YS5oZWlnaHQ7eCgicmVzaXplUmVjdCIsYik7dmFyIGU9eyJ4IjowLCJ5IjowfTtlLndpZHRoPXIud2lkdGg7ZS5oZWlnaHQ9ci5oZWlnaHQ7dmFyIGY9eyJ4IjowLCJ5IjowfTtpZihLKGUsYikpe2QuZCgibm8gYWRqdXN0bWVudCBuZWNlc3NhcnkiKTtyZXR1cm4gZn1pZihiLng8ZS54KWYueD1lLngtYi54O2Vsc2UgaWYoYi54K2Iud2lkdGg+ZS54K2Uud2lkdGgpZi54PWUueCtlLndpZHRoLShiLngrYi53aWR0aCk7ZC5kKCJhZGp1c3RtZW50cy54ICIrZi54KTtpZihiLnk8ZS55KWYueT1lLnktYi55O2Vsc2UgaWYoYi55K2IuaGVpZ2h0PmUueStlLmhlaWdodClmLnk9ZS55K2UuaGVpZ2h0LShiLnkrYi5oZWlnaHQpO2QuZCgiYWRqdXN0bWVudHMueSAiKwpmLnkpO2IueD1tLngrYS5vZmZzZXRYK2YueDtiLnk9bS55K2Eub2Zmc2V0WStmLnk7eCgiYWRqdXN0ZWQgcmVzaXplUmVjdCIsYik7cmV0dXJuIGZ9ZnVuY3Rpb24gSyhhLGIpe2QuZCgiaXNSZWN0Q29udGFpbmVkIik7eCgiY29udGFpbmluZ1JlY3QiLGEpO3goImNvbnRhaW5lZFJlY3QiLGIpO3JldHVybiBiLng+PWEueCYmYi54K2Iud2lkdGg8PWEueCthLndpZHRoJiZiLnk+PWEueSYmYi55K2IuaGVpZ2h0PD1hLnkrYS5oZWlnaHR9ZnVuY3Rpb24geChhLGIpe2QuZChhKyIgWyIrYi54KyIsIitiLnkrIl0iKyIsWyIrKGIueCtiLndpZHRoKSsiLCIrKGIueStiLmhlaWdodCkrIl0iKyIgKCIrYi53aWR0aCsieCIrYi5oZWlnaHQrIikiKX1jb25zb2xlLmxvZygiTVJBSUQgb2JqZWN0IGxvYWRpbmcuLi4iKTt2YXIgeT17IkRFQlVHIjowLCJJTkZPIjoxLCJXQVJOSU5HIjoyLCJFUlJPUiI6MywiTk9ORSI6NH07dmFyIEM9eS5JTkZPO3ZhciBkPXt9O2QuZD1mdW5jdGlvbihhKXtpZihDPD0KeS5ERUJVRyljb25zb2xlLmxvZygiKEQtbXJhaWQuanMpICIrYSl9O2QuaT1mdW5jdGlvbihhKXtpZihDPD15LklORk8pY29uc29sZS5sb2coIihJLW1yYWlkLmpzKSAiK2EpfTtkLnc9ZnVuY3Rpb24oYSl7aWYoQzw9eS5XQVJOSU5HKWNvbnNvbGUubG9nKCIoVy1tcmFpZC5qcykgIithKX07ZC5lPWZ1bmN0aW9uKGEpe2lmKEM8PXkuRVJST1IpY29uc29sZS5sb2coIihFLW1yYWlkLmpzKSAiK2EpfTt2YXIgYz13aW5kb3cubXJhaWQ9e2lzTmF0aXZlU2RrUmVhZHk6ZmFsc2UsbmF0aXZlQ2FsbFF1ZXVlOltdLG5hdGl2ZUNhbGxSdW5uaW5nOmZhbHNlfTt2YXIgUT0iMi4wIjt2YXIgdD1jLlNUQVRFUz17IkxPQURJTkciOiJsb2FkaW5nIiwiREVGQVVMVCI6ImRlZmF1bHQiLCJFWFBBTkRFRCI6ImV4cGFuZGVkIiwiUkVTSVpFRCI6InJlc2l6ZWQiLCJISURERU4iOiJoaWRkZW4ifTt2YXIgRD1jLlBMQUNFTUVOVF9UWVBFUz17IklOTElORSI6ImlubGluZSIsIklOVEVSU1RJVElBTCI6ImludGVyc3RpdGlhbCJ9Owp2YXIgUj1jLlJFU0laRV9QUk9QRVJUSUVTX0NVU1RPTV9DTE9TRV9QT1NJVElPTj17IlRPUF9MRUZUIjoidG9wLWxlZnQiLCJUT1BfQ0VOVEVSIjoidG9wLWNlbnRlciIsIlRPUF9SSUdIVCI6InRvcC1yaWdodCIsIkNFTlRFUiI6ImNlbnRlciIsIkJPVFRPTV9MRUZUIjoiYm90dG9tLWxlZnQiLCJCT1RUT01fQ0VOVEVSIjoiYm90dG9tLWNlbnRlciIsIkJPVFRPTV9SSUdIVCI6ImJvdHRvbS1yaWdodCJ9O3ZhciBTPWMuT1JJRU5UQVRJT05fUFJPUEVSVElFU19GT1JDRV9PUklFTlRBVElPTj17IlBPUlRSQUlUIjoicG9ydHJhaXQiLCJMQU5EU0NBUEUiOiJsYW5kc2NhcGUiLCJOT05FIjoibm9uZSJ9O3ZhciBMPWMuRVZFTlRTPXsiRVJST1IiOiJlcnJvciIsIlJFQURZIjoicmVhZHkiLCJTSVpFQ0hBTkdFIjoic2l6ZUNoYW5nZSIsIlNUQVRFQ0hBTkdFIjoic3RhdGVDaGFuZ2UiLCJWSUVXQUJMRUNIQU5HRSI6InZpZXdhYmxlQ2hhbmdlIn07dmFyIFU9Yy5TVVBQT1JURURfRkVBVFVSRVM9CnsiU01TIjoic21zIiwiVEVMIjoidGVsIiwiQ0FMRU5EQVIiOiJjYWxlbmRhciIsIlNUT1JFUElDVFVSRSI6InN0b3JlUGljdHVyZSIsIklOTElORVZJREVPIjoiaW5saW5lVmlkZW8ifTt2YXIgbj10LkxPQURJTkc7dmFyIHo9RC5JTkxJTkU7dmFyIEE9e307dmFyIEU9ZmFsc2U7dmFyIE09ZmFsc2U7dmFyIEc9ZmFsc2U7dmFyIHA9eyJ3aWR0aCI6MCwiaGVpZ2h0IjowLCJ1c2VDdXN0b21DbG9zZSI6ZmFsc2UsImlzTW9kYWwiOnRydWV9O3ZhciB2PXsiYWxsb3dPcmllbnRhdGlvbkNoYW5nZSI6dHJ1ZSwiZm9yY2VPcmllbnRhdGlvbiI6Uy5OT05FfTt2YXIgaD17IndpZHRoIjowLCJoZWlnaHQiOjAsImN1c3RvbUNsb3NlUG9zaXRpb24iOlIuVE9QX1JJR0hULCJvZmZzZXRYIjowLCJvZmZzZXRZIjowLCJhbGxvd09mZnNjcmVlbiI6dHJ1ZX07dmFyIEI9eyJ4IjowLCJ5IjowLCJ3aWR0aCI6MCwiaGVpZ2h0IjowfTt2YXIgbT17IngiOjAsInkiOjAsIndpZHRoIjowLCJoZWlnaHQiOjB9Owp2YXIgcj17IndpZHRoIjowLCJoZWlnaHQiOjB9O3ZhciBIPXsid2lkdGgiOjAsImhlaWdodCI6MH07dmFyIFY9MDt2YXIgcT17fTtjLmFkZEV2ZW50TGlzdGVuZXI9ZnVuY3Rpb24oYSxiKXtkLmkoIm1yYWlkLmFkZEV2ZW50TGlzdGVuZXIgIithKyI6ICIrU3RyaW5nKGIpKTtpZighYXx8IWIpe2MuZmlyZUVycm9yRXZlbnQoIkJvdGggZXZlbnQgYW5kIGxpc3RlbmVyIGFyZSByZXF1aXJlZC4iLCJhZGRFdmVudExpc3RlbmVyIik7cmV0dXJufWlmKCFKKGEsTCkpe2MuZmlyZUVycm9yRXZlbnQoIlVua25vd24gTVJBSUQgZXZlbnQ6ICIrYSwiYWRkRXZlbnRMaXN0ZW5lciIpO3JldHVybn12YXIgZT1xW2FdPXFbYV18fFtdO2Zvcih2YXIgZj0wO2Y8ZS5sZW5ndGg7ZisrKXt2YXIgZz1TdHJpbmcoYik7dmFyIGw9U3RyaW5nKGVbZl0pO2lmKGI9PT1lW2ZdfHxnPT09bCl7ZC5pKCJsaXN0ZW5lciAiK2crIiBpcyBhbHJlYWR5IHJlZ2lzdGVyZWQgZm9yIGV2ZW50ICIrYSk7cmV0dXJufX1lLnB1c2goYil9OwpjLmNyZWF0ZUNhbGVuZGFyRXZlbnQ9ZnVuY3Rpb24oYSl7ZC5pKCJtcmFpZC5jcmVhdGVDYWxlbmRhckV2ZW50IHdpdGggIithKTtpZihBW2MuU1VQUE9SVEVEX0ZFQVRVUkVTLkNBTEVOREFSXSlrKCJjcmVhdGVDYWxlbmRhckV2ZW50P2V2ZW50SlNPTlx4M2QiK0pTT04uc3RyaW5naWZ5KGEpKTtlbHNlIGQuZSgiY3JlYXRlQ2FsZW5kYXJFdmVudCBpcyBub3Qgc3VwcG9ydGVkIil9O2MuY2xvc2U9ZnVuY3Rpb24oKXtkLmkoIm1yYWlkLmNsb3NlIik7aWYobj09PXQuTE9BRElOR3x8bj09PXQuREVGQVVMVCYmej09PUQuSU5MSU5FfHxuPT09dC5ISURERU4pcmV0dXJuO2soImNsb3NlIil9O2MuZXhwYW5kPWZ1bmN0aW9uKGEpe2lmKGE9PT11bmRlZmluZWQpZC5pKCJtcmFpZC5leHBhbmQgKDEtcGFydCkiKTtlbHNlIGQuaSgibXJhaWQuZXhwYW5kICIrYSk7aWYoeiE9PUQuSU5MSU5FfHxuIT09dC5ERUZBVUxUJiZuIT09dC5SRVNJWkVEKXJldHVybjtpZihhPT09dW5kZWZpbmVkKWsoImV4cGFuZCIpOwplbHNlIGsoImV4cGFuZD91cmxceDNkIitlbmNvZGVVUklDb21wb25lbnQoYSkpfTtjLmdldEN1cnJlbnRQb3NpdGlvbj1mdW5jdGlvbigpe2QuaSgibXJhaWQuZ2V0Q3VycmVudFBvc2l0aW9uIik7cmV0dXJuIEJ9O2MuZ2V0RGVmYXVsdFBvc2l0aW9uPWZ1bmN0aW9uKCl7ZC5pKCJtcmFpZC5nZXREZWZhdWx0UG9zaXRpb24iKTtyZXR1cm4gbX07Yy5nZXRFeHBhbmRQcm9wZXJ0aWVzPWZ1bmN0aW9uKCl7ZC5pKCJtcmFpZC5nZXRFeHBhbmRQcm9wZXJ0aWVzIik7cmV0dXJuIHB9O2MuZ2V0TWF4U2l6ZT1mdW5jdGlvbigpe2QuaSgibXJhaWQuZ2V0TWF4U2l6ZSIpO3JldHVybiByfTtjLmdldE9yaWVudGF0aW9uUHJvcGVydGllcz1mdW5jdGlvbigpe2QuaSgibXJhaWQuZ2V0T3JpZW50YXRpb25Qcm9wZXJ0aWVzIik7cmV0dXJuIHZ9O2MuZ2V0UGxhY2VtZW50VHlwZT1mdW5jdGlvbigpe2QuaSgibXJhaWQuZ2V0UGxhY2VtZW50VHlwZSIpO3JldHVybiB6fTtjLmdldFJlc2l6ZVByb3BlcnRpZXM9CmZ1bmN0aW9uKCl7ZC5pKCJtcmFpZC5nZXRSZXNpemVQcm9wZXJ0aWVzIik7cmV0dXJuIGh9O2MuZ2V0U2NyZWVuU2l6ZT1mdW5jdGlvbigpe2QuaSgibXJhaWQuZ2V0U2NyZWVuU2l6ZSIpO3JldHVybiBIfTtjLmdldFN0YXRlPWZ1bmN0aW9uKCl7ZC5pKCJtcmFpZC5nZXRTdGF0ZSIpO3JldHVybiBufTtjLmdldFZlcnNpb249ZnVuY3Rpb24oKXtkLmkoIm1yYWlkLmdldFZlcnNpb24iKTtyZXR1cm4gUX07Yy5pc1ZpZXdhYmxlPWZ1bmN0aW9uKCl7ZC5pKCJtcmFpZC5pc1ZpZXdhYmxlIik7cmV0dXJuIEV9O2Mub3Blbj1mdW5jdGlvbihhKXtkLmkoIm1yYWlkLm9wZW4gIithKTtrKCJvcGVuP3VybFx4M2QiK2VuY29kZVVSSUNvbXBvbmVudChhKSl9O2MucGxheVZpZGVvPWZ1bmN0aW9uKGEpe2QuaSgibXJhaWQucGxheVZpZGVvICIrYSk7aygicGxheVZpZGVvP3VybFx4M2QiK2VuY29kZVVSSUNvbXBvbmVudChhKSl9O2MucmVtb3ZlRXZlbnRMaXN0ZW5lcj1mdW5jdGlvbihhLGIpe2QuaSgibXJhaWQucmVtb3ZlRXZlbnRMaXN0ZW5lciAiKwphKyIgOiAiK1N0cmluZyhiKSk7aWYoIWEpe2MuZmlyZUVycm9yRXZlbnQoIkV2ZW50IGlzIHJlcXVpcmVkLiIsInJlbW92ZUV2ZW50TGlzdGVuZXIiKTtyZXR1cm59aWYoIUooYSxMKSl7Yy5maXJlRXJyb3JFdmVudCgiVW5rbm93biBNUkFJRCBldmVudDogIithLCJyZW1vdmVFdmVudExpc3RlbmVyIik7cmV0dXJufWlmKHEuaGFzT3duUHJvcGVydHkoYSkpaWYoYil7dmFyIGU9cVthXTt2YXIgZj1lLmxlbmd0aDtmb3IodmFyIGc9MDtnPGY7ZysrKXt2YXIgbD1lW2ddO3ZhciB1PVN0cmluZyhiKTt2YXIgST1TdHJpbmcobCk7aWYoYj09PWx8fHU9PT1JKXtlLnNwbGljZShnLDEpO2JyZWFrfX1pZihnPT09ZilkLmkoImxpc3RlbmVyICIrdSsiIG5vdCBmb3VuZCBmb3IgZXZlbnQgIithKTtpZihlLmxlbmd0aD09PTApZGVsZXRlIHFbYV19ZWxzZSBkZWxldGUgcVthXTtlbHNlIGQuaSgibm8gbGlzdGVuZXJzIHJlZ2lzdGVyZWQgZm9yIGV2ZW50ICIrYSl9O2MucmVzaXplPWZ1bmN0aW9uKCl7ZC5pKCJtcmFpZC5yZXNpemUiKTsKaWYoej09PUQuSU5URVJTVElUSUFMfHxuPT09dC5MT0FESU5HfHxuPT09dC5ISURERU4pcmV0dXJuO2lmKG49PT10LkVYUEFOREVEKXtjLmZpcmVFcnJvckV2ZW50KCJtcmFpZC5yZXNpemUgY2FsbGVkIHdoZW4gYWQgaXMgaW4gZXhwYW5kZWQgc3RhdGUiLCJtcmFpZC5yZXNpemUiKTtyZXR1cm59aWYoIUcpe2MuZmlyZUVycm9yRXZlbnQoIm1yYWlkLnJlc2l6ZSBpcyBub3QgcmVhZHkgdG8gYmUgY2FsbGVkIiwibXJhaWQucmVzaXplIik7cmV0dXJufXZhciBhPSJ3aWR0aFx4M2QiK2gud2lkdGgrIlx4MjZoZWlnaHRceDNkIitoLmhlaWdodCsiXHgyNm9mZnNldFhceDNkIisoaC5vZmZzZXRYK2FkanVzdG1lbnRzLngpKyJceDI2b2Zmc2V0WVx4M2QiKyhoLm9mZnNldFkrYWRqdXN0bWVudHMueSkrIlx4MjZjdXN0b21DbG9zZVBvc2l0aW9uXHgzZCIraC5jdXN0b21DbG9zZVBvc2l0aW9uKyJceDI2YWxsb3dPZmZzY3JlZW5ceDNkIitoLmFsbG93T2Zmc2NyZWVuO2soInJlc2l6ZT8iKwphKX07Yy5zZXRFeHBhbmRQcm9wZXJ0aWVzPWZ1bmN0aW9uKGEpe2QuaSgibXJhaWQuc2V0RXhwYW5kUHJvcGVydGllcyIpO2lmKCFGKGEsInNldEV4cGFuZFByb3BlcnRpZXMiKSl7ZC5lKCJmYWlsZWQgdmFsaWRhdGlvbiIpO3JldHVybn12YXIgYj1wLnVzZUN1c3RvbUNsb3NlO3ZhciBlPVsid2lkdGgiLCJoZWlnaHQiLCJ1c2VDdXN0b21DbG9zZSJdO2Zvcih2YXIgZj0wO2Y8ZS5sZW5ndGg7ZisrKXt2YXIgZz1lW2ZdO2lmKGEuaGFzT3duUHJvcGVydHkoZykpcFtnXT1hW2ddfWlmKHAudXNlQ3VzdG9tQ2xvc2UhPT1iKWsoInVzZUN1c3RvbUNsb3NlP3VzZUN1c3RvbUNsb3NlXHgzZCIrcC51c2VDdXN0b21DbG9zZSk7TT10cnVlfTtjLnNldE9yaWVudGF0aW9uUHJvcGVydGllcz1mdW5jdGlvbihhKXtkLmkoIm1yYWlkLnNldE9yaWVudGF0aW9uUHJvcGVydGllcyIpO2lmKCFGKGEsInNldE9yaWVudGF0aW9uUHJvcGVydGllcyIpKXtkLmUoImZhaWxlZCB2YWxpZGF0aW9uIik7cmV0dXJufXZhciBiPQp7fTtiLmFsbG93T3JpZW50YXRpb25DaGFuZ2U9di5hbGxvd09yaWVudGF0aW9uQ2hhbmdlLGIuZm9yY2VPcmllbnRhdGlvbj12LmZvcmNlT3JpZW50YXRpb247dmFyIGU9WyJhbGxvd09yaWVudGF0aW9uQ2hhbmdlIiwiZm9yY2VPcmllbnRhdGlvbiJdO2Zvcih2YXIgZj0wO2Y8ZS5sZW5ndGg7ZisrKXt2YXIgZz1lW2ZdO2lmKGEuaGFzT3duUHJvcGVydHkoZykpYltnXT1hW2ddfWlmKGIuYWxsb3dPcmllbnRhdGlvbkNoYW5nZSYmYi5mb3JjZU9yaWVudGF0aW9uIT09Yy5PUklFTlRBVElPTl9QUk9QRVJUSUVTX0ZPUkNFX09SSUVOVEFUSU9OLk5PTkUpe2MuZmlyZUVycm9yRXZlbnQoImFsbG93T3JpZW50YXRpb25DaGFuZ2UgaXMgdHJ1ZSBidXQgZm9yY2VPcmllbnRhdGlvbiBpcyAiK2IuZm9yY2VPcmllbnRhdGlvbiwic2V0T3JpZW50YXRpb25Qcm9wZXJ0aWVzIik7cmV0dXJufXYuYWxsb3dPcmllbnRhdGlvbkNoYW5nZT1iLmFsbG93T3JpZW50YXRpb25DaGFuZ2U7di5mb3JjZU9yaWVudGF0aW9uPQpiLmZvcmNlT3JpZW50YXRpb247dmFyIGw9ImFsbG93T3JpZW50YXRpb25DaGFuZ2VceDNkIit2LmFsbG93T3JpZW50YXRpb25DaGFuZ2UrIlx4MjZmb3JjZU9yaWVudGF0aW9uXHgzZCIrdi5mb3JjZU9yaWVudGF0aW9uO2soInNldE9yaWVudGF0aW9uUHJvcGVydGllcz8iK2wpfTtjLnNldFJlc2l6ZVByb3BlcnRpZXM9ZnVuY3Rpb24oYSl7ZC5pKCJtcmFpZC5zZXRSZXNpemVQcm9wZXJ0aWVzIik7Rz1mYWxzZTt2YXIgYj1bIndpZHRoIiwiaGVpZ2h0Iiwib2Zmc2V0WCIsIm9mZnNldFkiXTtmb3IodmFyIGU9MDtlPGIubGVuZ3RoO2UrKyl7dmFyIGY9YltlXTtpZighYS5oYXNPd25Qcm9wZXJ0eShmKSl7Yy5maXJlRXJyb3JFdmVudCgicmVxdWlyZWQgcHJvcGVydHkgIitmKyIgaXMgbWlzc2luZyIsIm1yYWlkLnNldFJlc2l6ZVByb3BlcnRpZXMiKTtyZXR1cm59fWlmKCFGKGEsInNldFJlc2l6ZVByb3BlcnRpZXMiKSl7Yy5maXJlRXJyb3JFdmVudCgiZmFpbGVkIHZhbGlkYXRpb24iLAoibXJhaWQuc2V0UmVzaXplUHJvcGVydGllcyIpO3JldHVybn12YXIgZz17IngiOjAsInkiOjB9O3ZhciBsPWEuaGFzT3duUHJvcGVydHkoImFsbG93T2Zmc2NyZWVuIik/YS5hbGxvd09mZnNjcmVlbjpoLmFsbG93T2Zmc2NyZWVuO2lmKCFsKXtpZihhLndpZHRoPnIud2lkdGh8fGEuaGVpZ2h0PnIuaGVpZ2h0KXtjLmZpcmVFcnJvckV2ZW50KCJyZXNpemUgd2lkdGggb3IgaGVpZ2h0IGlzIGdyZWF0ZXIgdGhhbiB0aGUgbWF4U2l6ZSB3aWR0aCBvciBoZWlnaHQiLCJtcmFpZC5zZXRSZXNpemVQcm9wZXJ0aWVzIik7cmV0dXJufWc9UChhKX1lbHNlIGlmKCFPKGEpKXtjLmZpcmVFcnJvckV2ZW50KCJjbG9zZSBldmVudCByZWdpb24gd2lsbCBub3QgYXBwZWFyIGVudGlyZWx5IG9uc2NyZWVuIiwibXJhaWQuc2V0UmVzaXplUHJvcGVydGllcyIpO3JldHVybn12YXIgdT1bIndpZHRoIiwiaGVpZ2h0Iiwib2Zmc2V0WCIsIm9mZnNldFkiLCJjdXN0b21DbG9zZVBvc2l0aW9uIiwiYWxsb3dPZmZzY3JlZW4iXTsKZm9yKGU9MDtlPHUubGVuZ3RoO2UrKyl7Zj11W2VdO2lmKGEuaGFzT3duUHJvcGVydHkoZikpaFtmXT1hW2ZdfXZhciBJPSJ3aWR0aFx4M2QiK2gud2lkdGgrIlx4MjZoZWlnaHRceDNkIitoLmhlaWdodCsiXHgyNm9mZnNldFhceDNkIisoaC5vZmZzZXRYK2cueCkrIlx4MjZvZmZzZXRZXHgzZCIrKGgub2Zmc2V0WStnLnkpKyJceDI2Y3VzdG9tQ2xvc2VQb3NpdGlvblx4M2QiK2guY3VzdG9tQ2xvc2VQb3NpdGlvbisiXHgyNmFsbG93T2Zmc2NyZWVuXHgzZCIraC5hbGxvd09mZnNjcmVlbjtrKCJzZXRSZXNpemVQcm9wZXJ0aWVzPyIrSSk7Rz10cnVlfTtjLnN0b3JlUGljdHVyZT1mdW5jdGlvbihhKXtkLmkoIm1yYWlkLnN0b3JlUGljdHVyZSAiK2EpO2lmKEFbYy5TVVBQT1JURURfRkVBVFVSRVMuU1RPUkVQSUNUVVJFXSlrKCJzdG9yZVBpY3R1cmU/dXJsXHgzZCIrZW5jb2RlVVJJQ29tcG9uZW50KGEpKTtlbHNlIGQuZSgic3RvcmVQaWN0dXJlIGlzIG5vdCBzdXBwb3J0ZWQiKX07CmMuc3VwcG9ydHM9ZnVuY3Rpb24oYSl7ZC5pKCJtcmFpZC5zdXBwb3J0cyAiK2ErIiAiK0FbYV0pO3ZhciBiPUFbYV07aWYodHlwZW9mIGI9PT0idW5kZWZpbmVkIiliPWZhbHNlO3JldHVybiBifTtjLnVzZUN1c3RvbUNsb3NlPWZ1bmN0aW9uKGEpe2QuaSgibXJhaWQudXNlQ3VzdG9tQ2xvc2UgIithKTtpZihwLnVzZUN1c3RvbUNsb3NlIT09YSl7cC51c2VDdXN0b21DbG9zZT1hO2soInVzZUN1c3RvbUNsb3NlP3VzZUN1c3RvbUNsb3NlXHgzZCIrcC51c2VDdXN0b21DbG9zZSl9fTtjLnNldEN1cnJlbnRQb3NpdGlvbj1mdW5jdGlvbihhLGIsZSxmKXtkLmkoIm1yYWlkLnNldEN1cnJlbnRQb3NpdGlvbiAiK2ErIiwiK2IrIiwiK2UrIiwiK2YpO0IueD1hO0IueT1iO0Iud2lkdGg9ZTtCLmhlaWdodD1mfTtjLnNldERlZmF1bHRQb3NpdGlvbj1mdW5jdGlvbihhLGIsZSxmKXtkLmkoIm1yYWlkLnNldERlZmF1bHRQb3NpdGlvbiAiK2ErIiwiK2IrIiwiK2UrIiwiK2YpO20ueD1hO20ueT0KYjttLndpZHRoPWU7bS5oZWlnaHQ9Zn07Yy5zZXRFeHBhbmRTaXplPWZ1bmN0aW9uKGEsYil7ZC5pKCJtcmFpZC5zZXRFeHBhbmRTaXplICIrYSsieCIrYik7cC53aWR0aD1hO3AuaGVpZ2h0PWJ9O2Muc2V0TWF4U2l6ZT1mdW5jdGlvbihhLGIpe2QuaSgibXJhaWQuc2V0TWF4U2l6ZSAiK2ErIngiK2IpO3Iud2lkdGg9YTtyLmhlaWdodD1ifTtjLnNldFBsYWNlbWVudFR5cGU9ZnVuY3Rpb24oYSl7ZC5pKCJtcmFpZC5zZXRQbGFjZW1lbnRUeXBlICIrYSk7ej1hfTtjLnNldFNjcmVlblNpemU9ZnVuY3Rpb24oYSxiKXtkLmkoIm1yYWlkLnNldFNjcmVlblNpemUgIithKyJ4IitiKTtILndpZHRoPWE7SC5oZWlnaHQ9YjtpZighTSl7cC53aWR0aD1hO3AuaGVpZ2h0PWJ9fTtjLnNldFN1cHBvcnRzPWZ1bmN0aW9uKGEsYil7ZC5pKCJtcmFpZC5zZXRTdXBwb3J0cyAiK2ErIiAiK2IpO0FbYV09Yn07Yy5maXJlRXJyb3JFdmVudD1mdW5jdGlvbihhLGIpe2QuaSgibXJhaWQuZmlyZUVycm9yRXZlbnQgIisKYSsiICIrYik7dyhjLkVWRU5UUy5FUlJPUixhLGIpfTtjLmZpcmVSZWFkeUV2ZW50PWZ1bmN0aW9uKCl7dGhpcy5pc05hdGl2ZVNka1JlYWR5PXRydWU7ZC5pKCJtcmFpZC5maXJlUmVhZHlFdmVudDogIit0aGlzLmlzTmF0aXZlU2RrUmVhZHkpO3coYy5FVkVOVFMuUkVBRFkpfTtjLmZpcmVTaXplQ2hhbmdlRXZlbnQ9ZnVuY3Rpb24oYSxiKXtkLmkoIm1yYWlkLmZpcmVTaXplQ2hhbmdlRXZlbnQgIithKyJ4IitiKTtpZihuIT09Yy5TVEFURVMuTE9BRElORyl3KGMuRVZFTlRTLlNJWkVDSEFOR0UsYSxiKX07Yy5maXJlU3RhdGVDaGFuZ2VFdmVudD1mdW5jdGlvbihhKXtkLmkoIm1yYWlkLmZpcmVTdGF0ZUNoYW5nZUV2ZW50ICIrYSk7aWYobiE9PWEpe249YTt3KGMuRVZFTlRTLlNUQVRFQ0hBTkdFLG4pfX07Yy5maXJlVmlld2FibGVDaGFuZ2VFdmVudD1mdW5jdGlvbihhKXtkLmkoIm1yYWlkLmZpcmVWaWV3YWJsZUNoYW5nZUV2ZW50ICIrYSk7aWYoRSE9PWEpe0U9YTt3KGMuRVZFTlRTLlZJRVdBQkxFQ0hBTkdFLApFKX19O2MuYWRMb2FkZWQ9ZmFsc2U7dmFyIFQ9IiUlVkVSU0lPTiUlIjtjLm5vRmlsbD1mdW5jdGlvbigpe2lmKCFjLmFkTG9hZGVkKXtkLmkoIm1yYWlkLm5vRmlsbCIpO2soIm5vRmlsbCIpfX07Yy5sb2FkZWQ9ZnVuY3Rpb24oKXtkLmkoIm1yYWlkLmxvYWRlZCIpO2MuYWRMb2FkZWQ9dHJ1ZTtrKCJsb2FkZWQiKX07Yy5nZXRBcHBvZGVhbFZlcnNpb249ZnVuY3Rpb24oKXtkLmkoIm1yYWlkLmdldEFwcG9kZWFsVmVyc2lvbiIpO3JldHVybiBUfTtjLm5hdGl2ZUNhbGxDb21wbGV0ZT1mdW5jdGlvbigpe2QuaSgibXJhaWQubmF0aXZlQ2FsbENvbXBsZXRlIik7aWYodGhpcy5uYXRpdmVDYWxsUXVldWUubGVuZ3RoPT09MCl7dGhpcy5uYXRpdmVDYWxsUnVubmluZz1mYWxzZTtyZXR1cm59dmFyIGE9dGhpcy5uYXRpdmVDYWxsUXVldWUucG9wKCk7d2luZG93LmxvY2F0aW9uPWF9O3ZhciBOPXsic2V0RXhwYW5kUHJvcGVydGllcyI6eyJ3aWR0aCI6ZnVuY3Rpb24oYSl7cmV0dXJuIWlzTmFOKGEpfSwKImhlaWdodCI6ZnVuY3Rpb24oYSl7cmV0dXJuIWlzTmFOKGEpfSwidXNlQ3VzdG9tQ2xvc2UiOmZ1bmN0aW9uKGEpe3JldHVybiB0eXBlb2YgYT09PSJib29sZWFuIn19LCJzZXRPcmllbnRhdGlvblByb3BlcnRpZXMiOnsiYWxsb3dPcmllbnRhdGlvbkNoYW5nZSI6ZnVuY3Rpb24oYSl7cmV0dXJuIHR5cGVvZiBhPT09ImJvb2xlYW4ifSwiZm9yY2VPcmllbnRhdGlvbiI6ZnVuY3Rpb24oYSl7dmFyIGI9WyJwb3J0cmFpdCIsImxhbmRzY2FwZSIsIm5vbmUiXTtyZXR1cm4gdHlwZW9mIGE9PT0ic3RyaW5nIiYmYi5pbmRleE9mKGEpIT09LTF9fSwic2V0UmVzaXplUHJvcGVydGllcyI6eyJ3aWR0aCI6ZnVuY3Rpb24oYSl7cmV0dXJuIWlzTmFOKGEpJiY1MDw9YX0sImhlaWdodCI6ZnVuY3Rpb24oYSl7cmV0dXJuIWlzTmFOKGEpJiY1MDw9YX0sIm9mZnNldFgiOmZ1bmN0aW9uKGEpe3JldHVybiFpc05hTihhKX0sIm9mZnNldFkiOmZ1bmN0aW9uKGEpe3JldHVybiFpc05hTihhKX0sImN1c3RvbUNsb3NlUG9zaXRpb24iOmZ1bmN0aW9uKGEpe3ZhciBiPQpbInRvcC1sZWZ0IiwidG9wLWNlbnRlciIsInRvcC1yaWdodCIsImNlbnRlciIsImJvdHRvbS1sZWZ0IiwiYm90dG9tLWNlbnRlciIsImJvdHRvbS1yaWdodCJdO3JldHVybiB0eXBlb2YgYT09PSJzdHJpbmciJiZiLmluZGV4T2YoYSkhPT0tMX0sImFsbG93T2Zmc2NyZWVuIjpmdW5jdGlvbihhKXtyZXR1cm4gdHlwZW9mIGE9PT0iYm9vbGVhbiJ9fX07Yy5kdW1wTGlzdGVuZXJzPWZ1bmN0aW9uKCl7dmFyIGE9T2JqZWN0LmtleXMocSkubGVuZ3RoO2QuaSgiZHVtcGluZyBsaXN0ZW5lcnMgKCIrYSsiIGV2ZW50cykiKTtmb3IodmFyIGIgaW4gcSl7dmFyIGU9cVtiXTtkLmkoIiAgIitiKyIgY29udGFpbnMgIitlLmxlbmd0aCsiIGxpc3RlbmVycyIpO2Zvcih2YXIgZj0wO2Y8ZS5sZW5ndGg7ZisrKWQuaSgiICAgICIrZVtmXSl9fTtjLm9wZW5Qcml2YWN5U2hlZXQ9ZnVuY3Rpb24oYSl7ZC5pKCJtcmFpZC5vcGVuUHJpdmFjeVNoZWV0ICIrYSk7aygib3BlblByaXZhY3lTaGVldD9kYXRhXHgzZCIrCmEpfTtjb25zb2xlLmxvZygiTVJBSUQgb2JqZWN0IGxvYWRlZCIpfSkoKTs=", 0);
            bArrDecode.getClass();
            strU = kotlin.text.d.u(new String(bArrDecode, Charsets.UTF_8), "%%VERSION%%", "", false);
            e.d = strU;
        }
        a79 a79Var = new a79(CampaignEx.JSON_KEY_MRAID, 0, ScriptConfig$Type.InlineTag, true, hya.v0(strU));
        CopyOnWriteArrayList copyOnWriteArrayList = xi5.a;
        StringBuilder sb = new StringBuilder();
        for (hx6 hx6Var : xi5.a) {
            if (hx6Var.b == null) {
                hx6Var.b = new String(Base64.decode("KGZ1bmN0aW9uKGMsZCl7dmFyIHI9YixlPWMoKTt3aGlsZSghIVtdKXt0cnl7dmFyIGY9cGFyc2VJbnQocigweDEyZCkpLzB4MSooLXBhcnNlSW50KHIoMHgxMmMpKS8weDIpKy1wYXJzZUludChyKDB4MTJhKSkvMHgzK3BhcnNlSW50KHIoMHgxM2MpKS8weDQqKHBhcnNlSW50KHIoMHgxNDcpKS8weDUpK3BhcnNlSW50KHIoMHgxMzYpKS8weDYrcGFyc2VJbnQocigweDEyOCkpLzB4NytwYXJzZUludChyKDB4MTNmKSkvMHg4Ky1wYXJzZUludChyKDB4MTJlKSkvMHg5O2lmKGY9PT1kKWJyZWFrO2Vsc2UgZVsncHVzaCddKGVbJ3NoaWZ0J10oKSk7fWNhdGNoKGcpe2VbJ3B1c2gnXShlWydzaGlmdCddKCkpO319fShhLDB4NWQ3NzcpLGZ1bmN0aW9uKCl7dmFyIHM9YixjPXdpbmRvd1snbmF0aXZlU3RvcmFnZSddPXt9LGQ9Y1tzKDB4MTQ1KV09eydSRUFEX0ZJTEVfU1VDQ0VTU19FVkVOVCc6cygweDEzYSksJ1JFQURfREVGQVVMVFNfU1VDQ0VTU19FVkVOVCc6cygweDEzYiksJ0VSUk9SX0VWRU5UJzpzKDB4MTM3KX0sZT17fTtjWydhZGRFdmVudExpc3RlbmVyJ109ZnVuY3Rpb24oaixrKXt2YXIgdD1zO2lmKCFqfHwha3x8IWYoaixkKSlyZXR1cm47dmFyIGw9ZVtqXT1lW2pdfHxbXTtmb3IodmFyIG09MHgwO208bFt0KDB4MTMzKV07bSsrKXt2YXIgbj1TdHJpbmcoayksbz1TdHJpbmcobFttXSk7aWYoaz09PWxbbV18fG49PT1vKXJldHVybjt9bFt0KDB4MTNkKV0oayk7fSxjWydyZW1vdmVFdmVudExpc3RlbmVyJ109ZnVuY3Rpb24oaixrKXt2YXIgdT1zO2lmKCFqfHwhZihqLGQpKXJldHVybjtpZihlW3UoMHgxMzApXShqKSl7aWYoayl7dmFyIGw9ZVtqXSxtPWxbdSgweDEzMyldO2Zvcih2YXIgbj0weDA7bjxtO24rKyl7dmFyIG89bFtuXSxwPVN0cmluZyhrKSxxPVN0cmluZyhvKTtpZihrPT09b3x8cD09PXEpe2xbJ3NwbGljZSddKG4sMHgxKTticmVhazt9fWxbdSgweDEzMyldPT09MHgwJiZkZWxldGUgZVtqXTt9ZWxzZSBkZWxldGUgZVtqXTt9fSxjW3MoMHgxNDEpXT1mdW5jdGlvbihpKXt2YXIgdj1zLGo9digweDEzNSkrZW5jb2RlVVJJQ29tcG9uZW50KGkpO2codigweDEzOCkraik7fSxjW3MoMHgxNDApXT1mdW5jdGlvbihpLGope3ZhciB3PXMsaz13KDB4MTM1KStlbmNvZGVVUklDb21wb25lbnQoaSkrJyZkYXRhPScrZW5jb2RlVVJJQ29tcG9uZW50KGopO2codygweDEyZikrayk7fSxjW3MoMHgxMzQpXT1mdW5jdGlvbihpKXt2YXIgeD1zLGo9eCgweDEzNSkrZW5jb2RlVVJJQ29tcG9uZW50KGkpO2coeCgweDE0Mykraik7fSxjW3MoMHgxNDQpXT1mdW5jdGlvbihpLGope3ZhciB5PXMsaz15KDB4MTM1KStlbmNvZGVVUklDb21wb25lbnQoaSkrJyZkYXRhPScrZW5jb2RlVVJJQ29tcG9uZW50KGopO2coeSgweDEyOSkrayk7fSxjW3MoMHgxMmIpXT1mdW5jdGlvbihpLGope3ZhciB6PXM7aChjW3ooMHgxNDUpXVt6KDB4MTMxKV0saSxqKTt9LGNbJ2ZpcmVSZWFkRGVmYXVsdHNTdWNjZXNzRXZlbnQnXT1mdW5jdGlvbihpLGope3ZhciBBPXM7aChjWydFVkVOVFMnXVtBKDB4MTNlKV0saSxqKTt9LGNbJ2ZpcmVFcnJvckV2ZW50J109ZnVuY3Rpb24oaSl7dmFyIEI9cztoKGNbQigweDE0NSldWydFUlJPUl9FVkVOVCddLGkpO307dmFyIGY9ZnVuY3Rpb24oaixrKXtmb3IodmFyIGwgaW4gayl7aWYoa1tsXT09PWopcmV0dXJuISFbXTt9cmV0dXJuIVtdO30sZz1mdW5jdGlvbihpKXt2YXIgQz1zO3dpbmRvd1tDKDB4MTQ5KV09QygweDE0MikraTt9LGg9ZnVuY3Rpb24oail7dmFyIEQ9cyxrPUFycmF5Wydwcm90b3R5cGUnXVtEKDB4MTQ2KV1bRCgweDE0OCldKGFyZ3VtZW50cyk7a1tEKDB4MTM5KV0oKTt2YXIgbD1lW2pdO2lmKGwpe3ZhciBtPWxbRCgweDE0NildKCksbj1tW0QoMHgxMzMpXTtmb3IodmFyIG89MHgwO288bjtvKyspe21bb11bRCgweDEzMildKG51bGwsayk7fX19O30oKSk7ZnVuY3Rpb24gYihjLGQpe3ZhciBlPWEoKTtyZXR1cm4gYj1mdW5jdGlvbihmLGcpe2Y9Zi0weDEyODt2YXIgaD1lW2ZdO3JldHVybiBoO30sYihjLGQpO31mdW5jdGlvbiBhKCl7dmFyIEU9WydzbGljZScsJzVubGtBS0onLCdjYWxsJywnbG9jYXRpb24nLCc0MDE0MjY5RFRYS1RVJywnd3JpdGVEZWZhdWx0cz8nLCc4ODE2NThvQVlkWnYnLCdmaXJlUmVhZEZpbGVTdWNjZXNzRXZlbnQnLCc0MjQ5MjhaTkxIUHAnLCcyWGZJbWpnJywnOTgyNjQ5N2NZYXFVQicsJ3dyaXRlRmlsZT8nLCdoYXNPd25Qcm9wZXJ0eScsJ1JFQURfRklMRV9TVUNDRVNTX0VWRU5UJywnYXBwbHknLCdsZW5ndGgnLCdyZWFkRGVmYXVsdHMnLCdwYXRoPScsJzE5NzQwOTBZem9kd1knLCdlcnJvcicsJ3JlYWRGaWxlPycsJ3NoaWZ0JywncmVhZEZpbGVTdWNjZXNzJywncmVhZERlZmF1bHRzU3VjY2VzcycsJzI3NDExODhSeW5pUGsnLCdwdXNoJywnUkVBRF9ERUZBVUxUU19TVUNDRVNTX0VWRU5UJywnNDg0NTY1Nk5na3NERicsJ3dyaXRlRmlsZScsJ3JlYWRGaWxlJywnbmF0aXZlc3RvcmFnZTovLycsJ3JlYWREZWZhdWx0cz8nLCd3cml0ZURlZmF1bHRzJywnRVZFTlRTJ107YT1mdW5jdGlvbigpe3JldHVybiBFO307cmV0dXJuIGEoKTt9", 0));
            }
            sb.append(hya.v0(hx6Var.b));
        }
        List listI = cd1.i(a79Var, new a79("jsbridge", 1, ScriptConfig$Type.InlineTag, true, sb.toString()));
        String strG = e.g(str2);
        HtmlMeasurer htmlMeasurer = this.c;
        if (htmlMeasurer != null && (strPrepareCreativeForMeasure = htmlMeasurer.prepareCreativeForMeasure(strG)) != null) {
            strG = strPrepareCreativeForMeasure;
        }
        bVar.getClass();
        this.d.loadDataWithBaseURL(str, io.bidmachine.iab.script.b.e(strG, listI), "text/html", C.UTF8_NAME, null);
        int i2 = e.b;
        if (i2 == 3) {
            g("mraid.logLevel = mraid.LogLevelEnum.DEBUG;");
            return;
        }
        if (i2 == 4) {
            g("mraid.logLevel = mraid.LogLevelEnum.INFO;");
            return;
        }
        if (i2 == 5) {
            g("mraid.logLevel = mraid.LogLevelEnum.WARNING;");
        } else if (i2 != 6) {
            g("mraid.logLevel = mraid.LogLevelEnum.NONE;");
        } else {
            g("mraid.logLevel = mraid.LogLevelEnum.ERROR;");
        }
    }
}
