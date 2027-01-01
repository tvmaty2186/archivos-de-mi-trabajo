package defpackage;

import android.app.Activity;
import androidx.recyclerview.widget.q;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c;
import com.newleaf.app.android.victor.ad.splash.a;
import com.newleaf.app.android.victor.ad.splash.b;
import com.newleaf.app.android.victor.hall.category.CategoryFilterViewV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class bd implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bd(Activity activity, String str, boolean z, b bVar) {
        this.a = 0;
        this.c = activity;
        this.d = str;
        this.b = z;
        this.e = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ArrayList arrayList;
        Object obj;
        int i2 = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        boolean z = this.b;
        Object obj4 = this.c;
        switch (i2) {
            case 0:
                Activity activity = (Activity) obj4;
                b bVar = (b) obj2;
                a aVar = b.n;
                if (a.b(activity, (String) obj3, z, true)) {
                    bVar.k(activity);
                }
                break;
            case 1:
                z11 z11Var = (z11) obj4;
                q qVar = (q) obj3;
                CategoryFilterViewV2 categoryFilterViewV2 = (CategoryFilterViewV2) obj2;
                b21 b21Var = z11Var.d;
                boolean z2 = b21Var.a;
                List list = b21Var.e;
                if (z2) {
                    if (!z) {
                        b21Var.d = z11Var;
                        list.clear();
                        list.add(z11Var);
                    }
                } else if (!Intrinsics.b(z11Var.b, "ID_ALL")) {
                    hd1.w(new op0(z11Var, 3), list);
                    if (!z) {
                        list.add(z11Var);
                    }
                    if (list.isEmpty() && (arrayList = b21Var.c) != null) {
                        int size = arrayList.size();
                        int i3 = 0;
                        do {
                            if (i3 >= size) {
                                obj = null;
                                break;
                            }
                            obj = arrayList.get(i3);
                            i3++;
                        } while (!Intrinsics.b(((z11) obj).b, "ID_ALL"));
                        z11 z11Var2 = (z11) obj;
                        if (z11Var2 != null) {
                            list.add(z11Var2);
                        }
                    }
                    b21Var.d = (z11) CollectionsKt.firstOrNull(list);
                } else if (!z) {
                    list.clear();
                    list.add(z11Var);
                    b21Var.d = z11Var;
                }
                if (qVar != null) {
                    qVar.notifyItemRangeChanged(0, qVar.getItemCount(), "update");
                }
                Function0<Unit> onClickListener = categoryFilterViewV2.getOnClickListener();
                if (onClickListener != null) {
                    onClickListener.invoke();
                }
                break;
            case 2:
                Function0 function0 = (Function0) obj3;
                Function1 function1 = (Function1) obj2;
                if (((p) obj4) instanceof l) {
                    function0.invoke();
                } else {
                    function1.invoke(Boolean.valueOf(!z));
                }
                break;
            default:
                Function2 function2 = (Function2) obj3;
                zr6 zr6Var = (zr6) obj2;
                ((Function1) obj4).invoke(Boolean.valueOf(!z));
                zr6Var.setValue(new c(z ? a$a$c$a.MUTE : a$a$c$a.UNMUTE, ((c) zr6Var.getValue()).b, ((c) zr6Var.getValue()).c));
                function2.invoke((c) zr6Var.getValue(), z ? a$a$c$a.UNMUTE : a$a$c$a.MUTE);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ bd(p pVar, Function0 function0, Function1 function1, boolean z) {
        this.a = 2;
        this.c = pVar;
        this.d = function0;
        this.e = function1;
        this.b = z;
    }

    public /* synthetic */ bd(Object obj, Object obj2, Object obj3, boolean z, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }
}
