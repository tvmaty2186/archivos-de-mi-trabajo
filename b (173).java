package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers;

import androidx.core.app.NotificationCompat;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.x;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p0;
import defpackage.bg9;
import defpackage.e94;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.m55;
import defpackage.uq1;
import defpackage.ws1;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.b0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a {
    public final x a;
    public final uq1 b;
    public final b0 c;
    public final b0 d;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.ClickthroughEventHandler$handleEvent$1", f = "ClickthroughEventHandler.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, s = {})
    public final class a extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Continuation<? super a> continuation) {
            super(2, continuation);
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return b.this.new a(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object obj2;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                x xVar = b.this.a;
                String str = this.c;
                str.getClass();
                b0 b0Var = b.this.c;
                this.a = 1;
                if (!((p0) xVar.a).a(str) || b0Var == null) {
                    obj2 = Unit.a;
                } else {
                    obj2 = Unit.a;
                    Object objEmit = b0Var.emit(obj2, this);
                    if (objEmit == m55.getCOROUTINE_SUSPENDED()) {
                        obj2 = objEmit;
                    }
                }
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }
    }

    public b(x xVar, uq1 uq1Var) {
        this.a = xVar;
        this.b = uq1Var;
        b0 b0VarD = e94.d(0, 0, null, 7);
        this.c = b0VarD;
        this.d = b0VarD;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    public final void a(JSONObject jSONObject) throws JSONException {
        if (Intrinsics.b(jSONObject.getString(NotificationCompat.CATEGORY_EVENT), CollectionsKt.O(bg9.a("clickthrough")))) {
            MolocoLogger.debug$default(MolocoLogger.INSTANCE, "ClickthroughEventHandler", jl5.h("Ad clicked on ", jSONObject.getString("contentType")), false, 4, null);
            ki1.C(this.b, null, null, new a(jSONObject.getString("url"), null), 3);
            return;
        }
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, "ClickthroughEventHandler", "Event not supported: " + jSONObject.getString(NotificationCompat.CATEGORY_EVENT), false, 4, null);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    public final String b() {
        return "ClickthroughEventHandler";
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.a
    public final Set a() {
        return bg9.a("clickthrough");
    }
}
