package defpackage;

import android.net.Uri;
import android.os.StrictMode;
import com.facebook.datasource.c;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.request.ImageRequest$CacheChoice;
import com.facebook.imagepipeline.request.ImageRequest$RequestLevel;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptySet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ht4 {
    public static final CancellationException k = new CancellationException("Prefetching is not enabled");
    public final g88 a;
    public final l2a b;
    public final l2a c;
    public final hy3 d;
    public final gy3 e;
    public final qg6 f;
    public final qg6 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s62 f2955h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicLong f2956i;
    public final jt4 j;

    static {
        new CancellationException("ImageRequest is null");
        new CancellationException("Modified URL is null");
    }

    public ht4(g88 g88Var, Set set, EmptySet emptySet, u72 u72Var, b72 b72Var, b72 b72Var2, vv2 vv2Var, s62 s62Var, ee6 ee6Var, u72 u72Var2, jt4 jt4Var) {
        g88Var.getClass();
        set.getClass();
        emptySet.getClass();
        u72Var.getClass();
        b72Var.getClass();
        b72Var2.getClass();
        vv2Var.getClass();
        s62Var.getClass();
        ee6Var.getClass();
        u72Var2.getClass();
        jt4Var.getClass();
        this.a = g88Var;
        this.b = u72Var;
        this.c = vv2Var;
        this.d = new hy3(set);
        this.e = new gy3(emptySet);
        this.f2956i = new AtomicLong();
        this.f = b72Var;
        this.g = b72Var2;
        this.f2955h = s62Var;
        this.j = jt4Var;
    }

    public final c a(ut4 ut4Var, Object obj, ImageRequest$RequestLevel imageRequest$RequestLevel, hy3 hy3Var, String str) {
        if (ut4Var == null) {
            return h1.t(new NullPointerException());
        }
        try {
            g88 g88Var = this.a;
            g88Var.getClass();
            w34.y();
            a88 a88VarA = g88Var.a(ut4Var);
            if (ut4Var.p != null) {
                a88VarA = g88Var.c(a88VarA);
            }
            if (imageRequest$RequestLevel == null) {
                imageRequest$RequestLevel = ImageRequest$RequestLevel.FULL_FETCH;
            }
            return d(a88VarA, ut4Var, imageRequest$RequestLevel, obj, hy3Var, str);
        } catch (Exception e) {
            return h1.t(e);
        }
    }

    public final boolean b(Uri uri, ImageRequest$CacheChoice imageRequest$CacheChoice) {
        boolean zB;
        xt4 xt4VarD = xt4.d(uri);
        xt4VarD.g = imageRequest$CacheChoice;
        ut4 ut4VarA = xt4VarD.a();
        Object obj = this.c.get();
        obj.getClass();
        uv2 uv2Var = (uv2) obj;
        this.f2955h.getClass();
        jl9 jl9VarW = s62.w(ut4VarA.b);
        ImageRequest$CacheChoice imageRequest$CacheChoice2 = ut4VarA.a;
        imageRequest$CacheChoice2.getClass();
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            int i2 = gt4.$EnumSwitchMapping$0[imageRequest$CacheChoice2.ordinal()];
            if (i2 == 1) {
                zB = uv2Var.b().b(jl9VarW);
            } else if (i2 == 2) {
                zB = uv2Var.c().b(jl9VarW);
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                zB = c(ut4VarA);
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return zB;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th;
        }
    }

    public final boolean c(ut4 ut4Var) {
        Object obj = this.c.get();
        obj.getClass();
        this.f2955h.getClass();
        jl9 jl9VarW = s62.w(ut4Var.b);
        Iterator it = ((uv2) obj).a().entrySet().iterator();
        while (it.hasNext()) {
            if (((it0) ((Map.Entry) it.next()).getValue()).b(jl9VarW)) {
                return true;
            }
        }
        return false;
    }

    public final c d(a88 a88Var, ut4 ut4Var, ImageRequest$RequestLevel imageRequest$RequestLevel, Object obj, gv8 gv8Var, String str) {
        hy3 hy3Var;
        w34.y();
        if (ut4Var != null) {
            hy3Var = this.d;
            if (gv8Var != null) {
                hy3Var = new hy3(hy3Var, gv8Var);
            }
        } else {
            j2b.h("Required value was null.");
            hy3Var = null;
        }
        u45 u45Var = new u45(hy3Var, this.e);
        try {
            ImageRequest$RequestLevel max = ImageRequest$RequestLevel.getMax(ut4Var.l, imageRequest$RequestLevel);
            max.getClass();
            eg9 eg9Var = new eg9(ut4Var, String.valueOf(this.f2956i.getAndIncrement()), str, u45Var, obj, max, false, ut4Var.e || !qwa.c(ut4Var.b), ut4Var.k, this.j);
            w34.y();
            cb1 cb1Var = new cb1(a88Var, eg9Var, u45Var, 0);
            w34.y();
            return cb1Var;
        } catch (Exception e) {
            return h1.t(e);
        }
    }

    public final c e(a88 a88Var, ut4 ut4Var, ImageRequest$RequestLevel imageRequest$RequestLevel, Object obj, Priority priority) {
        u45 u45Var = new u45(this.d, this.e);
        Uri uri = ut4Var.b;
        uri.getClass();
        if (!uri.equals(uri)) {
            xt4 xt4VarB = xt4.b(ut4Var);
            xt4VarB.a = uri;
            ut4Var = xt4VarB.a();
        }
        ut4 ut4Var2 = ut4Var;
        try {
            ImageRequest$RequestLevel max = ImageRequest$RequestLevel.getMax(ut4Var2.l, imageRequest$RequestLevel);
            max.getClass();
            String strValueOf = String.valueOf(this.f2956i.getAndIncrement());
            jt4 jt4Var = this.j;
            kt4 kt4Var = jt4Var.t;
            return new cb1(a88Var, new eg9(ut4Var2, strValueOf, null, u45Var, obj, max, true, false, priority, jt4Var), u45Var, 1);
        } catch (Exception e) {
            return h1.t(e);
        }
    }
}
