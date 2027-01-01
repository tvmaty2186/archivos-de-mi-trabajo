package defpackage;

import com.newleaf.app.android.victor.base.mvvm.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class mq8 extends a {
    public final e59 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f3667h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f3668i;
    public final mr6 j;
    public final mr6 k;
    public final mr6 l;
    public final mr6 m;
    public long n;
    public long o;
    public boolean p;

    public mq8(@NotNull e59 e59Var) {
        e59Var.getClass();
        this.g = e59Var;
        String str = (String) e59Var.a("cdKey");
        this.f3667h = str == null ? "" : str;
        String str2 = (String) e59Var.a("_pre_page_name");
        this.f3668i = str2 != null ? str2 : "";
        this.j = new mr6();
        this.k = new mr6();
        this.l = new mr6();
        this.m = new mr6();
    }
}
