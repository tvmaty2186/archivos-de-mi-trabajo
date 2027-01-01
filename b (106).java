package androidx.work.impl.constraints;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import defpackage.dd1;
import defpackage.evb;
import defpackage.gr3;
import defpackage.ho1;
import defpackage.jo1;
import defpackage.oi0;
import defpackage.oz;
import defpackage.pz6;
import defpackage.sha;
import defpackage.sz6;
import defpackage.vy5;
import defpackage.wn1;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.e;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final ArrayList a;

    public b(sha shaVar) {
        a aVar;
        shaVar.getClass();
        oi0 oi0Var = new oi0(shaVar.b, 0);
        oi0 oi0Var2 = new oi0(shaVar.c);
        oi0 oi0Var3 = new oi0(shaVar.e, 4);
        ho1 ho1Var = shaVar.d;
        oi0 oi0Var4 = new oi0(ho1Var, 2);
        oi0 oi0Var5 = new oi0(ho1Var, 3);
        sz6 sz6Var = new sz6(ho1Var);
        pz6 pz6Var = new pz6(ho1Var);
        if (Build.VERSION.SDK_INT >= 28) {
            Context context = shaVar.a;
            int i2 = c.b;
            context.getClass();
            Object systemService = context.getSystemService("connectivity");
            systemService.getClass();
            aVar = new a((ConnectivityManager) systemService);
        } else {
            aVar = null;
        }
        this.a = oz.v(new wn1[]{oi0Var, oi0Var2, oi0Var3, oi0Var4, oi0Var5, sz6Var, pz6Var, aVar});
    }

    public final boolean a(evb evbVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            if (((wn1) obj).a(evbVar)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            vy5 vy5VarC = vy5.c();
            int i3 = c.b;
            CollectionsKt.U(arrayList, null, null, null, new Function1<wn1, CharSequence>() { // from class: androidx.work.impl.constraints.WorkConstraintsTracker$areAllConstraintsMet$1
                @Override // kotlin.jvm.functions.Function1
                public final CharSequence invoke(wn1 wn1Var) {
                    wn1Var.getClass();
                    return wn1Var.getClass().getSimpleName();
                }
            }, 31);
            vy5VarC.getClass();
        }
        return arrayList.isEmpty();
    }

    public final gr3 b(evb evbVar) {
        evbVar.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            if (((wn1) obj).b(evbVar)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(dd1.o(arrayList, 10));
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            arrayList3.add(((wn1) obj2).c(evbVar.j));
        }
        return e.g(new jo1((gr3[]) CollectionsKt.q0(arrayList3).toArray(new gr3[0]), 3));
    }
}
