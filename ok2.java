package defpackage;

import com.newleaf.app.android.victor.common.b;
import com.newleaf.app.android.victor.hall.TabType;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ok2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ b b;

    public /* synthetic */ ok2(b bVar, int i2) {
        this.a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        b bVar = this.b;
        switch (i2) {
            case 0:
                if (bVar.a != TabType.HOME) {
                    return null;
                }
                return new CopyOnWriteArrayList();
            case 1:
                if (bVar.a != TabType.HOME) {
                    return null;
                }
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new bza("dialog-manager-report", 10));
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                return threadPoolExecutor;
            default:
                bVar.j = true;
                bVar.s();
                return Unit.a;
        }
    }
}
