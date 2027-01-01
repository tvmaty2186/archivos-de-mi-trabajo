package defpackage;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.w;
import com.android.billingclient.api.UserChoiceBillingListener;
import com.android.billingclient.api.UserChoiceDetails;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.facebook.react.runtime.ReactHostImpl;
import com.google.android.gms.internal.measurement.zznu;
import com.google.android.gms.internal.measurement.zzom;
import com.google.android.gms.internal.measurement.zzot;
import com.google.android.gms.internal.measurement.zzpl;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.g;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class s62 implements gp9, sq4, uu0, g, hz5, x35, vn, uj3, UserChoiceBillingListener, qv8, xw2, nw5, coa, ycc {
    public static s62 b;
    public static final s62 c = new s62(2);
    public final /* synthetic */ int a;

    public s62(j72 j72Var, w wVar) {
        this.a = 12;
    }

    public static boolean A(char c2) {
        return c2 == ' ' || c2 == '\t' || c2 == '\r' || c2 == '\n';
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    public static void D(gz2 gz2Var, String str, String str2, String str3, String str4, String str5, Throwable th, Integer num, Integer num2, Long l, Long l2, LinkedHashMap linkedHashMap, int i2) {
        String str6;
        String str7;
        Object objH;
        String str8;
        String str9;
        String absolutePath;
        Object objH2;
        Object objH3;
        Object objH4;
        gz2 gz2Var2 = (i2 & 1) != 0 ? null : gz2Var;
        if ((i2 & 2) == 0) {
            str6 = "bundle_download";
        } else if ((gz2Var2 != null ? gz2Var2.e : null) != null) {
            str6 = "bundle_download";
        } else {
            str6 = "unknown";
        }
        if ((i2 & 16) != 0) {
            switch (str2.hashCode()) {
                case -2128962183:
                    if (!str2.equals("start_now")) {
                        str7 = "system";
                    } else {
                        str7 = "foreground";
                    }
                    break;
                case -1594257912:
                    if (!str2.equals("enqueue")) {
                        str7 = "system";
                    } else {
                        str7 = "background";
                    }
                    break;
                case -1464807032:
                    if (!str2.equals("pause_queue")) {
                        str7 = "system";
                    } else {
                        str7 = "user";
                    }
                    break;
                case -1367724422:
                    if (!str2.equals("cancel")) {
                        str7 = "system";
                    } else {
                        str7 = "user";
                    }
                    break;
                case -309211200:
                    if (!str2.equals("promote")) {
                        str7 = "system";
                    } else {
                        str7 = "foreground";
                    }
                    break;
                case 108405416:
                    str7 = "retry";
                    if (!str2.equals("retry")) {
                        str7 = "system";
                    }
                    break;
                case 1843113599:
                    if (!str2.equals("resume_queue")) {
                        str7 = "system";
                    } else {
                        str7 = "user";
                    }
                    break;
                default:
                    str7 = "system";
                    break;
            }
        } else {
            str7 = str3;
        }
        Throwable th2 = (i2 & 128) != 0 ? null : th;
        Integer num3 = (i2 & 256) != 0 ? null : num;
        Integer num4 = (i2 & 512) != 0 ? null : num2;
        Long l3 = (i2 & 1024) != 0 ? null : l;
        Long l4 = (i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? null : l2;
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(Boolean.valueOf(ji1.v()));
        } catch (Throwable th3) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th3);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        Boolean bool = (Boolean) objH;
        LinkedHashMap linkedHashMapP = dv9.p(str4, str5, NotificationCompat.CATEGORY_EVENT, "file_download_error");
        linkedHashMapP.put("scene", str6);
        linkedHashMapP.put("phase", str);
        linkedHashMapP.put("operation", str2);
        linkedHashMapP.put("task_id", gz2Var2 != null ? gz2Var2.b() : "");
        if (gz2Var2 == null || (str8 = gz2Var2.a) == null) {
            str8 = "";
        }
        linkedHashMapP.put("url", str8);
        String str10 = gz2Var2 != null ? gz2Var2.a : null;
        if (str10 == null || str10.length() == 0) {
            str9 = "";
        } else {
            try {
                String host = new URI(str10).getHost();
                if (host == null) {
                    host = "";
                }
                objH4 = Result.m806constructorimpl(host);
            } catch (Throwable th4) {
                px8 px8Var3 = Result.Companion;
                objH4 = y02.h(th4);
            }
            if (Result.m812isFailureimpl(objH4)) {
                objH4 = "";
            }
            str9 = (String) objH4;
        }
        linkedHashMapP.put("host", str9);
        linkedHashMapP.put(DownloadModel.FILE_NAME, gz2Var2 != null ? gz2Var2.c : "");
        if (gz2Var2 == null || (absolutePath = gz2Var2.c().getAbsolutePath()) == null) {
            absolutePath = "";
        }
        linkedHashMapP.put("file_path", absolutePath);
        linkedHashMapP.put(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, gz2Var2 != null ? Integer.valueOf(gz2Var2.d) : null);
        linkedHashMapP.put("trigger", str7);
        linkedHashMapP.put("error_code", str4);
        linkedHashMapP.put("error_message", str5);
        linkedHashMapP.put("exception_type", th2 != null ? th2.getClass().getSimpleName() : "");
        linkedHashMapP.put("retry_count", num3);
        linkedHashMapP.put("retry_remaining", num4);
        linkedHashMapP.put(DownloadModel.DOWNLOADED_BYTES, l3);
        linkedHashMapP.put(DownloadModel.TOTAL_BYTES, l4);
        linkedHashMapP.put("duration_ms", null);
        linkedHashMapP.put("network_available", bool);
        linkedHashMapP.put("platform", "android");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("engine", "okdownload");
        if (gz2Var2 != null) {
            linkedHashMap2.put("dest_dir", gz2Var2.b.getAbsolutePath());
            linkedHashMap2.put("target_file_exists", Boolean.valueOf(gz2Var2.c().exists()));
            File fileC = gz2Var2.c();
            if (!fileC.exists()) {
                fileC = null;
            }
            linkedHashMap2.put("target_file_length", Long.valueOf(fileC != null ? fileC.length() : 0L));
            Object obj = gz2Var2.e;
            String string = obj != null ? obj.toString() : null;
            linkedHashMap2.put("tag", string != null ? string : "");
        }
        linkedHashMap2.putAll(linkedHashMap);
        linkedHashMapP.put("platform_extra", linkedHashMap2);
        try {
            objH2 = Result.m806constructorimpl(qc4.a.toJson(linkedHashMapP));
        } catch (Throwable th5) {
            px8 px8Var4 = Result.Companion;
            objH2 = y02.h(th5);
        }
        String string2 = linkedHashMapP.toString();
        if (Result.m812isFailureimpl(objH2)) {
            objH2 = string2;
        }
        String str11 = (String) objH2;
        zy5.a.f("CMSRN-DownloadReport", "reportError " + str11);
        try {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("_err_code", "-99007");
            linkedHashMap3.put("_err_info", str11);
            lt8.a.I("m_custom_log", "bundle_download", linkedHashMap3);
            objH3 = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th6) {
            px8 px8Var5 = Result.Companion;
            objH3 = y02.h(th6);
        }
        Result.m805boximpl(objH3);
    }

    public static void E(Activity activity) {
        View viewP;
        int iHashCode = activity.hashCode();
        HashMap map = null;
        if (!st1.a.contains(hk6.class)) {
            try {
                map = hk6.e;
            } catch (Throwable th) {
                st1.a(hk6.class, th);
            }
        }
        Integer numValueOf = Integer.valueOf(iHashCode);
        Object hk6Var = map.get(numValueOf);
        if (hk6Var == null) {
            hk6Var = new hk6(activity);
            map.put(numValueOf, hk6Var);
        }
        hk6 hk6Var2 = (hk6) hk6Var;
        Set set = st1.a;
        if (set.contains(hk6.class)) {
            return;
        }
        try {
            if (set.contains(hk6Var2)) {
                return;
            }
            try {
                if (!hk6Var2.d.getAndSet(true) && (viewP = rv.P((Activity) hk6Var2.c.get())) != null) {
                    ViewTreeObserver viewTreeObserver = viewP.getViewTreeObserver();
                    if (viewTreeObserver.isAlive()) {
                        viewTreeObserver.addOnGlobalFocusChangeListener(hk6Var2);
                        return;
                    }
                    return;
                    st1.a(hk6.class, th);
                }
            } catch (Throwable th2) {
                st1.a(hk6Var2, th2);
            }
        } catch (Throwable th3) {
            st1.a(hk6.class, th3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0045  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void g(String str, HashMap map, String str2) {
        HashMap map2 = hk6.e;
        switch (str.hashCode()) {
            case 3585:
                if (str.equals("r3")) {
                    str2 = (!d.y(str2, "m", false) && !d.y(str2, "b", false) && !d.y(str2, "ge", false)) ? "f" : "m";
                }
                break;
            case 3586:
                if (str.equals("r4")) {
                    str2 = new Regex("[^a-z]+").replace(str2, "");
                }
                break;
            case 3587:
                if (str.equals("r5")) {
                    str2 = new Regex("[^a-z]+").replace(str2, "");
                }
                break;
            case 3588:
                if (str.equals("r6") && StringsKt.M(str2, "-", false)) {
                    str2 = ((String[]) new Regex("-").split(str2, 0).toArray(new String[0]))[0];
                }
                break;
        }
        map.put(str, str2);
    }

    public static gn0 v(ut4 ut4Var, Object obj) {
        gn0 gn0Var = new gn0(ut4Var.b.toString(), ut4Var.f4322h, ut4Var.f4323i, ut4Var.g, null, null);
        gn0Var.g = obj;
        return gn0Var;
    }

    public static gn0 z(ut4 ut4Var, Object obj) {
        px0 px0Var;
        String name;
        c48 c48Var = ut4Var.p;
        if (c48Var != null) {
            px0 px0VarB = c48Var.b();
            name = c48Var.getClass().getName();
            px0Var = px0VarB;
        } else {
            px0Var = null;
            name = null;
        }
        gn0 gn0Var = new gn0(ut4Var.b.toString(), ut4Var.f4322h, ut4Var.f4323i, ut4Var.g, px0Var, name);
        gn0Var.g = obj;
        return gn0Var;
    }

    @Override // defpackage.sq4
    public xx1 B() {
        return new xx1(cd1.k(new rx1(cd1.k(new qx1(Color.parseColor("#FFEBE0"), 0.0f), new qx1(Color.parseColor("#FFC6A9"), 0.5f), new qx1(Color.parseColor("#FFC6A9"), 1.0f)), CustomBackgroundLinearDrawable$Angle.TOP_BOTTOM)), 0.0f, null, 0.0f, 0.0f, null, 0.0f, 0.0f, EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_DESTROYED_VALUE);
    }

    public void C(int i2, Object obj, String str, kq5 kq5Var, Throwable th) {
        String strU = u(obj, str, kq5Var, th);
        if (strU.length() <= 1000) {
            Log.println(i2, "BidMachineLog", strU);
            return;
        }
        int length = (strU.length() + 999) / 1000;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int i5 = i4 + 1000;
            Log.println(i2, "BidMachineLog", strU.substring(i4, Math.min(strU.length(), i5)));
            i3++;
            i4 = i5;
        }
    }

    @Override // defpackage.uu0
    public Class a() {
        return InputStream.class;
    }

    @Override // defpackage.hz5
    public void b(kq5 kq5Var) {
        C(3, null, null, kq5Var, null);
    }

    @Override // defpackage.hz5
    public void c(Throwable th) {
        C(5, null, null, null, th);
    }

    @Override // defpackage.uj3
    public Object create() {
        return new ArrayList();
    }

    @Override // defpackage.hz5
    public void d(Object obj, String str) {
        C(3, obj, str, null, null);
    }

    @Override // defpackage.hz5
    public void e(kq5 kq5Var) {
        C(6, null, null, kq5Var, null);
    }

    @Override // defpackage.hz5
    public void f(Object obj, Throwable th) {
        C(5, obj, null, null, th);
    }

    @Override // defpackage.gp9
    public boolean h(Object obj, Object obj2) {
        return false;
    }

    @Override // defpackage.sq4
    public Drawable i() {
        Drawable drawableH = ji1.h(R.drawable.item_icon_vip_ad_light);
        drawableH.getClass();
        return drawableH;
    }

    @Override // defpackage.hz5
    public void j(Object obj, kq5 kq5Var) {
        C(5, obj, null, kq5Var, null);
    }

    @Override // defpackage.sq4
    public int k() {
        return Color.parseColor("#5F1D12");
    }

    @Override // defpackage.hz5
    public void l(vya vyaVar) {
        C(5, null, null, vyaVar, null);
    }

    @Override // defpackage.nw5
    public void load() {
        synchronized (bh7.f) {
            Object obj = bh7.g;
            synchronized (obj) {
                if (bh7.f351h) {
                    return;
                }
                long jB = bh7.b();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    bh7.f352i = jB;
                    bh7.f351h = true;
                }
            }
        }
    }

    @Override // defpackage.sq4
    public ColorDrawable m() {
        return new ColorDrawable(Color.parseColor("#33FFFFFF"));
    }

    @Override // defpackage.hz5
    public void n(Throwable th) {
        C(6, null, null, null, th);
    }

    @Override // defpackage.hz5
    public void o(String str) {
        C(5, null, str, null, null);
    }

    @Override // defpackage.hz5
    public void p(String str) {
        C(6, null, str, null, null);
    }

    @Override // defpackage.hz5
    public void q(String str) {
        C(3, null, str, null, null);
    }

    @Override // defpackage.sq4
    public int r() {
        return Color.parseColor("#B25F1D12");
    }

    @Override // defpackage.hz5
    public void s(Object obj, kq5 kq5Var) {
        C(3, obj, null, kq5Var, null);
    }

    @Override // defpackage.hz5
    public void t(Object obj, kq5 kq5Var) {
        C(6, obj, null, kq5Var, null);
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return "NeverEqualPolicy";
            default:
                return super.toString();
        }
    }

    public String u(Object obj, String str, kq5 kq5Var, Throwable th) {
        StringBuilder sb = new StringBuilder();
        if (obj != null) {
            sb.append("[");
            sb.append(obj);
            sb.append("] ");
        }
        if (str != null) {
            sb.append(str);
        } else if (kq5Var != null) {
            sb.append((String) kq5Var.get());
        }
        if (th != null) {
            if (sb.length() != 0) {
                sb.append("\n");
            }
            StringWriter stringWriter = new StringWriter(256);
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
            th.printStackTrace(printWriter);
            printWriter.flush();
            sb.append(stringWriter.toString());
        }
        return sb.toString();
    }

    @Override // com.android.billingclient.api.UserChoiceBillingListener
    public void userSelectedAlternativeBilling(UserChoiceDetails userChoiceDetails) {
        userChoiceDetails.getClass();
        opb.e().g("alternativeBilling", new b17(0, null, userChoiceDetails.getExternalTransactionToken()));
    }

    @Override // defpackage.hz5
    public void w() {
        C(5, "SessionManager", "Context not attached", null, null);
    }

    @Override // defpackage.vn
    public TimeInterpolator x() {
        return new AccelerateDecelerateInterpolator();
    }

    @Override // defpackage.sq4
    public int y() {
        return Color.parseColor("#401A06");
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 19:
                return Boolean.valueOf(zzom.zza());
            case 20:
                return Long.valueOf(zznu.zzan());
            case 21:
                return Double.valueOf(zzot.zza());
            case 22:
                return Integer.valueOf((int) zznu.zzp());
            default:
                return Boolean.valueOf(zzpl.zzb());
        }
    }

    public /* synthetic */ s62(int i2) {
        this.a = i2;
    }

    public s62(ReactHostImpl reactHostImpl) {
        this.a = 15;
    }

    @Override // defpackage.uu0
    public Object d(byte[] bArr) {
        return new ByteArrayInputStream(bArr);
    }

    public static jl9 w(Uri uri) {
        return new jl9(uri.toString());
    }

    @Override // defpackage.nw5
    public void cancelLoad() {
    }
}
