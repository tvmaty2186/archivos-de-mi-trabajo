package defpackage;

import com.crazymaple.apm.ApmEnvironment;
import com.facebook.react.common.mapbuffer.MapBuffer$DataType;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.e;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.database.PlayStatisticsWatchRecordRepository;
import com.newleaf.app.android.victor.dialog.bean.PopData;
import com.newleaf.app.android.victor.hall.plantgrass.PlantGrassSeriesDetailActivity;
import com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.notification.CachePushIndexItem;
import com.newleaf.app.android.victor.notification.PushItemBean;
import com.newleaf.app.android.victor.player.dialog.PlayerMultipleControlView2;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.profile.preference.PreferencesActivity;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class gd7 implements Function1 {
    public final /* synthetic */ int a;

    public /* synthetic */ gd7(PlayerContainerFragment playerContainerFragment) {
        this.a = 9;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2 = null;
        switch (this.a) {
            case 0:
                e6 e6Var = (e6) obj;
                e6Var.getClass();
                return new ml3(e6Var.a.c());
            case 1:
                e6 e6Var2 = (e6) obj;
                e6Var2.getClass();
                return new ml3(e6Var2.a.c());
            case 2:
                RuntimeException runtimeException = (RuntimeException) obj;
                runtimeException.getClass();
                rv.C("PipManager", "restore player from pip failed\n" + nd3.b(runtimeException));
                FirebaseCrashlytics firebaseCrashlyticsC = ap3.c();
                if (firebaseCrashlyticsC != null && oq7.o.compareAndSet(false, true)) {
                    firebaseCrashlyticsC.recordException(runtimeException);
                }
                return Unit.a;
            case 3:
                int i2 = PlantGrassSeriesDetailActivity.G;
                rea.g(R.string.series_offline_des);
                return Unit.a;
            case 4:
                u23 u23Var = (u23) obj;
                u23Var.getClass();
                u23Var.a(ji1.g(R.color.rs_texticon_default_primary));
                return Unit.a;
            case 5:
                u23 u23Var2 = (u23) obj;
                u23Var2.getClass();
                u23Var2.a(ji1.g(R.color.rs_texticon_default_tertiary));
                return Unit.a;
            case 6:
                ss7 ss7Var = (ss7) obj;
                ss7Var.getClass();
                return Boolean.valueOf(PlayStatisticsWatchRecordRepository.INSTANCE.getInstance().isCurrentTask(ss7Var.a, ss7Var.b));
            case 7:
                return PlayStatisticsWatchRecordRepository.recordId$lambda$1((String) obj);
            case 8:
                ((Integer) obj).intValue();
                return Unit.a;
            case 9:
                return Unit.a;
            case 10:
                int i3 = PlayerContainerView2.m0;
                rv.C("PlayCommon", "showHdExperienceLayout fail");
                return Unit.a;
            case 11:
                u23 u23Var3 = (u23) obj;
                int i4 = PlayerMultipleControlView2.g;
                u23Var3.getClass();
                u23Var3.a(ji1.g(R.color.color_white50));
                return Unit.a;
            case 12:
                ErrException errException = (ErrException) obj;
                mr6 mr6Var = h.h2;
                errException.getClass();
                rv.C("PlayDate", "[ForYou] recommendHall error " + errException);
                return Unit.a;
            case 13:
                mr6 mr6Var2 = h.h2;
                ((ErrException) obj).getClass();
                rv.C("PlayDate", "[StartPlay] request error");
                return Unit.a;
            case 14:
                rea.j(((ErrException) obj).getMsg());
                return Unit.a;
            case 15:
                PopData popData = (PopData) obj;
                ArrayList arrayList = e.c;
                int size = arrayList.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj3 = arrayList.get(i5);
                    i5++;
                    if (((PopData) obj3).getId() == popData.getId()) {
                        obj2 = obj3;
                        break;
                    }
                }
                return Boolean.valueOf(obj2 != null);
            case 16:
                PopData popData2 = (PopData) obj;
                ArrayList arrayList2 = e.c;
                int size2 = arrayList2.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj4 = arrayList2.get(i6);
                    i6++;
                    if (((PopData) obj4).getId() == popData2.getId()) {
                        obj2 = obj4;
                        break;
                    }
                }
                return Boolean.valueOf(obj2 != null);
            case 17:
                int i7 = PreferencesActivity.H;
                rea.g(R.string.preference_save_success_toast);
                return Unit.a;
            case 18:
                ErrException errException2 = (ErrException) obj;
                errException2.getClass();
                rv.B("updateMsgRedPoint(),exception: " + errException2);
                return Unit.a;
            case 19:
                ((ErrException) obj).getClass();
                return Unit.a;
            case 20:
                ErrException errException3 = (ErrException) obj;
                errException3.getClass();
                rv.B("resetFeedBackReplyCount(),exception: " + errException3);
                return Unit.a;
            case 21:
                tn4 tn4Var = (tn4) obj;
                tn4Var.getClass();
                tn4Var.v();
                return Unit.a;
            case 22:
                PushItemBean pushItemBean = (PushItemBean) obj;
                pushItemBean.getClass();
                return pushItemBean.getMessageId();
            case 23:
                PushItemBean pushItemBean2 = (PushItemBean) obj;
                pushItemBean2.getClass();
                return Boolean.valueOf(pushItemBean2.getType() != 20);
            case 24:
                PushItemBean pushItemBean3 = (PushItemBean) obj;
                pushItemBean3.getClass();
                return Boolean.valueOf(pushItemBean3.getType() != 20);
            case 25:
                CachePushIndexItem cachePushIndexItem = (CachePushIndexItem) obj;
                cachePushIndexItem.getClass();
                String id = cachePushIndexItem.getId();
                return id != null ? id : "";
            case 26:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return Boolean.valueOf(!((pd8) entry.getValue()).v);
            case 27:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                ((pd8) entry2.getValue()).v = true;
                pd8 pd8Var = (pd8) entry2.getValue();
                pd8Var.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("story_rank", pd8Var.a);
                linkedHashMap.put("story_id", pd8Var.b);
                linkedHashMap.put("cornermark_id", pd8Var.c);
                linkedHashMap.put("shelf_id", pd8Var.d);
                linkedHashMap.put("shelf_rank", pd8Var.e);
                linkedHashMap.put("hall_id", pd8Var.g);
                linkedHashMap.put("sub_page_id", pd8Var.f);
                linkedHashMap.put("son_tab_id", pd8Var.f3873h);
                linkedHashMap.put("ranking_tab_name", pd8Var.f3874i);
                linkedHashMap.put("ranking_tab_period", pd8Var.j);
                linkedHashMap.put("enter_type", pd8Var.k);
                Type type = rd8.a;
                Object objA = rd8.a(pd8Var.l);
                linkedHashMap.put("report_info", (objA == null && (objA = pd8Var.l) == null) ? "" : objA);
                linkedHashMap.put("story_value", pd8Var.m);
                linkedHashMap.put("pic_url", pd8Var.n);
                linkedHashMap.put(CampaignEx.JSON_KEY_GIF_URL, pd8Var.o);
                linkedHashMap.put("story_rank_order", pd8Var.p);
                linkedHashMap.put("tag_list", pd8Var.q);
                linkedHashMap.put("show_time", Long.valueOf(System.currentTimeMillis()));
                linkedHashMap.put("actor_id", pd8Var.r);
                linkedHashMap.put("actor_name", pd8Var.s);
                linkedHashMap.put("is_series", pd8Var.t);
                String str = pd8Var.u;
                if (str != null) {
                    linkedHashMap.put("watch_list_id", str);
                }
                return linkedHashMap;
            case 28:
                i56 i56Var = (i56) obj;
                MapBuffer$DataType[] mapBuffer$DataTypeArr = ReadableMapBuffer.d;
                i56Var.getClass();
                StringBuilder sb = new StringBuilder();
                sb.append(i56Var.getKey());
                sb.append('=');
                switch (vm8.$EnumSwitchMapping$0[i56Var.getType().ordinal()]) {
                    case 1:
                        sb.append(i56Var.a());
                        break;
                    case 2:
                        sb.append(i56Var.getIntValue());
                        break;
                    case 3:
                        sb.append(i56Var.getLongValue());
                        break;
                    case 4:
                        sb.append(i56Var.getDoubleValue());
                        break;
                    case 5:
                        sb.append('\"');
                        sb.append(i56Var.getStringValue());
                        sb.append('\"');
                        break;
                    case 6:
                        sb.append(i56Var.b().toString());
                        break;
                    default:
                        l2c.g();
                        return null;
                }
                return sb;
            default:
                tq tqVar = (tq) obj;
                tqVar.getClass();
                String str2 = AppConstants.APPID;
                str2.getClass();
                tqVar.a = str2;
                tqVar.d = "a38feff1a4d7423f";
                tqVar.f4226i = 0L;
                String str3 = AppConstants.CHANNEL_ID;
                str3.getClass();
                tqVar.b = str3;
                tqVar.e = AppConstants.ONLINE_CHANNEL;
                ApmEnvironment apmEnvironment = ApmEnvironment.PRODUCTION;
                apmEnvironment.getClass();
                tqVar.c = apmEnvironment;
                tqVar.f = new vc8(11);
                tqVar.g = new vc8(12);
                tqVar.f4225h = new rq(2);
                return Unit.a;
        }
    }

    public /* synthetic */ gd7(int i2) {
        this.a = i2;
    }
}
