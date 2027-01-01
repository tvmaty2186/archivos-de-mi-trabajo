package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.content.Context;
import com.moloco.sdk.internal.m0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.o0;
import defpackage.j2b;
import defpackage.m55;
import defpackage.t3b;
import java.util.LinkedHashMap;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class n extends h {
    public final Function0 k;
    public final Function0 l;

    public n(Context context, String str, Function0 function0, Function0 function1, Function0 function2, Function1 function3, o0 o0Var, i iVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.l lVar) {
        new LinkedHashMap();
        context.getClass();
        str.getClass();
        function2.getClass();
        function3.getClass();
        o0Var.getClass();
        super(context, str, r.Inline, function2, new t3b(9, function2, lVar), function3, o0Var, true, iVar);
        this.k = function0;
        this.l = function1;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.h
    public final void a() {
        this.k.invoke();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.h
    public final void g() {
        if (this.f1741i == t.Expanded) {
            f(t.Default);
        }
        this.l.invoke();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(Continuation continuation) {
        m.a aVar;
        if (continuation instanceof m.a) {
            aVar = (m.a) continuation;
            int i2 = aVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.d = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new m.a(this, continuation);
            }
        } else {
            aVar = new m.a(this, continuation);
        }
        Object objD = aVar.b;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = aVar.d;
        if (i3 == 0) {
            kotlin.b.b(objD);
            aVar.a = this;
            aVar.d = 1;
            objD = d(aVar);
            if (objD == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = (n) aVar.a;
            kotlin.b.b(objD);
        }
        if (objD instanceof m0) {
            return this.g.f;
        }
        return null;
    }
}
