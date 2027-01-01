package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.content.Intent;
import android.webkit.WebView;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import defpackage.al1;
import defpackage.ck6;
import defpackage.h44;
import defpackage.i44;
import defpackage.zk1;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KFunction;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c implements Function2 {
    public final /* synthetic */ MraidActivity a;
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m b;
    public final /* synthetic */ m c;
    public final /* synthetic */ h44 d;
    public final /* synthetic */ Function2 e;

    public c(MraidActivity mraidActivity, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m mVar, m mVar2, h44 h44Var, Function2 function2) {
        this.a = mraidActivity;
        this.b = mVar;
        this.c = mVar2;
        this.d = h44Var;
        this.e = function2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0047  */
    /* JADX WARN: Code duplicated, block: B:14:0x0067  */
    /* JADX WARN: Code duplicated, block: B:17:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws XmlPullParserException, IOException {
        m mVar;
        androidx.compose.runtime.d dVar;
        Object objF;
        ck6 ck6Var;
        boolean zE;
        Object objF2;
        Object objF3;
        al1 al1Var = (al1) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
            if (dVar2.x()) {
                dVar2.J();
            } else {
                mVar = this.c;
                WebView webView = mVar.c;
                MraidActivity mraidActivity = this.a;
                Intent intent = mraidActivity.getIntent();
                intent.getClass();
                int intExtra = intent.getIntExtra("CLOSE_DELAY_SECONDS", 0);
                dVar = (androidx.compose.runtime.d) al1Var;
                dVar.O(-674007660);
                objF = dVar.F();
                ck6Var = zk1.a;
                if (objF == ck6Var) {
                    objF = new com.moloco.sdk.acm.http.b(7);
                    dVar.V(objF);
                }
                Function1 function1 = (Function1) objF;
                dVar.p(false);
                dVar.O(-674005483);
                zE = dVar.e(mVar);
                objF2 = dVar.F();
                if (zE || objF2 == ck6Var) {
                    objF2 = new MraidActivity$d$a(mVar);
                    dVar.V(objF2);
                }
                dVar.p(false);
                Function0 function0 = (Function0) ((KFunction) objF2);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar = e.g;
                i44 i44Var = (i44) this.e.invoke(dVar, 0);
                androidx.compose.runtime.internal.a aVarC = com.moloco.sdk.internal.publisher.w.c(null, null, 0L, 0L, 0L, null, null, dVar, 255);
                dVar.O(-673994329);
                objF3 = dVar.F();
                if (objF3 == ck6Var) {
                    objF3 = new com.moloco.sdk.service_locator.i(6);
                    dVar.V(objF3);
                }
                dVar.p(false);
                h1.n(mraidActivity, this.b, webView, intExtra, function1, function0, this.d, bVar, i44Var, aVarC, (Function0) objF3, dVar, 24576);
            }
        } else {
            mVar = this.c;
            WebView webView2 = mVar.c;
            MraidActivity mraidActivity2 = this.a;
            Intent intent2 = mraidActivity2.getIntent();
            intent2.getClass();
            int intExtra2 = intent2.getIntExtra("CLOSE_DELAY_SECONDS", 0);
            dVar = (androidx.compose.runtime.d) al1Var;
            dVar.O(-674007660);
            objF = dVar.F();
            ck6Var = zk1.a;
            if (objF == ck6Var) {
                objF = new com.moloco.sdk.acm.http.b(7);
                dVar.V(objF);
            }
            Function1 function2 = (Function1) objF;
            dVar.p(false);
            dVar.O(-674005483);
            zE = dVar.e(mVar);
            objF2 = dVar.F();
            if (zE) {
                objF2 = new MraidActivity$d$a(mVar);
                dVar.V(objF2);
            } else {
                objF2 = new MraidActivity$d$a(mVar);
                dVar.V(objF2);
            }
            dVar.p(false);
            Function0 function3 = (Function0) ((KFunction) objF2);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar2 = e.g;
            i44 i44Var2 = (i44) this.e.invoke(dVar, 0);
            androidx.compose.runtime.internal.a aVarC2 = com.moloco.sdk.internal.publisher.w.c(null, null, 0L, 0L, 0L, null, null, dVar, 255);
            dVar.O(-673994329);
            objF3 = dVar.F();
            if (objF3 == ck6Var) {
                objF3 = new com.moloco.sdk.service_locator.i(6);
                dVar.V(objF3);
            }
            dVar.p(false);
            h1.n(mraidActivity2, this.b, webView2, intExtra2, function2, function3, this.d, bVar2, i44Var2, aVarC2, (Function0) objF3, dVar, 24576);
        }
        return Unit.a;
    }
}
