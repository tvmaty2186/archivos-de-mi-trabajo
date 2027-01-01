package defpackage;

import android.net.Uri;
import android.os.Build;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.core.DownsampleMode;
import com.facebook.imagepipeline.request.ImageRequest$CacheChoice;
import com.facebook.imagepipeline.request.ImageRequest$RequestLevel;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.File;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ut4 {
    public final ImageRequest$CacheChoice a;
    public final Uri b;
    public final int c;
    public File d;
    public final boolean e;
    public final boolean f;
    public final es4 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dw8 f4322h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l09 f4323i;
    public final dw0 j;
    public final Priority k;
    public final ImageRequest$RequestLevel l;
    public final int m;
    public final boolean n;
    public final boolean o;
    public final c48 p;
    public final DownsampleMode q;

    public ut4(xt4 xt4Var) {
        this.a = xt4Var.g;
        Uri uri = xt4Var.a;
        this.b = uri;
        int i2 = -1;
        if (uri != null) {
            if (qwa.c(uri)) {
                i2 = 0;
            } else if (uri.getPath() != null && "file".equals(qwa.b(uri))) {
                String strA = dg6.a(uri.getPath());
                i2 = strA != null ? d.y(strA, "video/", false) : false ? 2 : 3;
            } else if ("content".equals(qwa.b(uri))) {
                i2 = 4;
            } else if ("asset".equals(qwa.b(uri))) {
                i2 = 5;
            } else if ("res".equals(qwa.b(uri))) {
                i2 = 6;
            } else if ("data".equals(uri.getScheme())) {
                i2 = 7;
            } else if ("android.resource".equals(qwa.b(uri))) {
                i2 = 8;
            }
        }
        this.c = i2;
        this.e = xt4Var.f4585h;
        this.f = xt4Var.f4586i;
        this.g = xt4Var.f;
        this.f4322h = xt4Var.d;
        l09 l09Var = xt4Var.e;
        this.f4323i = l09Var == null ? l09.c : l09Var;
        this.j = xt4Var.l;
        this.k = xt4Var.j;
        this.l = xt4Var.b;
        boolean z = (xt4Var.c & 48) == 0 && (qwa.c(xt4Var.a) || xt4.c(xt4Var.a));
        this.n = z;
        int i3 = xt4Var.c;
        this.m = !z ? i3 | 48 : i3;
        this.o = (i3 & 15) == 0;
        this.p = xt4Var.k;
        this.q = xt4Var.m;
    }

    public final boolean a() {
        return Build.VERSION.SDK_INT >= 29 && this.f;
    }

    public final synchronized File b() {
        try {
            if (this.d == null) {
                this.b.getPath().getClass();
                this.d = new File(this.b.getPath());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.d;
    }

    public final boolean c(int i2) {
        return (this.m & i2) == 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ut4)) {
            return false;
        }
        ut4 ut4Var = (ut4) obj;
        if (this.n != ut4Var.n || this.o != ut4Var.o || !tv.k(this.b, ut4Var.b) || !tv.k(this.a, ut4Var.a)) {
            return false;
        }
        if (!tv.k(null, null) || !tv.k(this.d, ut4Var.d) || !tv.k(this.j, ut4Var.j) || !tv.k(this.g, ut4Var.g) || !tv.k(this.f4322h, ut4Var.f4322h) || !tv.k(this.k, ut4Var.k) || !tv.k(this.l, ut4Var.l) || !tv.k(Integer.valueOf(this.m), Integer.valueOf(ut4Var.m)) || !tv.k(null, null) || !tv.k(null, null) || !tv.k(this.q, ut4Var.q) || !tv.k(this.f4323i, ut4Var.f4323i) || this.f != ut4Var.f) {
            return false;
        }
        c48 c48Var = this.p;
        px0 px0VarB = c48Var != null ? c48Var.b() : null;
        c48 c48Var2 = ut4Var.p;
        return tv.k(px0VarB, c48Var2 != null ? c48Var2.b() : null);
    }

    public final int hashCode() {
        c48 c48Var = this.p;
        return lb0.v(lb0.v(lb0.v(lb0.v(lb0.v(lb0.v(lb0.v(lb0.v(lb0.v(lb0.v(lb0.v(lb0.v(lb0.v(lb0.v(lb0.v(lb0.v(lb0.v(lb0.v(0, this.a), this.b), Boolean.FALSE), this.j), this.k), this.l), Integer.valueOf(this.m)), Boolean.valueOf(this.n)), Boolean.valueOf(this.o)), this.g), null), this.f4322h), this.f4323i), c48Var != null ? c48Var.b() : null), null), this.q), 0), Boolean.valueOf(this.f));
    }

    public final String toString() {
        i93 i93VarJ0 = tv.j0(this);
        i93VarJ0.y(this.b, "uri");
        i93VarJ0.y(this.a, "cacheChoice");
        i93VarJ0.y(this.g, "decodeOptions");
        i93VarJ0.y(this.p, "postprocessor");
        i93VarJ0.y(this.k, HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY);
        i93VarJ0.y(this.f4322h, "resizeOptions");
        i93VarJ0.y(this.f4323i, "rotationOptions");
        i93VarJ0.y(this.j, "bytesRange");
        i93VarJ0.y(null, "resizingAllowedOverride");
        i93VarJ0.y(this.q, "downsampleOverride");
        i93VarJ0.x("progressiveRenderingEnabled", this.e);
        i93VarJ0.x("localThumbnailPreviewsEnabled", false);
        i93VarJ0.x("loadThumbnailOnly", this.f);
        i93VarJ0.y(this.l, "lowestPermittedRequestLevel");
        i93VarJ0.y(String.valueOf(this.m), "cachesDisabled");
        i93VarJ0.x("isDiskCacheEnabled", this.n);
        i93VarJ0.x("isMemoryCacheEnabled", this.o);
        i93VarJ0.y(null, "decodePrefetches");
        i93VarJ0.y(String.valueOf(0), "delayMs");
        return i93VarJ0.toString();
    }
}
