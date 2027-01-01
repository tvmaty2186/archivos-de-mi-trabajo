package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import com.applovin.impl.g3;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.mediation.h;
import com.tapjoy.TJAdUnitJSBridge;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ig6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f3020h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f3021i;
    public final /* synthetic */ Object j;

    public /* synthetic */ ig6(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
        this.f3020h = obj7;
        this.f3021i = obj8;
        this.j = obj9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.j;
        Object obj2 = this.f3021i;
        Object obj3 = this.f3020h;
        Object obj4 = this.g;
        Object obj5 = this.f;
        Object obj6 = this.e;
        Object obj7 = this.d;
        Object obj8 = this.c;
        Object obj9 = this.b;
        switch (i2) {
            case 0:
                ((MediationServiceImpl) obj9).a((g3) obj8, (h) obj7, (ViewGroup) obj6, (qr5) obj5, (Activity) obj4, (a.InterfaceC0023a) obj3, (Map) obj2, (Map) obj);
                break;
            default:
                ((TJAdUnitJSBridge) obj9).a((JSONObject) obj8, (JSONArray) obj7, (JSONObject) obj6, (String) obj5, (String) obj4, (String) obj3, (String) obj2, (String) obj);
                break;
        }
    }
}
