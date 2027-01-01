package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class yb9 implements SerialDescriptor, vx0 {
    public final String a;
    public final c94 b;
    public final int c;
    public final List d;
    public final HashSet e;
    public final String[] f;
    public final SerialDescriptor[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List[] f4620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean[] f4621i;
    public final Map j;
    public final SerialDescriptor[] k;
    public final Lazy l;

    public yb9(String str, c94 c94Var, int i2, List list, d81 d81Var) {
        list.getClass();
        this.a = str;
        this.b = c94Var;
        this.c = i2;
        this.d = d81Var.b;
        ArrayList arrayList = d81Var.c;
        this.e = CollectionsKt.o0(arrayList);
        int i3 = 0;
        this.f = (String[]) arrayList.toArray(new String[0]);
        this.g = qhc.p(d81Var.e);
        this.f4620h = (List[]) d81Var.f.toArray(new List[0]);
        ArrayList arrayList2 = d81Var.g;
        arrayList2.getClass();
        boolean[] zArr = new boolean[arrayList2.size()];
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            zArr[i3] = ((Boolean) obj).booleanValue();
            i3++;
        }
        this.f4621i = zArr;
        String[] strArr = this.f;
        strArr.getClass();
        mz mzVar = new mz(new db(strArr, 27), 1);
        ArrayList arrayList3 = new ArrayList(dd1.o(mzVar, 10));
        Iterator it = mzVar.iterator();
        while (true) {
            k23 k23Var = (k23) it;
            if (!k23Var.b.hasNext()) {
                this.j = b.o(arrayList3);
                this.k = qhc.p(list);
                this.l = a.b(new u58(this, 19));
                return;
            }
            IndexedValue indexedValue = (IndexedValue) k23Var.next();
            arrayList3.add(new Pair(indexedValue.b, Integer.valueOf(indexedValue.a)));
        }
    }

    @Override // defpackage.vx0
    public final Set a() {
        return this.e;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int c(String str) {
        str.getClass();
        Integer num = (Integer) this.j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor d(int i2) {
        return this.g[i2];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yb9) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (this.a.equals(serialDescriptor.h()) && Arrays.equals(this.k, ((yb9) obj).k)) {
                int iE = serialDescriptor.e();
                int i2 = this.c;
                if (i2 == iE) {
                    for (int i3 = 0; i3 < i2; i3++) {
                        SerialDescriptor[] serialDescriptorArr = this.g;
                        if (Intrinsics.b(serialDescriptorArr[i3].h(), serialDescriptor.d(i3).h()) && Intrinsics.b(serialDescriptorArr[i3].getKind(), serialDescriptor.d(i3).getKind())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String f(int i2) {
        return this.f[i2];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List g(int i2) {
        return this.f4620h[i2];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List getAnnotations() {
        return this.d;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final c94 getKind() {
        return this.b;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String h() {
        return this.a;
    }

    public final int hashCode() {
        return ((Number) this.l.getValue()).intValue();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean i(int i2) {
        return this.f4621i[i2];
    }

    public final String toString() {
        return e94.N(this);
    }
}
