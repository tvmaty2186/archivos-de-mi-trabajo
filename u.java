package defpackage;

import com.google.common.collect.c2;
import io.bidmachine.ads.networks.gam_dynamic.e;
import io.bidmachine.media3.common.b;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class u implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ u(int i2) {
        this.a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i2 = this.a;
        pi1 pi1Var = ri1.a;
        switch (i2) {
            case 0:
                rz4 rz4Var = (rz4) obj;
                rz4 rz4Var2 = (rz4) obj2;
                if (!st1.a.contains(w.class)) {
                    try {
                        rz4Var2.getClass();
                        rz4Var.getClass();
                        Long l = rz4Var.g;
                        if (l == null) {
                            return -1;
                        }
                        long jLongValue = l.longValue();
                        Long l2 = rz4Var2.g;
                        if (l2 != null) {
                            return Intrinsics.d(l2.longValue(), jLongValue);
                        }
                        return 1;
                    } catch (Throwable th) {
                        st1.a(w.class, th);
                    }
                }
                return 0;
            case 1:
                return ((b) obj2).j - ((b) obj).j;
            case 2:
                return ((ox3) obj2).f3847h - ((ox3) obj).f3847h;
            case 3:
                nh0 nh0Var = (nh0) obj;
                nh0 nh0Var2 = (nh0) obj2;
                int iCompare = Integer.compare(nh0Var.c, nh0Var2.c);
                return iCompare != 0 ? iCompare : nh0Var.b.compareTo(nh0Var2.b);
            case 4:
                Regex regex = o1b.a;
                return o1b.a(((zt0) obj2).getVersion(), ((zt0) obj).getVersion());
            case 5:
                return Integer.compare(((x21) obj2).b, ((x21) obj).b);
            case 6:
                return Integer.compare(((y21) obj2).b, ((y21) obj).b);
            case 7:
                return Intrinsics.c(((n55) obj).b, ((n55) obj2).b);
            case 8:
                rz4 rz4Var3 = (rz4) obj;
                rz4 rz4Var4 = (rz4) obj2;
                rz4Var4.getClass();
                rz4Var3.getClass();
                Long l3 = rz4Var3.g;
                if (l3 == null) {
                    return -1;
                }
                long jLongValue2 = l3.longValue();
                Long l4 = rz4Var4.g;
                if (l4 != null) {
                    return Intrinsics.d(l4.longValue(), jLongValue2);
                }
                return 1;
            case 9:
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
            case 10:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 11:
                String name = ((File) obj).getName();
                int i3 = gv1.f;
                return name.substring(0, i3).compareTo(((File) obj2).getName().substring(0, i3));
            case 12:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 13:
                return ((ub2) ((List) obj).get(0)).compareTo((ub2) ((List) obj2).get(0));
            case 14:
                c2 c2Var = dc2.j;
                return 0;
            case 15:
                List list = (List) obj;
                List list2 = (List) obj2;
                int i4 = 22;
                int i5 = 24;
                return pi1.h(ac2.d((ac2) Collections.max(list, new u(i4)), (ac2) Collections.max(list2, new u(i4)))).a(list.size(), list2.size()).d((ac2) Collections.max(list, new u(i5)), (ac2) Collections.max(list2, new u(i5)), new u(i5)).g();
            case 16:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                int i6 = 23;
                int i7 = 25;
                return pi1.h(bc2.d((bc2) Collections.max(list3, new u(i6)), (bc2) Collections.max(list4, new u(i6)))).a(list3.size(), list4.size()).d((bc2) Collections.max(list3, new u(i7)), (bc2) Collections.max(list4, new u(i7)), new u(i7)).g();
            case 17:
                return ((ib2) Collections.max((List) obj)).compareTo((ib2) Collections.max((List) obj2));
            case 18:
                return ((jb2) Collections.max((List) obj)).compareTo((jb2) Collections.max((List) obj2));
            case 19:
                return Integer.compare(((kb2) ((List) obj).get(0)).f, ((kb2) ((List) obj2).get(0)).f);
            case 20:
                return ((vb2) ((List) obj).get(0)).compareTo((vb2) ((List) obj2).get(0));
            case 21:
                Integer num3 = (Integer) obj;
                Integer num4 = (Integer) obj2;
                if (num3.intValue() == -1) {
                    return num4.intValue() == -1 ? 0 : -1;
                }
                if (num4.intValue() == -1) {
                    return 1;
                }
                return num3.intValue() - num4.intValue();
            case 22:
                return ac2.d((ac2) obj, (ac2) obj2);
            case 23:
                return bc2.d((bc2) obj, (bc2) obj2);
            case 24:
                ac2 ac2Var = (ac2) obj;
                ac2 ac2Var2 = (ac2) obj2;
                boolean z = ac2Var.e;
                int i8 = ac2Var.j;
                c2 c2VarReverse = (z && ac2Var.f48h) ? cc2.f424i : cc2.f424i.reverse();
                ac2Var.f.getClass();
                return pi1Var.d(Integer.valueOf(ac2Var.k), Integer.valueOf(ac2Var2.k), c2VarReverse).d(Integer.valueOf(i8), Integer.valueOf(ac2Var2.j), c2VarReverse).g();
            case 25:
                bc2 bc2Var = (bc2) obj;
                bc2 bc2Var2 = (bc2) obj2;
                boolean z2 = bc2Var.e;
                int i9 = bc2Var.f330i;
                c2 c2VarReverse2 = (z2 && bc2Var.f329h) ? dc2.j : dc2.j.reverse();
                return pi1Var.d(Integer.valueOf(i9), Integer.valueOf(bc2Var2.f330i), bc2Var.f.w ? dc2.j.reverse() : dc2.k).d(Integer.valueOf(bc2Var.j), Integer.valueOf(bc2Var2.j), c2VarReverse2).d(Integer.valueOf(i9), Integer.valueOf(bc2Var2.f330i), c2VarReverse2).g();
            case 26:
                kb3 kb3Var = (kb3) obj;
                kb3 kb3Var2 = (kb3) obj2;
                kb3Var2.getClass();
                kb3Var.getClass();
                Long l5 = kb3Var.c;
                if (l5 == null) {
                    return -1;
                }
                long jLongValue3 = l5.longValue();
                Long l6 = kb3Var2.c;
                if (l6 != null) {
                    return Intrinsics.d(l6.longValue(), jLongValue3);
                }
                return 1;
            case 27:
                wb3 wb3Var = (wb3) obj;
                wb3 wb3Var2 = (wb3) obj2;
                if (wb3Var != null || wb3Var2 != null) {
                    if (wb3Var == null) {
                        return -1;
                    }
                    if (wb3Var2 != null) {
                        long j = wb3Var.d - wb3Var2.d;
                        if (j != 0) {
                            if (j < 0) {
                                return -1;
                            }
                        }
                    }
                    return 1;
                }
                return 0;
            case 28:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                int i10 = 0;
                while (true) {
                    if (i10 >= bArr.length) {
                        return 0;
                    }
                    byte b = bArr[i10];
                    byte b2 = bArr2[i10];
                    if (b != b2) {
                        return b - b2;
                    }
                    i10++;
                }
                break;
            default:
                return -Double.compare(((e) obj).d.getPrice(), ((e) obj2).d.getPrice());
        }
    }
}
