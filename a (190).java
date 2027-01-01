package androidx.compose.ui.viewinterop;

import android.view.ViewGroup;
import androidx.compose.ui.node.e;
import defpackage.bs6;
import defpackage.cp5;
import defpackage.jr0;
import defpackage.la6;
import defpackage.ma6;
import defpackage.po1;
import defpackage.uq7;
import defpackage.y73;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements la6 {
    public final /* synthetic */ AndroidViewHolder a;
    public final /* synthetic */ e b;

    public a(AndroidViewHolder androidViewHolder, e eVar) {
        this.a = androidViewHolder;
        this.b = eVar;
    }

    @Override // defpackage.la6
    public final y73 a(cp5 cp5Var, bs6 bs6Var, long j) {
        cp5Var.getClass();
        int iG = po1.g(j);
        final AndroidViewHolder androidViewHolder = this.a;
        if (iG != 0) {
            androidViewHolder.getChildAt(0).setMinimumWidth(po1.g(j));
        }
        if (po1.f(j) != 0) {
            androidViewHolder.getChildAt(0).setMinimumHeight(po1.f(j));
        }
        int iG2 = po1.g(j);
        int iE = po1.e(j);
        ViewGroup.LayoutParams layoutParams = androidViewHolder.getLayoutParams();
        layoutParams.getClass();
        int iC = AndroidViewHolder.c(androidViewHolder, iG2, iE, layoutParams.width);
        int iF = po1.f(j);
        int iD = po1.d(j);
        ViewGroup.LayoutParams layoutParams2 = androidViewHolder.getLayoutParams();
        layoutParams2.getClass();
        androidViewHolder.measure(iC, AndroidViewHolder.c(androidViewHolder, iF, iD, layoutParams2.height));
        int measuredWidth = androidViewHolder.getMeasuredWidth();
        int measuredHeight = androidViewHolder.getMeasuredHeight();
        final e eVar = this.b;
        return ma6.n(cp5Var, measuredWidth, measuredHeight, new Function1<uq7, Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$5$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@NotNull uq7 uq7Var) {
                uq7Var.getClass();
                jr0.a(androidViewHolder, eVar);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((uq7) obj);
                return Unit.a;
            }
        });
    }
}
