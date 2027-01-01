package androidx.compose.animation;

import defpackage.bs6;
import defpackage.cp5;
import defpackage.dd1;
import defpackage.ia6;
import defpackage.j05;
import defpackage.la6;
import defpackage.ma6;
import defpackage.nn;
import defpackage.uq7;
import defpackage.vq7;
import defpackage.w34;
import defpackage.y73;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements la6 {
    public final nn a;

    public a(nn nnVar) {
        nnVar.getClass();
        this.a = nnVar;
    }

    @Override // defpackage.la6
    public final y73 a(cp5 cp5Var, bs6 bs6Var, long j) {
        Object obj;
        cp5Var.getClass();
        final ArrayList arrayList = new ArrayList(dd1.o(bs6Var, 10));
        Iterator<E> it = bs6Var.iterator();
        while (it.hasNext()) {
            arrayList.add(((ia6) it.next()).b(j));
        }
        Object obj2 = null;
        int i2 = 1;
        if (!arrayList.isEmpty()) {
            obj = arrayList.get(0);
            int i3 = ((vq7) obj).a;
            int size = arrayList.size() - 1;
            if (1 <= size) {
                int i4 = 1;
                while (true) {
                    Object obj3 = arrayList.get(i4);
                    int i5 = ((vq7) obj3).a;
                    if (i3 < i5) {
                        obj = obj3;
                        i3 = i5;
                    }
                    if (i4 == size) {
                        break;
                    }
                    i4++;
                }
            }
        } else {
            obj = null;
        }
        vq7 vq7Var = (vq7) obj;
        int i6 = vq7Var != null ? vq7Var.a : 0;
        if (!arrayList.isEmpty()) {
            obj2 = arrayList.get(0);
            int i7 = ((vq7) obj2).b;
            int size2 = arrayList.size() - 1;
            if (1 <= size2) {
                while (true) {
                    Object obj4 = arrayList.get(i2);
                    int i8 = ((vq7) obj4).b;
                    if (i7 < i8) {
                        obj2 = obj4;
                        i7 = i8;
                    }
                    if (i2 == size2) {
                        break;
                    }
                    i2++;
                }
            }
        }
        vq7 vq7Var2 = (vq7) obj2;
        int i9 = vq7Var2 != null ? vq7Var2.b : 0;
        this.a.a.setValue(new j05(w34.a(i6, i9)));
        return ma6.n(cp5Var, i6, i9, new Function1<uq7, Unit>() { // from class: androidx.compose.animation.AnimatedEnterExitMeasurePolicy$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public final void invoke(@NotNull uq7 uq7Var) {
                uq7Var.getClass();
                List<vq7> list = arrayList;
                int size3 = list.size();
                for (int i10 = 0; i10 < size3; i10++) {
                    uq7.a(list.get(i10), 0, 0, 0.0f);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj5) {
                invoke((uq7) obj5);
                return Unit.a;
            }
        });
    }
}
