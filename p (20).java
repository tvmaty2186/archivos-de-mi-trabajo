package androidx.compose.foundation.layout;

import android.os.Build;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import defpackage.ax2;
import defpackage.az4;
import defpackage.bx2;
import defpackage.d7b;
import defpackage.hya;
import defpackage.il;
import defpackage.mza;
import defpackage.ptb;
import defpackage.r6b;
import defpackage.um;
import defpackage.xsb;
import defpackage.zy4;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class p {
    public static final um a(int i2, String str) {
        WeakHashMap weakHashMap = ptb.v;
        return new um(i2, str);
    }

    public static final mza b(int i2, String str) {
        WeakHashMap weakHashMap = ptb.v;
        return new mza(new az4(0, 0, 0, 0), str);
    }

    public static ptb c(androidx.compose.runtime.d dVar) {
        final ptb ptbVar;
        dVar.O(-1366542614);
        final View view = (View) dVar.j(AndroidCompositionLocals_androidKt.f);
        WeakHashMap weakHashMap = ptb.v;
        synchronized (weakHashMap) {
            try {
                Object ptbVar2 = weakHashMap.get(view);
                if (ptbVar2 == null) {
                    ptbVar2 = new ptb(view);
                    weakHashMap.put(view, ptbVar2);
                }
                ptbVar = (ptb) ptbVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        hya.b(ptbVar, new Function1<bx2, ax2>() { // from class: androidx.compose.foundation.layout.WindowInsetsHolder$Companion$current$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final ax2 invoke(@NotNull bx2 bx2Var) {
                bx2Var.getClass();
                ptb ptbVar3 = ptbVar;
                View view2 = view;
                zy4 zy4Var = ptbVar3.u;
                view2.getClass();
                if (ptbVar3.t == 0) {
                    WeakHashMap weakHashMap2 = d7b.a;
                    r6b.u(view2, zy4Var);
                    if (view2.isAttachedToWindow()) {
                        view2.requestApplyInsets();
                    }
                    view2.addOnAttachStateChangeListener(zy4Var);
                    if (Build.VERSION.SDK_INT >= 30) {
                        xsb.a(view2, zy4Var);
                    }
                }
                ptbVar3.t++;
                return new il(5, ptbVar, view);
            }
        }, dVar);
        dVar.p(false);
        return ptbVar;
    }
}
