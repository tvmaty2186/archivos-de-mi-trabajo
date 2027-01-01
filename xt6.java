package defpackage;

import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import com.crazymaple.apm.crash.internal.engine.NativeInterface;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.g;
import com.newleaf.app.android.victor.database.NoticeDaoRepository;
import com.newleaf.app.android.victor.notice.a;
import com.newleaf.app.android.victor.notice.c;
import com.newleaf.app.android.victor.player.newunlock.NewPlayerPanelView;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlin.text.d;
import retrofit2.ExceptionCallAdapterFactory;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class xt6 implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ xt6(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = 0;
        switch (this.a) {
            case 0:
                return Integer.valueOf(z69.c ? 4 : 3);
            case 1:
                return new LinkedHashMap();
            case 2:
                Lazy lazy = g.u;
                n39.o().getClass();
                Pair pair = new Pair("ca-app-pub-8061354412279216/9637312671", null);
                n39.o().getClass();
                return b.i(pair, new Pair("ca-app-pub-8061354412279216/3834321654", null));
            case 3:
                return new Handler(Looper.getMainLooper());
            case 4:
                return NativeInterface.screenSnapshot$lambda$0();
            case 5:
                Gson gson = bx0.a;
                Retrofit.Builder builder = new Retrofit.Builder();
                fy8 fy8Var = fy8.j;
                jw jwVar = fy8Var.a;
                String strConcat = jwVar != null ? (String) jwVar.b : "";
                if (StringsKt.V(strConcat)) {
                    jw jwVar2 = fy8Var.a;
                    strConcat = jwVar2 != null ? (String) jwVar2.b : "";
                }
                if (!d.o(strConcat, "/", false)) {
                    strConcat = strConcat.concat("/");
                }
                Retrofit.Builder builderBaseUrl = builder.baseUrl(strConcat);
                id7 id7Var = new id7();
                id7Var.f = false;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                id7Var.a(10000L, timeUnit);
                id7Var.d(10000L, timeUnit);
                ax0 ax0Var = new ax0(i2);
                ArrayList arrayList = id7Var.c;
                arrayList.add(ax0Var);
                arrayList.add(qs0.b);
                id7Var.c(Proxy.NO_PROXY);
                Object objCreate = builderBaseUrl.client(new jd7(id7Var)).addCallAdapterFactory(ExceptionCallAdapterFactory.INSTANCE.create()).addConverterFactory(GsonConverterFactory.create(bx0.a)).build().create(zw0.class);
                objCreate.getClass();
                return (zw0) objCreate;
            case 6:
                HashMap map = (HashMap) qc4.a.fromJson(bu8.a.e("network_monitor"), ((TypeToken) rz6.c.getValue()).getType());
                return map == null ? new HashMap() : map;
            case 7:
                return new qz6();
            case 8:
                return new Handler(Looper.getMainLooper());
            case 9:
                return Unit.a;
            case 10:
                return Unit.a;
            case 11:
                return Unit.a;
            case 12:
                return Unit.a;
            case 13:
                return new c(6);
            case 14:
                int i3 = NewPlayerPanelView.z;
                return Unit.a;
            case 15:
                int i4 = NewPlayerPanelView.z;
                return Unit.a;
            case 16:
                int i5 = NewPlayerPanelView.z;
                return Unit.a;
            case 17:
                int i6 = NewPlayerPanelView.z;
                return Unit.a;
            case 18:
                return new rl9(0, 0, z69.a(24.0f), true);
            case 19:
                return Unit.a;
            case 20:
                return new rl9(0, 0, z69.a(12.0f), true);
            case 21:
                return Unit.a;
            case 22:
                ArrayList arrayListK = cd1.k(new qx1(Color.parseColor("#00000000"), 1.0f));
                CustomBackgroundLinearDrawable$Angle customBackgroundLinearDrawable$Angle = CustomBackgroundLinearDrawable$Angle.TOP_BOTTOM;
                return new xx1(cd1.k(new rx1(arrayListK, customBackgroundLinearDrawable$Angle)), goa.e(12.0f), new rx1(cd1.k(new qx1(Color.parseColor("#FFECC5"), 0.0f), new qx1(Color.parseColor("#33FFECC5"), 0.11f)), customBackgroundLinearDrawable$Angle), z69.a(1.0f), 0.0f, null, 0.0f, 0.0f, 496);
            case 23:
                return NoticeDaoRepository.instance_delegate$lambda$0();
            case 24:
                return new a();
            case 25:
                return new ArrayList();
            case 26:
                return new ArrayList();
            case 27:
                return new s(26);
            case 28:
                return Unit.a;
            default:
                rea.g(R.string.network_exception_des);
                return Unit.a;
        }
    }
}
