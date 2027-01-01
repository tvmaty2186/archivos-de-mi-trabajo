package defpackage;

import android.content.Context;
import com.facebook.imagepipeline.core.DownsampleMode;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class it4 {
    public final Context a;
    public md7 c;
    public HashSet d;
    public final kt4 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3322h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ck6 f3323i;
    public DownsampleMode b = DownsampleMode.AUTO;
    public final boolean e = true;
    public final int f = -1;

    public it4(Context context) {
        kt4 kt4Var = new kt4();
        kt4Var.a = new u72(1);
        kt4Var.b = new ql4(14);
        this.g = kt4Var;
        this.f3322h = true;
        this.f3323i = new ck6(14);
        this.a = context;
    }
}
