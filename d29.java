package defpackage;

import androidx.constraintlayout.core.widgets.analyzer.a;
import androidx.constraintlayout.core.widgets.analyzer.c;
import androidx.constraintlayout.core.widgets.analyzer.h;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d29 {
    public h a;
    public ArrayList b;

    public static long a(a aVar, long j) {
        h hVar = aVar.d;
        ArrayList arrayList = aVar.k;
        if (hVar instanceof c) {
            return j;
        }
        int size = arrayList.size();
        long jMin = j;
        for (int i2 = 0; i2 < size; i2++) {
            bf2 bf2Var = (bf2) arrayList.get(i2);
            if (bf2Var instanceof a) {
                a aVar2 = (a) bf2Var;
                if (aVar2.d != hVar) {
                    jMin = Math.min(jMin, a(aVar2, ((long) aVar2.f) + j));
                }
            }
        }
        a aVar3 = hVar.f177i;
        a aVar4 = hVar.f176h;
        if (aVar != aVar3) {
            return jMin;
        }
        long j2 = j - hVar.j();
        return Math.min(Math.min(jMin, a(aVar4, j2)), j2 - ((long) aVar4.f));
    }

    public static long b(a aVar, long j) {
        h hVar = aVar.d;
        ArrayList arrayList = aVar.k;
        if (hVar instanceof c) {
            return j;
        }
        int size = arrayList.size();
        long jMax = j;
        for (int i2 = 0; i2 < size; i2++) {
            bf2 bf2Var = (bf2) arrayList.get(i2);
            if (bf2Var instanceof a) {
                a aVar2 = (a) bf2Var;
                if (aVar2.d != hVar) {
                    jMax = Math.max(jMax, b(aVar2, ((long) aVar2.f) + j));
                }
            }
        }
        a aVar3 = hVar.f176h;
        a aVar4 = hVar.f177i;
        if (aVar != aVar3) {
            return jMax;
        }
        long j2 = hVar.j() + j;
        return Math.max(Math.max(jMax, b(aVar4, j2)), j2 - ((long) aVar4.f));
    }
}
