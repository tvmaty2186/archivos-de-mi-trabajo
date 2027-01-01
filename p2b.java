package defpackage;

import android.content.Intent;
import android.os.Bundle;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.VictorApplication;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2;
import com.newleaf.app.android.victor.webReward.PrimaryTabParams;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import io.ktor.websocket.Frame;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class p2b implements Function1 {
    public final /* synthetic */ int a;

    public /* synthetic */ p2b(du4 du4Var) {
        this.a = 24;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                bx bxVar = (bx) obj;
                AtomicBoolean atomicBoolean = VictorApplication.b;
                bxVar.getClass();
                bxVar.a = x3a.n;
                bxVar.b = p00.j;
                return Unit.a;
            case 1:
                return VictorRoomDao_Impl.lambda$countForyou$54((g29) obj);
            case 2:
                return VictorRoomDao_Impl.lambda$deleteAllSearchHistory$96((g29) obj);
            case 3:
                return VictorRoomDao_Impl.lambda$getMapleAds$62((g29) obj);
            case 4:
                return VictorRoomDao_Impl.lambda$countSearchHistory$75((g29) obj);
            case 5:
                return VictorRoomDao_Impl.lambda$getAllInteractWatch$45((g29) obj);
            case 6:
                return VictorRoomDao_Impl.lambda$getAllBookWatch$42((g29) obj);
            case 7:
                return VictorRoomDao_Impl.lambda$getSearchHistory$73((g29) obj);
            case 8:
                return VictorRoomDao_Impl.lambda$deleteAllPushConfigs$93((g29) obj);
            case 9:
                return VictorRoomDao_Impl.lambda$getHighLevelReports$77((g29) obj);
            case 10:
                return VictorRoomDao_Impl.lambda$getHighLevelPerformance$79((g29) obj);
            case 11:
                return VictorRoomDao_Impl.lambda$getOldestSearchHistory$74((g29) obj);
            case 12:
                return VictorRoomDao_Impl.lambda$deleteAllPushIndexes$94((g29) obj);
            case 13:
                return VictorRoomDao_Impl.lambda$getOldestForyou$55((g29) obj);
            case 14:
                u23 u23Var = (u23) obj;
                u23Var.getClass();
                u23Var.a(ji1.g(R.color.color_white50));
                return Unit.a;
            case 15:
                u23 u23Var2 = (u23) obj;
                u23Var2.getClass();
                u23Var2.a(ji1.g(R.color.color_ffffff_alpha_50));
                return Unit.a;
            case 16:
                Intent intent = (Intent) obj;
                intent.getClass();
                intent.addFlags(131072);
                return Unit.a;
            case 17:
                Intent intent2 = (Intent) obj;
                int i2 = VipMainActivityV2.W;
                intent2.getClass();
                intent2.addFlags(131072);
                return Unit.a;
            case 18:
                ((SubscriptionCouponInfo) obj).getClass();
                return Unit.a;
            case 19:
                return Unit.a;
            case 20:
                ((BaseResp) obj).getClass();
                return Unit.a;
            case 21:
                Regex regex = WebFragment2.M;
                rea.j(((ErrException) obj).getMsg());
                return Unit.a;
            case 22:
                Bundle bundle = (Bundle) obj;
                Regex regex2 = WebFragment2.M;
                bundle.getClass();
                bundle.putString("home_primary_route_message_id", String.valueOf(System.currentTimeMillis()));
                bundle.putParcelable("PrimaryTabParams", new PrimaryTabParams("home", 0, null, null, 14, null));
                return Unit.a;
            case 23:
                Bundle bundle2 = (Bundle) obj;
                Regex regex3 = WebFragment2.M;
                bundle2.getClass();
                bundle2.putString("home_primary_route_message_id", String.valueOf(System.currentTimeMillis()));
                bundle2.putParcelable("PrimaryTabParams", new PrimaryTabParams("forYou", 0, null, null, 14, null));
                return Unit.a;
            case 24:
                Regex regex4 = WebFragment2.M;
                return Unit.a;
            case 25:
                LiveEventBus.get(EventBusConfigKt.EVENT_AIS_ACTIVATE_SUCCESS).post(Boolean.FALSE);
                return Unit.a;
            default:
                ((Frame) obj).getClass();
                return Boolean.TRUE;
        }
    }

    public /* synthetic */ p2b(int i2) {
        this.a = i2;
    }
}
