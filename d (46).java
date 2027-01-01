package io.bidmachine.util;

import android.view.View;
import defpackage.cfa;
import defpackage.px8;
import defpackage.xz0;
import defpackage.zz0;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class d implements View.OnLayoutChangeListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ zz0 b;

    public d(View view, zz0 zz0Var) {
        this.a = view;
        this.b = zz0Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(final View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        view.getClass();
        this.a.removeOnLayoutChangeListener(this);
        final zz0 zz0Var = this.b;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: io.bidmachine.util.ViewUtilsKt$awaitLayout$2$listener$1$onLayoutChange$resume$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m798invoke() {
                xz0 xz0Var = zz0Var;
                px8 px8Var = Result.Companion;
                xz0Var.resumeWith(Result.m806constructorimpl(view));
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m798invoke();
                return Unit.a;
            }
        };
        if (!view.isInLayout()) {
            function0.invoke();
        } else {
            if (view.post(new cfa(function0, 6))) {
                return;
            }
            function0.invoke();
        }
    }
}
