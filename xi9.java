package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.facebook.AccessToken;
import com.facebook.e;
import com.facebook.g0;
import com.facebook.internal.g;
import com.facebook.internal.h;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.model.SharePhotoContent;
import com.facebook.v;
import com.newleaf.app.android.victor.share.ShareManager$ShareType;
import com.newleaf.app.android.victor.share.bean.ShareReportParams;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class xi9 {
    public static final b72 a = new b72(11);
    public static final ppb b = new ppb();

    public static String a(String str, String str2) {
        str.getClass();
        if (str.length() <= 0 || !(str2.equals("fb") || str2.equals("tw"))) {
            return str;
        }
        return js1.i(str, StringsKt.M(str, "?", false) ? "&share_source=" : "?share_source=", str2);
    }

    public static void b(int i2, int i3, Intent intent) {
        ((h) ((v) ((Lazy) a.b).getValue())).a(i2, i3, intent);
    }

    public static void c(String str, String str2, String str3, String str4, String str5, int i2, String str6, String str7, String str8, String str9, String str10, String str11, int i3, String str12) {
        do3.r(str2, str3, str4, str5, str6);
        str7.getClass();
        str8.getClass();
        str9.getClass();
        str11.getClass();
        str12.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", str);
        linkedHashMap.put("_scene_name", str2);
        linkedHashMap.put("_page_name", str3);
        if (str4.length() > 0) {
            linkedHashMap.put("_story_id", str4);
        }
        if (str5.length() > 0) {
            linkedHashMap.put("_chap_id", str5);
        }
        if (i2 != -1) {
            linkedHashMap.put("_chap_order_id", Integer.valueOf(i2));
        }
        if (str6.length() > 0) {
            linkedHashMap.put("t_book_id", str6);
        }
        if (str8.length() > 0) {
            linkedHashMap.put("user_scene", str8);
        }
        if (str7.length() > 0) {
            linkedHashMap.put("play_trace_id", str7);
        }
        if (str9.length() > 0) {
            linkedHashMap.put("report_info", str9);
        }
        if (str10.length() > 0) {
            linkedHashMap.put("share_channel", str10);
        }
        if (str11.length() > 0) {
            linkedHashMap.put("share_url", str11);
        }
        if (str12.length() > 0) {
            linkedHashMap.put("watch_list_id", str12);
        }
        linkedHashMap.put("share_status", Integer.valueOf(i3));
        lt8.a.I("m_custom_event", "story_share_click_v2", linkedHashMap);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d6 A[RETURN] */
    public static void d(Activity activity, ShareManager$ShareType shareManager$ShareType, String str, String str2, ShareReportParams shareReportParams, Function1 function1) {
        shareManager$ShareType.getClass();
        str.getClass();
        str2.getClass();
        int i2 = wi9.$EnumSwitchMapping$0[shareManager$ShareType.ordinal()];
        if (i2 == 1) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.TEXT", str2);
            activity.startActivity(Intent.createChooser(intent, str));
            function1.invoke(Boolean.TRUE);
            return;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                l2c.g();
                return;
            }
            ppb ppbVar = b;
            ppbVar.a = shareReportParams;
            String strA = a(str2, "tw");
            try {
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("https://twitter.com/intent/tweet?text=" + Uri.encode(str) + "&url=" + Uri.encode(strA)));
                intent2.setPackage("com.twitter.android");
                activity.startActivity(intent2);
                function1.invoke(Boolean.TRUE);
                ppbVar.a();
                return;
            } catch (Exception e) {
                zy5 zy5Var = zy5.a;
                yz0.D("X share exception==>", e);
                function1.invoke(Boolean.FALSE);
                return;
            }
        }
        b72 b72Var = a;
        b72Var.c = shareReportParams;
        String strA2 = a(str2, "fb");
        final int i3 = mi9.f3641i;
        mi9 mi9Var = new mi9(activity, i3);
        v vVar = (v) ((Lazy) b72Var.b).getValue();
        final i93 i93Var = new i93(b72Var, function1, activity, false, 2);
        vVar.getClass();
        if (!(vVar instanceof h)) {
            g0.f("Unexpected CallbackManager, please use the provided Factory.");
            return;
        }
        if (mi9Var.e == null) {
            mi9Var.e = vVar;
        }
        ((h) vVar).a.put(Integer.valueOf(i3), new g() { // from class: si9
            @Override // com.facebook.internal.g
            public final boolean a(int i4, Intent intent3) {
                return ti9.b(i3, intent3, new si5(i93Var, 19));
            }
        });
        if (!ShareLinkContent.class.isAssignableFrom(ShareLinkContent.class)) {
            if (SharePhotoContent.class.isAssignableFrom(ShareLinkContent.class)) {
                AccessToken.Companion.getClass();
                if (!e.f()) {
                    if (!yk7.k(ShareLinkContent.class)) {
                        return;
                    }
                }
            } else if (!yk7.k(ShareLinkContent.class)) {
                return;
            }
        }
        ui9 ui9Var = new ui9();
        ui9Var.a = Uri.parse(strA2);
        ui9Var.g = str;
        mi9Var.d(new ShareLinkContent(ui9Var, null));
    }
}
