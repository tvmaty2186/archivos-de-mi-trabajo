package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class cq8 extends AsyncTask {
    public static final cg6 b;
    public final jh2 a;

    static {
        cg6 cg6VarE;
        Pattern pattern = cg6.e;
        try {
            cg6VarE = xz8.E("application/json; charset=utf-8");
        } catch (IllegalArgumentException unused) {
            cg6VarE = null;
        }
        b = cg6VarE;
    }

    public cq8(jh2 jh2Var) {
        jh2Var.getClass();
        this.a = jh2Var;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        rt9[] rt9VarArr = (rt9[]) objArr;
        rt9VarArr.getClass();
        try {
            Uri.parse(this.a.i()).buildUpon().path("/open-stack-frame").query(null).build().toString().getClass();
            jd7 jd7Var = ih2.a;
            if (rt9VarArr.length <= 0) {
                return null;
            }
            rt9 rt9Var = rt9VarArr[0];
            throw new IllegalStateException("Required value was null.");
        } catch (Exception e) {
            xi3.g("ReactNative", "Could not open stack frame", e);
            return null;
        }
    }
}
