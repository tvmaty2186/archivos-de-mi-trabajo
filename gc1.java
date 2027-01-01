package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.cms.ad.sdk.api.ConfigUpdateListener;
import com.cms.ad.sdk.core.AdSdkCoreKt;
import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.appevents.iap.e;
import com.facebook.appevents.iap.j;
import com.facebook.j0;
import com.google.android.gms.internal.measurement.zznu;
import com.google.android.gms.internal.measurement.zzob;
import com.google.android.gms.internal.measurement.zzpq;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.newleaf.app.android.victor.ad.AdReportInfo;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.cmsAd.c;
import com.newleaf.app.android.victor.bean.ActivityInfo;
import com.newleaf.app.android.victor.bean.NegativeFeedBackInfo;
import com.newleaf.app.android.victor.bean.NegativeFeedBackPanelInfo;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.newleaf.app.android.victor.hall.bean.NegativeFeedBackBookInfo;
import com.newleaf.app.android.victor.hall.discover.dialog.NegativeFeedBackDialog;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.newleaf.app.android.victor.player.bean.BaseEpisodeEntity;
import defpackage.ki1;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.collections.b;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gc1 implements g, Continuation, t83, w35, x35, iza, yo1, ConfigUpdateListener, ycc {
    public static final gc1 b = new gc1(0);
    public static final /* synthetic */ gc1 c = new gc1(2);
    public static final gc1 d = new gc1(3);
    public static final /* synthetic */ gc1 e = new gc1(4);
    public final /* synthetic */ int a;

    public /* synthetic */ gc1(int i2) {
        this.a = i2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001a A[Catch: all -> 0x0020, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:13:0x001a, B:11:0x0014, B:8:0x0010), top: B:91:0x0003, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0155  */
    /* JADX WARN: Code duplicated, block: B:71:0x015b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0171 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0184 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static e b(Context context) {
        j jVarJ;
        j jVar;
        Class cls;
        Class<?> cls2;
        Class<?> cls3;
        Object objE;
        e eVar;
        Object objE2;
        Object objE3;
        synchronized (j.g) {
            if (st1.a.contains(j.class)) {
                jVarJ = null;
                if (jVarJ == null) {
                    jVarJ = mk3.j();
                }
                jVar = jVarJ;
            } else {
                try {
                    jVarJ = j.f894h;
                } catch (Throwable th) {
                    st1.a(j.class, th);
                    jVarJ = null;
                }
                if (jVarJ == null) {
                    jVarJ = mk3.j();
                }
                jVar = jVarJ;
            }
            throw th;
        }
        if (jVar == null) {
            return null;
        }
        Class<?> clsA = InAppPurchaseUtils.a("com.android.billingclient.api.BillingClient");
        Class<?> clsA2 = InAppPurchaseUtils.a("com.android.billingclient.api.Purchase");
        Class<?> clsA3 = InAppPurchaseUtils.a("com.android.billingclient.api.Purchase$PurchasesResult");
        Class<?> clsA4 = InAppPurchaseUtils.a("com.android.billingclient.api.SkuDetails");
        Class<?> clsA5 = InAppPurchaseUtils.a("com.android.billingclient.api.PurchaseHistoryRecord");
        Class<?> clsA6 = InAppPurchaseUtils.a("com.android.billingclient.api.SkuDetailsResponseListener");
        Class<?> clsA7 = InAppPurchaseUtils.a("com.android.billingclient.api.PurchaseHistoryResponseListener");
        if (clsA == null || clsA3 == null || clsA2 == null || clsA4 == null || clsA6 == null || clsA5 == null || clsA7 == null) {
            e.b();
            return null;
        }
        Method methodD = InAppPurchaseUtils.d(clsA, "queryPurchases", String.class);
        Method methodD2 = InAppPurchaseUtils.d(clsA3, "getPurchasesList", new Class[0]);
        Method methodD3 = InAppPurchaseUtils.d(clsA2, "getOriginalJson", new Class[0]);
        Method methodD4 = InAppPurchaseUtils.d(clsA4, "getOriginalJson", new Class[0]);
        Method methodD5 = InAppPurchaseUtils.d(clsA5, "getOriginalJson", new Class[0]);
        if (st1.a.contains(jVar)) {
            cls = null;
        } else {
            try {
                cls = jVar.a;
            } catch (Throwable th2) {
                st1.a(jVar, th2);
                cls = null;
            }
        }
        Method methodD6 = InAppPurchaseUtils.d(clsA, "querySkuDetailsAsync", cls, clsA6);
        Method methodD7 = InAppPurchaseUtils.d(clsA, "queryPurchaseHistoryAsync", String.class, clsA7);
        if (methodD == null || methodD2 == null || methodD3 == null || methodD4 == null || methodD5 == null || methodD6 == null || methodD7 == null) {
            e.b();
            return null;
        }
        Class<?> clsA8 = InAppPurchaseUtils.a("com.android.billingclient.api.BillingClient$Builder");
        Class<?> clsA9 = InAppPurchaseUtils.a("com.android.billingclient.api.PurchasesUpdatedListener");
        if (clsA8 != null && clsA9 != null) {
            Method methodD8 = InAppPurchaseUtils.d(clsA, "newBuilder", Context.class);
            Method methodD9 = InAppPurchaseUtils.d(clsA8, "enablePendingPurchases", new Class[0]);
            Method methodD10 = InAppPurchaseUtils.d(clsA8, "setListener", clsA9);
            cls2 = clsA4;
            Method methodD11 = InAppPurchaseUtils.d(clsA8, "build", new Class[0]);
            if (methodD8 != null && methodD9 != null && methodD10 != null && methodD11 != null && (objE2 = InAppPurchaseUtils.e(clsA, methodD8, null, context)) != null) {
                clsA = clsA;
                cls3 = clsA5;
                Object objE4 = InAppPurchaseUtils.e(clsA8, methodD10, objE2, Proxy.newProxyInstance(clsA9.getClassLoader(), new Class[]{clsA9}, new cw4(0)));
                objE = (objE4 == null || (objE3 = InAppPurchaseUtils.e(clsA8, methodD9, objE4, new Object[0])) == null) ? null : InAppPurchaseUtils.e(clsA8, methodD11, objE3, new Object[0]);
            }
            if (objE == null) {
                e.b();
                return null;
            }
            eVar = new e(objE, clsA, cls2, cls3, clsA6, clsA7, methodD4, methodD5, methodD6, methodD7, jVar);
            if (!st1.a.contains(e.class)) {
                try {
                    e.m = eVar;
                } catch (Throwable th3) {
                    st1.a(e.class, th3);
                }
            }
            if (!st1.a.contains(e.class)) {
                try {
                    return e.m;
                } catch (Throwable th4) {
                    st1.a(e.class, th4);
                }
            }
            return null;
        }
        cls2 = clsA4;
        cls3 = clsA5;
        if (objE == null) {
            e.b();
            return null;
        }
        eVar = new e(objE, clsA, cls2, cls3, clsA6, clsA7, methodD4, methodD5, methodD6, methodD7, jVar);
        if (!st1.a.contains(e.class)) {
            e.m = eVar;
        }
        if (!st1.a.contains(e.class)) {
            return e.m;
        }
        return null;
    }

    public static yk7 c(fkb fkbVar, dkb dkbVar) {
        Integer num;
        String activityUrl;
        xjb xjbVar = xjb.q;
        Boolean bool = fkbVar.b;
        Integer num2 = fkbVar.d;
        if (!Intrinsics.b(bool, Boolean.TRUE) && (num = fkbVar.c) != null) {
            ActivityInfo activityInfo = null;
            if (num.intValue() < 0) {
                num = null;
            }
            if (num != null) {
                int iIntValue = num.intValue();
                boolean z = dkbVar.a;
                if (iIntValue > 0 && !z) {
                    return new yjb(iIntValue);
                }
                ActivityInfo activityInfo2 = fkbVar.e;
                if (activityInfo2 != null && (activityUrl = activityInfo2.getActivityUrl()) != null && !StringsKt.V(activityUrl)) {
                    activityInfo = activityInfo2;
                }
                if ((iIntValue == 0 || z) && num2.intValue() > 0 && activityInfo != null && !dkbVar.b) {
                    return new zjb(activityInfo, num2.intValue());
                }
            }
        }
        return xjbVar;
    }

    public static ByteArrayInputStream d(String str) {
        if (!str.startsWith("data:image")) {
            zg0.p("Not a valid image data URL.");
            return null;
        }
        int iIndexOf = str.indexOf(44);
        if (iIndexOf == -1) {
            zg0.p("Missing comma in data URL.");
            return null;
        }
        if (str.substring(0, iIndexOf).endsWith(";base64")) {
            return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
        }
        zg0.p("Not a base64 image data URL.");
        return null;
    }

    public static ConcurrentHashMap e() {
        if (st1.a.contains(e.class)) {
            return null;
        }
        try {
            return e.o;
        } catch (Throwable th) {
            st1.a(e.class, th);
            return null;
        }
    }

    public static final ec1 f(xb3 xb3Var, View view, View view2) {
        if (st1.a.contains(gc1.class)) {
            return null;
        }
        try {
            ec1 ec1Var = new ec1();
            ec1Var.a = xb3Var;
            ec1Var.b = new WeakReference(view2);
            ec1Var.c = new WeakReference(view);
            ec1Var.d = m9b.f(view2);
            ec1Var.e = true;
            return ec1Var;
        } catch (Throwable th) {
            st1.a(gc1.class, th);
            return null;
        }
    }

    public static final fc1 g(xb3 xb3Var, View view, AdapterView adapterView) {
        if (st1.a.contains(gc1.class)) {
            return null;
        }
        try {
            fc1 fc1Var = new fc1();
            fc1Var.a = xb3Var;
            fc1Var.b = new WeakReference(adapterView);
            fc1Var.c = new WeakReference(view);
            fc1Var.d = adapterView.getOnItemClickListener();
            fc1Var.e = true;
            return fc1Var;
        } catch (Throwable th) {
            st1.a(gc1.class, th);
            return null;
        }
    }

    public static ConcurrentHashMap h() {
        if (st1.a.contains(e.class)) {
            return null;
        }
        try {
            return e.q;
        } catch (Throwable th) {
            st1.a(e.class, th);
            return null;
        }
    }

    public static ConcurrentHashMap i() {
        if (st1.a.contains(e.class)) {
            return null;
        }
        try {
            return e.p;
        } catch (Throwable th) {
            st1.a(e.class, th);
            return null;
        }
    }

    public static final void j(xb3 xb3Var, View view, View view2) {
        if (st1.a.contains(gc1.class)) {
            return;
        }
        try {
            xb3Var.getClass();
            String str = xb3Var.a;
            xj6 xj6Var = kc1.f;
            Bundle bundleK = xj6.k(xb3Var, view, view2);
            b.o(bundleK);
            j0.d().execute(new im0(12, str, bundleK));
        } catch (Throwable th) {
            st1.a(gc1.class, th);
        }
    }

    public static void l(final FragmentActivity fragmentActivity, final List list, final on4 on4Var, final String str, final xc xcVar, final uc ucVar, final AdReportInfo adReportInfo, ki kiVar) {
        Map mapD;
        int convertFree;
        str.getClass();
        if (on4Var == null) {
            return;
        }
        if (kiVar != null) {
            String book_id = on4Var.getBook_id();
            BaseEpisodeEntity baseEpisodeEntity = on4Var instanceof BaseEpisodeEntity ? (BaseEpisodeEntity) on4Var : null;
            mapD = kiVar.c(book_id, baseEpisodeEntity != null ? baseEpisodeEntity.getAd_strategy_report_info() : null, null);
        } else {
            mapD = null;
        }
        if (mapD == null) {
            mapD = b.d();
        }
        final Map map = mapD;
        AdvUnlockEntity advUnlock = on4Var.getAdvUnlock();
        if (Intrinsics.b(advUnlock != null ? advUnlock.getSource() : null, "api")) {
            convertFree = 1;
        } else {
            convertFree = adReportInfo != null ? adReportInfo.getConvertFree() : 0;
        }
        final int i2 = convertFree;
        dv9.v("adInfo chapterId=", on4Var.getChapter_id(), "adUnlock");
        wg.c.h().a(fragmentActivity, "chap_play_scene", "player", false, new Function0() { // from class: com.newleaf.app.android.victor.player.newunlock.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ki1.C(AdSdkCoreKt.getCoroutineMainScope(), null, null, new AdUnlockPriorityHelper$showAdUnlockByPriority$1$1(list, fragmentActivity, on4Var, str, xcVar, adReportInfo, i2, ucVar, map, 20002, null), 3);
                return Unit.a;
            }
        }, null);
    }

    public static NegativeFeedBackDialog m(w wVar, NegativeFeedBackBookInfo negativeFeedBackBookInfo, Function1 function1, iw3 iw3Var) {
        List<NegativeFeedBackPanelInfo> arrayList;
        String title;
        NegativeFeedBackDialog negativeFeedBackDialog = new NegativeFeedBackDialog();
        Bundle bundle = new Bundle();
        k kVar = k.k;
        NegativeFeedBackInfo bookFeedbackInfo = kVar.r().getBookFeedbackInfo();
        if (bookFeedbackInfo == null || (arrayList = bookFeedbackInfo.getList()) == null) {
            arrayList = new ArrayList<>();
        }
        NegativeFeedBackInfo bookFeedbackInfo2 = kVar.r().getBookFeedbackInfo();
        if (bookFeedbackInfo2 == null || (title = bookFeedbackInfo2.getTitle()) == null) {
            title = "";
        }
        NegativeFeedBackInfo bookFeedbackInfo3 = kVar.r().getBookFeedbackInfo();
        String asianDrama = bookFeedbackInfo3 != null ? bookFeedbackInfo3.getAsianDrama() : null;
        bundle.putString("key_reason_title", title);
        bundle.putString("asian_drama", asianDrama);
        bundle.putSerializable(ModuleConfig.BOOK_INFO, negativeFeedBackBookInfo);
        bundle.putSerializable("negative_feedback_options", new ArrayList(arrayList));
        negativeFeedBackDialog.setArguments(bundle);
        negativeFeedBackDialog.f2014i = function1;
        negativeFeedBackDialog.f2013h = iw3Var;
        if (wVar == null) {
            return negativeFeedBackDialog;
        }
        if (wVar.J || wVar.N()) {
            return null;
        }
        try {
            negativeFeedBackDialog.show(wVar, "NegativeFeedBackDialog");
            return negativeFeedBackDialog;
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
            return negativeFeedBackDialog;
        }
    }

    public static boolean p() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    @Override // defpackage.iza
    public int a(Object obj) {
        return ((zg6) obj).k();
    }

    @Override // defpackage.yo1
    public void accept(Object obj) {
        bh7.C(new OnErrorNotImplementedException((Throwable) obj));
    }

    @Override // defpackage.t83
    public void k(w83 w83Var) {
        StringBuilder sb;
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) 0);
        while (true) {
            boolean zB = w83Var.b();
            sb = (StringBuilder) w83Var.f;
            if (!zB) {
                break;
            }
            sb2.append(w83Var.a());
            int i2 = w83Var.a + 1;
            w83Var.a = i2;
            if (lu0.Y(w83Var.d, i2, 5) != 5) {
                w83Var.b = 0;
                break;
            }
        }
        int length = sb2.length() - 1;
        int length2 = sb.length() + length + 1;
        w83Var.d(length2);
        boolean z = ((v3a) w83Var.g).b - length2 > 0;
        if (w83Var.b() || z) {
            if (length <= 249) {
                sb2.setCharAt(0, (char) length);
            } else if (length > 1555) {
                j2b.h("Message length not in valid ranges: ".concat(String.valueOf(length)));
                return;
            } else {
                sb2.setCharAt(0, (char) ((length / 250) + 249));
                sb2.insert(1, (char) (length % 250));
            }
        }
        int length3 = sb2.length();
        for (int i3 = 0; i3 < length3; i3++) {
            int length4 = (((sb.length() + 1) * 149) % 255) + 1 + sb2.charAt(i3);
            if (length4 > 255) {
                length4 -= 256;
            }
            w83Var.e((char) length4);
        }
    }

    public void o(Bundle bundle) {
        Locale locale;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            String string = bundle.getString("_valueToSum");
            if (string != null) {
                double dDoubleValue = 0.0d;
                try {
                    Matcher matcher = Pattern.compile("[-+]*\\d+([.,]\\d+)*([.,]\\d+)?", 8).matcher(string);
                    if (matcher.find()) {
                        String strGroup = matcher.group(0);
                        try {
                            locale = j0.a().getResources().getConfiguration().locale;
                        } catch (Exception unused) {
                            locale = null;
                        }
                        if (locale == null) {
                            locale = Locale.getDefault();
                            locale.getClass();
                        }
                        dDoubleValue = NumberFormat.getNumberInstance(locale).parse(strGroup).doubleValue();
                    }
                } catch (ParseException unused2) {
                }
                bundle.putDouble("_valueToSum", dDoubleValue);
            }
            bundle.putString("_is_fb_codeless", "1");
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) throws IOException {
        if (task.isSuccessful()) {
            return (Bundle) task.getResult();
        }
        if (Log.isLoggable("Rpc", 3)) {
            "Error making request: ".concat(String.valueOf(task.getException()));
        }
        throw new IOException("SERVICE_NOT_AVAILABLE", task.getException());
    }

    @Override // com.cms.ad.sdk.api.ConfigUpdateListener
    public void update(String str) {
        str.getClass();
        if (str.length() > 0) {
            AdFromChannel adFromChannel = c.a;
            c.d = str;
            c.b();
        }
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 20:
                return Boolean.valueOf(zzob.zzb());
            case 21:
                return Integer.valueOf((int) zznu.zzay());
            case 22:
                return zznu.zzbk();
            default:
                return Boolean.valueOf(zzpq.zzb());
        }
    }
}
