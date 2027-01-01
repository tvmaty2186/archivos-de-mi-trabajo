package defpackage;

import android.content.Intent;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.b;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class y36 {
    public final MainActivity a;

    public y36(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0072  */
    public final Unit a() {
        int i2;
        MainActivity mainActivity = this.a;
        if (!mainActivity.isDestroyed()) {
            k.k.getClass();
            b.f();
            b.i();
            CopyOnWriteArrayList copyOnWriteArrayList = dd8.a;
            Intent intent = mainActivity.getIntent();
            dd8.b(intent != null ? intent.getExtras() : null);
            Intent intent2 = mainActivity.getIntent();
            com.newleaf.app.android.victor.fcm.b.d(intent2 != null ? intent2.getExtras() : null, true);
            com.newleaf.app.android.victor.deeplink.b bVar = com.newleaf.app.android.victor.deeplink.b.I;
            Intent intent3 = mainActivity.getIntent();
            bVar.b(intent3 != null ? intent3.getData() : null);
            l.G0(xxa.a, false, null, 7);
            rv.C("MainActivityTask", "firstDeeplinkInvoke");
            bVar.f(mainActivity);
            c cVar = lt8.a;
            if (!mainActivity.getIntent().getBooleanExtra("is_from_splash_activity", false)) {
                Intent intent4 = mainActivity.getIntent();
                intent4.getClass();
                i2 = MainActivity.D(intent4) ? 2 : 1;
            }
            cVar.a(mainActivity, i2);
        }
        return Unit.a;
    }
}
