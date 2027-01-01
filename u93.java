package defpackage;

import com.newleaf.app.android.victor.base.mvvm.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class u93 extends a {
    public final mr6 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4268i;
    public final String j;
    public final String k;
    public final String l;

    public u93(@NotNull e59 e59Var) {
        e59Var.getClass();
        this.g = new mr6();
        this.f4267h = 20003;
        String str = (String) e59Var.a("fromPage");
        this.f4268i = str == null ? "" : str;
        String str2 = (String) e59Var.a("scene");
        this.j = str2 == null ? "" : str2;
        String str3 = (String) e59Var.a("userScene");
        this.k = str3 != null ? str3 : "";
        String str4 = (String) e59Var.a("sceneName");
        this.l = str4 == null ? "main_scene" : str4;
    }
}
