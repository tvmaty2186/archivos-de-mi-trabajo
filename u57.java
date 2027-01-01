package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebView;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.facebook.appevents.k;
import com.facebook.g;
import com.facebook.j0;
import com.facebook.q0;
import com.facebook.soloader.SoLoaderDSONotFoundError;
import com.facebook.soloader.SoLoaderULError;
import com.facebook.soloader.b;
import com.facebook.soloader.b0;
import com.facebook.soloader.u;
import com.google.android.gms.internal.measurement.zznu;
import com.google.android.gms.internal.measurement.zzoa;
import com.google.android.gms.internal.measurement.zzoh;
import com.google.android.material.navigation.NavigationBarView;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.bean.WatchTaskConfig;
import com.newleaf.app.android.victor.bean.WatchVideoTask;
import com.newleaf.app.android.victor.hall.PlayingDetailActivity;
import com.newleaf.app.android.victor.manager.q;
import com.newleaf.app.android.victor.player.realPlayer.f;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.text.StringsKt__StringsKt;
import org.chromium.support_lib_boundary.DropDataContentProviderBoundaryInterface;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class u57 implements dh6, vqb, a6c, w35, kl7, x35, qv8, fh6, yo8, u1a, zzb, ycc {
    public static u57 b;
    public static final String[] c = new String[0];
    public static final u57 d = new u57(3);
    public final /* synthetic */ int a;

    public /* synthetic */ u57(int i2) {
        this.a = i2;
    }

    public static final boolean g(String str, String str2) {
        HashSet hashSet = acb.e;
        o48 o48Var = o48.a;
        String str3 = null;
        if (!st1.a.contains(o48.class)) {
            try {
                LinkedHashMap linkedHashMap = o48.b;
                if (linkedHashMap.containsKey(str)) {
                    str3 = (String) linkedHashMap.get(str);
                }
            } catch (Throwable th) {
                st1.a(o48.class, th);
            }
        }
        if (str3 == null) {
            return false;
        }
        if (!str3.equals("other")) {
            try {
                j0.d().execute(new ng(str3, str2, 2));
            } catch (Exception unused) {
            }
        }
        return true;
    }

    public static void h(View view, View view2, String str) {
        HashSet hashSet;
        Field declaredField;
        Field declaredField2;
        Object obj;
        view.getClass();
        str.getClass();
        int iHashCode = view.hashCode();
        HashSet hashSet2 = acb.e;
        HashSet hashSet3 = null;
        if (st1.a.contains(acb.class)) {
            hashSet = null;
        } else {
            try {
                hashSet = acb.e;
            } catch (Throwable th) {
                st1.a(acb.class, th);
                hashSet = null;
            }
        }
        if (hashSet.contains(Integer.valueOf(iHashCode))) {
            return;
        }
        acb acbVar = new acb(view, view2, str);
        if (!st1.a.contains(m9b.class)) {
            try {
                try {
                    declaredField = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                    try {
                        declaredField2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");
                    } catch (ClassNotFoundException | NoSuchFieldException unused) {
                        declaredField2 = null;
                    }
                } catch (ClassNotFoundException | NoSuchFieldException unused2) {
                    declaredField = null;
                }
                if (declaredField == null || declaredField2 == null) {
                    view.setOnClickListener(acbVar);
                } else {
                    declaredField.setAccessible(true);
                    declaredField2.setAccessible(true);
                    try {
                        declaredField.setAccessible(true);
                        obj = declaredField.get(view);
                    } catch (IllegalAccessException unused3) {
                        obj = null;
                    }
                    if (obj == null) {
                        view.setOnClickListener(acbVar);
                    } else {
                        declaredField2.set(obj, acbVar);
                    }
                }
            } catch (Exception unused4) {
            } catch (Throwable th2) {
                st1.a(m9b.class, th2);
            }
        }
        if (!st1.a.contains(acb.class)) {
            try {
                hashSet3 = acb.e;
            } catch (Throwable th3) {
                st1.a(acb.class, th3);
            }
        }
        hashSet3.add(Integer.valueOf(iHashCode));
    }

    public static synchronized u57 i() {
        try {
            if (b == null) {
                b = new u57(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }

    public static void j(Context context, String str, String str2, String str3, sp4 sp4Var, String str4, int i2) {
        int i3 = PlayingDetailActivity.G;
        if ((i2 & 32) != 0) {
            str4 = "";
        }
        boolean z = (i2 & 64) == 0;
        context.getClass();
        str2.getClass();
        str4.getClass();
        Intent intent = new Intent(context, (Class<?>) PlayingDetailActivity.class);
        intent.putExtra("_pre_page_name", str);
        intent.putExtra(RequestParameters.POSITION, str2);
        intent.putExtra("playletEntity", (Serializable) sp4Var);
        intent.putExtra("report_info", str3);
        intent.putExtra("forURecommendReason", str4);
        if (z) {
            intent.addFlags(262144);
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    public static void k(String str, String str2, float[] fArr) {
        boolean zContains;
        boolean zContains2;
        f2a f2aVar = f2a.a;
        if (st1.a.contains(f2a.class)) {
            zContains = false;
        } else {
            try {
                str.getClass();
                zContains = f2a.c.contains(str);
            } catch (Throwable th) {
                st1.a(f2a.class, th);
                zContains = false;
            }
        }
        if (zContains) {
            k kVar = new k(j0.a(), (String) null);
            if (st1.a.contains(kVar)) {
                return;
            }
            try {
                Bundle bundle = new Bundle();
                bundle.putString("_is_suggested_event", "1");
                bundle.putString("_button_text", str2);
                kVar.d(bundle, str);
                return;
            } catch (Throwable th2) {
                st1.a(kVar, th2);
                return;
            }
        }
        if (st1.a.contains(f2a.class)) {
            zContains2 = false;
        } else {
            try {
                str.getClass();
                zContains2 = f2a.d.contains(str);
            } catch (Throwable th3) {
                st1.a(f2a.class, th3);
                zContains2 = false;
            }
        }
        if (zContains2) {
            Bundle bundle2 = new Bundle();
            try {
                bundle2.putString("event_name", str);
                JSONObject jSONObject = new JSONObject();
                StringBuilder sb = new StringBuilder();
                for (float f : fArr) {
                    sb.append(f);
                    sb.append(",");
                }
                jSONObject.put("dense", sb.toString());
                jSONObject.put("button_text", str2);
                bundle2.putString(TtmlNode.TAG_METADATA, jSONObject.toString());
                String str3 = q0.j;
                q0 q0VarT = g.t(null, String.format(Locale.US, "%s/suggested_events", Arrays.copyOf(new Object[]{j0.b()}, 1)), null, null);
                q0VarT.d = bundle2;
                q0VarT.c();
            } catch (JSONException unused) {
            }
        }
    }

    public static void l(String str, String str2, String str3, String str4, String str5, Integer num, Long l, int i2, int i3) {
        int i4;
        if ((i3 & 8) != 0) {
            str4 = null;
        }
        if ((i3 & 16) != 0) {
            str5 = null;
        }
        if ((i3 & 32) != 0) {
            num = -1;
        }
        if ((i3 & 64) != 0) {
            l = -1L;
        }
        if ((i3 & 128) != 0) {
            i2 = 0;
        }
        boolean z = (i3 & 256) == 0;
        LinkedHashMap linkedHashMapN = v10.n("_scene_name", str, "_page_name", str2);
        linkedHashMapN.put("_action", str3);
        if (str4 != null && str4.length() != 0) {
            linkedHashMapN.put("_story_id", str4);
        }
        if (str5 != null && str5.length() != 0) {
            linkedHashMapN.put("_chap_id", str5);
        }
        if (num.intValue() != -1) {
            linkedHashMapN.put("_chap_order_id", num);
        }
        if (l.longValue() != -1) {
            linkedHashMapN.put("session_id", l);
        }
        if (z) {
            com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
            String strE = com.newleaf.app.android.victor.util.g.e();
            zy5 zy5Var = zy5.a;
            zy5Var.f("FloatControl", "floating closeTime-->".concat(strE));
            if (strE.length() == 0) {
                i4 = 0;
            } else {
                List listSplit$default = StringsKt__StringsKt.split$default(strE, new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
                zy5Var.f("FloatControl", "floating closeTimeList-->" + listSplit$default);
                Iterator it = listSplit$default.iterator();
                i4 = 0;
                while (it.hasNext()) {
                    if (((String) it.next()).length() > 0) {
                        i4++;
                    }
                }
            }
            linkedHashMapN.put("close_times", Integer.valueOf(i4));
        }
        Lazy lazy = q.a;
        WatchTaskConfig watchTaskConfigD = q.d();
        linkedHashMapN.put("keep_duration", Long.valueOf(watchTaskConfigD != null ? watchTaskConfigD.getStatisticsMillisecond() : 0L));
        if (!str.equals("main_scene")) {
            linkedHashMapN.put("is_interactive_story", Integer.valueOf(i2));
        }
        if (q.e() != null) {
            WatchVideoTask watchVideoTaskE = q.e();
            linkedHashMapN.put("task_type", Integer.valueOf(watchVideoTaskE != null ? watchVideoTaskE.getCondition() : 0));
        }
        lt8.a.I("m_custom_event", "task_suspended_window", linkedHashMapN);
    }

    @Override // defpackage.u1a
    public void a(String str, String str2) {
        str2.getClass();
        f fVar = f.a;
        f.h(str);
    }

    @Override // defpackage.u1a
    public void b(String str, String str2) {
        f fVar = f.a;
        yz0.q("字体下载失败: ", str, ", 错误: ", str2, "SubtitleManager");
    }

    @Override // defpackage.yo8
    public boolean c(UnsatisfiedLinkError unsatisfiedLinkError, u[] uVarArr) {
        if (!(unsatisfiedLinkError instanceof SoLoaderULError) || (unsatisfiedLinkError instanceof SoLoaderDSONotFoundError)) {
            return false;
        }
        String soName = ((SoLoaderULError) unsatisfiedLinkError).getSoName();
        StringBuilder sb = new StringBuilder("Reunpacking NonApk UnpackingSoSources due to ");
        sb.append(unsatisfiedLinkError);
        sb.append(soName == null ? "" : ", retrying for specific library ".concat(soName));
        Log.e("SoLoader", sb.toString());
        for (u uVar : uVarArr) {
            if (uVar instanceof b0) {
                b0 b0Var = (b0) uVar;
                if (b0Var instanceof b) {
                    continue;
                } else {
                    try {
                        Log.e("SoLoader", "Runpacking " + b0Var.b());
                        b0Var.d(2);
                    } catch (Exception e) {
                        Log.e("SoLoader", "Encountered an exception while reunpacking " + b0Var.b() + " for library " + soName + ": ", e);
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override // defpackage.vqb
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.kl7
    public Object e(Uri uri, d22 d22Var) {
        return Long.valueOf(jya.R(new BufferedReader(new InputStreamReader(d22Var)).readLine()));
    }

    @Override // defpackage.vqb
    public String[] f() {
        return c;
    }

    @Override // defpackage.vqb
    public DropDataContentProviderBoundaryInterface getDropDataProvider() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.vqb
    public ProfileStoreBoundaryInterface getProfileStore() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.vqb
    public StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.vqb
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.fh6
    public boolean w(hh6 hh6Var, MenuItem menuItem) {
        int i2 = NavigationBarView.e;
        return false;
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 19:
                return zznu.zzbl();
            case 20:
                return Boolean.valueOf(zzoa.zza());
            case 21:
                return Integer.valueOf((int) zznu.zzq());
            default:
                return Boolean.valueOf(zzoh.zzd());
        }
    }

    public /* synthetic */ u57(int i2, View view) {
        this.a = i2;
    }

    @Override // defpackage.i1c
    public Object a() {
        return new s57(18);
    }

    @Override // defpackage.fh6
    public void v(hh6 hh6Var) {
    }

    @Override // defpackage.a6c
    public int d(Context context, int i2, int i3, int i4, int i5) {
        return i4;
    }
}
