package defpackage;

import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.ImmutableSetMultimap;
import com.google.common.collect.ImmutableSortedMap;
import com.google.common.collect.ImmutableTable;
import com.google.common.collect.l0;
import com.google.common.collect.m0;
import com.google.common.collect.t0;
import com.google.common.collect.w0;
import com.google.common.collect.x0;
import com.google.common.collect.z0;
import com.mbridge.msdk.config.dynamic.binddata.wrapper.a;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class sc1 implements Function {
    public final /* synthetic */ int a;

    public /* synthetic */ sc1(int i2) {
        this.a = i2;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                return ((l0) obj).c();
            case 1:
                return ((rv4) obj).a();
            case 2:
                return ((ev4) obj).b();
            case 3:
                return ((w0) obj).b();
            case 4:
                return ImmutableListMultimap.copyOf((mq6) obj);
            case 5:
                return ImmutableMultiset.copyFromEntries(((xq6) obj).entrySet());
            case 6:
                return ImmutableSetMultimap.copyOf((mq6) obj);
            case 7:
                return ImmutableSortedMap.copyOfSorted((TreeMap) obj);
            case 8:
                return ((t0) obj).a();
            case 9:
                return ((m0) obj).c();
            case 10:
                return ((wv4) obj).b();
            case 11:
                return ((hv4) obj).f();
            case 12:
                return ((tv4) obj).f();
            case 13:
                return ImmutableMap.copyOf((Map) obj);
            case 14:
                return ((x0) obj).c();
            case 15:
                return ImmutableTable.copyOf(((u6a) obj).a);
            case 16:
                return ((z0) obj).a();
            case 17:
                return a.a((String) obj);
            case 18:
                return ((String) obj).toLowerCase();
            default:
                return ((String) obj).toUpperCase();
        }
    }
}
