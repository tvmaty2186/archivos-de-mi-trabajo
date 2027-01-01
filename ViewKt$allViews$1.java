package androidx.core.view;

import android.view.View;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import defpackage.nb9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lnb9;", "Landroid/view/View;", "", "<anonymous>", "(Lnb9;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.core.view.ViewKt$allViews$1", f = "View.kt", i = {0}, l = {TTAdConstant.IMAGE_LIST_CODE, TTAdConstant.IMAGE_CODE}, m = "invokeSuspend", n = {"$this$sequence"}, s = {"L$0"})
final class ViewKt$allViews$1 extends RestrictedSuspendLambda implements Function2<nb9, Continuation<? super Unit>, Object> {
    final /* synthetic */ View $this_allViews;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewKt$allViews$1(View view, Continuation<? super ViewKt$allViews$1> continuation) {
        super(2, continuation);
        this.$this_allViews = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ViewKt$allViews$1 viewKt$allViews$1 = new ViewKt$allViews$1(this.$this_allViews, continuation);
        viewKt$allViews$1.L$0 = obj;
        return viewKt$allViews$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull nb9 nb9Var, @Nullable Continuation<? super Unit> continuation) {
        return ((ViewKt$allViews$1) create(nb9Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
    
        if (r5 == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L19
            if (r1 != r3) goto L13
            kotlin.b.b(r6)
            goto L61
        L13:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r5)
            return r2
        L19:
            java.lang.Object r1 = r5.L$0
            nb9 r1 = (defpackage.nb9) r1
            kotlin.b.b(r6)
            goto L36
        L21:
            kotlin.b.b(r6)
            java.lang.Object r6 = r5.L$0
            r1 = r6
            nb9 r1 = (defpackage.nb9) r1
            android.view.View r6 = r5.$this_allViews
            r5.L$0 = r1
            r5.label = r4
            java.lang.Object r6 = r1.b(r6, r5)
            if (r6 != r0) goto L36
            goto L60
        L36:
            android.view.View r6 = r5.$this_allViews
            boolean r4 = r6 instanceof android.view.ViewGroup
            if (r4 == 0) goto L61
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r5.L$0 = r2
            r5.label = r3
            r1.getClass()
            gka r2 = new gka
            h9b r3 = new h9b
            r3.<init>(r6)
            androidx.core.view.ViewGroupKt$descendants$1$1 r6 = new kotlin.jvm.functions.Function1<android.view.View, java.util.Iterator<? extends android.view.View>>() { // from class: androidx.core.view.ViewGroupKt$descendants$1$1
                static {
                    /*
                        androidx.core.view.ViewGroupKt$descendants$1$1 r0 = new androidx.core.view.ViewGroupKt$descendants$1$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:androidx.core.view.ViewGroupKt$descendants$1$1) androidx.core.view.ViewGroupKt$descendants$1$1.INSTANCE androidx.core.view.ViewGroupKt$descendants$1$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.ViewGroupKt$descendants$1$1.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.ViewGroupKt$descendants$1$1.<init>():void");
                }

                @Override // kotlin.jvm.functions.Function1
                @org.jetbrains.annotations.Nullable
                public final java.util.Iterator<android.view.View> invoke(@org.jetbrains.annotations.NotNull android.view.View r2) {
                    /*
                        r1 = this;
                        boolean r1 = r2 instanceof android.view.ViewGroup
                        r0 = 0
                        if (r1 == 0) goto L8
                        android.view.ViewGroup r2 = (android.view.ViewGroup) r2
                        goto L9
                    L8:
                        r2 = r0
                    L9:
                        if (r2 == 0) goto L11
                        h9b r1 = new h9b
                        r1.<init>(r2)
                        return r1
                    L11:
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.ViewGroupKt$descendants$1$1.invoke(android.view.View):java.util.Iterator");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1) {
                    /*
                        r0 = this;
                        android.view.View r1 = (android.view.View) r1
                        java.util.Iterator r0 = r0.invoke(r1)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.ViewGroupKt$descendants$1$1.invoke(java.lang.Object):java.lang.Object");
                }
            }
            r2.<init>(r3, r6)
            java.lang.Object r5 = r1.c(r2, r5)
            java.lang.Object r6 = defpackage.m55.getCOROUTINE_SUSPENDED()
            if (r5 != r6) goto L5c
            goto L5e
        L5c:
            kotlin.Unit r5 = kotlin.Unit.a
        L5e:
            if (r5 != r0) goto L61
        L60:
            return r0
        L61:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.ViewKt$allViews$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
