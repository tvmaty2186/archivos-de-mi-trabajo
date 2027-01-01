package defpackage;

import android.net.Uri;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.core.DownsampleMode;
import com.facebook.imagepipeline.request.ImageRequest$CacheChoice;
import com.facebook.imagepipeline.request.ImageRequest$RequestLevel;
import defpackage.jl5;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class xt4 {
    public static final HashSet n = new HashSet();
    public Uri a;
    public ImageRequest$RequestLevel b;
    public int c;
    public dw8 d;
    public l09 e;
    public es4 f;
    public ImageRequest$CacheChoice g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4585h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4586i;
    public Priority j;
    public c48 k;
    public dw0 l;
    public DownsampleMode m;

    public static xt4 b(ut4 ut4Var) {
        xt4 xt4VarD = d(ut4Var.b);
        xt4VarD.f = ut4Var.g;
        xt4VarD.l = ut4Var.j;
        xt4VarD.g = ut4Var.a;
        xt4VarD.f4586i = ut4Var.a();
        xt4VarD.b = ut4Var.l;
        xt4VarD.c = ut4Var.m;
        ImageRequest$CacheChoice imageRequest$CacheChoice = ImageRequest$CacheChoice.SMALL;
        xt4VarD.k = ut4Var.p;
        xt4VarD.f4585h = ut4Var.e;
        xt4VarD.j = ut4Var.k;
        xt4VarD.d = ut4Var.f4322h;
        xt4VarD.e = ut4Var.f4323i;
        xt4VarD.m = ut4Var.q;
        return xt4VarD;
    }

    public static boolean c(Uri uri) {
        HashSet hashSet = n;
        if (hashSet == null || uri == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(uri.getScheme())) {
                return true;
            }
        }
        return false;
    }

    public static xt4 d(Uri uri) {
        xt4 xt4Var = new xt4();
        xt4Var.a = null;
        xt4Var.b = ImageRequest$RequestLevel.FULL_FETCH;
        xt4Var.c = 0;
        xt4Var.d = null;
        xt4Var.e = null;
        xt4Var.f = es4.c;
        xt4Var.g = ImageRequest$CacheChoice.DEFAULT;
        xt4Var.f4585h = false;
        xt4Var.f4586i = false;
        xt4Var.j = Priority.HIGH;
        xt4Var.k = null;
        xt4Var.l = null;
        xt4Var.m = null;
        uri.getClass();
        xt4Var.a = uri;
        return xt4Var;
    }

    public final ut4 a() {
        Uri uri = this.a;
        if (uri == null) {
            final String str = "Source must be set!";
            throw new RuntimeException(str) { // from class: com.facebook.imagepipeline.request.ImageRequestBuilder$BuilderException
                {
                    super(jl5.h("Invalid request builder: ", str));
                }
            };
        }
        if ("res".equals(qwa.b(uri))) {
            if (!this.a.isAbsolute()) {
                final String str2 = "Resource URI path must be absolute.";
                throw new RuntimeException(str2) { // from class: com.facebook.imagepipeline.request.ImageRequestBuilder$BuilderException
                    {
                        super(jl5.h("Invalid request builder: ", str2));
                    }
                };
            }
            if (this.a.getPath().isEmpty()) {
                final String str3 = "Resource URI must not be empty";
                throw new RuntimeException(str3) { // from class: com.facebook.imagepipeline.request.ImageRequestBuilder$BuilderException
                    {
                        super(jl5.h("Invalid request builder: ", str3));
                    }
                };
            }
            try {
                Integer.parseInt(this.a.getPath().substring(1));
            } catch (NumberFormatException unused) {
                final String str4 = "Resource URI path must be a resource id.";
                throw new RuntimeException(str4) { // from class: com.facebook.imagepipeline.request.ImageRequestBuilder$BuilderException
                    {
                        super(jl5.h("Invalid request builder: ", str4));
                    }
                };
            }
        }
        if (!"asset".equals(qwa.b(this.a)) || this.a.isAbsolute()) {
            return new ut4(this);
        }
        final String str5 = "Asset URI path must be absolute.";
        throw new RuntimeException(str5) { // from class: com.facebook.imagepipeline.request.ImageRequestBuilder$BuilderException
            {
                super(jl5.h("Invalid request builder: ", str5));
            }
        };
    }
}
