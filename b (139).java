package androidx.compose.foundation.text;

import androidx.compose.ui.text.e;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.bp8;
import defpackage.bs6;
import defpackage.c05;
import defpackage.cp5;
import defpackage.eq6;
import defpackage.ia6;
import defpackage.j2b;
import defpackage.jg8;
import defpackage.l9a;
import defpackage.la6;
import defpackage.m96;
import defpackage.maa;
import defpackage.po1;
import defpackage.r34;
import defpackage.raa;
import defpackage.sa2;
import defpackage.so;
import defpackage.tu3;
import defpackage.uq7;
import defpackage.vq7;
import defpackage.w34;
import defpackage.xaa;
import defpackage.xe2;
import defpackage.y73;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements la6 {
    public final /* synthetic */ c a;

    public b(c cVar) {
        this.a = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:103:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:45:0x010b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0120  */
    /* JADX WARN: Code duplicated, block: B:65:0x015e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0165  */
    /* JADX WARN: Code duplicated, block: B:71:0x0169  */
    /* JADX WARN: Code duplicated, block: B:74:0x0186  */
    /* JADX WARN: Code duplicated, block: B:76:0x0191  */
    /* JADX WARN: Code duplicated, block: B:78:0x0196  */
    @Override // defpackage.la6
    public final y73 a(cp5 cp5Var, bs6 bs6Var, long j) {
        d dVar;
        raa raaVar;
        int i2;
        androidx.compose.ui.text.a aVar;
        int iG;
        int iE;
        int i3;
        androidx.compose.ui.text.a aVar2;
        boolean z;
        raa raaVar2;
        androidx.compose.ui.text.a aVar3;
        d dVar2;
        cp5Var.getClass();
        d dVar3 = this.a.a;
        raa raaVar3 = dVar3.c;
        l9a l9aVar = dVar3.a;
        LayoutDirection layoutDirection = cp5Var.a.q;
        int i4 = l9aVar.e;
        boolean z2 = l9aVar.d;
        int i5 = l9aVar.c;
        xaa xaaVar = l9aVar.b;
        layoutDirection.getClass();
        if (raaVar3 != null) {
            eq6 eq6Var = raaVar3.b;
            maa maaVar = raaVar3.a;
            so soVar = l9aVar.a;
            List list = l9aVar.f3548h;
            xe2 xe2Var = l9aVar.f;
            tu3 tu3Var = l9aVar.g;
            soVar.getClass();
            xaaVar.getClass();
            list.getClass();
            xe2Var.getClass();
            tu3Var.getClass();
            if (eq6Var.a.a()) {
                dVar = dVar3;
                raaVar = raaVar3;
            } else {
                so soVar2 = maaVar.a;
                dVar = dVar3;
                raaVar = raaVar3;
                long j2 = maaVar.j;
                if (Intrinsics.b(soVar2, soVar)) {
                    xaa xaaVar2 = maaVar.b;
                    xaaVar2.getClass();
                    if (xaaVar2 == xaaVar || (Intrinsics.b(xaaVar2.b, xaaVar.b) && xaaVar2.a.a(xaaVar.a))) {
                        if (Intrinsics.b(maaVar.c, list) && maaVar.d == i5 && maaVar.e == z2 && maaVar.f == i4 && Intrinsics.b(maaVar.g, xe2Var) && maaVar.f3629h == layoutDirection && Intrinsics.b(maaVar.f3630i, tu3Var) && po1.g(j) == po1.g(j2) && ((!z2 && i4 != 2) || (po1.e(j) == po1.e(j2) && po1.d(j) == po1.d(j2)))) {
                            i2 = 5;
                            raaVar2 = new raa(new maa(maaVar.a, l9aVar.b, maaVar.c, maaVar.d, maaVar.e, maaVar.f, maaVar.g, maaVar.f3629h, maaVar.f3630i, j), eq6Var, sa2.g(j, w34.a((int) Math.ceil(eq6Var.d), (int) Math.ceil(eq6Var.e))));
                        }
                    }
                }
            }
            i2 = 5;
            aVar = l9aVar.f3549i;
            if (aVar != null || layoutDirection != l9aVar.j || aVar.a()) {
                l9aVar.j = layoutDirection;
                aVar = new androidx.compose.ui.text.a(l9aVar.a, e.a(xaaVar, layoutDirection), l9aVar.f3548h, l9aVar.f, l9aVar.g);
            }
            l9aVar.f3549i = aVar;
            iG = po1.g(j);
            iE = ((!z2 || i4 == 2) && po1.c(j)) ? po1.e(j) : Integer.MAX_VALUE;
            if (z2 && i4 == 2) {
                i3 = 1;
            } else {
                i3 = i5;
            }
            if (iG != iE) {
                aVar3 = l9aVar.f3549i;
                if (aVar3 != null) {
                    j2b.h("layoutIntrinsics must be called first");
                    return null;
                }
                iE = jg8.d((int) Math.ceil(((Number) aVar3.d.getValue()).floatValue()), iG, iE);
            }
            aVar2 = l9aVar.f3549i;
            if (aVar2 != null) {
                j2b.h("layoutIntrinsics must be called first");
                return null;
            }
            long jB = sa2.b(iE, po1.d(j), 5);
            if (i4 == 2) {
                z = true;
            } else {
                z = false;
            }
            eq6 eq6Var2 = new eq6(aVar2, jB, i3, z);
            raaVar2 = new raa(new maa(l9aVar.a, l9aVar.b, l9aVar.f3548h, l9aVar.c, l9aVar.d, l9aVar.e, l9aVar.f, layoutDirection, l9aVar.g, j), eq6Var2, sa2.g(j, w34.a((int) Math.ceil(eq6Var2.d), (int) Math.ceil(eq6Var2.e))));
        } else {
            dVar = dVar3;
            raaVar = raaVar3;
            i2 = 5;
            aVar = l9aVar.f3549i;
            if (aVar != null) {
                l9aVar.j = layoutDirection;
                aVar = new androidx.compose.ui.text.a(l9aVar.a, e.a(xaaVar, layoutDirection), l9aVar.f3548h, l9aVar.f, l9aVar.g);
            } else {
                l9aVar.j = layoutDirection;
                aVar = new androidx.compose.ui.text.a(l9aVar.a, e.a(xaaVar, layoutDirection), l9aVar.f3548h, l9aVar.f, l9aVar.g);
            }
            l9aVar.f3549i = aVar;
            iG = po1.g(j);
            if (z2) {
            }
            if (z2) {
                i3 = i5;
            } else {
                i3 = i5;
            }
            if (iG != iE) {
                aVar3 = l9aVar.f3549i;
                if (aVar3 != null) {
                    j2b.h("layoutIntrinsics must be called first");
                    return null;
                }
                iE = jg8.d((int) Math.ceil(((Number) aVar3.d.getValue()).floatValue()), iG, iE);
            }
            aVar2 = l9aVar.f3549i;
            if (aVar2 != null) {
                j2b.h("layoutIntrinsics must be called first");
                return null;
            }
            long jB2 = sa2.b(iE, po1.d(j), 5);
            if (i4 == 2) {
                z = true;
            } else {
                z = false;
            }
            eq6 eq6Var3 = new eq6(aVar2, jB2, i3, z);
            raaVar2 = new raa(new maa(l9aVar.a, l9aVar.b, l9aVar.f3548h, l9aVar.c, l9aVar.d, l9aVar.e, l9aVar.f, layoutDirection, l9aVar.g, j), eq6Var3, sa2.g(j, w34.a((int) Math.ceil(eq6Var3.d), (int) Math.ceil(eq6Var3.e))));
        }
        raa raaVar4 = raaVar;
        if (Intrinsics.b(raaVar4, raaVar2)) {
            dVar2 = dVar;
        } else {
            dVar2 = dVar;
            dVar2.b.invoke(raaVar2);
            if (raaVar4 != null) {
                Intrinsics.b(raaVar4.a.a, raaVar2.a.a);
            }
        }
        dVar2.d.setValue(Unit.a);
        dVar2.c = raaVar2;
        int i6 = bs6Var.a.c;
        ArrayList arrayList = raaVar2.f;
        if (i6 < arrayList.size()) {
            j2b.h("Check failed.");
            return null;
        }
        final ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            bp8 bp8Var = (bp8) arrayList.get(i7);
            Pair pair = bp8Var != null ? new Pair(((ia6) bs6Var.get(i7)).b(sa2.b((int) Math.floor(bp8Var.d()), (int) Math.floor(bp8Var.c()), i2)), new c05(r34.d(m96.c(bp8Var.a), m96.c(bp8Var.b)))) : null;
            if (pair != null) {
                arrayList2.add(pair);
            }
        }
        long j3 = raaVar2.c;
        return new y73((int) (j3 >> 32), (int) (j3 & 4294967295L), kotlin.collections.b.h(new Pair(androidx.compose.ui.layout.a.a, Integer.valueOf(m96.c(raaVar2.d))), new Pair(androidx.compose.ui.layout.a.b, Integer.valueOf(m96.c(raaVar2.e)))), cp5Var, new Function1<uq7, Unit>() { // from class: androidx.compose.foundation.text.TextController$measurePolicy$1$measure$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public final void invoke(@NotNull uq7 uq7Var) {
                uq7Var.getClass();
                List<Pair<vq7, c05>> list2 = arrayList2;
                int size2 = list2.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    Pair<vq7, c05> pair2 = list2.get(i8);
                    uq7.c(pair2.component1(), pair2.component2().a, 0.0f);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((uq7) obj);
                return Unit.a;
            }
        });
    }
}
