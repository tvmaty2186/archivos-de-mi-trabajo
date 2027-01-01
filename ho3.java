package defpackage;

import android.app.ApplicationExitInfo;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.ActivityResult;
import com.android.billingclient.api.BillingProgramAvailabilityDetails;
import com.android.billingclient.api.BillingProgramAvailabilityListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.InAppMessageResponseListener;
import com.android.billingclient.api.InAppMessageResult;
import com.android.billingclient.api.LaunchExternalLinkResponseListener;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.paylib.iap.a;
import com.newleaf.app.android.victor.paylib.iap.d;
import com.newleaf.app.android.victor.paylib.webpay.WebPayConfig;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.unity3d.ads.adplayer.FullScreenWebViewDisplay;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ho3 implements OnFailureListener, sk1, ic3, hi3, q44, ju0, y9, Continuation, InAppMessageResponseListener, BillingProgramAvailabilityListener, LaunchExternalLinkResponseListener {
    public final /* synthetic */ int a;

    public /* synthetic */ ho3(int i2) {
        this.a = i2;
    }

    public static /* bridge */ /* synthetic */ ApplicationExitInfo d(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* synthetic */ void f(int i2, String str) {
        throw new IllegalArgumentException(str + i2);
    }

    public static /* synthetic */ void g(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void h(String str) throws IOException {
        throw new IOException(str);
    }

    public static /* synthetic */ void i(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + obj4);
    }

    @Override // defpackage.q44
    public Object apply(Object obj) {
        switch (this.a) {
            case 15:
                xm5 xm5Var = (xm5) obj;
                return xm5Var.a + ": " + xm5Var.b;
            case 19:
                return (pga) obj;
            default:
                return (oga) obj;
        }
    }

    @Override // defpackage.ju0
    public ku0 b(Bundle bundle) {
        ox3 ox3Var = ox3.G;
        nx3 nx3Var = new nx3();
        if (bundle != null) {
            ClassLoader classLoader = lu0.class.getClassLoader();
            int i2 = iya.a;
            bundle.setClassLoader(classLoader);
        }
        String string = bundle.getString(Integer.toString(0, 36));
        String str = ox3Var.a;
        if (string == null) {
            string = str;
        }
        nx3Var.a = string;
        String string2 = bundle.getString(Integer.toString(1, 36));
        String str2 = ox3Var.b;
        if (string2 == null) {
            string2 = str2;
        }
        nx3Var.b = string2;
        String string3 = bundle.getString(Integer.toString(2, 36));
        String str3 = ox3Var.c;
        if (string3 == null) {
            string3 = str3;
        }
        nx3Var.c = string3;
        nx3Var.d = bundle.getInt(Integer.toString(3, 36), ox3Var.d);
        nx3Var.e = bundle.getInt(Integer.toString(4, 36), ox3Var.e);
        nx3Var.f = bundle.getInt(Integer.toString(5, 36), ox3Var.f);
        nx3Var.g = bundle.getInt(Integer.toString(6, 36), ox3Var.g);
        String string4 = bundle.getString(Integer.toString(7, 36));
        String str4 = ox3Var.f3848i;
        if (string4 == null) {
            string4 = str4;
        }
        nx3Var.f3762h = string4;
        Metadata metadata = (Metadata) bundle.getParcelable(Integer.toString(8, 36));
        Metadata metadata2 = ox3Var.j;
        if (metadata == null) {
            metadata = metadata2;
        }
        nx3Var.f3763i = metadata;
        String string5 = bundle.getString(Integer.toString(9, 36));
        String str5 = ox3Var.k;
        if (string5 == null) {
            string5 = str5;
        }
        nx3Var.j = string5;
        String string6 = bundle.getString(Integer.toString(10, 36));
        String str6 = ox3Var.l;
        if (string6 == null) {
            string6 = str6;
        }
        nx3Var.k = string6;
        nx3Var.l = bundle.getInt(Integer.toString(11, 36), ox3Var.m);
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (true) {
            byte[] byteArray = bundle.getByteArray(ox3.c(i3));
            if (byteArray == null) {
                break;
            }
            arrayList.add(byteArray);
            i3++;
        }
        nx3Var.m = arrayList;
        nx3Var.n = (DrmInitData) bundle.getParcelable(Integer.toString(13, 36));
        nx3Var.o = bundle.getLong(Integer.toString(14, 36), ox3Var.p);
        nx3Var.p = bundle.getInt(Integer.toString(15, 36), ox3Var.q);
        nx3Var.q = bundle.getInt(Integer.toString(16, 36), ox3Var.r);
        nx3Var.r = bundle.getFloat(Integer.toString(17, 36), ox3Var.s);
        nx3Var.s = bundle.getInt(Integer.toString(18, 36), ox3Var.t);
        nx3Var.t = bundle.getFloat(Integer.toString(19, 36), ox3Var.u);
        nx3Var.u = bundle.getByteArray(Integer.toString(20, 36));
        nx3Var.v = bundle.getInt(Integer.toString(21, 36), ox3Var.w);
        Bundle bundle2 = bundle.getBundle(Integer.toString(22, 36));
        if (bundle2 != null) {
            nx3Var.w = new qd1(bundle2.getInt(Integer.toString(0, 36), -1), bundle2.getInt(Integer.toString(1, 36), -1), bundle2.getInt(Integer.toString(2, 36), -1), bundle2.getByteArray(Integer.toString(3, 36)));
        }
        nx3Var.x = bundle.getInt(Integer.toString(23, 36), ox3Var.y);
        nx3Var.y = bundle.getInt(Integer.toString(24, 36), ox3Var.z);
        nx3Var.z = bundle.getInt(Integer.toString(25, 36), ox3Var.A);
        nx3Var.A = bundle.getInt(Integer.toString(26, 36), ox3Var.B);
        nx3Var.B = bundle.getInt(Integer.toString(27, 36), ox3Var.C);
        nx3Var.C = bundle.getInt(Integer.toString(28, 36), ox3Var.D);
        nx3Var.D = bundle.getInt(Integer.toString(29, 36), ox3Var.E);
        return new ox3(nx3Var);
    }

    @Override // defpackage.sk1
    public Object c(tr trVar) {
        switch (this.a) {
            case 1:
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(trVar);
            case 2:
            case 3:
            default:
                return FirebaseSessionsRegistrar.getComponents$lambda$5(trVar);
            case 4:
                return FirebaseSessionsRegistrar.getComponents$lambda$0(trVar);
            case 5:
                return FirebaseSessionsRegistrar.getComponents$lambda$1(trVar);
            case 6:
                return FirebaseSessionsRegistrar.getComponents$lambda$2(trVar);
            case 7:
                return FirebaseSessionsRegistrar.getComponents$lambda$3(trVar);
            case 8:
                return FirebaseSessionsRegistrar.getComponents$lambda$4(trVar);
        }
    }

    @Override // defpackage.hi3
    public bi3[] createExtractors() {
        switch (this.a) {
            case 11:
                return new bi3[]{new qp3()};
            default:
                return new bi3[]{new gt3()};
        }
    }

    @Override // defpackage.y9
    public void onActivityResult(Object obj) {
        FullScreenWebViewDisplay.startForResult$lambda$12((ActivityResult) obj);
    }

    @Override // com.android.billingclient.api.BillingProgramAvailabilityListener
    public void onBillingProgramAvailabilityResponse(BillingResult billingResult, BillingProgramAvailabilityDetails billingProgramAvailabilityDetails) {
        switch (this.a) {
            case 25:
                billingResult.getClass();
                billingProgramAvailabilityDetails.getClass();
                rv.C("cms_pay", "checkExternalPaymentAvailable responseCode=" + billingResult.getResponseCode() + " and msg=" + billingResult.getDebugMessage());
                a.d = billingResult.getResponseCode() == 0;
                break;
            default:
                billingResult.getClass();
                billingProgramAvailabilityDetails.getClass();
                rv.C("cms_pay", "checkExternalContentAvailable responseCode=" + billingResult.getResponseCode() + " and msg=" + billingResult.getDebugMessage());
                if (billingResult.getResponseCode() != 0) {
                    pa4 pa4Var = d.g;
                    if (pa4Var != null) {
                        pa4Var.O();
                    }
                } else {
                    pa4 pa4Var2 = d.g;
                    if (pa4Var2 != null) {
                        pa4Var2.N();
                    }
                }
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        switch (this.a) {
            case 0:
                Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
                break;
            default:
                exc.getClass();
                Log.e("FirebaseInit", "获取 Firebase appInstanceId 失败", exc);
                c cVar = lt8.a;
                LinkedHashMap linkedHashMapO = jl5.o("app_instance_id", "");
                Unit unit = Unit.a;
                cVar.v0("m_custom_event", "app_instance_id_get", linkedHashMapO);
                break;
        }
    }

    @Override // com.android.billingclient.api.InAppMessageResponseListener
    public void onInAppMessageResponse(InAppMessageResult inAppMessageResult) {
        inAppMessageResult.getClass();
        if (inAppMessageResult.getResponseCode() == 0) {
            lt8.a.j0(0, "response");
        } else if (inAppMessageResult.getResponseCode() == 1) {
            lt8.a.j0(1, "response");
        }
    }

    @Override // com.android.billingclient.api.LaunchExternalLinkResponseListener
    public void onLaunchExternalLinkResponse(BillingResult billingResult) {
        String strValueOf;
        String product_id;
        billingResult.getClass();
        zy5.a.f("cms_pay", "US pay start launchExternalLink responseCode= " + billingResult.getResponseCode());
        int responseCode = billingResult.getResponseCode();
        if (responseCode != 0) {
            if (responseCode == 1) {
                d.a(102, ji1.o(R.string.purchase_failed), Integer.valueOf(billingResult.getResponseCode()));
                return;
            }
            c cVar = lt8.a;
            String str = "3014 " + billingResult.getResponseCode();
            cVar.getClass();
            c.s(cVar, str, "doGooglePay  --> launchExternalLink error", "pay", "", "", 0, 0, "", "", null, 512);
            d.a(101, billingResult.getDebugMessage(), Integer.valueOf(billingResult.getResponseCode()));
            return;
        }
        String str2 = d.f;
        SkuDetail skuDetail = d.c;
        String str3 = "";
        if (skuDetail == null || (strValueOf = String.valueOf(skuDetail.getGid())) == null) {
            strValueOf = "";
        }
        SkuDetail skuDetail2 = d.c;
        if (skuDetail2 != null && (product_id = skuDetail2.getProduct_id()) != null) {
            str3 = product_id;
        }
        d.b(4064, "3rd_pay_compliance_click", str2, strValueOf, str3);
        nc8 nc8Var = d.e;
        if (nc8Var != null) {
            nc8Var.G(d.b);
        }
        com.newleaf.app.android.victor.paylib.webpay.a aVar = com.newleaf.app.android.victor.paylib.webpay.a.f;
        WebPayConfig webPayConfig = d.b;
        webPayConfig.getClass();
        nc8 nc8Var2 = d.e;
        nc8Var2.getClass();
        aVar.d(webPayConfig, nc8Var2);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) throws IOException {
        Bundle bundle = (Bundle) task.getResult(IOException.class);
        if (bundle == null) {
            h("SERVICE_NOT_AVAILABLE");
            return null;
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            h("INSTANCE_ID_RESET");
            return null;
        }
        if (string3 != null) {
            h(string3);
            return null;
        }
        bundle.toString();
        new Throwable();
        h("SERVICE_NOT_AVAILABLE");
        return null;
    }

    public /* synthetic */ ho3(Object obj, int i2) {
        this.a = i2;
    }
}
