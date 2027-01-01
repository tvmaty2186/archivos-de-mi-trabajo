package androidx.work.impl;

import android.content.Context;
import com.newleaf.app.android.victor.R;
import defpackage.b4a;
import defpackage.oub;
import defpackage.sha;
import defpackage.tm1;
import defpackage.vub;
import defpackage.w78;
import defpackage.zb9;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final a a(Context context, tm1 tm1Var) {
        context.getClass();
        vub vubVar = new vub(tm1Var.c);
        oub oubVar = WorkDatabase.Companion;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        zb9 zb9Var = vubVar.a;
        zb9Var.getClass();
        b4a b4aVar = tm1Var.d;
        boolean z = context.getResources().getBoolean(R.bool.workmanager_test_configuration);
        oubVar.getClass();
        WorkDatabase workDatabaseA = oub.a(applicationContext, zb9Var, b4aVar, z);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        sha shaVar = new sha(applicationContext2, vubVar);
        w78 w78Var = new w78(context.getApplicationContext(), tm1Var, vubVar, workDatabaseA);
        WorkManagerImplExtKt$WorkManagerImpl$1 workManagerImplExtKt$WorkManagerImpl$1 = WorkManagerImplExtKt$WorkManagerImpl$1.INSTANCE;
        workManagerImplExtKt$WorkManagerImpl$1.getClass();
        return new a(context.getApplicationContext(), tm1Var, vubVar, workDatabaseA, (List) workManagerImplExtKt$WorkManagerImpl$1.invoke((Object) context, (Object) tm1Var, (Object) vubVar, (Object) workDatabaseA, (Object) shaVar, (Object) w78Var), w78Var, shaVar);
    }
}
