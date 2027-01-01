package defpackage;

import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class rz6 {
    public static final Lazy a;
    public static final List b;
    public static final Lazy c;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        a = a.a(lazyThreadSafetyMode, new xt6(6));
        b = cd1.i("api/video/book/getChapterContent", "api/video/sys/getCachePush", "api/video/earn-reward/list", "api/video/advert/incentiveList", "api/video/book/getPayMode", "api/video/user/userLogin", "api/video/book/getPlayerRecommendV2", "api/video/hall/info", "api/video/hall/forYouV3", "api/video/search/search");
        c = a.a(lazyThreadSafetyMode, new xt6(7));
    }

    public static HashMap a() {
        return (HashMap) a.getValue();
    }

    public static List b() {
        return b;
    }
}
