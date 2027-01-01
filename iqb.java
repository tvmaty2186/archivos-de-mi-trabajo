package defpackage;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.measurement.internal.b;
import com.google.android.gms.tasks.OnSuccessListener;
import com.tiktok.util.TTConst;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class iqb implements gu8, OnSuccessListener, ofc, jhc {
    public final /* synthetic */ int a;
    public Object b;

    public /* synthetic */ iqb(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.jhc
    public void a(String str, String str2, Bundle bundle) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        b bVar = (b) this.b;
        if (!zIsEmpty) {
            bVar.zzl().R(new t01(this, str, str2, bundle, 17));
            return;
        }
        oec oecVar = bVar.l;
        if (oecVar != null) {
            odc odcVar = oecVar.f3800i;
            oec.e(odcVar);
            odcVar.g.b("AppId not known when logging event", str2);
        }
    }

    @Override // defpackage.ofc
    public void b(int i2, Throwable th, byte[] bArr) {
        odc odcVar;
        odc odcVar2;
        oec oecVar = (oec) this.b;
        if ((i2 != 200 && i2 != 204 && i2 != 304) || th != null) {
            odc odcVar3 = oecVar.f3800i;
            oec.e(odcVar3);
            odcVar3.j.c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i2), th);
            return;
        }
        ydc ydcVar = oecVar.f3799h;
        hhc hhcVar = oecVar.l;
        odc odcVar4 = oecVar.f3800i;
        oec.b(ydcVar);
        ydcVar.v.a(true);
        if (bArr == null || bArr.length == 0) {
            oec.e(odcVar4);
            odcVar4.n.a("Deferred Deep Link response empty.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr));
            String strOptString = jSONObject.optString("deeplink", "");
            if (TextUtils.isEmpty(strOptString)) {
                oec.e(odcVar4);
                odcVar4.n.a("Deferred Deep Link is empty.");
                return;
            }
            String strOptString2 = jSONObject.optString("gclid", "");
            String strOptString3 = jSONObject.optString("gbraid", "");
            String strOptString4 = jSONObject.optString("gad_source", "");
            double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
            Bundle bundle = new Bundle();
            oec.b(hhcVar);
            oec oecVar2 = (oec) hhcVar.b;
            if (TextUtils.isEmpty(strOptString)) {
                odcVar2 = odcVar4;
            } else {
                try {
                    odcVar2 = odcVar4;
                    try {
                        List<ResolveInfo> listQueryIntentActivities = oecVar2.a.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0);
                        if (listQueryIntentActivities != null && !listQueryIntentActivities.isEmpty()) {
                            if (!TextUtils.isEmpty(strOptString3)) {
                                bundle.putString("gbraid", strOptString3);
                            }
                            if (!TextUtils.isEmpty(strOptString4)) {
                                bundle.putString("gad_source", strOptString4);
                            }
                            bundle.putString("gclid", strOptString2);
                            bundle.putString("_cis", "ddp");
                            oecVar.p.l0(bundle, TTConst.TRACK_TYPE_AUTO, "_cmp");
                            if (TextUtils.isEmpty(strOptString) || !hhcVar.s0(strOptString, dOptDouble)) {
                                return;
                            }
                            oecVar2.a.sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
                            return;
                        }
                    } catch (JSONException e) {
                        e = e;
                        odcVar = odcVar2;
                        oec.e(odcVar);
                        odcVar.g.b("Failed to parse the Deferred Deep Link response. exception", e);
                    }
                } catch (JSONException e2) {
                    e = e2;
                    odcVar2 = odcVar4;
                }
            }
            oec.e(odcVar2);
            odcVar = odcVar2;
            try {
                odcVar.j.d("Deferred Deep Link validation failed. gclid, gbraid, deep link", strOptString2, strOptString3, strOptString);
            } catch (JSONException e3) {
                e = e3;
                oec.e(odcVar);
                odcVar.g.b("Failed to parse the Deferred Deep Link response. exception", e);
            }
        } catch (JSONException e4) {
            e = e4;
            odcVar = odcVar4;
        }
    }

    @Override // defpackage.gu8
    public void onError(eb3 eb3Var) {
        eb3Var.getClass();
        syb sybVar = (syb) this.b;
        sybVar.g.b(sybVar, eb3Var);
    }

    @Override // defpackage.qx8
    public void onSuccess(Object obj) {
        switch (this.a) {
            case 2:
                String str = (String) obj;
                str.getClass();
                gra.a(new pxb((syb) this.b, str, 0));
                break;
            default:
                AppSetIdInfo appSetIdInfo = (AppSetIdInfo) obj;
                if (appSetIdInfo.getScope() == 2) {
                    ((h93) this.b).a = appSetIdInfo.getId();
                }
                break;
        }
    }
}
