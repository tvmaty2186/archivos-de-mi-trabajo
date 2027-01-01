package defpackage;

import com.google.common.collect.ImmutableSortedMultiset;
import com.google.common.collect.Range;
import com.google.common.collect.l0;
import com.google.common.collect.m0;
import com.google.common.collect.t0;
import com.google.common.collect.w0;
import com.google.common.collect.x0;
import com.google.common.collect.z0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.BinaryOperator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class rc1 implements BinaryOperator {
    public final /* synthetic */ int a;

    public /* synthetic */ rc1(int i2) {
        this.a = i2;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        int i2 = 0;
        switch (this.a) {
            case 0:
                l0 l0Var = (l0) obj;
                l0Var.j((l0) obj2);
                return l0Var;
            case 1:
                rv4 rv4Var = (rv4) obj;
                rv4Var.getClass();
                ArrayList arrayList = ((rv4) obj2).a;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    Range range = (Range) obj3;
                    xz8.k(!range.isEmpty(), "range must not be empty, but was %s", range);
                    rv4Var.a.add(range);
                }
                return rv4Var;
            case 2:
                ev4 ev4Var = (ev4) obj;
                ev4 ev4Var2 = (ev4) obj2;
                ev4Var.getClass();
                ev4Var.e(ev4Var2.b, ev4Var2.a);
                return ev4Var;
            case 3:
                return ((w0) obj).m((w0) obj2);
            case 4:
                t0 t0Var = (t0) obj;
                t0Var.a.addAll(((t0) obj2).a);
                return t0Var;
            case 5:
                xq6 xq6Var = (xq6) obj;
                xq6Var.addAll((xq6) obj2);
                return xq6Var;
            case 6:
                return ((m0) obj).d((m0) obj2);
            case 7:
                wv4 wv4Var = (wv4) obj;
                wv4Var.r((wv4) obj2);
                return wv4Var;
            case 8:
                hv4 hv4Var = (hv4) obj;
                hv4Var.a((hv4) obj2);
                return hv4Var;
            case 9:
                tv4 tv4Var = (tv4) obj;
                tv4Var.a((tv4) obj2);
                return tv4Var;
            case 10:
                mq6 mq6Var = (mq6) obj;
                mq6Var.putAll((mq6) obj2);
                return mq6Var;
            case 11:
                x0 x0Var = (x0) obj;
                x0 x0Var2 = (x0) obj2;
                int i3 = x0Var.b + x0Var2.b;
                Object[] objArr = x0Var.d;
                if (i3 > objArr.length) {
                    int iC = yu4.c(objArr.length, i3);
                    x0Var.d = Arrays.copyOf(x0Var.d, iC);
                    x0Var.e = Arrays.copyOf(x0Var.e, iC);
                }
                System.arraycopy(x0Var2.d, 0, x0Var.d, x0Var.b, x0Var2.b);
                System.arraycopy(x0Var2.e, 0, x0Var.e, x0Var.b, x0Var2.b);
                x0Var.b += x0Var2.b;
                return x0Var;
            case 12:
                return ImmutableSortedMultiset.lambda$toImmutableSortedMultiset$3((xq6) obj, (xq6) obj2);
            default:
                z0 z0Var = (z0) obj;
                z0Var.a.addAll(((z0) obj2).a);
                return z0Var;
        }
    }
}
