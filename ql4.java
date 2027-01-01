package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.graphics.Rect;
import android.media.MediaMetadataRetriever;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.netspeed.network.Diagnosis;
import com.alibaba.netspeed.network.Log;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.internal.measurement.zznu;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.bean.TagBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.login.email.v2.EmailSuccessActivity;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import com.newleaf.app.android.victor.profile.store.StoreActivity;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import javax.net.SocketFactory;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a;
import kotlin.collections.b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class ql4 implements sk1, wx, zx, t83, mi2, z3b, OnUserEarnedRewardListener, ycc {
    public static final ql4 b = new ql4(1);
    public final /* synthetic */ int a;

    public ql4() {
        this.a = 7;
        if (jya.a >= 35) {
        }
    }

    public static void C(Context context, String str, String str2, String str3, String str4, int i2) {
        context.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        Intent intent = new Intent(context, (Class<?>) EmailSuccessActivity.class);
        intent.putExtra("fromPage", str);
        intent.putExtra("email", str2);
        intent.putExtra("pageName", str3);
        intent.putExtra("scene", str4);
        intent.putExtra("rewardCoins", i2);
        context.startActivity(intent);
    }

    public static void D(Context context, String str, String str2, String str3, String str4, Integer num, String str5, int i2, String str6, t3b t3bVar, int i3) {
        if ((i3 & 4) != 0) {
            str2 = "";
        }
        if ((i3 & 8) != 0) {
            str3 = "";
        }
        if ((i3 & 16) != 0) {
            str4 = "";
        }
        if ((i3 & 32) != 0) {
            num = 0;
        }
        if ((i3 & 128) != 0) {
            str5 = "";
        }
        if ((i3 & 256) != 0) {
            i2 = -1;
        }
        if ((i3 & 1024) != 0) {
            t3bVar = null;
        }
        context.getClass();
        str.getClass();
        Intent intent = new Intent(context, (Class<?>) VipMainActivityV2.class);
        intent.putExtra("_pre_page_name", str);
        intent.putExtra("tBookId", str2);
        intent.putExtra("storyId", str3);
        intent.putExtra("chapId", str4);
        intent.putExtra("chapOrderId", num);
        intent.putExtra("switchResolution", false);
        intent.putExtra("play_trace_id", str5);
        intent.putExtra("pay_mode", i2);
        intent.putExtra("appEntry", str6);
        if (t3bVar != null) {
            t3bVar.invoke(intent);
        }
        context.startActivity(intent);
    }

    public static void E(Activity activity, String str, String str2, String str3, String str4, Integer num, int i2, String str5, String str6, int i3, String str7, int i4) {
        if ((i4 & 4) != 0) {
            str2 = "";
        }
        if ((i4 & 8) != 0) {
            str3 = "";
        }
        if ((i4 & 16) != 0) {
            str4 = "";
        }
        if ((i4 & 32) != 0) {
            num = 0;
        }
        if ((i4 & 128) != 0) {
            str5 = "";
        }
        if ((i4 & 256) != 0) {
            str6 = "";
        }
        if ((i4 & 512) != 0) {
            i3 = -1;
        }
        if ((i4 & 1024) != 0) {
            str7 = "";
        }
        boolean z = (i4 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) == 0;
        activity.getClass();
        str.getClass();
        Intent intent = new Intent(activity, (Class<?>) VipMainActivityV2.class);
        intent.putExtra("_pre_page_name", str);
        intent.putExtra("tBookId", str2);
        intent.putExtra("storyId", str3);
        intent.putExtra("chapId", str4);
        intent.putExtra("chapOrderId", num);
        intent.putExtra("play_trace_id", str5);
        intent.putExtra("report_info", str6);
        intent.putExtra("pay_mode", i3);
        intent.putExtra("requestCode", i2);
        intent.putExtra("appEntry", str7);
        intent.putExtra("fromPlayerRechargePanel", z);
        activity.startActivityForResult(intent, i2);
    }

    public static void F(Context context, String str, String str2, int i2, String str3, String str4, int i3) {
        int i4 = StoreActivity.E;
        if ((i3 & 4) != 0) {
            str2 = "main_scene_shop";
        }
        if ((i3 & 8) != 0) {
            i2 = -1;
        }
        if ((i3 & 16) != 0) {
            str3 = null;
        }
        if ((i3 & 32) != 0) {
            str4 = "others";
        }
        context.getClass();
        str.getClass();
        Intent intent = new Intent(context, (Class<?>) StoreActivity.class);
        intent.putExtra("_pre_page_name", str);
        intent.putExtra("orderSrc", str2);
        intent.putExtra("pay_mode", i2);
        if (str3 != null && str3.length() > 0) {
            intent.putExtra("push_flag", str3);
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("appEntry", str4);
        context.startActivity(intent);
    }

    public static void G(Activity activity, int i2, String str, String str2, EnterStoreBookData enterStoreBookData, int i3, String str3, String str4, String str5, String str6, String str7, int i4, String str8) {
        str.getClass();
        Intent intent = new Intent(activity, (Class<?>) StoreActivity.class);
        intent.putExtra("_pre_page_name", str);
        intent.putExtra("requestCode", i2);
        intent.putExtra("orderSrc", str2);
        intent.putExtra("episodeEntity", enterStoreBookData);
        intent.putExtra("unlockFlow", i3);
        intent.putExtra("playTraceId", str3);
        intent.putExtra("preFrom", str4);
        intent.putExtra("click_clip_id", str5);
        intent.putExtra("clip_id", str6);
        intent.putExtra("report_info", str7);
        intent.putExtra("pay_mode", i4);
        intent.putExtra("appEntry", str8);
        ((AppCompatActivity) activity).startActivityForResult(intent, i2);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0060  */
    /* JADX WARN: Code duplicated, block: B:89:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e9  */
    public static void I(final hr7 hr7Var, SeriesCombineBookInfo seriesCombineBookInfo, final int i2, ds5 ds5Var) {
        final HallBookBean bookInfo;
        String resolvedBookId;
        final String string;
        final String str;
        PvPage pvPage;
        String str2;
        Integer intOrNull;
        final String str3;
        int iIntValue;
        String tagName;
        int iIntValue2 = -1;
        if (i2 == -1 || (bookInfo = seriesCombineBookInfo.getBookInfo()) == null || (resolvedBookId = seriesCombineBookInfo.getResolvedBookId()) == null || (string = StringsKt.x0(resolvedBookId).toString()) == null) {
            return;
        }
        if (string.length() <= 0) {
            string = null;
        }
        if (string == null) {
            return;
        }
        List<TagBean> tag_list = bookInfo.getTag_list();
        TagBean tagBean = tag_list != null ? (TagBean) CollectionsKt.firstOrNull(tag_list) : null;
        if (tagBean == null || (tagName = tagBean.getTagName()) == null) {
            str = null;
        } else {
            if (StringsKt.V(tagName)) {
                tagName = null;
            }
            if (tagName != null) {
                String tagId = tagBean.getTagId();
                if (tagId != null) {
                    if (StringsKt.V(tagId)) {
                        tagId = null;
                    }
                    if (tagId != null) {
                        tagName = tagId;
                    }
                }
                str = tagName;
            } else {
                str = null;
            }
        }
        switch (hr7Var.a) {
            case "library_main":
                pvPage = PvPage.Library;
                break;
            case "wl_creator_studio":
                pvPage = PvPage.CreatorStudio;
                break;
            case "for_you":
                pvPage = PvPage.ForYouPlaylistTab;
                break;
            case "watch_list":
                pvPage = PvPage.WatchList;
                break;
            case "discover":
                pvPage = PvPage.Discover;
                break;
            default:
                return;
        }
        PvPage pvPage2 = pvPage;
        PvPage pvPage3 = PvPage.Discover;
        if ((pvPage2 == pvPage3 || pvPage2 == PvPage.ForYouPlaylistTab) && (str2 = hr7Var.f) != null && (intOrNull = StringsKt.toIntOrNull(str2)) != null) {
            iIntValue2 = intOrNull.intValue();
        }
        final int i3 = iIntValue2;
        if (pvPage2 != pvPage3 || (str3 = hr7Var.g) == null) {
            str3 = "-1";
        }
        Integer num = hr7Var.e;
        if (num != null) {
            Integer num2 = num.intValue() > 0 ? num : null;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else if (pvPage2 == pvPage3) {
                iIntValue = 50019;
            } else {
                iIntValue = 0;
            }
        } else if (pvPage2 == pvPage3) {
            iIntValue = 50019;
        } else {
            iIntValue = 0;
        }
        final int i4 = iIntValue;
        ExecutorService executorService = od8.a;
        od8.b(pvPage2, i3, str3, ds5Var, new Function1() { // from class: rr7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                pd8 pd8Var = (pd8) obj;
                Integer num3 = 0;
                pd8Var.a = js1.f(pd8Var, i2, 1);
                pd8Var.b = string;
                HallBookBean hallBookBean = bookInfo;
                BookMarkInfo book_mark = hallBookBean.getBook_mark();
                pd8Var.c = book_mark != null ? Integer.valueOf(book_mark.getType()) : num3;
                pd8Var.d = Integer.valueOf(i4);
                hr7 hr7Var2 = hr7Var;
                pd8Var.e = Integer.valueOf(hr7Var2.c + 1);
                Integer num4 = hr7Var2.d;
                pd8Var.g = num4 != null ? num4 : 0;
                pd8Var.f = Integer.valueOf(i3);
                pd8Var.f3873h = str3;
                pd8Var.l = hallBookBean.getReport();
                pd8Var.m = xxa.a.m0() ? y02.i(hallBookBean.getScore(), "1:") : y02.i(hallBookBean.getRead_count(), "2:");
                String id = hr7Var2.f2952h.getId();
                if (id == null) {
                    id = "";
                }
                pd8Var.u = id;
                String str4 = str;
                if (str4 != null) {
                    pd8Var.a(a.b(str4));
                }
                return Unit.a;
            }
        }, 16);
    }

    public static void J(RecyclerView recyclerView, ds5 ds5Var) {
        SeriesCombineBookInfo seriesCombineBookInfo;
        qr5 lifecycle;
        recyclerView.getClass();
        Object tag = recyclerView.getTag();
        Lifecycle$State lifecycle$StateB = null;
        hr7 hr7Var = tag instanceof hr7 ? (hr7) tag : null;
        if (hr7Var != null && Intrinsics.b(hr7Var.a, "for_you")) {
            if (ds5Var != null && (lifecycle = ds5Var.getLifecycle()) != null) {
                lifecycle$StateB = lifecycle.b();
            }
            if (lifecycle$StateB != Lifecycle$State.RESUMED) {
                return;
            }
            Rect rect = new Rect();
            int childCount = recyclerView.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = recyclerView.getChildAt(i2);
                if (childAt.isShown() && childAt.getGlobalVisibleRect(rect)) {
                    int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
                    List<SeriesCombineBookInfo> list = hr7Var.f2952h.getList();
                    if (list != null && (seriesCombineBookInfo = (SeriesCombineBookInfo) CollectionsKt.R(childAdapterPosition, list)) != null) {
                        I(hr7Var, seriesCombineBookInfo, childAdapterPosition, ds5Var);
                    }
                }
            }
        }
    }

    public static void K(String str, int i2, int i3, int i4, int i5, String str2, String str3, int i6, String str4, int i7, String str5) {
        if ((i7 & 16) != 0) {
            str4 = "main_scene";
        }
        if ((i7 & 32) != 0) {
            i3 = 0;
        }
        if ((i7 & 64) != 0) {
            i4 = -1;
        }
        if ((i7 & 256) != 0) {
            i6 = -1;
        }
        if ((i7 & 512) != 0) {
            str5 = null;
        }
        LinkedHashMap linkedHashMapP = dv9.p(str2, str3, "_action", str);
        linkedHashMapP.put("_scene_name", str4);
        yz0.t(linkedHashMapP, "_page_name", str2, i3, "hall_id");
        linkedHashMapP.put("sub_page_id", Integer.valueOf(i4));
        linkedHashMapP.put("shelf_id", Integer.valueOf(i5));
        yz0.t(linkedHashMapP, "watch_list_id", str3, i2, "watch_list_type");
        linkedHashMapP.put(NotificationCompat.CATEGORY_STATUS, Integer.valueOf(i6));
        if (str5 != null) {
            String str6 = StringsKt.V(str5) ? null : str5;
            if (str6 != null) {
                linkedHashMapP.put("cornermark", str6);
            }
        }
        lt8.a.I("m_custom_event", "watch_list_module", linkedHashMapP);
    }

    public static yr7 L(ds5 ds5Var, int i2, String str, Function1 function1, Function1 function2, int i3) {
        int i4 = (i3 & 2) != 0 ? 1 : i2;
        if ((i3 & 4) != 0) {
            str = "";
        }
        String str2 = str;
        boolean z = (i3 & 8) == 0;
        boolean z2 = (i3 & 64) == 0;
        boolean z3 = (i3 & 128) == 0;
        str2.getClass();
        return new yr7(ds5Var, z3, z2, i4, str2, z, function1, function2);
    }

    public static ArrayList M(String str, Integer num, Integer num2, String str2, String str3, int i2, int i3, List list, int i4) {
        String str4;
        String str5;
        int i5;
        Integer num3;
        Integer num4;
        String str6;
        if ((i4 & 2) != 0) {
            num = 0;
        }
        if ((i4 & 16) != 0) {
            str3 = "";
        }
        if ((i4 & 32) != 0) {
            i2 = 0;
        }
        int i6 = (i4 & 64) == 0 ? i3 : 0;
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SeriesCombineInfo playList = ((HallBookBean) it.next()).getPlayList();
            if (playList != null) {
                str5 = str3;
                num3 = num;
                str6 = str;
                int i7 = i2;
                num4 = num2;
                str4 = str2;
                i5 = i7;
                arrayList.add(new hr7(str6, arrayList.size() + i6, i5, num3, num4, str4, str5, playList));
            } else {
                str4 = str2;
                str5 = str3;
                i5 = i2;
                num3 = num;
                num4 = num2;
                str6 = str;
            }
            str = str6;
            num = num3;
            num2 = num4;
            str3 = str5;
            i2 = i5;
            str2 = str4;
        }
        return arrayList;
    }

    public static void N(w83 w83Var, StringBuilder sb) {
        int iCharAt = (sb.charAt(1) * '(') + (sb.charAt(0) * 1600) + sb.charAt(2) + 1;
        ((StringBuilder) w83Var.f).append(new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)}));
        sb.delete(0, 3);
    }

    public static final void l(vcb vcbVar, hr7 hr7Var, ds5 ds5Var, boolean z) {
        View view = vcbVar.C;
        SeriesCombineInfo seriesCombineInfo = hr7Var.f2952h;
        String id = seriesCombineInfo.getId();
        if (id == null) {
            id = "";
        }
        String string = StringsKt.x0(id).toString();
        if (ds5Var == null) {
            View view2 = vcbVar.d;
            view2.getClass();
            ds5Var = xz8.D(view2);
        }
        ds5 ds5Var2 = ds5Var;
        boolean z2 = seriesCombineInfo.isCollect() == 1;
        int i2 = (Intrinsics.b(hr7Var.a, "for_you") || z) ? R.drawable.icon_foryou_playlist_collect_unselected_16 : R.drawable.icon_collect_white_16;
        AppCompatImageView appCompatImageView = vcbVar.t;
        view.setEnabled(string.length() > 0);
        appCompatImageView.clearAnimation();
        appCompatImageView.setTag(Boolean.valueOf(z2));
        appCompatImageView.setImageResource(seriesCombineInfo.isCollect() == 1 ? R.drawable.icon_collect_yellow_16 : i2);
        goa.n(new vs2(string, seriesCombineInfo, vcbVar, i2, ds5Var2, hr7Var), view);
    }

    public static final JSONObject m(rt9 rt9Var) {
        cg6 cg6Var = cq8.b;
        return new JSONObject(b.h(new Pair("file", null), new Pair("methodName", null), new Pair("lineNumber", 0), new Pair("column", 0)));
    }

    public static ArrayList r(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new th4((String) entry.getKey(), (String) it.next()));
                }
            }
        }
        return arrayList;
    }

    public void B(w83 w83Var, StringBuilder sb) {
        int length = (sb.length() / 3) << 1;
        int length2 = sb.length() % 3;
        int length3 = ((StringBuilder) w83Var.f).length() + length;
        w83Var.d(length3);
        int i2 = ((v3a) w83Var.g).b - length3;
        if (length2 == 2) {
            sb.append((char) 0);
            while (sb.length() >= 3) {
                N(w83Var, sb);
            }
            if (w83Var.b()) {
                w83Var.e((char) 254);
            }
        } else if (i2 == 1 && length2 == 1) {
            while (sb.length() >= 3) {
                N(w83Var, sb);
            }
            if (w83Var.b()) {
                w83Var.e((char) 254);
            }
            w83Var.a--;
        } else {
            if (length2 != 0) {
                j2b.h("Unexpected case. Please report!");
                return;
            }
            while (sb.length() >= 3) {
                N(w83Var, sb);
            }
            if (i2 > 0 || w83Var.b()) {
                w83Var.e((char) 254);
            }
        }
        w83Var.b = 0;
    }

    @Override // defpackage.wx
    public void a(int i2, int[] iArr, LayoutDirection layoutDirection, xe2 xe2Var, int[] iArr2) {
        xe2Var.getClass();
        iArr.getClass();
        layoutDirection.getClass();
        iArr2.getClass();
        if (layoutDirection == LayoutDirection.Ltr) {
            androidx.compose.foundation.layout.a.a(i2, iArr, iArr2, false);
        } else {
            androidx.compose.foundation.layout.a.a(i2, iArr, iArr2, true);
        }
    }

    @Override // defpackage.zx
    public void b(xe2 xe2Var, int i2, int[] iArr, int[] iArr2) {
        xe2Var.getClass();
        iArr.getClass();
        iArr2.getClass();
        androidx.compose.foundation.layout.a.a(i2, iArr, iArr2, false);
    }

    @Override // defpackage.sk1
    public Object c(tr trVar) {
        Object objC = trVar.c(new xd8(ks5.class, Executor.class));
        objC.getClass();
        return xz8.B((Executor) objC);
    }

    @Override // defpackage.z3b
    public void g(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    @Override // defpackage.wx
    public float i() {
        return 0.0f;
    }

    @Override // defpackage.t83
    public void k(w83 w83Var) {
        StringBuilder sb = new StringBuilder();
        while (w83Var.b()) {
            char cA = w83Var.a();
            w83Var.a++;
            int iX = x(cA, sb);
            int length = ((StringBuilder) w83Var.f).length() + ((sb.length() / 3) << 1);
            w83Var.d(length);
            int i2 = ((v3a) w83Var.g).b - length;
            if (!w83Var.b()) {
                StringBuilder sb2 = new StringBuilder();
                if (sb.length() % 3 == 2 && (i2 < 2 || i2 > 2)) {
                    int length2 = sb.length();
                    sb.delete(length2 - iX, length2);
                    w83Var.a--;
                    iX = x(w83Var.a(), sb2);
                    w83Var.g = null;
                }
                while (sb.length() % 3 == 1 && ((iX <= 3 && i2 != 1) || iX > 3)) {
                    int length3 = sb.length();
                    sb.delete(length3 - iX, length3);
                    w83Var.a--;
                    iX = x(w83Var.a(), sb2);
                    w83Var.g = null;
                }
                break;
            }
            if (sb.length() % 3 == 0 && lu0.Y(w83Var.d, w83Var.a, z()) != z()) {
                w83Var.b = 0;
                break;
            }
        }
        B(w83Var, sb);
    }

    @Override // defpackage.mi2
    public void o(String str, String str2, long j, JSONObject jSONObject, Object obj, li2 li2Var) {
        k8a k8aVar = (k8a) obj;
        String strAddToTaskMap = Diagnosis.addToTaskMap(new ni2(str, jSONObject, k8aVar));
        if (strAddToTaskMap != null) {
            Diagnosis.startTcpPing(strAddToTaskMap, str, j, str2, k8aVar.b, k8aVar.m, k8aVar.n, k8aVar.d, k8aVar.e, k8aVar.f, k8aVar.g);
            StringBuilder sb = new StringBuilder("start tcpping ");
            sb.append(k8aVar.b);
            sb.append(":");
            sb.append(k8aVar.m);
            sb.append(", maxtimes: ");
            sb.append(k8aVar.d);
            sb.append(", timeout: ");
            sb.append(k8aVar.e);
            sb.append(", interval: ");
            y02.p(k8aVar.f, " by ", str2, " with netId: ", sb);
            sb.append(j);
            Log.c("Diagnosis", sb.toString());
        }
    }

    public String toString() {
        switch (this.a) {
            case 4:
                return "Arrangement#Center";
            default:
                return super.toString();
        }
    }

    public int x(char c, StringBuilder sb) {
        if (c == ' ') {
            sb.append((char) 3);
            return 1;
        }
        if (c >= '0' && c <= '9') {
            sb.append((char) (c - ','));
            return 1;
        }
        if (c >= 'A' && c <= 'Z') {
            sb.append((char) (c - '3'));
            return 1;
        }
        if (c < ' ') {
            sb.append((char) 0);
            sb.append(c);
            return 2;
        }
        if (c >= '!' && c <= '/') {
            sb.append((char) 1);
            sb.append((char) (c - '!'));
            return 2;
        }
        if (c >= ':' && c <= '@') {
            sb.append((char) 1);
            sb.append((char) (c - '+'));
            return 2;
        }
        if (c >= '[' && c <= '_') {
            sb.append((char) 1);
            sb.append((char) (c - 'E'));
            return 2;
        }
        if (c < '`' || c > 127) {
            sb.append("\u0001\u001e");
            return x((char) (c - 128), sb) + 2;
        }
        sb.append((char) 2);
        sb.append((char) (c - '`'));
        return 2;
    }

    public yu0 y(jz0 jz0Var, Map map) throws Throwable {
        int i2 = jz0Var.b;
        String str = jz0Var.c;
        HashMap map2 = new HashMap();
        map2.putAll(map);
        HashMap map3 = new HashMap();
        map3.put("Content-Type", "application/json; charset=utf-8");
        map3.put(HttpHeaders.CONTENT_LENGTH, MBridgeConstans.ENDCARD_URL_TYPE_PL);
        map2.putAll(map3);
        URL url = new URL(str);
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        int i3 = jz0Var.l.b;
        httpURLConnection.setConnectTimeout(i3);
        httpURLConnection.setReadTimeout(i3);
        boolean z = false;
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        "https".equals(url.getProtocol());
        try {
            for (String str2 : map2.keySet()) {
                httpURLConnection.setRequestProperty(str2, (String) map2.get(str2));
            }
            if (i2 == 0) {
                httpURLConnection.setRequestMethod("GET");
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("Unknown method type.");
                }
                httpURLConnection.setRequestMethod("POST");
            }
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == -1) {
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            }
            if (i2 == 4 || ((100 <= responseCode && responseCode < 200) || responseCode == 204 || responseCode == 304)) {
                yu0 yu0Var = new yu0(responseCode, r(httpURLConnection.getHeaderFields()), -1, null);
                httpURLConnection.disconnect();
                return yu0Var;
            }
            try {
                return new yu0(responseCode, r(httpURLConnection.getHeaderFields()), httpURLConnection.getContentLength(), new cn4(httpURLConnection));
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public int z() {
        return 1;
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 19:
                return Integer.valueOf((int) zznu.zzaq());
            case 20:
                return Long.valueOf(zznu.zzaf());
            case 21:
                return Long.valueOf(zznu.zzaj());
            default:
                return Integer.valueOf((int) zznu.zzu());
        }
    }

    public /* synthetic */ ql4(int i2) {
        this.a = i2;
    }

    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
    public void onUserEarnedReward(RewardItem rewardItem) {
    }

    @Override // defpackage.mi2
    public void w(String str, String str2, SocketFactory socketFactory, JSONObject jSONObject, ul4 ul4Var, li2 li2Var) {
    }
}
