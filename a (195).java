package androidx.compose.ui.platform.accessibility;

import androidx.compose.ui.semantics.b;
import androidx.compose.ui.semantics.c;
import androidx.compose.ui.semantics.d;
import androidx.compose.ui.semantics.f;
import defpackage.j2b;
import defpackage.k4;
import defpackage.l4;
import defpackage.lu0;
import defpackage.ta9;
import defpackage.vc7;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v1 */
    public static final boolean a(ArrayList arrayList) {
        ?? arrayList2;
        long j;
        if (arrayList.size() >= 2) {
            if (arrayList.size() == 0 || arrayList.size() == 1) {
                arrayList2 = EmptyList.INSTANCE;
            } else {
                arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int size = arrayList.size() - 1;
                int i2 = 0;
                while (i2 < size) {
                    i2++;
                    Object obj2 = arrayList.get(i2);
                    c cVar = (c) obj2;
                    c cVar2 = (c) obj;
                    arrayList2.add(new vc7(lu0.c(Math.abs(vc7.b(cVar2.d().b()) - vc7.b(cVar.d().b())), Math.abs(vc7.c(cVar2.d().b()) - vc7.c(cVar.d().b())))));
                    obj = obj2;
                }
            }
            if (((Collection) arrayList2).size() == 1) {
                j = ((vc7) CollectionsKt.P(arrayList2)).a;
            } else {
                if (arrayList2.isEmpty()) {
                    zg0.v("Empty collection can't be reduced.");
                    return false;
                }
                Object objP = CollectionsKt.P(arrayList2);
                int size2 = arrayList2.size() - 1;
                if (1 <= size2) {
                    int i3 = 1;
                    while (true) {
                        objP = new vc7(vc7.e(((vc7) objP).a, ((vc7) arrayList2.get(i3)).a));
                        if (i3 == size2) {
                            break;
                        }
                        i3++;
                    }
                }
                j = ((vc7) objP).a;
            }
            if (vc7.c(j) >= vc7.b(j)) {
                return false;
            }
        }
        return true;
    }

    public static final void b(l4 l4Var, c cVar) {
        cVar.getClass();
        if (b.a(cVar.f(), d.g) != null) {
            j2b.c();
            return;
        }
        c cVarG = cVar.g();
        if (cVarG == null || b.a(cVarG.f(), d.e) == null) {
            return;
        }
        if (b.a(cVarG.f(), d.f) != null) {
            j2b.c();
            return;
        }
        if (cVar.f().b(d.t)) {
            ArrayList arrayList = new ArrayList();
            List listE = cVarG.e(false);
            int size = listE.size();
            for (int i2 = 0; i2 < size; i2++) {
                c cVar2 = (c) listE.get(i2);
                if (cVar2.f().b(d.t)) {
                    arrayList.add(cVar2);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            boolean zA = a(arrayList);
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                c cVar3 = (c) arrayList.get(i3);
                if (cVar3.f == cVar.f) {
                    int i4 = zA ? 0 : i3;
                    int i5 = zA ? i3 : 0;
                    ta9 ta9VarF = cVar3.f();
                    f fVar = d.t;
                    CollectionInfoKt$setCollectionItemInfo$2$itemInfo$1 collectionInfoKt$setCollectionItemInfo$2$itemInfo$1 = new Function0<Boolean>() { // from class: androidx.compose.ui.platform.accessibility.CollectionInfoKt$setCollectionItemInfo$2$itemInfo$1
                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final Boolean invoke() {
                            return Boolean.FALSE;
                        }
                    };
                    ta9VarF.getClass();
                    fVar.getClass();
                    collectionInfoKt$setCollectionItemInfo$2$itemInfo$1.getClass();
                    Object objInvoke = ta9VarF.a.get(fVar);
                    if (objInvoke == null) {
                        objInvoke = collectionInfoKt$setCollectionItemInfo$2$itemInfo$1.invoke();
                    }
                    l4Var.t(k4.a(i4, 1, i5, 1, false, ((Boolean) objInvoke).booleanValue()));
                }
            }
        }
    }
}
