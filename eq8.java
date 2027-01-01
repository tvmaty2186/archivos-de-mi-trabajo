package defpackage;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.bean.MsgRedPointBean;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.util.g;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class eq8 {
    public static String b;
    public static int c;
    public static int d;
    public static long e;
    public static long f;
    public static long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f2711h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static long f2712i;
    public static MsgRedPointBean k;
    public static final eq8 a = new eq8();
    public static final LinkedHashSet j = new LinkedHashSet();

    public static void f() {
        int i2 = c;
        LinkedHashSet linkedHashSet = j;
        if (i2 <= 0) {
            linkedHashSet.remove("catch_up_entry");
        }
        if (d <= 0) {
            linkedHashSet.remove("reserved_entry");
        }
        if (c <= 0 && d <= 0) {
            linkedHashSet.remove("mylist_tab");
        }
        LiveEventBus.get(EventBusConfigKt.EVENT_MY_LIST_POINT_UPDATE, Boolean.TYPE).post(Boolean.TRUE);
    }

    public static void g(MsgRedPointBean msgRedPointBean) {
        msgRedPointBean.getClass();
        k = msgRedPointBean;
        Class cls = Boolean.TYPE;
        LiveEventBus.get(EventBusConfigKt.EVENT_PROFILE_POINT_UPDATE, cls).post(Boolean.valueOf(msgRedPointBean.getFeedBackReplyCount() > 0 || msgRedPointBean.getMyFollowedActorPoint() || msgRedPointBean.getMsgCenterCount() > 0));
        LiveEventBus.get(EventBusConfigKt.EVENT_VIP_HAS_CHECK_IN, cls).post(Boolean.valueOf(msgRedPointBean.getHasVipCheckIn()));
        g gVar = g.a;
        long jI = g.i();
        if (xxa.a.P() && jI == 0) {
            return;
        }
        long jH = g.h();
        if (jH != 0 && ji1.a(jH) < 1) {
            LiveEventBus.get(EventBusConfigKt.EVENT_EARN_REWARD_POINT_UPDATE, cls).post(Boolean.valueOf(msgRedPointBean.getUnclaimedBonus() > 0 || msgRedPointBean.getHasVipCheckIn() || msgRedPointBean.getVipTaskPoints() > 0));
        } else if (msgRedPointBean.getDailyRemainBonus() > 0) {
            LiveEventBus.get(EventBusConfigKt.EVENT_EARN_REWARD_BUBBLE_UPDATE, Integer.TYPE).post(Integer.valueOf(msgRedPointBean.getDailyRemainBonus()));
        }
    }

    public static void i(eq8 eq8Var) {
        synchronized (eq8Var) {
            String strValueOf = String.valueOf(xxa.a.z());
            if (Intrinsics.b(b, strValueOf)) {
                return;
            }
            b = strValueOf;
            c = 0;
            d = 0;
            e++;
            f++;
            f();
        }
    }

    public final synchronized void a(dq8 dq8Var, MsgRedPointBean msgRedPointBean) {
        try {
            dq8Var.getClass();
            msgRedPointBean.getClass();
            i(this);
            if (dq8Var.a.equals(b)) {
                if (dq8Var.c == e && dq8Var.b >= f2711h) {
                    c = msgRedPointBean.getMyListCatchup();
                    f2711h = dq8Var.b;
                }
                if (dq8Var.d == f && dq8Var.b >= f2712i) {
                    d = msgRedPointBean.getMyListPreorder();
                    f2712i = dq8Var.b;
                }
                f();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized dq8 b() {
        String str;
        long j2;
        try {
            i(this);
            String str2 = b;
            if (str2 == null) {
                str2 = "";
            }
            str = str2;
            j2 = g + 1;
            g = j2;
        } catch (Throwable th) {
            throw th;
        }
        return new dq8(j2, e, f, str);
    }

    public final synchronized void c(String str) {
        try {
            str.getClass();
            i(this);
            if (str.equals("300")) {
                c = 0;
                e++;
            } else {
                if (!str.equals("400")) {
                    return;
                }
                d = 0;
                f++;
            }
            f();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void d(String str) {
        Object objOpt;
        String string;
        Integer intOrNull;
        if (str == null || StringsKt.V(str)) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("scene");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            int length = jSONArrayOptJSONArray.length();
            Integer num = null;
            Integer num2 = null;
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null && (objOpt = jSONObjectOptJSONObject.opt("value")) != null && (string = objOpt.toString()) != null && (intOrNull = StringsKt.toIntOrNull(string)) != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("name");
                    if (Intrinsics.b(strOptString, "mylist_catchup")) {
                        num = intOrNull;
                    } else if (Intrinsics.b(strOptString, "mylist_preorder")) {
                        num2 = intOrNull;
                    }
                }
            }
            j(num, num2);
        } catch (JSONException e2) {
            jl5.t("Invalid MyList redpoint notification: ", e2.getMessage(), "RedPointInfoManger");
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0013  */
    public final synchronized boolean e(String str) {
        boolean z;
        try {
            i(this);
            z = true;
            if (Intrinsics.b(str, "300")) {
                if (c <= 0) {
                    z = false;
                }
            } else if (Intrinsics.b(str, "400")) {
                if (d <= 0) {
                    z = false;
                }
            } else if (str != null || (c <= 0 && d <= 0)) {
                z = false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return z;
    }

    public final synchronized void h(String str, String str2) {
        String str3;
        try {
            if (e(str2)) {
                if (Intrinsics.b(str2, "300")) {
                    str3 = "catch_up_entry";
                } else if (Intrinsics.b(str2, "400")) {
                    str3 = "reserved_entry";
                } else if (str2 != null) {
                    return;
                } else {
                    str3 = "mylist_tab";
                }
                if (j.add(str3)) {
                    lt8.a.R0(str, str3);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void j(Integer num, Integer num2) {
        try {
            i(this);
            if (num == null && num2 == null) {
                return;
            }
            if (num != null) {
                c = num.intValue();
                e++;
            }
            if (num2 != null) {
                d = num2.intValue();
                f++;
            }
            f();
        } catch (Throwable th) {
            throw th;
        }
    }
}
