package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import com.newleaf.app.android.victor.R;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.abc;
import defpackage.b46;
import defpackage.d7b;
import defpackage.gr3;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.pq1;
import defpackage.r6b;
import defpackage.uq1;
import defpackage.ws1;
import defpackage.yg4;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public final class n extends FrameLayout {
    public static final yg4 o;
    public final gr3 a;
    public final gr3 b;
    public final int c;
    public final int d;
    public final long e;
    public final DecelerateInterpolator f;
    public Function1 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function0 f1845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function2 f1846i;
    public boolean j;
    public com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f k;
    public com.moloco.sdk.xenoss.sdkdevkit.android.core.services.g l;
    public uq1 m;
    public final ImageView n;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        public a(Object obj) {
            super(0, obj, n.class, "onIconClick", "onIconClick()V", 0);
        }

        public final void a() {
            n nVar = (n) this.receiver;
            boolean z = nVar.j;
            boolean z2 = !z;
            Function1 function1 = nVar.g;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(z2));
            }
            a$a$c$a a_a_c_a = !z ? a$a$c$a.UNMUTE : a$a$c$a.MUTE;
            a$a$c$a a_a_c_a2 = nVar.j ? a$a$c$a.UNMUTE : a$a$c$a.MUTE;
            Function2 function2 = nVar.f1846i;
            if (function2 != null) {
                function2.invoke(new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c(a_a_c_a, nVar.k, nVar.l), a_a_c_a2);
            }
            Function0 function0 = nVar.f1845h;
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.MuteButtonView$onAttachedToWindow$1", f = "MuteButton.kt", i = {}, l = {Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public final class c extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((c) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                n nVar = n.this;
                gr3 gr3Var = nVar.a;
                h0 h0Var = new h0(nVar, 0);
                this.a = 1;
                if (gr3Var.collect(h0Var, this) == coroutine_suspended) {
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

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.MuteButtonView$onAttachedToWindow$2", f = "MuteButton.kt", i = {}, l = {Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public final class d extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((d) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n.this.new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            int i3 = 1;
            if (i2 == 0) {
                kotlin.b.b(obj);
                n nVar = n.this;
                gr3 gr3Var = nVar.b;
                h0 h0Var = new h0(nVar, i3);
                this.a = 1;
                if (gr3Var.collect(h0Var, this) == coroutine_suspended) {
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

    static {
        pa2 pa2Var = ow2.a;
        o = b46.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, gr3 gr3Var, gr3 gr3Var2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        super(context);
        context.getClass();
        gr3Var.getClass();
        gr3Var2.getClass();
        this.a = gr3Var;
        this.b = gr3Var2;
        this.c = i3;
        this.d = i4;
        this.e = getResources().getInteger(R.integer.moloco_animated_visibility_fade_duration_ms);
        this.f = new DecelerateInterpolator();
        this.k = new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f(0.0f, 0.0f);
        this.l = new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.g(0.0f, 0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i5, i5, i7);
        layoutParams.setMargins(i8, i8, i8, i8);
        setLayoutParams(layoutParams);
        setVisibility(8);
        setAlpha(0.0f);
        CharSequence string = context.getString(R.string.moloco_mute_button_content_description);
        string.getClass();
        setContentDescription(string);
        setTag(string);
        ImageView imageViewB = c0.b(context, i4, i2, i5, i6, context.getString(R.string.moloco_mute_button_icon_content_description), Integer.valueOf(i9), new a(this));
        this.n = imageViewB;
        addView(imageViewB);
        com.facebook.g0 g0Var = new com.facebook.g0(29);
        WeakHashMap weakHashMap = d7b.a;
        r6b.u(this, g0Var);
    }

    @Nullable
    public final Function0<Unit> getExtraOnClick() {
        return this.f1845h;
    }

    @Nullable
    public final Function2<com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c, a$a$c$a, Unit> getOnButtonReplaced() {
        return this.f1846i;
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnMuteChange() {
        return this.g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uq1 uq1VarB = abc.b(kotlin.coroutines.f.plus(kotlinx.coroutines.c.a(), o));
        this.m = uq1VarB;
        ki1.C(uq1VarB, null, null, new c(null), 3);
        ki1.C(uq1VarB, null, null, new d(null), 3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uq1 uq1Var = this.m;
        if (uq1Var != null) {
            abc.m(uq1Var, null);
        }
        this.m = null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (z) {
            int[] iArr = new int[2];
            getLocationInWindow(iArr);
            this.k = new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f(iArr[0] / Resources.getSystem().getDisplayMetrics().density, iArr[1] / Resources.getSystem().getDisplayMetrics().density);
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.g gVar = new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.g((i4 - i2) / Resources.getSystem().getDisplayMetrics().density, (i5 - i3) / Resources.getSystem().getDisplayMetrics().density);
            this.l = gVar;
            a$a$c$a a_a_c_a = this.j ? a$a$c$a.UNMUTE : a$a$c$a.MUTE;
            Function2 function2 = this.f1846i;
            if (function2 != null) {
                function2.invoke(new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c(a_a_c_a, this.k, gVar), a_a_c_a);
            }
        }
    }

    public final void setExtraOnClick(@Nullable Function0<Unit> function0) {
        this.f1845h = function0;
    }

    public final void setOnButtonReplaced(@Nullable Function2<? super com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c, ? super a$a$c$a, Unit> function2) {
        this.f1846i = function2;
    }

    public final void setOnMuteChange(@Nullable Function1<? super Boolean, Unit> function1) {
        this.g = function1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ n(Context context, gr3 gr3Var, gr3 gr3Var2, int i2) {
        int iA = (i2 & 8) != 0 ? com.moloco.sdk.internal.publisher.w.a(context) : -1;
        int i3 = (i2 & 16) != 0 ? R.drawable.ic_round_volume_off_24 : R.drawable.moloco_twotone_volume_off_24;
        int i4 = (i2 & 32) != 0 ? R.drawable.ic_round_volume_up_24 : R.drawable.moloco_twotone_volume_up_24;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.moloco_mute_button_size);
        this(context, gr3Var, gr3Var2, iA, i3, i4, dimensionPixelSize, dimensionPixelSize, 8388659, context.getResources().getDimensionPixelSize(R.dimen.moloco_default_ad_button_padding), pq1.getColor(context, R.color.moloco_button_background));
    }
}
