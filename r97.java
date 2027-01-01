package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.google.ads.interactivemedia.v3.api.AdsManager;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.database.PlayStatisticsWatchRecordRepository;
import com.newleaf.app.android.victor.database.PushConfigRepository;
import com.newleaf.app.android.victor.notice.c;
import com.newleaf.app.android.victor.player.ad.view.PlayerRecommendVideoCardView;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.upload.b;
import com.newleaf.app.android.victor.util.g;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class r97 implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ r97(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AdsManager adsManager;
        switch (this.a) {
            case 0:
                return Unit.a;
            case 1:
                return Unit.a;
            case 2:
                return Unit.a;
            case 3:
                rea.g(R.string.network_exception_des);
                return Unit.a;
            case 4:
                rea.g(R.string.network_exception_des);
                return Unit.a;
            case 5:
                return new Handler(Looper.getMainLooper());
            case 6:
                return Unit.a;
            case 7:
                g gVar = g.a;
                return g.F();
            case 8:
                return xxa.a.A();
            case 9:
                return Long.valueOf(SystemClock.elapsedRealtime());
            case 10:
                return PlayStatisticsWatchRecordRepository.instance_delegate$lambda$0();
            case 11:
                int i2 = PlayerContainerView2.m0;
                return new c(2);
            case 12:
                int i3 = PlayerContainerView2.m0;
                return new com.newleaf.app.android.victor.hall.foryou.manage.c("player");
            case 13:
                int i4 = PlayerContainerView2.m0;
                rv.C("PlayCommon", "start IMA Pre Roll");
                Lazy lazy = wo4.r;
                wo4 wo4VarH0 = te6.h0();
                to4 to4Var = wo4VarH0.j;
                if (to4Var != null && (adsManager = to4Var.f4217h) != null) {
                    adsManager.start();
                }
                wo4VarH0.a = false;
                return Unit.a;
            case 14:
                int i5 = PlayerContainerView2.m0;
                return Unit.a;
            case 15:
                int i6 = PlayerContainerView2.m0;
                return Unit.a;
            case 16:
                int i7 = PlayerContainerView2.m0;
                return Unit.a;
            case 17:
                int i8 = PlayerRecommendVideoCardView.A;
                return new ei1(Controller.RECOMMEND_CARD);
            case 18:
                return Unit.a;
            case 19:
                mr6 mr6Var = h.h2;
                return (n3b) fy8.j.e().create(n3b.class);
            case 20:
                mr6 mr6Var2 = h.h2;
                return new c(2);
            case 21:
                mr6 mr6Var3 = h.h2;
                return new mr6();
            case 22:
                mr6 mr6Var4 = h.h2;
                return new mr6();
            case 23:
                return new Pair(Integer.valueOf(z69.a(343.0f)), Integer.valueOf(z69.a(98.0f)));
            case 24:
                return Integer.valueOf(z69.a(5.0f));
            case 25:
                return Integer.valueOf(z69.a(12.0f));
            case 26:
                return new Pair(Integer.valueOf(z69.a(72.0f)), Integer.valueOf(z69.a(96.0f)));
            case 27:
                return Integer.valueOf(z69.c ? 4 : 3);
            case 28:
                return new b();
            default:
                return PushConfigRepository.dateFormatUS_delegate$lambda$0();
        }
    }
}
