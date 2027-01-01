package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.tiktok.util.TTConst;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class cfc {
    public final oec a;

    public /* synthetic */ cfc(oec oecVar) {
        this.a = oecVar;
    }

    public void a(String str, Bundle bundle) {
        String string;
        oec oecVar = this.a;
        ydc ydcVar = oecVar.f3799h;
        gec gecVar = oecVar.j;
        oec.e(gecVar);
        gecVar.I();
        if (oecVar.f()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            if (str.isEmpty()) {
                str = TTConst.TRACK_TYPE_AUTO;
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        oec.b(ydcVar);
        ydcVar.y.k(string);
        oec.b(ydcVar);
        ydcVar.z.g(oecVar.n.currentTimeMillis());
    }

    public boolean b() {
        oec oecVar = this.a;
        if (!TextUtils.isEmpty(oecVar.b)) {
            return false;
        }
        odc odcVar = oecVar.f3800i;
        oec.e(odcVar);
        return odcVar.Q(3);
    }

    public boolean c() {
        ydc ydcVar = this.a.f3799h;
        oec.b(ydcVar);
        return ydcVar.z.f() > 0;
    }

    public boolean d() {
        if (!c()) {
            return false;
        }
        oec oecVar = this.a;
        long jCurrentTimeMillis = oecVar.n.currentTimeMillis();
        ydc ydcVar = oecVar.f3799h;
        oec.b(ydcVar);
        return jCurrentTimeMillis - ydcVar.z.f() > oecVar.g.N(null, vbc.d0);
    }
}
