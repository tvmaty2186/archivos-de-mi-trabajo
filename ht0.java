package defpackage;

import android.util.Log;
import androidx.work.impl.WorkDatabase;
import com.facebook.cache.common.CacheErrorLogger$CacheErrorCategory;
import com.google.firebase.crashlytics.internal.common.a;
import com.vungle.ads.internal.session.b;
import io.adjoe.core.net.q;
import io.adjoe.core.net.w5;
import io.adjoe.protection.core.d;
import io.adjoe.protection.core.k;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ht0 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ht0(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        int i2 = this.a;
        boolean z = false;
        JSONObject jSONObject = null;
        Object obj = this.b;
        switch (i2) {
            case 0:
                it0 it0Var = (it0) obj;
                it0Var.g.N();
                fw2 fw2Var = it0Var.a;
                synchronized (fw2Var.l) {
                    try {
                        fw2Var.g.g();
                        fw2Var.d.clear();
                    } catch (IOException | NullPointerException e) {
                        p57 p57Var = fw2Var.f2805i;
                        CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
                        e.getMessage();
                        p57Var.getClass();
                    }
                    iw0 iw0Var = fw2Var.j;
                    synchronized (iw0Var) {
                        iw0Var.a = false;
                        iw0Var.c = -1L;
                        iw0Var.b = -1L;
                    }
                    break;
                }
                return null;
            case 1:
                a aVar = ((au1) obj).f294h;
                aVar.getClass();
                com.google.firebase.crashlytics.internal.concurrency.a.a();
                py5 py5Var = aVar.c;
                em3 em3Var = (em3) py5Var.b;
                String str = (String) py5Var.c;
                em3Var.getClass();
                if (!new File((File) em3Var.c, str).exists()) {
                    String strE = aVar.e();
                    if (strE != null && aVar.j.d(strE)) {
                    }
                    return Boolean.valueOf(z);
                }
                em3 em3Var2 = (em3) py5Var.b;
                em3Var2.getClass();
                new File((File) em3Var2.c, str).delete();
                z = true;
                return Boolean.valueOf(z);
            case 2:
                return Integer.valueOf(yk7.e((WorkDatabase) ((fo4) obj).a, "next_alarm_manager_id"));
            case 3:
                return new sh5((JsReplyProxyBoundaryInterface) obj);
            case 4:
                com.google.firebase.crashlytics.internal.settings.a aVar2 = (com.google.firebase.crashlytics.internal.settings.a) ((ah6) obj).c;
                ra2 ra2Var = aVar2.f;
                qg9 qg9Var = aVar2.b;
                ra2Var.getClass();
                com.google.firebase.crashlytics.internal.concurrency.a.b();
                try {
                    HashMap mapB = ra2.b(qg9Var);
                    i93 i93Var = new i93(ra2Var.b, mapB);
                    i93Var.L("User-Agent", "Crashlytics Android SDK/19.4.0");
                    i93Var.L("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    ra2.a(i93Var, qg9Var);
                    mapB.toString();
                    pm4 pm4VarF = i93Var.F();
                    int iE = pm4VarF.e();
                    if (iE == 200 || iE == 201 || iE == 202 || iE == 203) {
                        try {
                            jSONObject = new JSONObject(pm4VarF.c());
                        } catch (Exception unused) {
                        }
                    } else {
                        StringBuilder sbM = js1.m(iE, "Settings request failed; (status: ", ") from ");
                        sbM.append(ra2Var.b);
                        Log.e("FirebaseCrashlytics", sbM.toString(), null);
                    }
                    break;
                } catch (IOException e2) {
                    Log.e("FirebaseCrashlytics", "Settings request failed.", e2);
                }
                return jSONObject;
            case 5:
                return b.a((File) obj);
            case 6:
                return d.b((k) obj);
            default:
                return q.c((w5) obj);
        }
    }
}
