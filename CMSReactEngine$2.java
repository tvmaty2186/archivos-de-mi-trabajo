package com.newleaf.app.android.victor.cmsrn.engine;

import android.os.Handler;
import com.facebook.react.common.JavascriptException;
import com.newleaf.app.android.victor.cmsrn.CMSReactActivity;
import defpackage.au0;
import defpackage.cj5;
import defpackage.cx0;
import defpackage.du0;
import defpackage.f6c;
import defpackage.gu0;
import defpackage.gz6;
import defpackage.h8;
import defpackage.h9c;
import defpackage.jl5;
import defpackage.js1;
import defpackage.k05;
import defpackage.opb;
import defpackage.px8;
import defpackage.we9;
import defpackage.xc0;
import defpackage.y02;
import defpackage.yi5;
import defpackage.zi5;
import defpackage.zy5;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class CMSReactEngine$2 extends FunctionReferenceImpl implements Function1<Exception, Unit> {
    public CMSReactEngine$2(Object obj) {
        super(1, obj, a.class, "handleJsException", "handleJsException(Ljava/lang/Exception;)V", 0);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    /* JADX WARN: Code duplicated, block: B:59:0x010d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0113  */
    public final void invoke(Exception exc) {
        boolean z;
        String message;
        Object objM806constructorimpl;
        String extraDataAsJson;
        Object objH;
        exc.getClass();
        a aVar = (a) this.receiver;
        au0 au0Var = aVar.l;
        if (au0Var != null) {
            gz6 gz6Var = aVar.c;
            String strA = du0.a(au0Var);
            gz6Var.getClass();
            gu0 gu0Var = (gu0) ((ConcurrentHashMap) gz6Var.b).get(strA);
            if ((gu0Var != null ? gu0Var.a : null) == LoadState.SUCCESS) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        zy5.a.e("CMSRN-Engine", jl5.h("JS exception: ", exc.getMessage()));
        String str = z ? "BUNDLE_LOAD_FAILED" : "JS_EXCEPTION";
        au0 au0Var2 = aVar.l;
        Map mapH = au0Var2 != null ? kotlin.collections.b.h(new Pair("bundleName", au0Var2.b()), new Pair("bundleVersion", au0Var2.c)) : null;
        if (mapH == null) {
            mapH = kotlin.collections.b.d();
        }
        Pair pair = new Pair("message", exc.getMessage());
        boolean z2 = exc instanceof JavascriptException;
        JavascriptException javascriptException = z2 ? (JavascriptException) exc : null;
        f6c.M(str, kotlin.collections.b.k(mapH, kotlin.collections.b.h(pair, new Pair("extra", javascriptException != null ? javascriptException.getExtraDataAsJson() : null), new Pair("type", exc.getClass().getSimpleName()))));
        au0 au0Var3 = aVar.l;
        String str2 = au0Var3 != null ? au0Var3.c : null;
        String strB = au0Var3 != null ? au0Var3.b() : null;
        String str3 = aVar.m;
        JavascriptException javascriptException2 = z2 ? (JavascriptException) exc : null;
        if (javascriptException2 == null || (extraDataAsJson = javascriptException2.getExtraDataAsJson()) == null) {
            message = exc.getMessage();
            if (message == null) {
                message = "";
            }
        } else {
            try {
                px8 px8Var = Result.Companion;
                objH = Result.m806constructorimpl(new JSONObject(extraDataAsJson).optString("rawStack"));
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            if (Result.m812isFailureimpl(objH)) {
                objH = null;
            }
            message = (String) objH;
            if (message == null) {
                message = exc.getMessage();
                if (message == null) {
                    message = "";
                }
            } else {
                if (StringsKt.V(message)) {
                    message = null;
                }
                if (message == null) {
                    message = exc.getMessage();
                    if (message == null) {
                        message = "";
                    }
                }
            }
        }
        MatchResult matchResultFind$default = Regex.find$default(new Regex("(?m)^[ \\t]*at\\s"), message, 0, 2, null);
        String string = StringsKt.x0(matchResultFind$default != null ? message.substring(0, matchResultFind$default.d().a) : message).toString();
        String string2 = matchResultFind$default != null ? StringsKt.x0(message.substring(matchResultFind$default.d().a)).toString() : null;
        if (string2 == null) {
            string2 = "";
        }
        String str4 = (String) kotlin.sequences.a.g(StringsKt.Y(string));
        String str5 = str4 != null ? str4 : "";
        int iT = StringsKt.T(str5, ": ", 0, false, 6);
        boolean z3 = 1 <= iT && iT < 41;
        String string3 = StringsKt.x0(z3 ? str5.substring(0, iT) : exc.getClass().getSimpleName()).toString();
        if (StringsKt.V(string3)) {
            string3 = "JSError";
        }
        if (z3) {
            string = string.substring(iT + 2);
        }
        String string4 = StringsKt.x0(string).toString();
        if (StringsKt.V(string4)) {
            string4 = exc.getClass().getSimpleName();
        }
        String str6 = string4;
        if (!StringsKt.V(string2)) {
            message = string2;
        }
        if (StringsKt.V(message)) {
            message = js1.i(string3, ": ", str6);
        }
        yi5 yi5Var = new yi5(string3, str6, message, "onError", true, str2, strB, str3, System.currentTimeMillis(), 1);
        k05 k05Var = k05.e;
        cj5 cj5Var = k05.g;
        if (cj5Var == null) {
            xc0 xc0Var = k05.f;
            if (xc0Var == null) {
                cj5Var = null;
            } else {
                synchronized (k05Var) {
                    try {
                        cj5 cj5Var2 = k05.g;
                        if (cj5Var2 != null) {
                            cj5Var = cj5Var2;
                        } else {
                            try {
                                px8 px8Var3 = Result.Companion;
                                objM806constructorimpl = Result.m806constructorimpl(new cj5((zi5) xc0Var.invoke(), new we9()));
                            } catch (Throwable th2) {
                                px8 px8Var4 = Result.Companion;
                                objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th2));
                            }
                            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objM806constructorimpl);
                            if (thM809exceptionOrNullimpl != null) {
                                zy5.a.e("CMSRN-JsError", "create pipeline failed: " + thM809exceptionOrNullimpl.getMessage());
                            }
                            if (Result.m812isFailureimpl(objM806constructorimpl)) {
                                objM806constructorimpl = null;
                            }
                            cj5Var = (cj5) objM806constructorimpl;
                            if (cj5Var != null) {
                                k05.g = cj5Var;
                            } else {
                                cj5Var = null;
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        }
        String str7 = yi5Var.a;
        if (cj5Var == null) {
            zy5.a.h("CMSRN-JsError", "report before init, dropped: ".concat(str7));
        } else {
            int length = yi5Var.d.length() + yi5Var.c.length() + yi5Var.b.length() + str7.length();
            String str8 = yi5Var.f;
            if (str8 == null) {
                str8 = "";
            }
            int length2 = str8.length() + length;
            String str9 = yi5Var.g;
            if (str9 == null) {
                str9 = "";
            }
            int length3 = str9.length() + length2;
            String str10 = yi5Var.f4635h;
            long length4 = ((long) ((str10 != null ? str10 : "").length() + length3)) * 2;
            int iIncrementAndGet = cj5Var.j.incrementAndGet();
            long jAddAndGet = cj5Var.k.addAndGet(length4);
            zi5 zi5Var = cj5Var.a;
            if (iIncrementAndGet > zi5Var.d || jAddAndGet > zi5Var.e) {
                cj5Var.j.decrementAndGet();
                cj5Var.k.addAndGet(-length4);
                zy5.a.h("CMSRN-JsError", "ingress full, dropped: ".concat(str7));
            } else {
                opb opbVar = cj5Var.b;
                h8 h8Var = new h8(1, length4, cj5Var, yi5Var);
                opbVar.getClass();
                if (!((Handler) opbVar.b).post(h8Var)) {
                    cj5Var.j.decrementAndGet();
                    cj5Var.k.addAndGet(-length4);
                    zy5.a.h("CMSRN-JsError", "pipeline stopped, dropped: ".concat(str7));
                }
            }
        }
        h9c h9cVar = aVar.n;
        if (h9cVar != null) {
            CMSReactActivity cMSReactActivity = (CMSReactActivity) h9cVar.b;
            cx0 cx0Var = cMSReactActivity.I;
            if (cx0Var == null) {
                Intrinsics.h("pageState");
                throw null;
            }
            synchronized (cx0Var) {
                if (!((Boolean) cx0Var.a.getValue()).booleanValue() && !cx0Var.d) {
                    cx0Var.d = true;
                    c cVar = cx0Var.b;
                    if (cVar != null) {
                        cVar.f = "JS_FATAL";
                    }
                    zy5.a.h("CMSReactActivity", jl5.h("render-phase JS fatal, show native error page: ", exc.getMessage()));
                    cMSReactActivity.C("JS_EXCEPTION");
                }
            }
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Exception) obj);
        return Unit.a;
    }
}
