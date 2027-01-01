package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class wu0 {
    public final /* synthetic */ int a;

    public /* synthetic */ wu0(int i2) {
        this.a = i2;
    }

    public final Object a(Object obj, kh7 kh7Var) throws PackageManager.NameNotFoundException {
        String authority;
        switch (this.a) {
            case 0:
                return ByteBuffer.wrap((byte[]) obj);
            case 1:
                Uri uriBuild = (Uri) obj;
                if (i.d(uriBuild)) {
                    return null;
                }
                String scheme = uriBuild.getScheme();
                if (scheme != null && !scheme.equals("file")) {
                    return null;
                }
                String path = uriBuild.getPath();
                if (!StringsKt.i0(path != null ? path : "", '/') || ((String) CollectionsKt.firstOrNull(uriBuild.getPathSegments())) == null) {
                    return null;
                }
                if (uriBuild.getScheme() != null) {
                    uriBuild = uriBuild.buildUpon().scheme(null).build();
                }
                return new File(uriBuild.toString());
            case 2:
                return ((vm4) obj).f4393i;
            case 3:
                int iIntValue = ((Number) obj).intValue();
                Context context = kh7Var.a;
                try {
                    if (context.getResources().getResourceEntryName(iIntValue) == null) {
                        return null;
                    }
                    Uri uri = Uri.parse("android.resource://" + context.getPackageName() + '/' + iIntValue);
                    uri.getClass();
                    return uri;
                } catch (Resources.NotFoundException unused) {
                    return null;
                }
            case 4:
                Uri uri2 = (Uri) obj;
                if (!Intrinsics.b(uri2.getScheme(), "android.resource") || (authority = uri2.getAuthority()) == null || StringsKt.V(authority) || uri2.getPathSegments().size() != 2) {
                    return null;
                }
                String authority2 = uri2.getAuthority();
                String str = authority2 != null ? authority2 : "";
                Resources resourcesForApplication = kh7Var.a.getPackageManager().getResourcesForApplication(str);
                List<String> pathSegments = uri2.getPathSegments();
                int identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), str);
                if (identifier == 0) {
                    zg0.u(dv9.g(uri2, "Invalid android.resource URI: "));
                    return null;
                }
                Uri uri3 = Uri.parse("android.resource://" + str + '/' + identifier);
                uri3.getClass();
                return uri3;
            default:
                Uri uri4 = Uri.parse((String) obj);
                uri4.getClass();
                return uri4;
        }
    }
}
