package defpackage;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.database.PushConfigRepository;
import com.newleaf.app.android.victor.database.PushIndexRepository;
import com.newleaf.app.android.victor.database.SearchHistoryRepository;
import com.newleaf.app.android.victor.hall.seeall.SeeAllActivity;
import com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListActivity;
import com.newleaf.app.android.victor.notification.PushBooksDataType;
import com.newleaf.app.android.victor.report.kissreport.b;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.RightToLeftLineView;
import com.newleaf.app.android.victor.view.roundview.RoundConstraintLayout;
import com.tencent.mars.xlog.Log;
import defpackage.dd8;
import java.io.File;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.coroutines.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class vc8 implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ vc8(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String strI;
        switch (this.a) {
            case 0:
                return PushConfigRepository.dateFormatLocal_delegate$lambda$0();
            case 1:
                return new cd8().getType();
            case 2:
                PushIndexRepository.INSTANCE.deleteAll();
                PushConfigRepository.INSTANCE.deleteAll();
                dd8.a.clear();
                g gVar = g.a;
                g.a();
                CopyOnWriteArrayList copyOnWriteArrayList = dd8.a;
                ex0.c(dd8.c(PushBooksDataType.HOT));
                ex0.c(dd8.c(PushBooksDataType.NEW));
                return Unit.a;
            case 3:
                return Executors.newSingleThreadExecutor(new zo(8));
            case 4:
                return Executors.newSingleThreadExecutor(new bza("reelshort-push-", 4));
            case 5:
                j2a j2aVarB = rv.b();
                pa2 pa2Var = ow2.a;
                return abc.b(f.plus(j2aVarB, u82.b));
            case 6:
                return new BroadcastReceiver() { // from class: com.newleaf.app.android.victor.notification.PushWorkManage$broadcastReceiver$2$1
                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context, Intent intent) {
                        if (Intrinsics.b(intent != null ? intent.getAction() : null, "com.newleaf.app.android.victor.work_action")) {
                            b.b();
                        }
                        CopyOnWriteArrayList copyOnWriteArrayList2 = dd8.a;
                        dd8.a(context, intent);
                    }
                };
            case 7:
                return new g58("cms_react_mmkv", 0);
            case 8:
                return new rj8();
            case 9:
                bxb.c();
                return Unit.a;
            case 10:
                bxb.c();
                return Unit.a;
            case 11:
                if (StringsKt.V(com.newleaf.app.android.victor.manager.g.a)) {
                    Application application = AppConfig.INSTANCE.getApplication();
                    File externalCacheDir = application.getExternalCacheDir();
                    if (externalCacheDir == null) {
                        externalCacheDir = application.getCacheDir();
                    }
                    strI = do3.i(externalCacheDir.getAbsolutePath(), "/logger/log");
                    com.newleaf.app.android.victor.manager.g.a = strI;
                } else {
                    strI = com.newleaf.app.android.victor.manager.g.a;
                }
                return new File(strI);
            case 12:
                synchronized (com.newleaf.app.android.victor.manager.g.f) {
                    com.newleaf.app.android.victor.manager.g.b();
                    Log.appenderFlushSync(true);
                }
                return Unit.a;
            case 13:
                return new jt8();
            case 14:
                return (gi1) ji1.n(gi1.class);
            case 15:
                return b.a;
            case 16:
                g gVar2 = g.a;
                return Boolean.valueOf(g.R());
            case 17:
                return new com.newleaf.app.android.victor.webReward.b();
            case 18:
                File file = new File(AppConfig.INSTANCE.getApplication().getFilesDir(), "RewardWeb");
                file.mkdirs();
                return file;
            case 19:
                int i2 = RightToLeftLineView.d;
                Paint paint = new Paint(1);
                paint.setStyle(Paint.Style.FILL);
                return paint;
            case 20:
                int i3 = RoundConstraintLayout.t;
                return new m09();
            case 21:
                return Boolean.valueOf(xxa.a.V());
            case 22:
                return Integer.valueOf(z69.a(5.0f));
            case 23:
                return Boolean.valueOf(xxa.a.V());
            case 24:
                return SearchHistoryRepository.instance_delegate$lambda$0();
            case 25:
                int i4 = SeeAllActivity.M;
                return Boolean.valueOf(xxa.a.V());
            case 26:
                int i5 = SeeAllActivity.M;
                return Integer.valueOf(z69.a(12.0f));
            case 27:
                int i6 = SeeAllActivity.M;
                return Integer.valueOf(z69.a(18.0f));
            case 28:
                int i7 = SeriesSecondaryListActivity.F;
                return Boolean.valueOf(xxa.a.V());
            default:
                return Boolean.valueOf(xxa.a.V());
        }
    }
}
