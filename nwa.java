package defpackage;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class nwa implements gm5 {
    @Override // defpackage.gm5
    public final String a(Object obj, kh7 kh7Var) {
        Uri uri = (Uri) obj;
        if (!Intrinsics.b(uri.getScheme(), "android.resource")) {
            return uri.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(uri);
        sb.append('-');
        Configuration configuration = kh7Var.a.getResources().getConfiguration();
        Bitmap.Config[] configArr = i.a;
        sb.append(configuration.uiMode & 48);
        return sb.toString();
    }
}
