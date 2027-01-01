package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview;

import android.webkit.WebView;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.T$b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v;
import defpackage.al1;
import defpackage.as6;
import defpackage.ck6;
import defpackage.gr3;
import defpackage.hw6;
import defpackage.hya;
import defpackage.i44;
import defpackage.n41;
import defpackage.yz2;
import defpackage.zk1;
import defpackage.zr6;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ WebView b;
    public final /* synthetic */ as6 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ Function0 f;
    public final /* synthetic */ Function0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f1890h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function2 f1891i;
    public final /* synthetic */ v j;
    public final /* synthetic */ yz2 k;
    public final /* synthetic */ boolean l;

    public /* synthetic */ i(WebView webView, as6 as6Var, int i2, Function1 function1, Function0 function0, Function0 function2, long j, Function2 function3, v vVar, yz2 yz2Var, boolean z, int i3) {
        this.a = i3;
        this.b = webView;
        this.c = as6Var;
        this.d = i2;
        this.e = function1;
        this.f = function0;
        this.g = function2;
        this.f1890h = j;
        this.f1891i = function3;
        this.j = vVar;
        this.k = yz2Var;
        this.l = z;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:19:0x0076  */
    /* JADX WARN: Code duplicated, block: B:21:0x0086  */
    /* JADX WARN: Code duplicated, block: B:25:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:32:0x0107  */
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
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        androidx.compose.runtime.d dVar;
        Object objF;
        ck6 ck6Var;
        q qVar;
        WebView webView;
        boolean zE;
        Object objF2;
        Object objF3;
        as6 as6Var;
        zr6 zr6Var;
        boolean zE2;
        Object objF4;
        switch (this.a) {
            case 0:
                al1 al1Var = (al1) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
                    if (dVar2.x()) {
                        dVar2.J();
                    } else {
                        dVar = (androidx.compose.runtime.d) al1Var;
                        dVar.O(1335704684);
                        objF = dVar.F();
                        ck6Var = zk1.a;
                        if (objF == ck6Var) {
                            Lazy lazy = com.moloco.sdk.service_locator.h.a;
                            objF = new r();
                            dVar.V(objF);
                        }
                        qVar = (q) objF;
                        dVar.p(false);
                        dVar.O(1335709510);
                        webView = this.b;
                        zE = dVar.e(webView);
                        objF2 = dVar.F();
                        if (zE || objF2 == ck6Var) {
                            r rVar = (r) qVar;
                            rVar.getClass();
                            webView.getClass();
                            objF2 = d0.d(new n41(new T$b(webView, rVar, null)));
                            dVar.V(objF2);
                        }
                        gr3 gr3Var = (gr3) objF2;
                        dVar.p(false);
                        dVar.O(1335714159);
                        objF3 = dVar.F();
                        as6Var = this.c;
                        if (objF3 == ck6Var) {
                            objF3 = androidx.compose.runtime.e.f(((f0) as6Var).getValue(), ck6.e);
                            dVar.V(objF3);
                        }
                        zr6Var = (zr6) objF3;
                        dVar.p(false);
                        Unit unit = Unit.a;
                        dVar.O(1335717996);
                        zE2 = dVar.e(zr6Var) | dVar.e(as6Var);
                        objF4 = dVar.F();
                        if (zE2 || objF4 == ck6Var) {
                            objF4 = new b$c$a$a(zr6Var, as6Var, null);
                            dVar.V(objF4);
                        }
                        dVar.p(false);
                        hya.c(dVar, unit, (Function2) objF4);
                        h1.o(this.b, this.d, zr6Var, this.e, this.f, this.g, null, this.f1890h, (i44) this.f1891i.invoke(dVar, 0), this.j, this.k.a, this.l, gr3Var, dVar, 384);
                    }
                } else {
                    dVar = (androidx.compose.runtime.d) al1Var;
                    dVar.O(1335704684);
                    objF = dVar.F();
                    ck6Var = zk1.a;
                    if (objF == ck6Var) {
                        Lazy lazy2 = com.moloco.sdk.service_locator.h.a;
                        objF = new r();
                        dVar.V(objF);
                    }
                    qVar = (q) objF;
                    dVar.p(false);
                    dVar.O(1335709510);
                    webView = this.b;
                    zE = dVar.e(webView);
                    objF2 = dVar.F();
                    if (zE) {
                        r rVar2 = (r) qVar;
                        rVar2.getClass();
                        webView.getClass();
                        objF2 = d0.d(new n41(new T$b(webView, rVar2, null)));
                        dVar.V(objF2);
                    } else {
                        r rVar3 = (r) qVar;
                        rVar3.getClass();
                        webView.getClass();
                        objF2 = d0.d(new n41(new T$b(webView, rVar3, null)));
                        dVar.V(objF2);
                    }
                    gr3 gr3Var2 = (gr3) objF2;
                    dVar.p(false);
                    dVar.O(1335714159);
                    objF3 = dVar.F();
                    as6Var = this.c;
                    if (objF3 == ck6Var) {
                        objF3 = androidx.compose.runtime.e.f(((f0) as6Var).getValue(), ck6.e);
                        dVar.V(objF3);
                    }
                    zr6Var = (zr6) objF3;
                    dVar.p(false);
                    Unit unit2 = Unit.a;
                    dVar.O(1335717996);
                    zE2 = dVar.e(zr6Var) | dVar.e(as6Var);
                    objF4 = dVar.F();
                    if (zE2) {
                        objF4 = new b$c$a$a(zr6Var, as6Var, null);
                        dVar.V(objF4);
                    } else {
                        objF4 = new b$c$a$a(zr6Var, as6Var, null);
                        dVar.V(objF4);
                    }
                    dVar.p(false);
                    hya.c(dVar, unit2, (Function2) objF4);
                    h1.o(this.b, this.d, zr6Var, this.e, this.f, this.g, null, this.f1890h, (i44) this.f1891i.invoke(dVar, 0), this.j, this.k.a, this.l, gr3Var2, dVar, 384);
                }
                break;
            default:
                al1 al1Var2 = (al1) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    androidx.compose.runtime.d dVar3 = (androidx.compose.runtime.d) al1Var2;
                    if (dVar3.x()) {
                        dVar3.J();
                    } else {
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme.d.a(false, hw6.S(al1Var2, -101529568, new i(this.b, this.c, this.d, this.e, this.f, this.g, this.f1890h, this.f1891i, this.j, this.k, this.l, 0)), al1Var2, 48);
                    }
                } else {
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme.d.a(false, hw6.S(al1Var2, -101529568, new i(this.b, this.c, this.d, this.e, this.f, this.g, this.f1890h, this.f1891i, this.j, this.k, this.l, 0)), al1Var2, 48);
                }
                break;
        }
        return Unit.a;
    }
}
