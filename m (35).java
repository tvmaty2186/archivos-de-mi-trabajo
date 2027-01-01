package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.webkit.WebView;
import defpackage.cv9;
import defpackage.dk9;
import defpackage.e94;
import defpackage.gn8;
import defpackage.rj9;
import defpackage.wj1;
import defpackage.ws1;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.g {
    public final Function0 a;
    public final ws1 b;
    public final WebView c;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.l d;
    public final wj1 e;
    public final kotlinx.coroutines.flow.b0 f;
    public final kotlinx.coroutines.flow.b0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final gn8 f1742h;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidInline", f = "MraidInline.kt", i = {0}, l = {49}, m = "load", n = {"this"}, s = {"L$0"})
    public final class a extends ContinuationImpl {
        public Object a;
        public /* synthetic */ Object b;
        public final /* synthetic */ n c;
        public int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(n nVar, Continuation<? super a> continuation) {
            super(continuation);
            this.c = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return this.c.h(this);
        }
    }

    public m(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.v.c cVar, ws1 ws1Var, WebView webView, rj9 rj9Var) {
        ws1Var.getClass();
        webView.getClass();
        rj9Var.getClass();
        this.a = cVar;
        this.b = ws1Var;
        this.c = webView;
        this.d = null;
        this.e = new wj1(0, ws1Var);
        kotlinx.coroutines.flow.b0 b0VarD = e94.d(0, 0, null, 7);
        this.f = b0VarD;
        this.g = b0VarD;
        this.f1742h = kotlinx.coroutines.flow.e.u(new k(rj9Var, 0), ws1Var, dk9.a, null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        this.a.invoke();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.g
    public final cv9 l() {
        return (gn8) this.e.d;
    }
}
