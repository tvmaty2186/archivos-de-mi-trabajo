package defpackage;

import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.util.g;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class pq8 {
    public static Boolean a;
    public static Boolean b;
    public static Boolean c;
    public static Boolean d;
    public static Boolean e;
    public static Boolean f;
    public static final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Map f3901h;

    static {
        g = r32.z().booleanValue() ? 1 : 3;
        f3901h = b.h(new Pair(360, new Pair(360, 640)), new Pair(540, new Pair(540, 960)), new Pair(720, new Pair(720, 1280)), new Pair(1080, new Pair(1080, 1920)));
    }

    public static boolean a() {
        if (b == null) {
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            b = g58Var.a("user_configure_valid_language_record", false);
        }
        return Intrinsics.b(b, Boolean.TRUE);
    }

    public static boolean b() {
        if (e == null) {
            Boolean dev425_com_switch = k.k.r().getDev425_com_switch();
            e = Boolean.valueOf(dev425_com_switch != null ? dev425_com_switch.booleanValue() : false);
        }
        return Intrinsics.b(e, Boolean.TRUE);
    }

    public static boolean c() {
        if (d == null) {
            Boolean dev42_5_cdn_info_report_switch = k.k.r().getDev42_5_cdn_info_report_switch();
            d = Boolean.valueOf(dev42_5_cdn_info_report_switch != null ? dev42_5_cdn_info_report_switch.booleanValue() : false);
        }
        return Intrinsics.b(d, Boolean.TRUE);
    }

    public static boolean d() {
        if (c == null) {
            Boolean dev405_network_quality = k.k.r().getDev405_network_quality();
            c = Boolean.valueOf(dev405_network_quality != null ? dev405_network_quality.booleanValue() : false);
        }
        return Intrinsics.b(c, Boolean.TRUE);
    }
}
