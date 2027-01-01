package defpackage;

import android.content.Context;
import android.net.Uri;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class sxb implements c07, ud3 {
    public final Uri a;
    public final ud3 b;
    public final Context c;

    public sxb(Context context, Uri uri, ud3 ud3Var, int i2) {
        context.getClass();
        switch (i2) {
            case 1:
                this.a = uri;
                this.b = ud3Var;
                Context applicationContext = context.getApplicationContext();
                applicationContext.getClass();
                this.c = applicationContext;
                break;
            default:
                this.a = uri;
                this.b = ud3Var;
                Context applicationContext2 = context.getApplicationContext();
                applicationContext2.getClass();
                this.c = applicationContext2;
                break;
        }
    }

    @Override // defpackage.ud3
    public void d(t78 t78Var) {
        Uri uri;
        boolean z = t78Var.a;
        ud3 ud3Var = this.b;
        Uri uri2 = this.a;
        if (z) {
            uwa.c(uri2.getQueryParameter("primaryTrackingUrl"));
            fra.b(t78Var, ud3Var);
            return;
        }
        String queryParameter = uri2.getQueryParameter("fallbackUrl");
        t78 t78Var2 = t78.d;
        if (queryParameter == null || queryParameter.length() == 0) {
            yna ynaVar = fra.a;
            fra.b(t78Var2, ud3Var);
            return;
        }
        try {
            uri = Uri.parse(in7.t0(queryParameter));
        } catch (Throwable unused) {
            uri = null;
        }
        if (uri == null) {
            yna ynaVar2 = fra.a;
            fra.b(t78Var2, ud3Var);
        } else {
            uwa.a(this.c, uri, new byb(uri2, ud3Var));
        }
    }

    @Override // defpackage.c07
    public void z(wj1 wj1Var) {
        List list;
        t78 t78Var = t78.d;
        ud3 ud3Var = this.b;
        if (wj1Var == null) {
            yna ynaVar = fra.a;
            fra.b(t78Var, ud3Var);
            return;
        }
        int i2 = wj1Var.b;
        if (i2 == 204) {
            yna ynaVar2 = fra.a;
            fra.b(t78Var, ud3Var);
            return;
        }
        Uri uri = this.a;
        Context context = this.c;
        sxb sxbVar = new sxb(context, uri, ud3Var, 1);
        if (400 <= i2 && i2 < 600) {
            yna ynaVar3 = fra.a;
            fra.b(t78Var, sxbVar);
            return;
        }
        Map map = (Map) wj1Var.d;
        Uri uriE = null;
        String str = (map == null || (list = (List) map.get(HttpHeaders.LOCATION)) == null) ? null : (String) CollectionsKt.firstOrNull(list);
        if (str != null) {
            try {
                uriE = f94.E(str);
            } catch (Throwable unused) {
            }
        }
        if (uriE != null) {
            uwa.a(context, uriE, sxbVar);
        } else {
            yna ynaVar4 = fra.a;
            fra.b(t78Var, sxbVar);
        }
    }
}
