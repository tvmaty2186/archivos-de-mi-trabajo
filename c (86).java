package androidx.compose.ui.semantics;

import defpackage.bp8;
import defpackage.lu0;
import defpackage.mz8;
import defpackage.r34;
import defpackage.sa2;
import defpackage.ta9;
import defpackage.ua9;
import defpackage.va9;
import defpackage.ya9;
import defpackage.za9;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public final ua9 a;
    public final boolean b;
    public boolean c;
    public c d;
    public final ta9 e;
    public final int f;
    public final androidx.compose.ui.node.e g;

    public c(ua9 ua9Var, boolean z) {
        ua9Var.getClass();
        this.a = ua9Var;
        this.b = z;
        this.e = ua9Var.c();
        this.f = ((va9) ua9Var.b).a;
        this.g = ua9Var.a.e;
    }

    public static List b(c cVar, List list, boolean z, int i2) {
        if ((i2 & 1) != 0) {
            list = new ArrayList();
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        List listJ = cVar.j(z, false);
        int size = listJ.size();
        for (int i3 = 0; i3 < size; i3++) {
            c cVar2 = (c) listJ.get(i3);
            if (cVar2.h()) {
                list.add(cVar2);
            } else if (!cVar2.e.c) {
                b(cVar2, list, false, 2);
            }
        }
        return list;
    }

    public final c a(mz8 mz8Var, Function1 function1) {
        androidx.compose.ui.node.e eVar = new androidx.compose.ui.node.e(true);
        va9 va9Var = new va9(this.f + (mz8Var != null ? 1000000000 : 2000000000), false, function1);
        androidx.compose.ui.node.d dVar = eVar.B;
        dVar.getClass();
        c cVar = new c(new ua9(dVar, va9Var), false);
        cVar.c = true;
        cVar.d = this;
        return cVar;
    }

    public final androidx.compose.ui.node.f c() {
        boolean z = this.e.b;
        ua9 ua9Var = this.a;
        if (!z) {
            return ua9Var.a;
        }
        ua9 ua9VarB = sa2.B(this.g);
        if (ua9VarB != null) {
            ua9Var = ua9VarB;
        }
        return ua9Var.a;
    }

    public final bp8 d() {
        return !this.g.q() ? bp8.e : lu0.l(c());
    }

    public final List e(boolean z) {
        if (this.e.c) {
            return EmptyList.INSTANCE;
        }
        return h() ? b(this, null, z, 1) : j(z, true);
    }

    public final ta9 f() {
        boolean zH = h();
        ta9 ta9Var = this.e;
        if (!zH) {
            return ta9Var;
        }
        ta9Var.getClass();
        ta9 ta9Var2 = new ta9();
        ta9Var2.b = ta9Var.b;
        ta9Var2.c = ta9Var.c;
        ta9Var2.a.putAll(ta9Var.a);
        i(ta9Var2);
        return ta9Var2;
    }

    public final c g() {
        androidx.compose.ui.node.e eVarJ;
        c cVar = this.d;
        if (cVar != null) {
            return cVar;
        }
        androidx.compose.ui.node.e eVar = this.g;
        boolean z = this.b;
        if (!z) {
            eVarJ = null;
            break;
        }
        SemanticsNode$parent$1 semanticsNode$parent$1 = new Function1<androidx.compose.ui.node.e, Boolean>() { // from class: androidx.compose.ui.semantics.SemanticsNode$parent$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull androidx.compose.ui.node.e eVar2) {
                ta9 ta9VarC;
                eVar2.getClass();
                ua9 ua9VarC = sa2.C(eVar2);
                boolean z2 = false;
                if (ua9VarC != null && (ta9VarC = ua9VarC.c()) != null && ta9VarC.b) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            }
        };
        eVarJ = eVar.j();
        while (true) {
            if (eVarJ == null) {
                eVarJ = null;
                break;
            }
            if (((Boolean) semanticsNode$parent$1.invoke((Object) eVarJ)).booleanValue()) {
                break;
            }
            eVarJ = eVarJ.j();
        }
        if (eVarJ == null) {
            SemanticsNode$parent$2 semanticsNode$parent$2 = new Function1<androidx.compose.ui.node.e, Boolean>() { // from class: androidx.compose.ui.semantics.SemanticsNode$parent$2
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final Boolean invoke(@NotNull androidx.compose.ui.node.e eVar2) {
                    eVar2.getClass();
                    return Boolean.valueOf(sa2.C(eVar2) != null);
                }
            };
            androidx.compose.ui.node.e eVarJ2 = eVar.j();
            while (true) {
                if (eVarJ2 == null) {
                    eVarJ = null;
                    break;
                }
                if (((Boolean) semanticsNode$parent$2.invoke((Object) eVarJ2)).booleanValue()) {
                    eVarJ = eVarJ2;
                    break;
                }
                eVarJ2 = eVarJ2.j();
            }
        }
        ua9 ua9VarC = eVarJ != null ? sa2.C(eVarJ) : null;
        if (ua9VarC == null) {
            return null;
        }
        return new c(ua9VarC, z);
    }

    public final boolean h() {
        return this.b && this.e.b;
    }

    public final void i(ta9 ta9Var) {
        if (this.e.c) {
            return;
        }
        List listJ = j(false, false);
        int size = listJ.size();
        for (int i2 = 0; i2 < size; i2++) {
            c cVar = (c) listJ.get(i2);
            if (!cVar.h()) {
                ta9 ta9Var2 = cVar.e;
                LinkedHashMap linkedHashMap = ta9Var.a;
                ta9Var2.getClass();
                for (Map.Entry entry : ta9Var2.a.entrySet()) {
                    f fVar = (f) entry.getKey();
                    Object value = entry.getValue();
                    Object objInvoke = fVar.b.invoke(linkedHashMap.get(fVar), value);
                    if (objInvoke != null) {
                        linkedHashMap.put(fVar, objInvoke);
                    }
                }
                cVar.i(ta9Var);
            }
        }
    }

    public final List j(boolean z, boolean z2) {
        ArrayList arrayList;
        if (this.c) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList2 = new ArrayList();
        androidx.compose.ui.node.e eVar = this.g;
        if (z) {
            arrayList = new ArrayList();
            r34.p(eVar, arrayList);
        } else {
            arrayList = new ArrayList();
            sa2.t(eVar, arrayList);
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(new c((ua9) arrayList.get(i2), this.b));
        }
        if (z2) {
            f fVar = d.o;
            ta9 ta9Var = this.e;
            final mz8 mz8Var = (mz8) b.a(ta9Var, fVar);
            if (mz8Var != null && ta9Var.b && !arrayList2.isEmpty()) {
                arrayList2.add(a(mz8Var, new Function1<za9, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsNode$emitFakeNodes$fakeNode$1
                    {
                        super(1);
                    }

                    public final void invoke(@NotNull za9 za9Var) {
                        za9Var.getClass();
                        ya9.b(za9Var, mz8Var.a);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((za9) obj);
                        return Unit.a;
                    }
                }));
            }
            f fVar2 = d.a;
            if (ta9Var.b(fVar2) && !arrayList2.isEmpty() && ta9Var.b) {
                List list = (List) b.a(ta9Var, fVar2);
                final String str = list != null ? (String) CollectionsKt.firstOrNull(list) : null;
                if (str != null) {
                    arrayList2.add(0, a(null, new Function1<za9, Unit>() { // from class: androidx.compose.ui.semantics.SemanticsNode$emitFakeNodes$fakeNode$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        public final void invoke(@NotNull za9 za9Var) {
                            za9Var.getClass();
                            ya9.a(za9Var, str);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((za9) obj);
                            return Unit.a;
                        }
                    }));
                }
            }
        }
        return arrayList2;
    }
}
