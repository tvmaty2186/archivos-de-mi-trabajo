package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.content.Context;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.o0;
import defpackage.abc;
import defpackage.b46;
import defpackage.ki1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.uq1;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class h implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p {
    public final String a;
    public final r b;
    public Function0 c;
    public Function1 d;
    public Function1 e;
    public final boolean f;
    public final i g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final uq1 f1740h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public t f1741i;
    public final c0 j;

    public h(Context context, String str, r rVar, Function0 function0, Function1 function1, Function1 function2, o0 o0Var, boolean z, i iVar) {
        context.getClass();
        str.getClass();
        rVar.getClass();
        function0.getClass();
        function2.getClass();
        o0Var.getClass();
        this.a = str;
        this.b = rVar;
        this.c = function0;
        this.d = function1;
        this.e = function2;
        this.f = z;
        this.g = iVar;
        pa2 pa2Var = ow2.a;
        uq1 uq1VarB = abc.b(b46.a);
        this.f1740h = uq1VarB;
        this.j = new c0(iVar.f, context, uq1VarB);
    }

    public final Object d(Continuation continuation) {
        return ki1.g(this.f1740h, null, null, new e.a(this, null), 3).m(continuation);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        abc.m(this.f1740h, null);
        this.g.destroy();
        this.j.destroy();
    }

    public final void f(t tVar) {
        this.f1741i = tVar;
        if (tVar != null) {
            this.g.h("mraidbridge.setState(" + JSONObject.quote(tVar.c()) + ')');
        }
    }

    public abstract void g();

    public void a() {
    }
}
