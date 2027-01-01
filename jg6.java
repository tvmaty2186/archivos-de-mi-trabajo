package defpackage;

import android.app.Activity;
import com.applovin.impl.c3;
import com.applovin.impl.g3;
import com.applovin.impl.mediation.MaxAdapterParametersImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.mediation.h;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jg6 implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ MediationServiceImpl b;
    public final /* synthetic */ h c;
    public final /* synthetic */ Activity d;
    public final /* synthetic */ a.InterfaceC0023a e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f3406h;

    public /* synthetic */ jg6(MediationServiceImpl mediationServiceImpl, g3 g3Var, h hVar, Activity activity, a.InterfaceC0023a interfaceC0023a, Map map, Map map2) {
        this.b = mediationServiceImpl;
        this.f = g3Var;
        this.c = hVar;
        this.d = activity;
        this.e = interfaceC0023a;
        this.g = map;
        this.f3406h = map2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.f3406h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        switch (i2) {
            case 0:
                c3 c3Var = (c3) obj;
                Activity activity = this.d;
                a.InterfaceC0023a interfaceC0023a = this.e;
                this.b.a(this.c, (String) obj3, (MaxAdapterParametersImpl) obj2, c3Var, activity, interfaceC0023a);
                break;
            default:
                this.b.a((g3) obj3, this.c, this.d, this.e, (Map) obj2, (Map) obj);
                break;
        }
    }

    public /* synthetic */ jg6(MediationServiceImpl mediationServiceImpl, h hVar, String str, MaxAdapterParametersImpl maxAdapterParametersImpl, c3 c3Var, Activity activity, a.InterfaceC0023a interfaceC0023a) {
        this.b = mediationServiceImpl;
        this.c = hVar;
        this.f = str;
        this.g = maxAdapterParametersImpl;
        this.f3406h = c3Var;
        this.d = activity;
        this.e = interfaceC0023a;
    }
}
