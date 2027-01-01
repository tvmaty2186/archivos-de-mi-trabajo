package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.crazymaple.apm.crash.internal.engine.AnrPlugin;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.RewardGuideView;
import com.newleaf.app.android.victor.hall.category.CategoryFilterView;
import com.newleaf.app.android.victor.hall.category.CategoryFilterViewV2;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewPlayerPanelView;
import com.newleaf.app.android.victor.library.widget.MyListEditView;
import com.newleaf.app.android.victor.library.widget.NewMyListEditView;
import com.newleaf.app.android.victor.player.ad.view.CommonVideoCardView;
import com.newleaf.app.android.victor.player.ad.view.PlayerRecommendVideoCardView;
import com.newleaf.app.android.victor.player.newunlock.NewPlayerPanelView;
import com.newleaf.app.android.victor.player.realPlayer.Controller;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import com.newleaf.app.android.victor.view.ActorOverlapView;
import com.newleaf.app.android.victor.view.HorizontalScrollTabView;
import com.unity3d.services.core.di.UnityAdsModule;
import io.adjoe.core.net.cg;
import io.adjoe.sdk.internal.o;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ib implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;

    public /* synthetic */ ib(Context context, int i2) {
        this.a = i2;
        this.b = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Exception {
        int i2 = this.a;
        Context context = this.b;
        switch (i2) {
            case 0:
                int i3 = ActorOverlapView.f2331h;
                return new LinearLayoutManager(context, 0, false);
            case 1:
                return AnrPlugin._init_$lambda$1(context);
            case 2:
                int i4 = CategoryFilterView.f1997h;
                return new RecyclerView(context);
            case 3:
                int i5 = CategoryFilterViewV2.f1998h;
                return new RecyclerView(context);
            case 4:
                int i6 = CommonVideoCardView.v;
                return new xw5(context);
            case 5:
                int i7 = HorizontalScrollTabView.j;
                return new LinearLayoutManager(context, 0, false);
            case 6:
                int i8 = InteractNewPlayerPanelView.k;
                return new xc(context instanceof AppCompatActivity ? (AppCompatActivity) context : null);
            case 7:
                int i9 = MyListEditView.z;
                return new ht6(context);
            case 8:
                try {
                    t07.f4161i = t07.a(context);
                    ConnectivityManager connectivityManagerB = t07.b(context);
                    t07.i(connectivityManagerB);
                    t07.m = SystemClock.elapsedRealtime();
                    t07.f(context, true);
                    n07 n07VarE = t07.e(connectivityManagerB, false);
                    if (n07VarE != null) {
                        return n07VarE;
                    }
                    throw new IllegalArgumentException("Required value was null.");
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    Log.e("NetworkStateManager", "初始化网络状态失败: " + e2);
                    throw e2;
                }
            case 9:
                n07 n07VarE2 = t07.e(t07.b(context), false);
                if (n07VarE2 != null) {
                    return n07VarE2;
                }
                zg0.p("Required value was null.");
                return null;
            case 10:
                NetworkInfo networkInfo = t07.b(context).getNetworkInfo(17);
                return Boolean.valueOf(networkInfo != null && networkInfo.isConnected());
            case 11:
                int i10 = NewMyListEditView.y;
                return new a37(context);
            case 12:
                int i11 = NewPlayerPanelView.z;
                return new xc(context instanceof AppCompatActivity ? (AppCompatActivity) context : null);
            case 13:
                int i12 = PlayerRecommendVideoCardView.A;
                wi wiVar = new wi(context);
                wiVar.c(Controller.RECOMMEND_CARD);
                return wiVar;
            case 14:
                int i13 = RewardGuideView.s;
                return pq1.getDrawable(context, R.drawable.shape_home_tab_red_point);
            case 15:
                int i14 = RewardGuideView.s;
                return Integer.valueOf(pq1.getColor(context, R.color.color_black70));
            case 16:
                return new xw5(context);
            case 17:
                return UnityAdsModule.glInfoDataStore$lambda$2(context);
            case 18:
                return UnityAdsModule.webViewConfigurationDataStore$lambda$3(context);
            case 19:
                int i15 = UnlockControlHelpView.q;
                return new xw5(context);
            case 20:
                int i16 = UnlockControlHelpView.q;
                return new xw5(context);
            case 21:
                return new xw5(context);
            case 22:
                cg.b(context);
                return null;
            default:
                o.u(context);
                return null;
        }
    }
}
