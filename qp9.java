package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import android.view.View;
import androidx.sqlite.driver.a;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.io.File;
import java.io.IOException;
import kotlin.Result;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class qp9 implements h29, x2a, OnCompleteListener {
    public Object a;

    public qp9(Context context) {
        boolean zIsEmpty;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.a = sharedPreferences;
        File file = new File(pq1.getNoBackupFilesDir(context), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile()) {
                synchronized (this) {
                    zIsEmpty = sharedPreferences.getAll().isEmpty();
                }
                if (zIsEmpty) {
                    return;
                }
                Log.i("FirebaseMessaging", "App restored, clearing state");
                synchronized (this) {
                    sharedPreferences.edit().clear().commit();
                }
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                e.getMessage();
            }
        }
    }

    @Override // defpackage.x2a
    public String d() {
        return ((a3a) this.a).b;
    }

    @Override // defpackage.h29
    public boolean e() {
        return true;
    }

    @Override // defpackage.x2a
    public void h(w2a w2aVar) {
        a3a a3aVar = (a3a) this.a;
        int length = a3aVar.d.length;
        for (int i2 = 1; i2 < length; i2++) {
            int i3 = a3aVar.d[i2];
            if (i3 == 1) {
                w2aVar.e(i2, a3aVar.e[i2]);
            } else if (i3 == 2) {
                w2aVar.V(i2, a3aVar.f[i2]);
            } else if (i3 == 3) {
                String str = a3aVar.g[i2];
                str.getClass();
                w2aVar.t(i2, str);
            } else if (i3 == 4) {
                byte[] bArr = a3aVar.f24h[i2];
                bArr.getClass();
                w2aVar.f(i2, bArr);
            } else if (i3 == 5) {
                w2aVar.g(i2);
            }
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        zz0 zz0Var = (zz0) this.a;
        Exception exception = task.getException();
        if (exception != null) {
            px8 px8Var = Result.Companion;
            zz0Var.resumeWith(Result.m806constructorimpl(new Result.Failure(exception)));
        } else if (task.isCanceled()) {
            zz0Var.a(null);
        } else {
            px8 px8Var2 = Result.Companion;
            zz0Var.resumeWith(Result.m806constructorimpl(task.getResult()));
        }
    }

    @Override // defpackage.h29
    public g29 open(String str) {
        str.getClass();
        v2a v2aVar = (v2a) this.a;
        String databaseName = v2aVar.getDatabaseName();
        if (databaseName == null) {
            if (!str.equals(":memory:")) {
                gha.i(yz0.h("This driver is configured to open an in-memory database but a file-based named '", str, "' was requested."));
                return null;
            }
        } else if (!databaseName.equals(str) && !StringsKt.n0('/', databaseName, databaseName).equals(StringsKt.n0('/', str, str))) {
            throw new IllegalArgumentException(("This driver is configured to open a database named '" + v2aVar.getDatabaseName() + "' but '" + str + "' was requested.").toString());
        }
        return new a(v2aVar.getWritableDatabase());
    }

    public qp9(v2a v2aVar) {
        v2aVar.getClass();
        this.a = v2aVar;
    }

    public qp9(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            pp9 pp9Var = new pp9(view, 29);
            pp9Var.f3899h = view;
            this.a = pp9Var;
            return;
        }
        this.a = new aa4(view, 29);
    }

    public /* synthetic */ qp9(Object obj) {
        this.a = obj;
    }
}
