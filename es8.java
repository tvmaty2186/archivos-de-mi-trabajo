package defpackage;

import android.net.Uri;
import java.net.URL;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class es8 {
    public final kx a;
    public final CoroutineContext b;
    public final String c;

    public es8(kx kxVar, CoroutineContext coroutineContext) {
        coroutineContext.getClass();
        this.a = kxVar;
        this.b = coroutineContext;
        this.c = "firebase-settings.crashlytics.com";
    }

    public static final URL a(es8 es8Var) {
        es8Var.getClass();
        Uri.Builder builderAppendPath = new Uri.Builder().scheme("https").authority(es8Var.c).appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        kx kxVar = es8Var.a;
        Uri.Builder builderAppendPath2 = builderAppendPath.appendPath(kxVar.a).appendPath("settings");
        kk kkVar = kxVar.c;
        return new URL(builderAppendPath2.appendQueryParameter("build_version", kkVar.c).appendQueryParameter("display_version", kkVar.b).build().toString());
    }
}
