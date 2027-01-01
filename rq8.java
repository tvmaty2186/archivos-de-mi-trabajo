package defpackage;

import com.newleaf.app.android.victor.util.SBUtil;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class rq8 {
    public static final Map a = b.h(new Pair(360, new Pair(360, 640)), new Pair(540, new Pair(540, 960)), new Pair(720, new Pair(720, 1280)), new Pair(1080, new Pair(1080, 1920)));

    public static List a(String str) {
        try {
            return (List) qc4.a.fromJson(xz8.z(SBUtil.PRIVATE_KEY_VERSION, str), new qq8().getType());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
