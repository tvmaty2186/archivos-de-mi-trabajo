package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.applovin.impl.i5;
import com.applovin.impl.mediation.MaxAdapterParametersImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.mediation.h;
import com.applovin.impl.sdk.l;
import com.applovin.impl.x4;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.dialog.web.H5PopupDialog;
import com.newleaf.app.android.victor.webReward.NativeProtocol;
import com.newleaf.app.android.victor.webReward.PopupParams;
import com.newleaf.app.android.victor.webReward.WebProtocol;
import com.newleaf.app.android.victor.webReward.c;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y96 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ y96(MediationServiceImpl mediationServiceImpl, x4 x4Var, h hVar, MaxAdapterParametersImpl maxAdapterParametersImpl, i5 i5Var, Activity activity) {
        this.a = 1;
        this.c = mediationServiceImpl;
        this.d = x4Var;
        this.e = hVar;
        this.f = maxAdapterParametersImpl;
        this.g = i5Var;
        this.b = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String resourceId;
        int i2 = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.b;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (i2) {
            case 0:
                ((MaxFullscreenAdImpl) obj6).a((String) obj5, (String) obj4, (Activity) obj3, (ViewGroup) obj2, (qr5) obj);
                break;
            case 1:
                ((MediationServiceImpl) obj6).a((x4) obj5, (h) obj4, (MaxAdapterParametersImpl) obj2, (i5) obj, (Activity) obj3);
                break;
            case 2:
                String str = (String) obj5;
                PopupParams popupParams = (PopupParams) obj4;
                Function1 function1 = (Function1) obj3;
                Function1 function2 = (Function1) obj2;
                WebProtocol webProtocol = (WebProtocol) obj;
                AtomicLong atomicLong = c.a;
                Activity activityB = a.b(c.b((Context) obj6));
                FragmentActivity fragmentActivity = activityB instanceof FragmentActivity ? (FragmentActivity) activityB : null;
                int i3 = 2;
                String str2 = "unable to open popup";
                if (fragmentActivity != null && !fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed() && !fragmentActivity.getSupportFragmentManager().N()) {
                    if (popupParams != null) {
                        try {
                            resourceId = popupParams.getResourceId();
                        } catch (Exception e) {
                            zy5 zy5Var = zy5.a;
                            yz0.D("openInPopup failed: ", e);
                        }
                    } else {
                        resourceId = null;
                    }
                    String version = popupParams != null ? popupParams.getVersion() : null;
                    String str3 = (String) function1.invoke("_page_name");
                    String str4 = (String) function1.invoke("_scene_name");
                    str.getClass();
                    str3.getClass();
                    str4.getClass();
                    H5PopupDialog h5PopupDialog = new H5PopupDialog();
                    Bundle bundle = new Bundle();
                    bundle.putString("popup_url", str);
                    bundle.putString("popup_resource_id", resourceId);
                    bundle.putString("popup_version", version);
                    bundle.putString("popup_page_name", str3);
                    bundle.putString("popup_scene_name", str4);
                    h5PopupDialog.setArguments(bundle);
                    w supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    h5PopupDialog.D(supportFragmentManager);
                    i3 = 1;
                    str2 = "success";
                }
                String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), i3, str2, webProtocol.getName(), null));
                json.getClass();
                function2.invoke(json);
                break;
            case 3:
                com.applovin.impl.mediation.ads.a.a((String) obj5, (String) obj4, (MaxAdFormat) obj6, (String) obj3, (l) obj2, (String) obj);
                break;
            default:
                ((h) obj6).a((MaxSignalProvider) obj5, (MaxAdapterSignalCollectionParameters) obj4, (Activity) obj3, (i5) obj2, (x4) obj);
                break;
        }
    }

    public /* synthetic */ y96(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i2) {
        this.a = i2;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
        this.f = obj5;
        this.g = obj6;
    }

    public /* synthetic */ y96(String str, String str2, MaxAdFormat maxAdFormat, String str3, l lVar, String str4) {
        this.a = 3;
        this.d = str;
        this.e = str2;
        this.c = maxAdFormat;
        this.b = str3;
        this.f = lVar;
        this.g = str4;
    }
}
