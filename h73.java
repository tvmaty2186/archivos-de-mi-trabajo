package defpackage;

import com.newleaf.app.android.victor.base.mvvm.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h73 extends a {
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2915h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2916i;
    public final String j;

    public h73(@NotNull e59 e59Var) {
        e59Var.getClass();
        String str = (String) e59Var.a("fromPage");
        this.g = str == null ? "" : str;
        Integer num = (Integer) e59Var.a("rewardCoins");
        this.f2915h = num != null ? num.intValue() : -1;
        String str2 = (String) e59Var.a("scene");
        this.f2916i = str2 == null ? "" : str2;
        String str3 = (String) e59Var.a("pageName");
        this.j = str3 != null ? str3 : "";
    }
}
