package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.snapshots.e;
import androidx.compose.ui.input.nestedscroll.c;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.n;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import defpackage.az6;
import defpackage.bm6;
import defpackage.d01;
import defpackage.d7b;
import defpackage.ds5;
import defpackage.h03;
import defpackage.j2b;
import defpackage.jg8;
import defpackage.jna;
import defpackage.jr0;
import defpackage.ki1;
import defpackage.lu0;
import defpackage.m55;
import defpackage.mi7;
import defpackage.no5;
import defpackage.oc;
import defpackage.q59;
import defpackage.rk;
import defpackage.te6;
import defpackage.vc7;
import defpackage.vo9;
import defpackage.vz;
import defpackage.w34;
import defpackage.ws1;
import defpackage.xe2;
import defpackage.xla;
import defpackage.ye2;
import defpackage.yk;
import defpackage.yl1;
import defpackage.zl6;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u00002\u00020\u00012\u00020\u0002J\u0011\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR.\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R6\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\"\u001a\u00020\u001b2\u0006\u0010\n\u001a\u00020\u001b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R0\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0013\u0018\u00010#8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u00102\u001a\u00020+2\u0006\u0010\n\u001a\u00020+8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R0\u00106\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u0013\u0018\u00010#8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b3\u0010%\u001a\u0004\b4\u0010'\"\u0004\b5\u0010)R.\u0010>\u001a\u0004\u0018\u0001072\b\u0010\n\u001a\u0004\u0018\u0001078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R.\u0010F\u001a\u0004\u0018\u00010?2\b\u0010\n\u001a\u0004\u0018\u00010?8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER0\u0010K\u001a\u0010\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u0013\u0018\u00010#8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bH\u0010%\u001a\u0004\bI\u0010'\"\u0004\bJ\u0010)R\u0017\u0010Q\u001a\u00020L8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P¨\u0006R"}, d2 = {"Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "Landroid/view/ViewGroup;", "Laz6;", "Landroid/view/ViewGroup$LayoutParams;", "getLayoutParams", "()Landroid/view/ViewGroup$LayoutParams;", "", "getNestedScrollAxes", "()I", "Landroid/view/View;", "value", "b", "Landroid/view/View;", "getView", "()Landroid/view/View;", "setView$ui_release", "(Landroid/view/View;)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lkotlin/Function0;", "", "c", "Lkotlin/jvm/functions/Function0;", "getUpdate", "()Lkotlin/jvm/functions/Function0;", "setUpdate", "(Lkotlin/jvm/functions/Function0;)V", "update", "Lbm6;", "e", "Lbm6;", "getModifier", "()Lbm6;", "setModifier", "(Lbm6;)V", "modifier", "Lkotlin/Function1;", "f", "Lkotlin/jvm/functions/Function1;", "getOnModifierChanged$ui_release", "()Lkotlin/jvm/functions/Function1;", "setOnModifierChanged$ui_release", "(Lkotlin/jvm/functions/Function1;)V", "onModifierChanged", "Lxe2;", "g", "Lxe2;", "getDensity", "()Lxe2;", "setDensity", "(Lxe2;)V", "density", "h", "getOnDensityChanged$ui_release", "setOnDensityChanged$ui_release", "onDensityChanged", "Lds5;", "i", "Lds5;", "getLifecycleOwner", "()Lds5;", "setLifecycleOwner", "(Lds5;)V", "lifecycleOwner", "Lq59;", "j", "Lq59;", "getSavedStateRegistryOwner", "()Lq59;", "setSavedStateRegistryOwner", "(Lq59;)V", "savedStateRegistryOwner", "", "n", "getOnRequestDisallowInterceptTouchEvent$ui_release", "setOnRequestDisallowInterceptTouchEvent$ui_release", "onRequestDisallowInterceptTouchEvent", "Landroidx/compose/ui/node/e;", "s", "Landroidx/compose/ui/node/e;", "getLayoutNode", "()Landroidx/compose/ui/node/e;", "layoutNode", "ui_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class AndroidViewHolder extends ViewGroup implements az6 {
    public final androidx.compose.ui.input.nestedscroll.a a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public View view;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Function0 update;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public bm6 modifier;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Function1 onModifierChanged;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public xe2 density;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public Function1 onDensityChanged;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public ds5 lifecycleOwner;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public q59 savedStateRegistryOwner;
    public final e k;
    public final Function1 l;
    public final Function0 m;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Function1 onRequestDisallowInterceptTouchEvent;
    public final int[] o;
    public int p;
    public int q;
    public final vz r;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final androidx.compose.ui.node.e layoutNode;

    /* JADX INFO: renamed from: androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedFling$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {1, 6, 0})
    @DebugMetadata(c = "androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedFling$1", f = "AndroidViewHolder.android.kt", i = {}, l = {470, 475}, m = "invokeSuspend", n = {}, s = {})
    final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $consumed;
        final /* synthetic */ long $viewVelocity;
        int label;
        final /* synthetic */ AndroidViewHolder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, AndroidViewHolder androidViewHolder, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$consumed = z;
            this.this$0 = androidViewHolder;
            this.$viewVelocity = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$consumed, this.this$0, this.$viewVelocity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
        
            if (r4.a(r5, r7, r10) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
        
            if (r1.a(r2, r4, r10) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0043, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1a
                if (r1 == r3) goto L16
                if (r1 != r2) goto Lf
                goto L16
            Lf:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r10)
                r10 = 0
                return r10
            L16:
                kotlin.b.b(r11)
                goto L44
            L1a:
                kotlin.b.b(r11)
                boolean r11 = r10.$consumed
                androidx.compose.ui.viewinterop.AndroidViewHolder r1 = r10.this$0
                if (r11 != 0) goto L33
                androidx.compose.ui.input.nestedscroll.a r4 = r1.a
                long r5 = defpackage.f1b.b
                long r7 = r10.$viewVelocity
                r10.label = r3
                r9 = r10
                java.lang.Object r10 = r4.a(r5, r7, r9)
                if (r10 != r0) goto L44
                goto L43
            L33:
                r6 = r10
                androidx.compose.ui.input.nestedscroll.a r1 = r1.a
                r10 = r2
                long r2 = r6.$viewVelocity
                long r4 = defpackage.f1b.b
                r6.label = r10
                java.lang.Object r10 = r1.a(r2, r4, r6)
                if (r10 != r0) goto L44
            L43:
                return r0
            L44:
                kotlin.Unit r10 = kotlin.Unit.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.viewinterop.AndroidViewHolder.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedPreFling$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {1, 6, 0})
    @DebugMetadata(c = "androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedPreFling$1", f = "AndroidViewHolder.android.kt", i = {}, l = {488}, m = "invokeSuspend", n = {}, s = {})
    final class C04841 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $toBeConsumed;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04841(long j, Continuation<? super C04841> continuation) {
            super(2, continuation);
            this.$toBeConsumed = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AndroidViewHolder.this.new C04841(this.$toBeConsumed, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C04841) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                androidx.compose.ui.input.nestedscroll.a aVar = AndroidViewHolder.this.a;
                long j = this.$toBeConsumed;
                this.label = 1;
                if (aVar.b(j, this) == coroutine_suspended) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidViewHolder(Context context, yl1 yl1Var, androidx.compose.ui.input.nestedscroll.a aVar) {
        super(context);
        context.getClass();
        aVar.getClass();
        this.a = aVar;
        if (yl1Var != null) {
            LinkedHashMap linkedHashMap = n.a;
            setTag(R.id.androidx_compose_ui_view_composition_context, yl1Var);
        }
        setSaveFromParentEnabled(false);
        this.update = new Function0<Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$update$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m114invoke();
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m114invoke() {
            }
        };
        this.modifier = zl6.a;
        this.density = new ye2(1.0f, 1.0f);
        this.k = new e(new Function1<Function0<? extends Unit>, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$snapshotObserver$1
            {
                super(1);
            }

            public final void invoke(@NotNull Function0<Unit> function0) {
                function0.getClass();
                if (this.this$0.getHandler().getLooper() == Looper.myLooper()) {
                    function0.invoke();
                } else {
                    this.this$0.getHandler().post(new oc(5, function0));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Function0<Unit>) obj);
                return Unit.a;
            }
        });
        this.l = new Function1<AndroidViewHolder, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$onCommitAffectingUpdate$1
            {
                super(1);
            }

            public final void invoke(@NotNull AndroidViewHolder androidViewHolder) {
                androidViewHolder.getClass();
                this.this$0.getHandler().post(new oc(4, this.this$0.m));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AndroidViewHolder) obj);
                return Unit.a;
            }
        };
        this.m = new Function0<Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$runUpdate$1
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m113invoke() {
                AndroidViewHolder androidViewHolder = this.this$0;
                if (androidViewHolder.d) {
                    androidViewHolder.k.c(androidViewHolder, androidViewHolder.l, androidViewHolder.getUpdate());
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m113invoke();
                return Unit.a;
            }
        };
        this.o = new int[2];
        this.p = Integer.MIN_VALUE;
        this.q = Integer.MIN_VALUE;
        this.r = new vz(8);
        final androidx.compose.ui.node.e eVar = new androidx.compose.ui.node.e(false);
        final bm6 bm6VarB = w34.B(androidx.compose.ui.draw.a.a(androidx.compose.ui.input.pointer.b.a(this), new Function1<h03, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$coreModifier$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@NotNull h03 h03Var) {
                h03Var.getClass();
                androidx.compose.ui.node.e eVar2 = eVar;
                AndroidViewHolder androidViewHolder = this;
                d01 d01VarY = h03Var.o().Y();
                mi7 mi7Var = eVar2.g;
                AndroidComposeView androidComposeView = mi7Var instanceof AndroidComposeView ? (AndroidComposeView) mi7Var : null;
                if (androidComposeView != null) {
                    Canvas canvasA = rk.a(d01VarY);
                    androidViewHolder.getClass();
                    canvasA.getClass();
                    androidComposeView.getAndroidViewsHandler$ui_release().getClass();
                    androidViewHolder.draw(canvasA);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((h03) obj);
                return Unit.a;
            }
        }), new Function1<no5, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$coreModifier$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@NotNull no5 no5Var) {
                no5Var.getClass();
                jr0.a(this.$this_run, eVar);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((no5) obj);
                return Unit.a;
            }
        });
        eVar.C(this.modifier.w(bm6VarB));
        this.onModifierChanged = new Function1<bm6, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@NotNull bm6 bm6Var) {
                bm6Var.getClass();
                eVar.C(bm6Var.w(bm6VarB));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((bm6) obj);
                return Unit.a;
            }
        };
        eVar.A(this.density);
        this.onDensityChanged = new Function1<xe2, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$2
            {
                super(1);
            }

            public final void invoke(@NotNull xe2 xe2Var) {
                xe2Var.getClass();
                eVar.A(xe2Var);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((xe2) obj);
                return Unit.a;
            }
        };
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        eVar.J = new Function1<mi7, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@NotNull mi7 mi7Var) {
                mi7Var.getClass();
                AndroidComposeView androidComposeView = mi7Var instanceof AndroidComposeView ? (AndroidComposeView) mi7Var : null;
                if (androidComposeView != null) {
                    AndroidViewHolder androidViewHolder = this.$this_run;
                    androidx.compose.ui.node.e eVar2 = eVar;
                    androidViewHolder.getClass();
                    eVar2.getClass();
                    androidComposeView.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().put(androidViewHolder, eVar2);
                    androidComposeView.getAndroidViewsHandler$ui_release().addView(androidViewHolder);
                    androidComposeView.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().put(eVar2, androidViewHolder);
                    WeakHashMap weakHashMap = d7b.a;
                    androidViewHolder.setImportantForAccessibility(1);
                    d7b.o(androidViewHolder, new yk(eVar2, androidComposeView, androidComposeView));
                }
                View view = ref$ObjectRef.element;
                if (view != null) {
                    this.$this_run.setView$ui_release(view);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((mi7) obj);
                return Unit.a;
            }
        };
        eVar.K = new Function1<mi7, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [T, android.view.View] */
            public final void invoke(@NotNull mi7 mi7Var) {
                mi7Var.getClass();
                AndroidComposeView androidComposeView = mi7Var instanceof AndroidComposeView ? (AndroidComposeView) mi7Var : null;
                if (androidComposeView != null) {
                    AndroidViewHolder androidViewHolder = this.$this_run;
                    androidViewHolder.getClass();
                    androidComposeView.getAndroidViewsHandler$ui_release().removeView(androidViewHolder);
                    xla.c(androidComposeView.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder()).remove(androidComposeView.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().remove(androidViewHolder));
                    WeakHashMap weakHashMap = d7b.a;
                    androidViewHolder.setImportantForAccessibility(0);
                }
                ref$ObjectRef.element = this.$this_run.getView();
                this.$this_run.setView$ui_release(null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((mi7) obj);
                return Unit.a;
            }
        };
        eVar.B(new a(this, eVar));
        this.layoutNode = eVar;
    }

    public static final int c(AndroidViewHolder androidViewHolder, int i2, int i3, int i4) {
        if (i4 >= 0 || i2 == i3) {
            return View.MeasureSpec.makeMeasureSpec(jg8.d(i4, i2, i3), 1073741824);
        }
        if (i4 != -2 || i3 == Integer.MAX_VALUE) {
            return (i4 != -1 || i3 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
    }

    @Override // defpackage.zy6
    public final void a(int i2, View view) {
        vz vzVar = this.r;
        if (i2 == 1) {
            vzVar.c = 0;
        } else {
            vzVar.b = 0;
        }
    }

    @Override // defpackage.zy6
    public final void b(View view, View view2, int i2, int i3) {
        view.getClass();
        vz vzVar = this.r;
        if (i3 == 1) {
            vzVar.c = i2;
        } else {
            vzVar.b = i2;
        }
    }

    @Override // defpackage.zy6
    public final void e(View view, int i2, int i3, int i4, int i5, int i6) {
        if (isNestedScrollingEnabled()) {
            long jC = lu0.c(i2 * (-1.0f), i3 * (-1.0f));
            long jC2 = lu0.c(i4 * (-1.0f), i5 * (-1.0f));
            int i7 = i6 == 0 ? 1 : 2;
            c cVar = this.a.c;
            if (cVar != null) {
                cVar.f(i7, jC, jC2);
            } else {
                int i8 = vc7.e;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.o;
        getLocationInWindow(iArr);
        int i2 = iArr[0];
        region.op(i2, iArr[1], getWidth() + i2, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @NotNull
    public final xe2 getDensity() {
        return this.density;
    }

    @NotNull
    public final androidx.compose.ui.node.e getLayoutNode() {
        return this.layoutNode;
    }

    @Override // android.view.View
    @Nullable
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams;
        View view = this.view;
        return (view == null || (layoutParams = view.getLayoutParams()) == null) ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    @Nullable
    public final ds5 getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    @NotNull
    public final bm6 getModifier() {
        return this.modifier;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.r.c();
    }

    @Nullable
    public final Function1<xe2, Unit> getOnDensityChanged$ui_release() {
        return this.onDensityChanged;
    }

    @Nullable
    public final Function1<bm6, Unit> getOnModifierChanged$ui_release() {
        return this.onModifierChanged;
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.onRequestDisallowInterceptTouchEvent;
    }

    @Nullable
    public final q59 getSavedStateRegistryOwner() {
        return this.savedStateRegistryOwner;
    }

    @NotNull
    public final Function0<Unit> getUpdate() {
        return this.update;
    }

    @Nullable
    public final View getView() {
        return this.view;
    }

    @Override // defpackage.zy6
    public final void h(View view, int i2, int i3, int[] iArr, int i4) {
        if (isNestedScrollingEnabled()) {
            long jC = lu0.c(i2 * (-1.0f), i3 * (-1.0f));
            int i5 = i4 == 0 ? 1 : 2;
            c cVar = this.a.c;
            long jC2 = cVar != null ? cVar.c(i5, jC) : vc7.b;
            iArr[0] = te6.T(vc7.b(jC2));
            iArr[1] = te6.T(vc7.c(jC2));
        }
    }

    @Override // defpackage.az6
    public final void i(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        if (isNestedScrollingEnabled()) {
            long jC = lu0.c(i2 * (-1.0f), i3 * (-1.0f));
            long jC2 = lu0.c(i4 * (-1.0f), i5 * (-1.0f));
            int i7 = i6 == 0 ? 1 : 2;
            c cVar = this.a.c;
            long jF = cVar != null ? cVar.f(i7, jC, jC2) : vc7.b;
            iArr[0] = te6.T(vc7.b(jF));
            iArr[1] = te6.T(vc7.c(jF));
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        this.layoutNode.n();
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        View view = this.view;
        return view != null ? view.isNestedScrollingEnabled() : super.isNestedScrollingEnabled();
    }

    @Override // defpackage.zy6
    public final boolean j(View view, View view2, int i2, int i3) {
        view.getClass();
        return ((i2 & 2) == 0 && (i2 & 1) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.k.d();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        view.getClass();
        view2.getClass();
        super.onDescendantInvalidated(view, view2);
        this.layoutNode.n();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e eVar = this.k;
        vo9 vo9Var = eVar.g;
        if (vo9Var != null) {
            vo9Var.a();
        }
        eVar.b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        View view = this.view;
        if (view != null) {
            view.layout(0, 0, i4 - i2, i5 - i3);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        View view = this.view;
        if (view != null) {
            view.measure(i2, i3);
        }
        View view2 = this.view;
        int measuredWidth = view2 != null ? view2.getMeasuredWidth() : 0;
        View view3 = this.view;
        setMeasuredDimension(measuredWidth, view3 != null ? view3.getMeasuredHeight() : 0);
        this.p = i2;
        this.q = i3;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        view.getClass();
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        long jA = jna.a(f * (-1.0f), f2 * (-1.0f));
        ws1 ws1Var = (ws1) this.a.a.invoke();
        if (ws1Var != null) {
            ki1.C(ws1Var, null, null, new AnonymousClass1(z, this, jA, null), 3);
            return false;
        }
        j2b.h("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        view.getClass();
        if (!isNestedScrollingEnabled()) {
            return false;
        }
        long jA = jna.a(f * (-1.0f), f2 * (-1.0f));
        ws1 ws1Var = (ws1) this.a.a.invoke();
        if (ws1Var != null) {
            ki1.C(ws1Var, null, null, new C04841(jA, null), 3);
            return false;
        }
        j2b.h("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        Function1 function1 = this.onRequestDisallowInterceptTouchEvent;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public final void setDensity(@NotNull xe2 xe2Var) {
        xe2Var.getClass();
        if (xe2Var != this.density) {
            this.density = xe2Var;
            Function1 function1 = this.onDensityChanged;
            if (function1 != null) {
                function1.invoke(xe2Var);
            }
        }
    }

    public final void setLifecycleOwner(@Nullable ds5 ds5Var) {
        if (ds5Var != this.lifecycleOwner) {
            this.lifecycleOwner = ds5Var;
            setTag(R.id.view_tree_lifecycle_owner, ds5Var);
        }
    }

    public final void setModifier(@NotNull bm6 bm6Var) {
        bm6Var.getClass();
        if (bm6Var != this.modifier) {
            this.modifier = bm6Var;
            Function1 function1 = this.onModifierChanged;
            if (function1 != null) {
                function1.invoke(bm6Var);
            }
        }
    }

    public final void setOnDensityChanged$ui_release(@Nullable Function1<? super xe2, Unit> function1) {
        this.onDensityChanged = function1;
    }

    public final void setOnModifierChanged$ui_release(@Nullable Function1<? super bm6, Unit> function1) {
        this.onModifierChanged = function1;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(@Nullable Function1<? super Boolean, Unit> function1) {
        this.onRequestDisallowInterceptTouchEvent = function1;
    }

    public final void setSavedStateRegistryOwner(@Nullable q59 q59Var) {
        if (q59Var != this.savedStateRegistryOwner) {
            this.savedStateRegistryOwner = q59Var;
            setTag(R.id.view_tree_saved_state_registry_owner, q59Var);
        }
    }

    public final void setUpdate(@NotNull Function0<Unit> function0) {
        function0.getClass();
        this.update = function0;
        this.d = true;
        this.m.invoke();
    }

    public final void setView$ui_release(@Nullable View view) {
        if (view != this.view) {
            this.view = view;
            removeAllViews();
            if (view != null) {
                addView(view);
                this.m.invoke();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }
}
