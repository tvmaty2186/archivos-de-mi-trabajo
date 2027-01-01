package defpackage;

import android.os.Handler;
import com.crazymaple.common.base.AppConfig;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.common.h;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.deeplink.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class y42 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ b b;

    public /* synthetic */ y42(b bVar, int i2) {
        this.a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        b bVar = this.b;
        switch (i2) {
            case 0:
                s42 s42Var = (s42) obj;
                s42Var.getClass();
                bVar.j = s42Var;
                h hVar = h.a;
                h.c();
                Handler mainHandler = AppConfig.INSTANCE.getMainHandler();
                if (mainHandler != null) {
                    mainHandler.post(new z42(bVar, 1));
                }
                break;
            case 1:
                Throwable th = (Throwable) obj;
                th.getClass();
                bVar.E = false;
                rv.C(bVar.a, "--jumpActionV2 getSimpleBookInfo error=" + th);
                bVar.e(22);
                break;
            default:
                LiveEventBus.get(EventBusConfigKt.RESUME_PAUSE_PLAY).post(Integer.valueOf(((Boolean) obj).booleanValue() ? 3 : 2));
                bVar.F = null;
                break;
        }
        return Unit.a;
    }
}
