package androidx.activity.compose;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.compose.runtime.d;
import androidx.compose.runtime.e;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.newleaf.app.android.victor.R;
import defpackage.al1;
import defpackage.ax2;
import defpackage.bh7;
import defpackage.bx2;
import defpackage.c94;
import defpackage.ck6;
import defpackage.ds5;
import defpackage.gb0;
import defpackage.hl;
import defpackage.hya;
import defpackage.j2b;
import defpackage.to8;
import defpackage.zd7;
import defpackage.zk1;
import defpackage.zr6;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final void a(final boolean z, final Function0 function0, al1 al1Var, final int i2, final int i3) {
        int i4;
        d dVar = (d) al1Var;
        dVar.P(-361453782);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (dVar.f(z) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= dVar.g(function0) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && dVar.x()) {
            dVar.J();
        } else {
            if (i5 != 0) {
                z = true;
            }
            zr6 zr6VarH = e.h(function0, dVar);
            Object objF = dVar.F();
            ck6 ck6Var = zk1.a;
            if (objF == ck6Var) {
                objF = new gb0(zr6VarH, z);
                dVar.V(objF);
            }
            final gb0 gb0Var = (gb0) objF;
            boolean z2 = (i4 & 14) == 4;
            Object objF2 = dVar.F();
            if (z2 || objF2 == ck6Var) {
                objF2 = new Function0<Unit>() { // from class: androidx.activity.compose.BackHandlerKt$BackHandler$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m9invoke() {
                        gb0Var.f(z);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m9invoke();
                        return Unit.a;
                    }
                };
                dVar.V(objF2);
            }
            hya.f((Function0) objF2, dVar);
            zd7 zd7Var = (zd7) dVar.j(b.a);
            Context context = null;
            if (zd7Var == null) {
                dVar.N(544166745);
                View view = (View) dVar.j(AndroidCompositionLocals_androidKt.f);
                view.getClass();
                while (true) {
                    if (view == null) {
                        zd7Var = null;
                        break;
                    }
                    Object tag = view.getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
                    zd7 zd7Var2 = tag instanceof zd7 ? (zd7) tag : null;
                    if (zd7Var2 != null) {
                        zd7Var = zd7Var2;
                        break;
                    } else {
                        Object objQ = c94.q(view);
                        view = objQ instanceof View ? (View) objQ : null;
                    }
                }
                dVar.p(false);
            } else {
                dVar.N(544164296);
                dVar.p(false);
            }
            if (zd7Var == null) {
                dVar.N(544168748);
                for (Context baseContext = (Context) dVar.j(AndroidCompositionLocals_androidKt.b); baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
                    if (baseContext instanceof zd7) {
                        context = baseContext;
                        break;
                    }
                }
                zd7Var = (zd7) context;
                dVar.p(false);
            } else {
                dVar.N(544164377);
                dVar.p(false);
            }
            if (zd7Var == null) {
                j2b.h("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner");
                return;
            }
            final androidx.activity.b onBackPressedDispatcher = zd7Var.getOnBackPressedDispatcher();
            final ds5 ds5Var = (ds5) dVar.j(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            boolean zG = dVar.g(onBackPressedDispatcher) | dVar.g(ds5Var);
            Object objF3 = dVar.F();
            if (zG || objF3 == ck6Var) {
                objF3 = new Function1<bx2, ax2>() { // from class: androidx.activity.compose.BackHandlerKt$BackHandler$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final ax2 invoke(bx2 bx2Var) {
                        onBackPressedDispatcher.a(ds5Var, gb0Var);
                        return new hl(gb0Var, 2);
                    }
                };
                dVar.V(objF3);
            }
            hya.a(ds5Var, onBackPressedDispatcher, (Function1) objF3, dVar);
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2<al1, Integer, Unit>() { // from class: androidx.activity.compose.BackHandlerKt$BackHandler$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public final void invoke(al1 al1Var2, int i6) {
                    a.a(z, function0, al1Var2, bh7.T(i2 | 1), i3);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((al1) obj, ((Number) obj2).intValue());
                    return Unit.a;
                }
            };
        }
    }
}
