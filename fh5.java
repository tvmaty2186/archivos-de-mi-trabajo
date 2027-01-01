package defpackage;

import android.content.Context;
import java.io.File;
import kotlin.Result;
import kotlin.Unit;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class fh5 {
    public final Context a;

    public fh5(Context context) {
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.a = applicationContext;
    }

    public final void a(en4 en4Var) {
        long j = en4Var.a;
        try {
            px8 px8Var = Result.Companion;
            File file = new File(this.a.getFilesDir(), "bm/quality/startup");
            file.mkdirs();
            if (file.exists()) {
                File file2 = new File(file, j + ".trace.json");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("startInitTime", j);
                jSONObject.put("initDuration", en4Var.b);
                jSONObject.put("finished", en4Var.c);
                String string = jSONObject.toString();
                string.getClass();
                tm3.g(file2, string, Charsets.UTF_8);
            }
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }
}
