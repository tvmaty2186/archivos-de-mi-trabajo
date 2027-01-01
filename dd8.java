package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import com.crazymaple.common.base.AppConfig;
import com.google.gson.Gson;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.config.ExtrasKt;
import com.newleaf.app.android.victor.database.PushConfigEntity;
import com.newleaf.app.android.victor.database.PushConfigRepository;
import com.newleaf.app.android.victor.database.PushIndexEntity;
import com.newleaf.app.android.victor.database.PushIndexRepository;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.notification.CachePushIndexClientData;
import com.newleaf.app.android.victor.notification.CachePushIndexItem;
import com.newleaf.app.android.victor.notification.PushBooksCache;
import com.newleaf.app.android.victor.notification.PushBooksDataType;
import com.newleaf.app.android.victor.notification.PushBooksItem;
import com.newleaf.app.android.victor.notification.PushBooksResult;
import com.newleaf.app.android.victor.notification.PushChannel;
import com.newleaf.app.android.victor.notification.PushItemBean;
import com.newleaf.app.android.victor.notification.PushManager$FROM;
import com.newleaf.app.android.victor.notification.PushManager$ReportType;
import com.newleaf.app.android.victor.notification.PushManager$STATUS;
import com.newleaf.app.android.victor.notification.PushResponses;
import com.newleaf.app.android.victor.report.entity.ReportParams;
import com.newleaf.app.android.victor.report.kissreport.b;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.util.g;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import retrofit2.Call;
import retrofit2.HttpException;
import retrofit2.Response;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class dd8 {
    public static long b;
    public static volatile long c;
    public static long d;
    public static volatile boolean e;
    public static final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public static final Lazy f = a.b(new vc8(1));

    /* JADX WARN: Code duplicated, block: B:41:0x00a4  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void a(Context context, Intent intent) {
        PushManager$FROM pushManager$FROM;
        if (intent == null || !k(context)) {
            return;
        }
        l lVar = xxa.a;
        if (lVar.t0()) {
            return;
        }
        if (Intrinsics.b(intent.getAction(), "android.intent.action.TIME_SET")) {
            g gVar = g.a;
            g.a();
        }
        if (SystemClock.elapsedRealtime() - c > 2000) {
            c = SystemClock.elapsedRealtime();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            long jLongValue = jElapsedRealtime - g58Var.d(0L, "push_request_time__" + lVar.A()).longValue();
            if (0 > jLongValue || jLongValue >= 3600001) {
                String action = intent.getAction();
                if (action == null) {
                    pushManager$FROM = PushManager$FROM.TIMER;
                } else {
                    int iHashCode = action.hashCode();
                    if (iHashCode != -1454123155) {
                        if (iHashCode != -50306570) {
                            if (iHashCode == 505380757 && action.equals("android.intent.action.TIME_SET")) {
                                pushManager$FROM = PushManager$FROM.MODIFY_SYSTEM_TIME;
                            } else {
                                pushManager$FROM = PushManager$FROM.TIMER;
                            }
                        } else if (action.equals("work_manager_action")) {
                            pushManager$FROM = PushManager$FROM.WORK_MANAGER;
                        } else {
                            pushManager$FROM = PushManager$FROM.TIMER;
                        }
                    } else if (action.equals("android.intent.action.SCREEN_ON")) {
                        pushManager$FROM = PushManager$FROM.SCREEN_ON;
                    } else {
                        pushManager$FROM = PushManager$FROM.TIMER;
                    }
                }
                pushManager$FROM.getClass();
                if (k(context)) {
                    id8.a(new qv7(11, context, pushManager$FROM));
                }
            }
            String action2 = intent.getAction();
            if (action2 != null) {
                int i2 = 10;
                switch (action2.hashCode()) {
                    case -1454123155:
                        if (action2.equals("android.intent.action.SCREEN_ON")) {
                            gd7 gd7Var = new gd7(23);
                            if (k(context)) {
                                id8.a(new qv7(i2, context, gd7Var));
                                return;
                            }
                            return;
                        }
                        return;
                    case -844436282:
                        if (!action2.equals("com.newleaf.app.android.victor.work_action")) {
                            return;
                        }
                        break;
                    case -50306570:
                        if (!action2.equals("work_manager_action")) {
                            return;
                        }
                        break;
                    case 505380757:
                        if (!action2.equals("android.intent.action.TIME_SET")) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
                gd7 gd7Var2 = new gd7(24);
                if (k(context)) {
                    id8.a(new qv7(i2, context, gd7Var2));
                }
            }
        }
    }

    public static void b(Bundle bundle) {
        if (bundle != null) {
            try {
                String string = bundle.getString("google.message_id");
                if (string == null) {
                    string = bundle.getString("message_id");
                }
                if (string != null && string.length() != 0) {
                    String string2 = bundle.getString("cms.v.local.fcm_local_push_notification_id");
                    if (string2 != null) {
                        string = string2;
                    }
                    y87.d(AppConfig.INSTANCE.getApplication()).c(string, 1001);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static String c(PushBooksDataType pushBooksDataType) {
        return AppConfig.INSTANCE.getApplication().getFilesDir().getPath() + "/" + xxa.a.A() + "/pushConfig/books_" + pushBooksDataType.getValue() + ".json";
    }

    public static void d(Context context, xc8 xc8Var, PushBooksDataType pushBooksDataType) {
        if (os6.a.h() || !k(context) || e) {
            return;
        }
        PushItemBean pushItemBeanB = xc8Var.b();
        e = true;
        id8.a(new pe(context, pushBooksDataType, pushItemBeanB, xc8Var, 17));
    }

    public static PushBooksCache e(PushBooksDataType pushBooksDataType) {
        try {
            String strH = ex0.h(c(pushBooksDataType));
            if (strH != null) {
                PushBooksCache pushBooksCache = (PushBooksCache) qc4.a.fromJson(strH, PushBooksCache.class);
                if (Intrinsics.b(pushBooksCache.getDate(), mq5.e0(System.currentTimeMillis()))) {
                    return pushBooksCache;
                }
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static List f(PushBooksDataType pushBooksDataType) throws IOException {
        int i2;
        BaseResp<PushBooksResult> baseRespBody;
        if (xxa.a.W()) {
            int i3 = bd8.$EnumSwitchMapping$0[pushBooksDataType.ordinal()];
            if (i3 == 1) {
                i2 = 112;
            } else {
                if (i3 != 2) {
                    l2c.g();
                    return null;
                }
                i2 = 111;
            }
            int maxCount = 0;
            for (xc8 xc8Var : a) {
                if (xc8Var.b().getType() == i2) {
                    maxCount = xc8Var.b().getMaxCount() + maxCount;
                }
            }
            if (maxCount < 1) {
                maxCount = 1;
            }
            if (maxCount > 10) {
                maxCount = 10;
            }
            Call<BaseResp<PushBooksResult>> callH0 = qp.c().h0(pushBooksDataType.getValue(), maxCount);
            if (callH0 != null) {
                Response<BaseResp<PushBooksResult>> responseExecute = callH0.execute();
                if (responseExecute.isSuccessful() && (baseRespBody = responseExecute.body()) != null && baseRespBody.isResponceOk()) {
                    int i4 = bd8.$EnumSwitchMapping$0[pushBooksDataType.ordinal()];
                    if (i4 == 1) {
                        PushBooksResult pushBooksResult = baseRespBody.data;
                        pushBooksResult.getClass();
                        return pushBooksResult.getNewRanking();
                    }
                    if (i4 != 2) {
                        l2c.g();
                        return null;
                    }
                    PushBooksResult pushBooksResult2 = baseRespBody.data;
                    pushBooksResult2.getClass();
                    return pushBooksResult2.getHotRanking();
                }
            }
        }
        return null;
    }

    public static void g(Context context, String str, List list) throws IOException {
        String json;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        PushIndexRepository pushIndexRepository = PushIndexRepository.INSTANCE;
        List list3 = list;
        ArrayList arrayList2 = new ArrayList(dd1.o(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            arrayList2.add(((CachePushIndexItem) it.next()).getId());
        }
        pushIndexRepository.checkRemoveConfig(arrayList2);
        Iterator it2 = list.iterator();
        while (true) {
            int i2 = 0;
            if (!it2.hasNext()) {
                break;
            }
            CachePushIndexItem cachePushIndexItem = (CachePushIndexItem) it2.next();
            String id = cachePushIndexItem.getId();
            if (id != null && id.length() != 0) {
                PushIndexRepository pushIndexRepository2 = PushIndexRepository.INSTANCE;
                String message_hash = cachePushIndexItem.getMessage_hash();
                if (message_hash == null) {
                    message_hash = "";
                }
                Pair<Boolean, PushIndexEntity> cachePushConfigAndDeleteExpireCache = pushIndexRepository2.getCachePushConfigAndDeleteExpireCache(id, message_hash);
                if (cachePushConfigAndDeleteExpireCache.getSecond() == null) {
                    arrayList.add(id);
                    PushIndexEntity pushIndexEntity = new PushIndexEntity();
                    String id2 = cachePushIndexItem.getId();
                    pushIndexEntity.pushId = id2 != null ? id2 : "";
                    pushIndexEntity.messageHash = cachePushIndexItem.getMessage_hash();
                    pushIndexEntity.userId = xxa.a.A();
                    pushIndexEntity.createTime = System.currentTimeMillis();
                    CachePushIndexClientData client_data = cachePushIndexItem.getClient_data();
                    pushIndexEntity.cacheExpireDays = client_data != null ? client_data.getCache_expire_days() : 0;
                    CachePushIndexClientData client_data2 = cachePushIndexItem.getClient_data();
                    pushIndexEntity.retryTimes = client_data2 != null ? client_data2.getRetry_times() : 0;
                    linkedHashMap.put(id, new wc8(pushIndexEntity));
                    pushIndexRepository2.insertOrReplace(pushIndexEntity);
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    PushIndexEntity second = cachePushConfigAndDeleteExpireCache.getSecond();
                    second.getClass();
                    PushIndexEntity pushIndexEntity2 = second;
                    List listH = h(pushIndexEntity2.content);
                    ArrayList arrayListR0 = listH != null ? CollectionsKt.r0(listH) : new ArrayList();
                    if (!arrayListR0.isEmpty()) {
                        int size = arrayListR0.size();
                        while (i2 < size) {
                            Object obj = arrayListR0.get(i2);
                            i2++;
                            PushItemBean pushItemBean = (PushItemBean) obj;
                            String bookId = pushItemBean.getBookId();
                            if (bookId != null && bookId.length() != 0) {
                                arrayList3.add(pushItemBean.getBookId());
                            }
                        }
                        if (cachePushConfigAndDeleteExpireCache.getFirst().booleanValue()) {
                            r(pushIndexEntity2, cachePushIndexItem);
                            String str2 = pushIndexEntity2.pushId;
                            str2.getClass();
                            arrayList.add(str2);
                            linkedHashMap.put(id, new wc8(pushIndexEntity2));
                        } else {
                            linkedHashMap.put(pushIndexEntity2.pushId, new wc8(arrayListR0, pushIndexEntity2));
                        }
                    } else if (pushIndexEntity2.curRetryCount <= pushIndexEntity2.retryTimes) {
                        r(pushIndexEntity2, cachePushIndexItem);
                        pushIndexEntity2.curRetryCount++;
                        String str3 = pushIndexEntity2.pushId;
                        str3.getClass();
                        arrayList.add(str3);
                        pushIndexRepository2.insertOrReplace(pushIndexEntity2);
                    }
                    if (!arrayList3.isEmpty()) {
                        linkedHashMap2.put(id, arrayList3);
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            ArrayList arrayList4 = new ArrayList();
            Iterator it3 = linkedHashMap.values().iterator();
            while (it3.hasNext()) {
                arrayList4.addAll(((wc8) it3.next()).b());
            }
            o(context, arrayList4);
            return;
        }
        Gson gson = qc4.a;
        String json2 = gson.toJson(arrayList);
        String json3 = gson.toJson(linkedHashMap2);
        List listSplit$default = null;
        try {
            n3b n3bVarC = qp.c();
            String strQ = ji1.q();
            strQ.getClass();
            json2.getClass();
            json3.getClass();
            Call<BaseResp<PushResponses>> callZ0 = n3bVarC.Z0(str, strQ, json2, json3);
            if (callZ0 == null) {
                return;
            }
            Response<BaseResp<PushResponses>> responseExecute = callZ0.execute();
            if (!responseExecute.isSuccessful()) {
                throw new HttpException(responseExecute);
            }
            BaseResp<PushResponses> baseRespBody = responseExecute.body();
            if (baseRespBody == null) {
                throw new Exception("body == null");
            }
            if (!baseRespBody.isSuccess()) {
                throw new Exception("isSuccess = false,code = " + baseRespBody.code + ", message = " + baseRespBody.msg);
            }
            PushResponses pushResponses = baseRespBody.data;
            List<PushItemBean> list4 = pushResponses != null ? pushResponses.getList() : null;
            List<PushItemBean> list5 = list4;
            if (list5 == null || list5.isEmpty()) {
                throw new Exception("isSuccess = true, but list is null or empty");
            }
            for (PushItemBean pushItemBean2 : list4) {
                wc8 wc8Var = (wc8) linkedHashMap.get(pushItemBean2.getId());
                if (wc8Var != null) {
                    wc8Var.b().add(pushItemBean2);
                }
            }
            if (linkedHashMap.isEmpty()) {
                return;
            }
            ArrayList arrayList5 = new ArrayList();
            for (wc8 wc8Var2 : linkedHashMap.values()) {
                String json4 = qc4.a.toJson(wc8Var2.b());
                arrayList5.addAll(wc8Var2.b());
                wc8Var2.a().content = rv.q(json4);
                PushIndexRepository.INSTANCE.insertOrReplace(wc8Var2.a());
            }
            o(context, arrayList5);
            try {
                String strH = ex0.h(i(PushManager$ReportType.REPORT));
                if (strH != null) {
                    listSplit$default = StringsKt__StringsKt.split$default(strH, new String[]{","}, false, 0, 6, null);
                }
            } catch (Exception unused) {
            }
            ArrayList arrayList6 = new ArrayList();
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                PushItemBean pushItemBean3 = (PushItemBean) obj2;
                if (listSplit$default != null) {
                    List list6 = listSplit$default;
                    if (!(list6 instanceof Collection) || !list6.isEmpty()) {
                        Iterator it4 = list6.iterator();
                        do {
                            if (it4.hasNext()) {
                            }
                        } while (!Intrinsics.b((String) it4.next(), pushItemBean3.getMessageId()));
                    }
                }
                arrayList6.add(obj2);
            }
            if (!arrayList6.isEmpty()) {
                ArrayList arrayList7 = new ArrayList(dd1.o(arrayList6, 10));
                int size3 = arrayList6.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj3 = arrayList6.get(i4);
                    i4++;
                    PushItemBean pushItemBean4 = (PushItemBean) obj3;
                    try {
                        json = qc4.a.toJson(pushItemBean4);
                    } catch (Exception unused2) {
                        json = "";
                    }
                    int i5 = AppConfig.INSTANCE.isKeyguardLocked() ? 1 : 2;
                    PushChannel.Companion.getClass();
                    String channelName = uc8.a(pushItemBean4).getChannelName();
                    c cVar = lt8.a;
                    String messageId = pushItemBean4.getMessageId();
                    String strValueOf = String.valueOf(pushItemBean4.getUiType());
                    cVar.getClass();
                    arrayList7.add(c.l("delivered", messageId, json, i5, strValueOf, channelName, 0, null));
                }
                c cVar2 = lt8.a;
                cVar2.getClass();
                if (!arrayList7.isEmpty()) {
                    ArrayList arrayList8 = new ArrayList(dd1.o(arrayList7, 10));
                    int size4 = arrayList7.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList7.get(i6);
                        i6++;
                        ReportParams reportParams = new ReportParams();
                        reportParams.level = 1;
                        reportParams.properties = cVar2.t1("m_custom_event", "custom_push_stat", (LinkedHashMap) obj4);
                        arrayList8.add(reportParams);
                    }
                    b bVar = (b) cVar2.j.getValue();
                    ReportParams[] reportParamsArr = (ReportParams[]) arrayList8.toArray(new ReportParams[0]);
                    ReportParams[] reportParamsArr2 = (ReportParams[]) Arrays.copyOf(reportParamsArr, reportParamsArr.length);
                    bVar.getClass();
                    b.f(reportParamsArr2);
                }
            }
            try {
                ex0.j(i(PushManager$ReportType.REPORT), CollectionsKt.U(arrayList5, ",", null, null, new gd7(22), 30));
            } catch (Exception unused3) {
            }
        } catch (Exception e2) {
            yz0.n(e2, "api/ms/v1/cache-push/content -> error = ", "PushManager");
        }
    }

    public static List h(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            String strX = rv.x(bArr);
            Gson gson = qc4.a;
            Object value = f.getValue();
            value.getClass();
            return (List) gson.fromJson(strX, (Type) value);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String i(PushManager$ReportType pushManager$ReportType) {
        return do3.k(AppConfig.INSTANCE.getApplication().getFilesDir().getPath(), "/", xxa.a.A(), "/pushConfig/", pushManager$ReportType.getCode());
    }

    public static void j(Context context) {
        context.getClass();
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager notificationManager = (NotificationManager) pq1.getSystemService(context, NotificationManager.class);
            if (notificationManager != null && notificationManager.getNotificationChannel("fcm_fallback_notification_channel") != null) {
                notificationManager.deleteNotificationChannel("fcm_fallback_notification_channel");
            }
            z87 z87Var = new z87(PushChannel.OTHER);
            tn4 tn4Var = tc8.a;
            tc8.a(context, z87Var.a());
            tc8.a(context, new z87(PushChannel.DEFAULT).a());
        }
    }

    public static boolean k(Context context) {
        if (context == null) {
            context = AppConfig.INSTANCE.getApplication();
        }
        return ji1.b(context);
    }

    public static void l(Context context, String str, PushChannel pushChannel, String str2, String str3, String str4, Integer num, Integer num2, String str5, Integer num3, Bundle bundle, Integer num4, Integer num5, String str6, Integer num6, int i2, Integer num7, Integer num8) {
        str.getClass();
        pushChannel.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        try {
            tc8.b(context == null ? AppConfig.INSTANCE.getApplication() : context, new z87(str, str2, str3, str4, str5, num != null ? num.intValue() : 1, pushChannel, num2 != null && num2.intValue() == 1, bundle, num3 != null && num3.intValue() == 1, num4 != null ? num4.intValue() : 0, num5 != null ? num5.intValue() : 1, str6, num6 != null ? num6.intValue() : 0, i2, num7.intValue(), num8.intValue() == 1));
        } catch (Exception e2) {
            rv.C("PushManager", String.valueOf(e2.getMessage()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    public static boolean m(Context context, xc8 xc8Var) {
        NotificationChannel notificationChannel;
        PushItemBean pushItemBeanB = xc8Var.b();
        AppConfig appConfig = AppConfig.INSTANCE;
        int i2 = appConfig.isKeyguardLocked() ? 1 : 2;
        ArrayList arrayList = new ArrayList();
        if (os6.a.h()) {
            arrayList.add("1");
        }
        if (!k(context)) {
            arrayList.add("2");
        }
        PushChannel.Companion.getClass();
        PushChannel pushChannelA = uc8.a(pushItemBeanB);
        String strI = do3.i(pushChannelA.getChannelName(), "_channel_id");
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 26) {
            notificationChannel = null;
        } else {
            if (com.newleaf.app.android.victor.fcm.b.c == null) {
                com.newleaf.app.android.victor.fcm.b.c = (NotificationManager) pq1.getSystemService(appConfig.getApplication(), NotificationManager.class);
            }
            NotificationManager notificationManager = com.newleaf.app.android.victor.fcm.b.c;
            if (notificationManager != null) {
                notificationChannel = notificationManager.getNotificationChannel(strI);
            } else {
                notificationChannel = null;
            }
        }
        if (i3 >= 26 && notificationChannel != null && notificationChannel.getImportance() == 0) {
            arrayList.add(ExtrasKt.KISS_TYPE_COMIC_STR);
        }
        String json = qc4.a.toJson(PushItemBean.copy$default(pushItemBeanB, null, null, null, 0, null, pushChannelA.getChannelName(), null, 0, null, null, 0, null, null, null, null, null, null, null, null, null, 0, 0, null, 0, 0, 0, null, null, null, null, null, null, null, null, 0, null, null, null, 0, 0, 0, null, null, null, null, null, 0, null, 0, 0, null, null, null, null, null, null, null, null, -33, 67108863, null));
        if (!arrayList.isEmpty()) {
            c.k(lt8.a, "hide", pushItemBeanB.getMessageId(), json, String.valueOf(pushItemBeanB.getUiType()), i2, pushChannelA.getChannelName(), CollectionsKt.U(arrayList, "-", null, null, null, 62), 0, 128);
            return false;
        }
        c.k(lt8.a, "show", pushItemBeanB.getMessageId(), json, String.valueOf(pushItemBeanB.getUiType()), i2, pushChannelA.getChannelName(), null, 0, 192);
        String messageId = pushItemBeanB.getMessageId();
        String strValueOf = String.valueOf(pushItemBeanB.getJumpType());
        String bookId = pushItemBeanB.getBookId();
        String strValueOf2 = String.valueOf(pushItemBeanB.getBookType());
        String chapterId = pushItemBeanB.getChapterId();
        String activityUrl = Intrinsics.b(String.valueOf(pushItemBeanB.getJumpType()), "9") ? pushItemBeanB.getActivityUrl() : pushItemBeanB.getUrl();
        String activityVersion = pushItemBeanB.getActivityVersion();
        String activityId = pushItemBeanB.getActivityId();
        Integer shelfId = pushItemBeanB.getShelfId();
        Integer rankingPeriod = pushItemBeanB.getRankingPeriod();
        String shelfName = pushItemBeanB.getShelfName();
        Integer ruleStyle = pushItemBeanB.getRuleStyle();
        Integer rankingRule = pushItemBeanB.getRankingRule();
        String bookShelfType = pushItemBeanB.getBookShelfType();
        Integer hallChannelId = pushItemBeanB.getHallChannelId();
        String reportInfo = pushItemBeanB.getReportInfo();
        Integer backPage = pushItemBeanB.getBackPage();
        String pushFlag = pushItemBeanB.getPushFlag();
        int backChannelId = pushItemBeanB.getBackChannelId();
        String hallChannelId2 = pushItemBeanB.getHallChannelId2();
        String backChannelId2 = pushItemBeanB.getBackChannelId2();
        String voteId = pushItemBeanB.getVoteId();
        String rankId = pushItemBeanB.getRankId();
        String playlistId = pushItemBeanB.getPlaylistId();
        messageId.getClass();
        strValueOf.getClass();
        Bundle bundleC = yz0.c("google.message_id", messageId, "jump_type", strValueOf);
        bundleC.putInt("cms.v.local.fcm_local_push_type", 1);
        if (bookId != null) {
            bundleC.putString("book_id", bookId);
        }
        if (chapterId != null) {
            bundleC.putString("chapter_id", chapterId);
        }
        bundleC.putString("book_type", strValueOf2);
        if (activityUrl != null) {
            bundleC.putString("url", activityUrl);
        }
        if (activityVersion != null) {
            bundleC.putString("event_version", activityVersion);
        }
        if (activityId != null) {
            bundleC.putString("event_id", activityId);
        }
        if (shelfId != null) {
            bundleC.putString("bs_id", String.valueOf(shelfId.intValue()));
        }
        if (rankingPeriod != null) {
            bundleC.putString("ranking_period", String.valueOf(rankingPeriod.intValue()));
        }
        if (shelfName != null) {
            bundleC.putString("bs_name", shelfName);
        }
        if (ruleStyle != null) {
            bundleC.putString("rule_style", String.valueOf(ruleStyle.intValue()));
        }
        if (rankingRule != null) {
            bundleC.putString("ranking_rule", String.valueOf(rankingRule.intValue()));
        }
        if (bookShelfType != null) {
            bundleC.putString("bookShelfType", bookShelfType);
        }
        if (hallChannelId != null) {
            bundleC.putString("tab_id", String.valueOf(hallChannelId.intValue()));
        }
        if (reportInfo != null) {
            bundleC.putString("report_info", reportInfo);
        }
        if (backPage != null) {
            bundleC.putString("back_page", String.valueOf(backPage.intValue()));
        }
        if (pushFlag != null) {
            bundleC.putString("push_flag", pushFlag);
        }
        bundleC.putString("back_tab_id", String.valueOf(backChannelId));
        if (hallChannelId2 != null) {
            bundleC.putString("tab_id_2", hallChannelId2);
        }
        if (backChannelId2 != null) {
            bundleC.putString("back_tab_id_2", backChannelId2);
        }
        if (voteId != null) {
            bundleC.putString("vote_id", voteId);
        }
        if (rankId != null) {
            bundleC.putString("rank_id", rankId);
        }
        if (playlistId != null) {
            bundleC.putString("playlist_id", playlistId);
        }
        bundleC.putString("cms.v.local.fcm_local_push_extend", json);
        xc8Var.c().lastPushTime = Long.valueOf(SystemClock.elapsedRealtime());
        xc8Var.c().currentCount++;
        PushConfigRepository.INSTANCE.update(xc8Var.c());
        String messageId2 = pushItemBeanB.getMessageId();
        String strB = qy9.b(pushItemBeanB.getTitle());
        String strB2 = qy9.b(pushItemBeanB.getContent());
        String strB3 = qy9.b(pushItemBeanB.getImage());
        Integer numValueOf = Integer.valueOf(pushItemBeanB.getUiType());
        Integer numValueOf2 = Integer.valueOf(pushItemBeanB.isResident());
        String btnContent = pushItemBeanB.getBtnContent();
        Integer numValueOf3 = Integer.valueOf(pushItemBeanB.isCallType());
        Integer numValueOf4 = Integer.valueOf(pushItemBeanB.getTag());
        Integer numValueOf5 = Integer.valueOf(pushItemBeanB.getBtnNum());
        String btnContent2 = pushItemBeanB.getBtnContent2();
        Integer numValueOf6 = Integer.valueOf(pushItemBeanB.getIntentTheme());
        int type = pushItemBeanB.getType();
        Integer numValueOf7 = Integer.valueOf(pushItemBeanB.getProgressValue());
        Integer numIsSilent = pushItemBeanB.isSilent();
        l(context, messageId2, pushChannelA, strB, strB2, strB3, numValueOf, numValueOf2, btnContent, numValueOf3, bundleC, numValueOf4, numValueOf5, btnContent2, numValueOf6, type, numValueOf7, Integer.valueOf(numIsSilent != null ? numIsSilent.intValue() : 1));
        return true;
    }

    public static void n(String str, PushManager$STATUS pushManager$STATUS, PushManager$FROM pushManager$FROM, String str2, String str3, long j, String str4, int i2) {
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        if ((i2 & 16) != 0) {
            str3 = null;
        }
        str.getClass();
        pushManager$STATUS.getClass();
        pushManager$FROM.getClass();
        str4.getClass();
        PushManager$STATUS pushManager$STATUS2 = PushManager$STATUS.START;
        k.k.getClass();
        g58 g58Var = g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        if (g58Var.a("push_trace_question_switch", false).booleanValue()) {
            LinkedHashMap linkedHashMapN = v10.n("_action", "api", "trace_id", str);
            linkedHashMapN.put(NotificationCompat.CATEGORY_STATUS, Integer.valueOf(pushManager$STATUS.getCode()));
            linkedHashMapN.put("from", Integer.valueOf(pushManager$FROM.getCode()));
            linkedHashMapN.put("data", str3);
            linkedHashMapN.put("error", str2);
            if (j == 0) {
                linkedHashMapN.put("lastTime", 0L);
            } else {
                linkedHashMapN.put("lastTime", Long.valueOf((System.currentTimeMillis() - j) / 1000));
            }
            linkedHashMapN.put("lastTraceId", str4);
            lt8.a.v0("m_custom_event", "process_survival_stat", linkedHashMapN);
        }
    }

    public static void o(Context context, ArrayList arrayList) throws IOException {
        Object next;
        long j;
        String id;
        String id2;
        String bookId;
        ArrayList arrayList2 = arrayList;
        g gVar = g.a;
        g58 g58Var = g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        long jLongValue = g58Var.d(0L, "first_launch_time").longValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z = false;
        List<PushConfigEntity> listQueryAllAndClearExpired = PushConfigRepository.INSTANCE.queryAllAndClearExpired(new ad8(arrayList2, 0));
        ArrayList arrayList3 = new ArrayList();
        List<PushConfigEntity> list = listQueryAllAndClearExpired;
        for (PushConfigEntity pushConfigEntity : list) {
            zc8 zc8Var = PushItemBean.Companion;
            byte[] bArr = pushConfigEntity.content;
            zc8Var.getClass();
            PushItemBean pushItemBeanA = zc8.a(bArr);
            if (pushItemBeanA != null) {
                if (pushItemBeanA.getType() == 114 && (id2 = pushItemBeanA.getId()) != null && id2.length() != 0 && (bookId = pushItemBeanA.getBookId()) != null && bookId.length() != 0) {
                    List arrayList4 = (List) linkedHashMap.get(pushItemBeanA.getId());
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList4.add(pushItemBeanA.getBookId());
                    linkedHashMap.put(pushItemBeanA.getId(), arrayList4);
                }
                arrayList3.add(new xc8(pushConfigEntity, pushItemBeanA));
            }
        }
        ArrayList arrayList5 = new ArrayList();
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            PushItemBean pushItemBean = (PushItemBean) obj;
            if (pushItemBean.getType() != 98) {
                List<Pair<String, String>> listStartTimeAndTime = pushItemBean.startTimeAndTime(jLongValue);
                List<Pair<String, String>> list2 = listStartTimeAndTime;
                if (list2 == null || list2.isEmpty()) {
                    z = z;
                    jLongValue = jLongValue;
                } else {
                    String groupId = pushItemBean.getGroupId();
                    byte[] bArr2 = null;
                    for (Pair<String, String> pair : listStartTimeAndTime) {
                        String first = pair.getFirst();
                        String second = pair.getSecond();
                        Iterator<T> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            PushConfigEntity pushConfigEntity2 = (PushConfigEntity) next;
                            if (Intrinsics.b(pushConfigEntity2.pushId, pushItemBean.getId()) && Intrinsics.b(first, pushConfigEntity2.startTime) && Intrinsics.b(second, pushConfigEntity2.endTime) && Intrinsics.b(pushConfigEntity2.groupId, groupId)) {
                                break;
                            }
                        }
                        if (((PushConfigEntity) next) == null) {
                            if (pushItemBean.getType() != 114 || (id = pushItemBean.getId()) == null || id.length() == 0) {
                                j = jLongValue;
                            } else {
                                List arrayList6 = (List) linkedHashMap.get(pushItemBean.getId());
                                if (arrayList6 == null) {
                                    arrayList6 = new ArrayList();
                                }
                                List list3 = arrayList6;
                                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                    Iterator it2 = list3.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            j = jLongValue;
                                            if (!Intrinsics.b((String) it2.next(), pushItemBean.getBookId())) {
                                                jLongValue = j;
                                            }
                                        }
                                    }
                                }
                                j = jLongValue;
                                String bookId2 = pushItemBean.getBookId();
                                if (bookId2 != null && bookId2.length() != 0) {
                                    arrayList6.add(pushItemBean.getBookId());
                                    linkedHashMap.put(pushItemBean.getId(), arrayList6);
                                }
                            }
                            int maxCount = pushItemBean.isV2() ? 1 : pushItemBean.getMaxCount();
                            PushConfigEntity pushConfigEntity3 = new PushConfigEntity();
                            pushConfigEntity3.pushId = pushItemBean.getId();
                            pushConfigEntity3.pushIndex = pushItemBean.getPushIndex();
                            pushConfigEntity3.startTime = first;
                            pushConfigEntity3.endTime = second;
                            pushConfigEntity3.maxCount = maxCount;
                            pushConfigEntity3.currentCount = 0;
                            pushConfigEntity3.interval = pushItemBean.getInterval();
                            byte[] gzipData = bArr2 == null ? pushItemBean.toGzipData() : bArr2;
                            pushConfigEntity3.version = pushItemBean.isV2() ? 1 : 0;
                            pushConfigEntity3.content = gzipData;
                            pushConfigEntity3.userId = xxa.a.A();
                            pushConfigEntity3.messageHash = pushItemBean.getMessageHash();
                            pushConfigEntity3.groupId = groupId;
                            PushConfigRepository.INSTANCE.insertOrReplace(pushConfigEntity3);
                            arrayList5.add(new xc8(pushConfigEntity3, pushItemBean));
                            z = false;
                            bArr2 = gzipData;
                            jLongValue = j;
                        } else {
                            j = jLongValue;
                        }
                        z = false;
                        jLongValue = j;
                    }
                }
                arrayList2 = arrayList;
            }
        }
        boolean z2 = z;
        CopyOnWriteArrayList<xc8> copyOnWriteArrayList = a;
        copyOnWriteArrayList.clear();
        copyOnWriteArrayList.addAll(arrayList3);
        copyOnWriteArrayList.addAll(arrayList5);
        b = System.currentTimeMillis() / 86400000;
        if (context instanceof MainActivity) {
            boolean z3 = z2;
            for (xc8 xc8Var : copyOnWriteArrayList) {
                if (!z3 && xc8Var.b().getType() == 112) {
                    z3 = true;
                }
                if (!z2 && xc8Var.b().getType() == 111) {
                    z2 = true;
                }
            }
            if (z3) {
                q(PushBooksDataType.NEW);
            }
            if (z2) {
                q(PushBooksDataType.HOT);
            }
        }
    }

    public static void p(PushBooksDataType pushBooksDataType, List list, String str) {
        if (str == null) {
            try {
                str = mq5.e0(System.currentTimeMillis());
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        str.getClass();
        ex0.j(c(pushBooksDataType), qc4.a.toJson(new PushBooksCache(str, list)));
    }

    public static void q(PushBooksDataType pushBooksDataType) {
        List<PushBooksItem> books;
        PushBooksCache pushBooksCacheE = e(pushBooksDataType);
        if (pushBooksCacheE == null || (books = pushBooksCacheE.getBooks()) == null || books.isEmpty()) {
            try {
                List listF = f(pushBooksDataType);
                List list = listF;
                if (list != null && !list.isEmpty()) {
                    p(pushBooksDataType, listF, null);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static void r(PushIndexEntity pushIndexEntity, CachePushIndexItem cachePushIndexItem) {
        pushIndexEntity.messageHash = cachePushIndexItem.getMessage_hash();
        pushIndexEntity.createTime = System.currentTimeMillis();
        CachePushIndexClientData client_data = cachePushIndexItem.getClient_data();
        pushIndexEntity.retryTimes = client_data != null ? client_data.getRetry_times() : 0;
        CachePushIndexClientData client_data2 = cachePushIndexItem.getClient_data();
        pushIndexEntity.cacheExpireDays = client_data2 != null ? client_data2.getCache_expire_days() : 0;
    }
}
