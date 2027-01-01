package defpackage;

import androidx.compose.ui.node.e;
import com.applovin.impl.i8;
import com.applovin.impl.j8;
import com.google.android.exoplayer2.metadata.mp4.SlowMotionData;
import io.adjoe.joshi.LinkedHashTreeMapKt;
import io.bidmachine.ads.networks.gam.f;
import io.bidmachine.protobuf.Waterfall;
import java.util.Comparator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class v54 implements Comparator {
    public final /* synthetic */ int a;

    public /* synthetic */ v54(int i2) {
        this.a = i2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return -Float.compare(((f) obj).d.b, ((f) obj2).d.b);
            case 1:
                return -Float.compare(((d64) obj).b, ((d64) obj2).b);
            case 2:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                return (((Number) pair.getSecond()).intValue() - ((Number) pair.getFirst()).intValue()) - (((Number) pair2.getSecond()).intValue() - ((Number) pair2.getFirst()).intValue());
            case 3:
                e eVar = (e) obj;
                e eVar2 = (e) obj2;
                float f = eVar.D;
                float f2 = eVar2.D;
                return f == f2 ? Intrinsics.c(eVar.u, eVar2.u) : Float.compare(f, f2);
            case 4:
                return LinkedHashTreeMapKt.NATURAL_ORDER$lambda$0(obj, obj2);
            case 5:
                return ((String) obj).compareTo((String) obj2);
            case 6:
                return ((g70) ((gu1) obj)).a.compareTo(((g70) ((gu1) obj2)).a);
            case 7:
                return ((hn9) obj).a - ((hn9) obj2).a;
            case 8:
                return ((in9) obj).a - ((in9) obj2).a;
            case 9:
                return Float.compare(((hn9) obj).c, ((hn9) obj2).c);
            case 10:
                return Float.compare(((in9) obj).c, ((in9) obj2).c);
            case 11:
                return SlowMotionData.Segment.lambda$static$0((SlowMotionData.Segment) obj, (SlowMotionData.Segment) obj2);
            case 12:
                ar9 ar9Var = (ar9) obj;
                ar9 ar9Var2 = (ar9) obj2;
                int iCompare = Integer.compare(ar9Var2.b, ar9Var.b);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompareTo = ar9Var.c.compareTo(ar9Var2.c);
                return iCompareTo != 0 ? iCompareTo : ar9Var.d.compareTo(ar9Var2.d);
            case 13:
                br9 br9Var = (br9) obj;
                br9 br9Var2 = (br9) obj2;
                int iCompare2 = Integer.compare(br9Var2.b, br9Var.b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompareTo2 = br9Var.c.compareTo(br9Var2.c);
                return iCompareTo2 != 0 ? iCompareTo2 : br9Var.d.compareTo(br9Var2.d);
            case 14:
                ar9 ar9Var3 = (ar9) obj;
                ar9 ar9Var4 = (ar9) obj2;
                int iCompare3 = Integer.compare(ar9Var4.a, ar9Var3.a);
                if (iCompare3 != 0) {
                    return iCompare3;
                }
                int iCompareTo3 = ar9Var4.c.compareTo(ar9Var3.c);
                return iCompareTo3 != 0 ? iCompareTo3 : ar9Var4.d.compareTo(ar9Var3.d);
            case 15:
                br9 br9Var3 = (br9) obj;
                br9 br9Var4 = (br9) obj2;
                int iCompare4 = Integer.compare(br9Var4.a, br9Var3.a);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompareTo4 = br9Var4.c.compareTo(br9Var3.c);
                return iCompareTo4 != 0 ? iCompareTo4 : br9Var4.d.compareTo(br9Var3.d);
            case 16:
                return ((oh0) ((r1b) obj)).b.compareTo(((oh0) ((r1b) obj2)).b);
            case 17:
                return ((y1b) obj).b.compareTo(((y1b) obj2).b);
            case 18:
                return ((y5b) obj).b - ((y5b) obj2).b;
            case 19:
                return -Double.compare(((Waterfall.Configuration.AdUnit) obj).getPrice(), ((Waterfall.Configuration.AdUnit) obj2).getPrice());
            case 20:
                return Integer.compare(((irb) obj).a.b, ((irb) obj2).a.b);
            case 21:
                return Integer.compare(((jrb) obj).a.b, ((jrb) obj2).a.b);
            case 22:
                return Long.compare(((grb) obj).b, ((grb) obj2).b);
            case 23:
                return Long.compare(((hrb) obj).b, ((hrb) obj2).b);
            default:
                return i8.a((j8) obj, (j8) obj2);
        }
    }
}
