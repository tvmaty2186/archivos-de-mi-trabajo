package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.view.View;
import androidx.activity.result.ActivityResult;
import com.aliyun.sls.android.core.sender.SdkSender;
import com.aliyun.sls.android.producer.LogProducerCallback;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.views.safeareaview.ReactSafeAreaView;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.material.search.SearchBar;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.SplashFragment;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.discover.dialog.SameCastDialog;
import com.newleaf.app.android.victor.hall.discover.dialog.SameTagDialog;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.g;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.h;
import com.newleaf.app.android.victor.hall.seeall.SeeAllActivity;
import com.newleaf.app.android.victor.hall.series.SeriesBookFragment;
import com.newleaf.app.android.victor.hall.series.c;
import com.newleaf.app.android.victor.hall.series.second.SeriesSecondActivity;
import com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListFragment;
import com.newleaf.app.android.victor.hall.serieslist.b;
import com.newleaf.app.android.victor.login.rstvauth.RstvAuthActivity;
import com.newleaf.app.android.victor.profile.myprops.history.PropsHistoryActivity;
import com.newleaf.app.android.victor.profile.myprops.history.a;
import com.newleaf.app.android.victor.profile.record.RecordListActivity;
import com.newleaf.app.android.victor.profile.setting.v2.SettingActivityV2;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesBookFragment;
import com.newleaf.app.android.victor.search.SearchActivity;
import com.newleaf.app.android.victor.search.SearchViewModel;
import com.tapjoy.TJTaskHandler;
import com.tapjoy.TapjoyConnectCore;
import io.bidmachine.protobuf.sdk.LifecycleMetric;
import io.bidmachine.protobuf.sdk.MetricRequirement;
import io.bidmachine.protobuf.sdk.OverlapMetric;
import io.bidmachine.protobuf.sdk.VisibilityMetric;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class da8 implements ne7, kq5, ud7, OnUserEarnedRewardListener, LogProducerCallback, d4, rs8, y9, xo1, TJTaskHandler, z3a, mc3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ da8(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.mc3
    public nc3 a(RealCall realCall) {
        return Util.asFactory$lambda$8((nc3) this.b, realCall);
    }

    @Override // defpackage.xo1
    public void accept(Object obj) {
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 24:
                r1a r1aVar = (r1a) obj2;
                gx1 gx1Var = (gx1) obj;
                q1a q1aVar = new q1a(gx1Var.b, q57.f(gx1Var.c, gx1Var.a));
                r1aVar.c.add(q1aVar);
                long j = r1aVar.j;
                if (j == C.TIME_UNSET || gx1Var.b >= j) {
                    r1aVar.a(q1aVar);
                }
                break;
            default:
                ((ev4) obj2).d((gx1) obj);
                break;
        }
    }

    @Override // defpackage.rs8
    public void c(long j, gl7 gl7Var) {
        d94.i(j, gl7Var, (cha[]) ((rl7) this.b).c);
    }

    @Override // defpackage.z3a
    public Object execute() {
        m29 m29Var = ((lwa) this.b).f3603i;
        SQLiteDatabase sQLiteDatabaseD = m29Var.d();
        sQLiteDatabaseD.beginTransaction();
        try {
            sQLiteDatabaseD.compileStatement("DELETE FROM log_event_dropped").execute();
            sQLiteDatabaseD.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + m29Var.b.getTime()).execute();
            sQLiteDatabaseD.setTransactionSuccessful();
            return null;
        } finally {
            sQLiteDatabaseD.endTransaction();
        }
    }

    @Override // defpackage.kq5
    public Object get() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 2:
                return "Unsupported Metric - " + ((MetricRequirement) obj).getMetricCase().name() + ", it must be GeometryMetric or VisibilityMetric or LifecycleMetric or OverlapMetric";
            case 3:
                return "Unsupported VisibilityScope - " + ((VisibilityMetric.VisibilityScope) obj).name();
            case 4:
                return "Unsupported OverlapScope - " + ((OverlapMetric.OverlapScope) obj).name();
            default:
                return "Unsupported LifecycleState - " + ((LifecycleMetric.LifecycleState) obj).name();
        }
    }

    @Override // defpackage.ne7
    public void o(fr8 fr8Var) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 1:
                int i3 = PropsHistoryActivity.F;
                ((a) ((PropsHistoryActivity) obj).D()).j(false);
                break;
            case 7:
                int i4 = RecordListActivity.F;
                ((com.newleaf.app.android.victor.profile.record.a) ((RecordListActivity) obj).D()).j(false);
                break;
            case 11:
                ((g) ((SameCastDialog) obj).p()).j(false);
                break;
            case 12:
                ((h) ((SameTagDialog) obj).p()).j(false);
                break;
            case 14:
                SearchActivity searchActivity = (SearchActivity) obj;
                int i5 = SearchActivity.J;
                ((SearchViewModel) searchActivity.D()).o(((SearchViewModel) searchActivity.D()).n, false, ((SearchViewModel) searchActivity.D()).l.getValue() == SearchViewModel.PageType.HISTORY_SEARCH);
                break;
            case 16:
                int i6 = SeeAllActivity.M;
                ((com.newleaf.app.android.victor.hall.seeall.a) ((SeeAllActivity) obj).D()).j(false);
                break;
            case 18:
                ((c) ((SeriesBookFragment) obj).l()).k(false);
                break;
            case 19:
                int i7 = SeriesSecondActivity.G;
                com.newleaf.app.android.victor.hall.series.second.c cVar = (com.newleaf.app.android.victor.hall.series.second.c) ((SeriesSecondActivity) obj).D();
                if (!cVar.v) {
                    if (!cVar.o) {
                        cVar.f2073i.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                    } else {
                        com.newleaf.app.android.victor.hall.series.second.c.k(cVar, 2);
                    }
                    break;
                }
                break;
            case 20:
                b bVar = (b) ((SeriesSecondaryListFragment) obj).l();
                if (!bVar.p) {
                    if (!bVar.j) {
                        bVar.f2076i.setValue(UIStatus.STATE_CLOSE_LOADMORE);
                    } else {
                        bVar.j(false);
                    }
                    break;
                }
                break;
            default:
                ((com.newleaf.app.android.victor.profile.ugcPlayList.select.b) ((UgcSelectSeriesBookFragment) obj).l()).k(false);
                break;
        }
    }

    @Override // defpackage.y9
    public void onActivityResult(Object obj) {
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 21:
                SettingActivityV2 settingActivityV2 = (SettingActivityV2) obj2;
                ActivityResult activityResult = (ActivityResult) obj;
                int i3 = SettingActivityV2.J;
                activityResult.getClass();
                if (activityResult.getResultCode() == -1) {
                    settingActivityV2.finish();
                    return;
                }
                return;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                rr9 rr9Var = ((SplashFragment) obj2).b;
                if (zBooleanValue) {
                    if (rr9Var != null) {
                        rr9Var.invoke(Boolean.TRUE);
                    }
                    SplashFragment.l("allow_click");
                    return;
                }
                if (rr9Var != null) {
                    rr9Var.invoke(Boolean.FALSE);
                }
                g58 g58Var = com.newleaf.app.android.victor.util.g.b;
                if (g58Var == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                g58Var.g("denied_push_permission_splash", true);
                SplashFragment.l("deny_click");
                return;
        }
    }

    @Override // com.aliyun.sls.android.producer.LogProducerCallback
    public void onCall(int i2, String str, String str2, int i3, int i4) {
        ((SdkSender) this.b).lambda$initLogProducer$0(i2, str, str2, i3, i4);
    }

    @Override // com.tapjoy.TJTaskHandler
    public void onComplete(Object obj) {
        ((TapjoyConnectCore) this.b).a((String) obj);
    }

    @Override // defpackage.d4
    public void onTouchExplorationStateChanged(boolean z) {
        SearchBar searchBar = (SearchBar) this.b;
        int i2 = SearchBar.m0;
        searchBar.setFocusableInTouchMode(z);
    }

    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
    public void onUserEarnedReward(RewardItem rewardItem) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 8:
                my8 my8Var = (my8) obj;
                rewardItem.getClass();
                my8.c(my8Var, "ad_reward", null, null, 14);
                rv.r(my8Var.a, "RewardAdLoader: " + my8.a(my8Var.g) + "User earned the reward.   adUnitId=" + my8Var.b);
                uc ucVar = my8Var.k;
                if (ucVar != null) {
                    ucVar.onUserEarnedReward(rewardItem);
                }
                break;
            case 9:
                ny8 ny8Var = (ny8) obj;
                rewardItem.getClass();
                ny8.e(ny8Var, "ad_reward", null, null, null, 14);
                rv.r(ny8Var.e, "RewardAdLoader: " + ny8.a(ny8Var.f) + "User earned the reward.   adUnitId=" + ny8Var.l);
                uc ucVar2 = ny8Var.f3768h;
                if (ucVar2 != null) {
                    ucVar2.onUserEarnedReward(rewardItem);
                }
                break;
            default:
                rs9 rs9Var = (rs9) obj;
                rewardItem.getClass();
                rs9.d(rs9Var, "ad_reward", null, null, null, 14);
                rs9Var.c(rs9.a(rs9Var.c) + "User earned the reward.   adUnitId=" + rs9Var.f4073h);
                uc ucVar3 = rs9Var.q;
                if (ucVar3 != null) {
                    ucVar3.onUserEarnedReward(rewardItem);
                }
                break;
        }
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 6:
                ReactSafeAreaView reactSafeAreaView = (ReactSafeAreaView) obj;
                int i3 = ReactSafeAreaView.c;
                view.getClass();
                wy4 wy4VarF = ktbVar.a.f(135);
                wy4VarF.getClass();
                pv9 pv9Var = reactSafeAreaView.b;
                if (pv9Var != null) {
                    WritableNativeMap writableNativeMap = new WritableNativeMap();
                    writableNativeMap.putDouble(TtmlNode.LEFT, jr0.S(wy4VarF.a));
                    writableNativeMap.putDouble("top", jr0.S(wy4VarF.b));
                    writableNativeMap.putDouble("bottom", jr0.S(wy4VarF.d));
                    writableNativeMap.putDouble(TtmlNode.RIGHT, jr0.S(wy4VarF.c));
                    pv9Var.updateState(writableNativeMap);
                } else {
                    qba qbaVar = reactSafeAreaView.a;
                    qbaVar.runOnNativeModulesQueueThread(new gk8(reactSafeAreaView, wy4VarF, qbaVar));
                }
                return ktb.b;
            default:
                int i4 = RstvAuthActivity.I;
                view.getClass();
                wy4 wy4VarF2 = ktbVar.a.f(7);
                wy4VarF2.getClass();
                view.setPadding(wy4VarF2.a, wy4VarF2.b, wy4VarF2.c, 0);
                ((jm2) ((RstvAuthActivity) obj).C()).G.setPadding(0, 0, 0, wy4VarF2.d);
                return ktbVar;
        }
    }
}
