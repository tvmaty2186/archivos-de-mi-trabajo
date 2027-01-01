package com.newleaf.app.android.victor.notification;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.config.ExtrasKt;
import com.newleaf.app.android.victor.interackPlayer.InteractPlayerActivity;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.util.c;
import defpackage.bx3;
import defpackage.cx3;
import defpackage.dx3;
import defpackage.g8;
import defpackage.gr1;
import defpackage.id8;
import defpackage.ji1;
import defpackage.lt8;
import defpackage.os6;
import defpackage.pq1;
import defpackage.ps6;
import defpackage.qy9;
import defpackage.r32;
import defpackage.rv;
import defpackage.sp4;
import defpackage.tc8;
import defpackage.tn4;
import defpackage.v10;
import defpackage.wd0;
import defpackage.xxa;
import defpackage.y87;
import defpackage.yz0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static String a;
    public static String b;
    public static String c;
    public static ForegroundServiceConfig d;
    public static String e;
    public static Integer f;
    public static String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f2153h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Integer f2154i;
    public static String j;
    public static String k;
    public static String l;
    public static Integer m;
    public static boolean n;
    public static boolean o;

    public static Unit a(Context context, cx3 cx3Var) {
        ArrayList arrayList;
        Object next;
        try {
            y87 y87VarD = y87.d(context);
            NotificationChannel notificationChannel = null;
            if (pq1.checkSelfPermission(context, "android.permission.POST_NOTIFICATIONS") == 0) {
                o = true;
                List listE = y87VarD.e();
                listE.getClass();
                Iterator it = listE.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((StatusBarNotification) next).getId() != 1002);
                if (((StatusBarNotification) next) != null) {
                    Integer num = f2154i;
                    int i2 = cx3Var.i();
                    if (num != null && num.intValue() == i2 && Intrinsics.b(j, cx3Var.a()) && Intrinsics.b(k, cx3Var.b()) && Intrinsics.b(l, cx3Var.d())) {
                        Integer num2 = m;
                        int iH = cx3Var.h();
                        if (num2 != null && num2.intValue() == iH) {
                            return Unit.a;
                        }
                    }
                }
            } else {
                o = false;
                Integer num3 = f2154i;
                int i3 = cx3Var.i();
                if (num3 != null && num3.intValue() == i3 && Intrinsics.b(j, cx3Var.a()) && Intrinsics.b(k, cx3Var.b()) && Intrinsics.b(l, cx3Var.d())) {
                    Integer num4 = m;
                    int iH2 = cx3Var.h();
                    if (num4 != null && num4.intValue() == iH2) {
                        return Unit.a;
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            if (os6.a.b.isEmpty()) {
                arrayList2.add("1");
            }
            if (pq1.checkSelfPermission(context, "android.permission.POST_NOTIFICATIONS") != 0) {
                arrayList2.add("2");
            }
            String str = cx3Var.f().getChannelName() + "_channel_id";
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 26) {
                if (com.newleaf.app.android.victor.fcm.b.c == null) {
                    com.newleaf.app.android.victor.fcm.b.c = (NotificationManager) pq1.getSystemService(AppConfig.INSTANCE.getApplication(), NotificationManager.class);
                }
                NotificationManager notificationManager = com.newleaf.app.android.victor.fcm.b.c;
                if (notificationManager != null) {
                    notificationChannel = notificationManager.getNotificationChannel(str);
                }
            }
            if (i4 >= 26 && notificationChannel != null && notificationChannel.getImportance() == 0) {
                arrayList2.add(ExtrasKt.KISS_TYPE_COMIC_STR);
            }
            if (arrayList2.isEmpty()) {
                arrayList = arrayList2;
                if (cx3Var.i() == 1) {
                    n = true;
                }
            } else {
                arrayList = arrayList2;
                l(cx3Var.d(), cx3Var.a(), cx3Var.g(), cx3Var.b(), cx3Var.i(), cx3Var.e(), CollectionsKt.U(arrayList, "-", null, null, null, 62), cx3Var.c(), null, 512, false);
                if (arrayList.contains("1")) {
                    return Unit.a;
                }
            }
            new bx3(context, cx3Var).a(new wd0(context, 8, cx3Var, arrayList));
        } catch (Exception e2) {
            rv.C("ForegroundService", "startForeground error :" + e2);
            l(cx3Var.d(), cx3Var.a(), cx3Var.g(), cx3Var.b(), cx3Var.i(), cx3Var.e(), null, cx3Var.c(), e2.toString(), 256, false);
        }
        return Unit.a;
    }

    public static void b(Context context, sp4 sp4Var, BaseEpisodeEntity baseEpisodeEntity, int i2, String str) {
        Integer num;
        context.getClass();
        baseEpisodeEntity.getClass();
        str.getClass();
        ForegroundServiceConfig foregroundServiceConfig = d;
        if (foregroundServiceConfig != null) {
            List<ForegroundServiceItem> conf_list = foregroundServiceConfig.getConf_list();
            ForegroundServiceItem foregroundServiceItem = null;
            Object obj = null;
            if (conf_list != null) {
                for (Object obj2 : conf_list) {
                    if (((ForegroundServiceItem) obj2).getType() == 2) {
                        obj = obj2;
                        break;
                    }
                }
                foregroundServiceItem = (ForegroundServiceItem) obj;
            }
            if (foregroundServiceItem != null) {
                if (foregroundServiceItem.getTrigger_type() == 1 || ((num = f2154i) != null && num.intValue() == 2)) {
                    m(context, f(foregroundServiceItem, sp4Var, baseEpisodeEntity, i2, str));
                }
            }
        }
    }

    public static void c(BaseVMActivity baseVMActivity, sp4 sp4Var, BaseEpisodeEntity baseEpisodeEntity, int i2, String str) {
        sp4Var.getClass();
        baseEpisodeEntity.getClass();
        str.getClass();
        ForegroundServiceConfig foregroundServiceConfig = d;
        if (foregroundServiceConfig != null) {
            List<ForegroundServiceItem> conf_list = foregroundServiceConfig.getConf_list();
            ForegroundServiceItem foregroundServiceItem = null;
            Object obj = null;
            if (conf_list != null) {
                for (Object obj2 : conf_list) {
                    if (((ForegroundServiceItem) obj2).getType() == 2) {
                        obj = obj2;
                        break;
                    }
                }
                foregroundServiceItem = (ForegroundServiceItem) obj;
            }
            if (foregroundServiceItem == null || foregroundServiceItem.getTrigger_type() != 2) {
                return;
            }
            m(baseVMActivity, f(foregroundServiceItem, sp4Var, baseEpisodeEntity, i2, str));
        }
    }

    public static void d() {
        ForegroundServiceConfig foregroundServiceConfig;
        Integer num = m;
        if (num != null && num.intValue() == 2) {
            n();
        }
        Integer num2 = f2154i;
        if ((num2 != null && num2.intValue() == 2) || n || (foregroundServiceConfig = d) == null) {
            return;
        }
        List<ForegroundServiceItem> conf_list = foregroundServiceConfig.getConf_list();
        ForegroundServiceItem foregroundServiceItem = null;
        Object obj = null;
        if (conf_list != null) {
            for (Object obj2 : conf_list) {
                if (((ForegroundServiceItem) obj2).getType() == 1) {
                    obj = obj2;
                    break;
                }
            }
            foregroundServiceItem = (ForegroundServiceItem) obj;
        }
        if (foregroundServiceItem == null || foregroundServiceItem.getTrigger_type() != 1) {
            return;
        }
        String strB = qy9.b(foregroundServiceItem.getId());
        PushChannel pushChannel = PushChannel.REELSHORT_PUSH;
        String title = foregroundServiceItem.getTitle();
        String strO = ji1.o(R.string.push_welcome_title);
        strO.getClass();
        String strA = qy9.a(title, strO);
        String content = foregroundServiceItem.getContent();
        String strO2 = ji1.o(R.string.push_welcome_content);
        strO2.getClass();
        String strA2 = qy9.a(content, strO2);
        String strB2 = qy9.b(foregroundServiceItem.getImage_url());
        int style = foregroundServiceItem.getStyle();
        int type = foregroundServiceItem.getType();
        int trigger_type = foregroundServiceItem.getTrigger_type();
        String button_text = foregroundServiceItem.getButton_text();
        String strO3 = ji1.o(R.string.push_button_continue);
        strO3.getClass();
        m(os6.a.d(), new cx3(strB, pushChannel, strA, strA2, strB2, foregroundServiceItem.getImage_type(), style, type, trigger_type, e(foregroundServiceItem), qy9.a(button_text, strO3)));
    }

    public static Bundle e(ForegroundServiceItem foregroundServiceItem) {
        Bundle bundle = new Bundle();
        bundle.putInt("cms.v.local.foreground_service_manager_tag", foregroundServiceItem.getType());
        bundle.putString("config_id", foregroundServiceItem.getId());
        bundle.putInt("trigger_type", foregroundServiceItem.getTrigger_type());
        return bundle;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x00a6  */
    public static cx3 f(ForegroundServiceItem foregroundServiceItem, sp4 sp4Var, BaseEpisodeEntity baseEpisodeEntity, int i2, String str) {
        String strO;
        Bundle bundleE = e(foregroundServiceItem);
        bundleE.putString("jump_type", "1");
        bundleE.putString("book_id", sp4Var.getBookId());
        bundleE.putString("t_book_id", sp4Var.getT_book_id());
        bundleE.putString("chapter_id", baseEpisodeEntity.getChapter_id());
        bundleE.putInt("_chap_order_id", baseEpisodeEntity.getSerial_number());
        bundleE.putString("play_trace_id", str);
        bundleE.putInt("book_type", i2);
        String strB = qy9.b(foregroundServiceItem.getId());
        PushChannel pushChannel = PushChannel.REELSHORT_PUSH;
        String title = foregroundServiceItem.getTitle();
        String strO2 = ji1.o(R.string.push_continue_watching);
        strO2.getClass();
        String strA = qy9.a(title, strO2);
        int serial_number = baseEpisodeEntity.getSerial_number();
        if (StringsKt.M(strA, "%s", false)) {
            if (serial_number == 0) {
                strO = ji1.o(R.string.trailer);
            } else {
                String strO3 = ji1.o(R.string.ep_d);
                strO3.getClass();
                strO = String.format(strO3, Arrays.copyOf(new Object[]{Integer.valueOf(serial_number)}, 1));
            }
            strA = String.format(strA, Arrays.copyOf(new Object[]{strO}, 1));
        }
        String content = foregroundServiceItem.getContent();
        if (content == null) {
            content = qy9.b(sp4Var.getBook_title());
        } else {
            if (content.length() <= 0) {
                content = null;
            }
            if (content == null) {
                content = qy9.b(sp4Var.getBook_title());
            }
        }
        String strB2 = qy9.b(foregroundServiceItem.getImage_type() == 1 ? sp4Var.getBook_pic() : foregroundServiceItem.getImage_url());
        int style = foregroundServiceItem.getStyle();
        int type = foregroundServiceItem.getType();
        int trigger_type = foregroundServiceItem.getTrigger_type();
        String button_text = foregroundServiceItem.getButton_text();
        String strO4 = ji1.o(R.string.push_button_continue);
        strO4.getClass();
        return new cx3(strB, pushChannel, strA, content, strB2, foregroundServiceItem.getImage_type(), style, type, trigger_type, bundleE, qy9.a(button_text, strO4), qy9.b(sp4Var.getBookId()), qy9.b(sp4Var.getT_book_id()), qy9.b(baseEpisodeEntity.getChapter_id()), baseEpisodeEntity.getSerial_number(), str);
    }

    public static void g() {
        String str = a;
        l lVar = xxa.a;
        if (!Intrinsics.b(str, lVar.A()) || !Intrinsics.b(b, r32.s()) || !Intrinsics.b(c, lt8.a.l)) {
            n = false;
            n();
        }
        c = lt8.a.l;
        b = r32.s();
        a = lVar.A();
        Lazy lazy = c.a;
        c.c(null, null, new ForegroundServiceManager$getForegroundServiceConfig$1(null), new ForegroundServiceManager$getForegroundServiceConfig$2(null));
    }

    public static void h(String str, String str2, String str3, String str4, int i2, String str5, String str6, String str7, int i3, String str8, String str9, String str10) {
        Integer num;
        if (Intrinsics.b(str4, "Test")) {
            return;
        }
        boolean z = str.equals("show") || str.equals("hide");
        if (z && Intrinsics.b(f2153h, str4) && (num = f) != null && num.intValue() == i2 && Intrinsics.b(g, str) && Intrinsics.b(str5, e)) {
            return;
        }
        if (z) {
            e = str5;
            f = Integer.valueOf(i2);
            g = str;
            f2153h = str4;
        }
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", str2);
        linkedHashMapN.put("_page_name", str3);
        linkedHashMapN.put("type", Integer.valueOf(i2 != 2 ? 0 : 1));
        linkedHashMapN.put("service_id", str4);
        linkedHashMapN.put("_story_id", str5);
        linkedHashMapN.put("t_book_id", str6);
        yz0.t(linkedHashMapN, "_chap_id", str7, i3, "_chap_order_id");
        linkedHashMapN.put("play_trace_id", str8);
        linkedHashMapN.put("hide_reason", str9);
        linkedHashMapN.put("error_info", str10);
        linkedHashMapN.put("jump_type", i2 == 2 ? "1" : 0);
        Unit unit = Unit.a;
        cVar.I("m_custom_event", "front_desk_service_stat", linkedHashMapN);
    }

    public static void j(String str, String str2, String str3, String str4, int i2, int i3, String str5) {
        String str6;
        if (str.equals("Test")) {
            return;
        }
        ps6 ps6Var = os6.a;
        if ((ps6Var.d() instanceof EpisodePlayerActivity) || (ps6Var.d() instanceof InteractPlayerActivity)) {
            str6 = "chap_play_scene";
        } else {
            str6 = Intrinsics.b(lt8.a.a, "for_you") ? "main_play_scene" : "main_scene";
        }
        h("click", str6, lt8.a.a, str, i2, str2, str3, str4, i3, str5, "", "");
        g8.b.add(new dx3(str, str2, qy9.b(str3), qy9.b(str4), i2, i3, qy9.b(str5)));
    }

    public static void k(int i2, int i3, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z) {
        String str8;
        if (Intrinsics.b(str, "Test")) {
            return;
        }
        ps6 ps6Var = os6.a;
        if ((ps6Var.d() instanceof EpisodePlayerActivity) || (ps6Var.d() instanceof InteractPlayerActivity)) {
            str8 = "chap_play_scene";
        } else {
            str8 = Intrinsics.b(lt8.a.a, "for_you") ? "main_play_scene" : "main_scene";
        }
        h(z ? "show" : "hide", str8, lt8.a.a, str, i2, str2, str3, str4, i3, str5, str6, str7);
    }

    public static /* synthetic */ void l(String str, String str2, String str3, String str4, int i2, String str5, String str6, int i3, String str7, int i4, boolean z) {
        String str8;
        String str9;
        if ((i4 & 256) != 0) {
            str6 = "";
        }
        if ((i4 & 512) != 0) {
            str8 = str3;
            str9 = str4;
            str7 = "";
        } else {
            str8 = str3;
            str9 = str4;
        }
        k(i2, i3, str, str2, str8, str9, str5, str6, str7, z);
    }

    public static void m(Context context, cx3 cx3Var) {
        if (context == null) {
            context = AppConfig.INSTANCE.getApplication();
        }
        id8.a(new gr1(25, context, cx3Var));
    }

    public static void n() {
        if (o) {
            f2154i = null;
            e = null;
            f = null;
            g = null;
            f2153h = null;
            j = null;
            k = null;
            l = null;
            m = null;
            try {
                tn4 tn4Var = tc8.a;
                tc8.e(AppConfig.INSTANCE.getApplication());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
