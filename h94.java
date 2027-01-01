package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import com.bumptech.glide.load.engine.c;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class h94 extends ContextWrapper {
    public static final j74 k;
    public final a36 a;
    public final h93 b;
    public final v57 c;
    public final b94 d;
    public final List e;
    public final uy f;
    public final c g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ab6 f2923h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2924i;
    public rv8 j;

    static {
        j74 j74Var = new j74();
        j74Var.a = w57.a;
        k = j74Var;
    }

    public h94(Context context, a36 a36Var, h20 h20Var, v57 v57Var, b94 b94Var, uy uyVar, List list, c cVar, ab6 ab6Var, int i2) {
        super(context.getApplicationContext());
        this.a = a36Var;
        this.c = v57Var;
        this.d = b94Var;
        this.e = list;
        this.f = uyVar;
        this.g = cVar;
        this.f2923h = ab6Var;
        this.f2924i = i2;
        this.b = new h93(h20Var);
    }

    public final kr8 a() {
        return (kr8) this.b.get();
    }
}
