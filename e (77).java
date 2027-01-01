package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import android.webkit.WebView;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a;
import defpackage.al1;
import defpackage.av9;
import defpackage.bm6;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xp1;
import defpackage.zr6;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class e implements Function2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ bm6 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ e(String str, xp1 xp1Var, bm6 bm6Var, int i2) {
        this.a = 1;
        this.d = str;
        this.e = xp1Var;
        this.b = bm6Var;
        this.c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.a;
        int i3 = this.c;
        Object obj3 = this.e;
        bm6 bm6Var = this.b;
        Object obj4 = this.d;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                a.p((Function1) obj4, bm6Var, (Function1) obj3, (al1) obj, i3 | 1);
                break;
            case 1:
                ((Integer) obj2).getClass();
                r.b((String) obj4, (xp1) obj3, bm6Var, (al1) obj, i3 | 1);
                break;
            default:
                ((Integer) obj2).getClass();
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0.k((WebView) obj4, bm6Var, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v) obj3, (al1) obj, i3 | 1);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ e(Object obj, bm6 bm6Var, Object obj2, int i2, int i3) {
        this.a = i3;
        this.d = obj;
        this.b = bm6Var;
        this.e = obj2;
        this.c = i2;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.AdGoNextButtonKt$GoNextButton$1$1", f = "AdGoNextButton.kt", i = {}, l = {MBSupportMuteAdType.REWARD_VIDEO}, m = "invokeSuspend", n = {}, s = {})
    public final class b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ av9 b;
        public final /* synthetic */ zr6 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(av9 av9Var, zr6 zr6Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.b = av9Var;
            this.c = zr6Var;
        }

        public static final int a(av9 av9Var) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.f fVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.f) av9Var.getValue();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.d dVar = fVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.d ? (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.d) fVar : null;
            if (dVar != null) {
                return dVar.a;
            }
            return 0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                kotlinx.coroutines.flow.o oVar = new kotlinx.coroutines.flow.o(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.k(androidx.compose.runtime.e.i(new n(this.b, 0)), 2));
                com.moloco.sdk.internal.publisher.a0 a0Var = new com.moloco.sdk.internal.publisher.a0(this.c, 4);
                this.a = 1;
                if (oVar.collect(a0Var, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }
    }
}
