package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.ViewGroup;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.adview.AppLovinFullscreenAdViewObserver;
import com.applovin.impl.h2;
import com.applovin.impl.i2;
import com.applovin.impl.j;
import com.applovin.impl.mediation.h;
import com.applovin.impl.r2;
import com.applovin.impl.s1;
import com.applovin.impl.x2;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.sdk.AppLovinAd;
import com.vungle.ads.internal.v2;
import io.adjoe.core.net.cf;
import io.adjoe.sdk.PlaytimeInitialisationListener;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.internal.o;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q4c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ q4c(r2 r2Var, Activity activity, AppLovinFullscreenAdViewObserver appLovinFullscreenAdViewObserver, ViewGroup viewGroup) {
        this.a = 5;
        this.b = r2Var;
        this.c = viewGroup;
        this.e = activity;
        this.d = appLovinFullscreenAdViewObserver;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Uri uriE;
        Set setT0;
        Uri uriBuild;
        Object objH;
        int i2 = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                ((h) obj4).a((MaxAdapterResponseParameters) obj3, (MaxAdFormat) obj2, (Activity) obj);
                break;
            case 1:
                ((i2) obj4).a((String) obj3, (h2) obj2, (JSONObject) obj);
                break;
            case 2:
                ((j) obj4).a((j.b) obj3, (String) obj2, (String) obj);
                break;
            case 3:
                Context context = (Context) obj3;
                ud3 ud3Var = (ud3) obj;
                ((e1b) obj4).getClass();
                context.getClass();
                String string = ((Uri) obj2).toString();
                t78 t78Var = t78.d;
                if (string == null || string.length() == 0) {
                    ud3Var.d(t78Var);
                } else {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    String strT0 = in7.t0(string);
                    if (strT0 == null || strT0.length() == 0) {
                        ud3Var.d(t78Var);
                    } else {
                        Uri uriE2 = null;
                        try {
                            uriE = f94.E(strT0);
                        } catch (Throwable unused) {
                            uriE = null;
                        }
                        if (uriE == null) {
                            setT0 = EmptySet.INSTANCE;
                        } else {
                            String queryParameter = uriE.getQueryParameter("bmcp");
                            if (queryParameter == null) {
                                queryParameter = "";
                            }
                            List listSplit$default = StringsKt__StringsKt.split$default(queryParameter, new String[]{"_"}, false, 0, 6, null);
                            ArrayList arrayList = new ArrayList();
                            for (Object obj5 : listSplit$default) {
                                if (!StringsKt.V((String) obj5)) {
                                    arrayList.add(obj5);
                                }
                            }
                            setT0 = CollectionsKt.t0(arrayList);
                        }
                        if (setT0.contains("lraw")) {
                            if (setT0.contains("rcp")) {
                                try {
                                    uriBuild = f94.E(string);
                                } catch (Throwable unused2) {
                                    uriBuild = null;
                                }
                                if (uriBuild != null) {
                                    Set setQ = oz.Q(new String[]{"bmcp"});
                                    setQ.getClass();
                                    if (!setQ.isEmpty()) {
                                        Uri.Builder builderClearQuery = uriBuild.buildUpon().clearQuery();
                                        builderClearQuery.getClass();
                                        f94.d(builderClearQuery, uriBuild, setQ);
                                        uriBuild = builderClearQuery.build();
                                        uriBuild.getClass();
                                    }
                                    string = uriBuild.toString();
                                    string.getClass();
                                }
                            }
                            try {
                                uriE2 = f94.E(string);
                                break;
                            } catch (Throwable unused3) {
                            }
                            if (uriE2 == null) {
                                ud3Var.d(t78Var);
                            } else {
                                try {
                                    px8 px8Var = Result.Companion;
                                    Intent intent = new Intent("android.intent.action.VIEW", uriE2);
                                    intent.setFlags(268435456);
                                    context.startActivity(intent);
                                    ud3Var.d(t78.c);
                                    objH = Result.m806constructorimpl(Unit.a);
                                } catch (Throwable th) {
                                    px8 px8Var2 = Result.Companion;
                                    objH = y02.h(th);
                                }
                                if (Result.m809exceptionOrNullimpl(objH) != null) {
                                    ud3Var.d(t78Var);
                                }
                            }
                            break;
                        } else if (x20.C(strT0)) {
                            Executors.newSingleThreadExecutor().execute(new bw4(applicationContext, 2, strT0, ud3Var));
                        } else {
                            yna ynaVar = fra.a;
                            fra.b(c94.u(applicationContext, strT0), ud3Var);
                        }
                    }
                }
                break;
            case 4:
                o.a((Context) obj4, (PlaytimeParams) obj3, (PlaytimeInitialisationListener) obj2, (cf) obj);
                break;
            case 5:
                ((r2) obj4).a((ViewGroup) obj3, (Activity) obj, (AppLovinFullscreenAdViewObserver) obj2);
                break;
            case 6:
                ((s1) obj4).a((String) obj3, (String) obj2, (Throwable) obj);
                break;
            case 7:
                v2.a((v2) obj4, (Context) obj3, (String) obj2, (Lazy) obj);
                break;
            default:
                x2.b((AppLovinAdViewEventListener) obj4, (AppLovinAd) obj3, (AppLovinAdView) obj2, (AppLovinAdViewDisplayErrorCode) obj);
                break;
        }
    }

    public /* synthetic */ q4c(Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
