package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.bean.PaymentProcessEmailBindSwitch;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.util.g;
import io.bidmachine.media3.exoplayer.dash.DashMediaSource$Factory;
import io.bidmachine.media3.exoplayer.hls.HlsMediaSource$Factory;
import io.bidmachine.rendering.internal.a;
import io.bidmachine.rendering.model.ScaleType;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xl0 implements gu8 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;

    public xl0(ds5 ds5Var) {
        ds5Var.getClass();
        this.b = ds5Var;
        final int i2 = 1;
        this.a = true;
        final int i3 = 0;
        this.c = new jc7(this) { // from class: wl0
            public final /* synthetic */ xl0 b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i3;
                xl0 xl0Var = this.b;
                switch (i4) {
                    case 0:
                        obj.getClass();
                        xl0Var.a = false;
                        break;
                    case 1:
                        obj.getClass();
                        xl0Var.c();
                        Function2 function2 = (Function2) xl0Var.f;
                        if (function2 != null) {
                            function2.invoke(1, Boolean.valueOf(xl0Var.a));
                        }
                        break;
                    default:
                        obj.getClass();
                        xl0Var.c();
                        Function2 function3 = (Function2) xl0Var.f;
                        if (function3 != null) {
                            function3.invoke(3, Boolean.FALSE);
                        }
                        break;
                }
            }
        };
        this.d = new jc7(this) { // from class: wl0
            public final /* synthetic */ xl0 b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i4 = i2;
                xl0 xl0Var = this.b;
                switch (i4) {
                    case 0:
                        obj.getClass();
                        xl0Var.a = false;
                        break;
                    case 1:
                        obj.getClass();
                        xl0Var.c();
                        Function2 function2 = (Function2) xl0Var.f;
                        if (function2 != null) {
                            function2.invoke(1, Boolean.valueOf(xl0Var.a));
                        }
                        break;
                    default:
                        obj.getClass();
                        xl0Var.c();
                        Function2 function3 = (Function2) xl0Var.f;
                        if (function3 != null) {
                            function3.invoke(3, Boolean.FALSE);
                        }
                        break;
                }
            }
        };
        final int i4 = 2;
        this.e = new jc7(this) { // from class: wl0
            public final /* synthetic */ xl0 b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                int i5 = i4;
                xl0 xl0Var = this.b;
                switch (i5) {
                    case 0:
                        obj.getClass();
                        xl0Var.a = false;
                        break;
                    case 1:
                        obj.getClass();
                        xl0Var.c();
                        Function2 function2 = (Function2) xl0Var.f;
                        if (function2 != null) {
                            function2.invoke(1, Boolean.valueOf(xl0Var.a));
                        }
                        break;
                    default:
                        obj.getClass();
                        xl0Var.c();
                        Function2 function3 = (Function2) xl0Var.f;
                        if (function3 != null) {
                            function3.invoke(3, Boolean.FALSE);
                        }
                        break;
                }
            }
        };
    }

    public static void b(xl0 xl0Var, Context context, String str, int i2, boolean z, Boolean bool, Function2 function2, int i3) {
        String str2;
        String str3;
        PaymentProcessEmailBindSwitch paymentProcessEmailBindSwitch;
        PaymentProcessEmailBindSwitch paymentProcessEmailBindSwitch2;
        PaymentProcessEmailBindSwitch paymentProcessEmailBindSwitch3;
        int i4 = (i3 & 4) != 0 ? 1 : i2;
        String str4 = (i3 & 8) != 0 ? "" : "my_vip";
        String str5 = (i3 & 16) != 0 ? "" : "ad_unlock";
        String str6 = (i3 & 32) == 0 ? "main_scene" : "";
        boolean z2 = (i3 & 64) == 0 ? z : true;
        Boolean bool2 = (i3 & 128) != 0 ? Boolean.TRUE : bool;
        context.getClass();
        if (i4 > 2 || !z2) {
            function2.invoke(0, Boolean.FALSE);
            return;
        }
        xl0Var.f = function2;
        g gVar = g.a;
        g58 g58Var = g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        l lVar = xxa.a;
        long jLongValue = g58Var.d(0L, js1.i(lVar.A(), SubSlotAdStatusManager.SPLIT_S, str)).longValue();
        if (jLongValue != 0 && ji1.a(jLongValue) <= 0) {
            function2.invoke(0, Boolean.FALSE);
            return;
        }
        UserInfo userInfoB = lVar.B();
        if (!((userInfoB == null || (paymentProcessEmailBindSwitch3 = userInfoB.getPaymentProcessEmailBindSwitch()) == null) ? false : paymentProcessEmailBindSwitch3.isBindEmail())) {
            UserInfo userInfoB2 = lVar.B();
            if ((userInfoB2 == null || (paymentProcessEmailBindSwitch2 = userInfoB2.getPaymentProcessEmailBindSwitch()) == null) ? false : paymentProcessEmailBindSwitch2.getEnable()) {
                UserInfo userInfoB3 = lVar.B();
                if (!((userInfoB3 == null || (paymentProcessEmailBindSwitch = userInfoB3.getPaymentProcessEmailBindSwitch()) == null) ? false : paymentProcessEmailBindSwitch.getEnable())) {
                    function2.invoke(0, Boolean.FALSE);
                    return;
                }
                g58 g58Var2 = g.b;
                if (g58Var2 == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                long jLongValue2 = g58Var2.d(0L, dv9.k(lVar.A(), SubSlotAdStatusManager.SPLIT_S, str, "#bind_email_dialog_timestamp")).longValue();
                if (jLongValue2 != 0 && ji1.a(jLongValue2) <= 0) {
                    function2.invoke(0, Boolean.FALSE);
                    return;
                }
                AppCompatActivity appCompatActivity = (AppCompatActivity) context;
                if (str6.length() == 0) {
                    str6 = str.equals("play_scene_") ? "chap_play_scene" : "main_scene";
                }
                if (str4.length() == 0) {
                    str4 = str.equals("play_scene_") ? "player" : "store";
                }
                hw6.o0(appCompatActivity, str6, str4, str, new qd0(xl0Var, 3));
                return;
            }
        }
        UserInfo userInfoB4 = lVar.B();
        if (!(userInfoB4 != null ? userInfoB4.getThirdLoginDialogGuideSwitch() : false)) {
            function2.invoke(0, Boolean.FALSE);
            return;
        }
        if (g.N() || g.O() || g.Q() || g.M() || lVar.Q()) {
            function2.invoke(0, Boolean.FALSE);
            return;
        }
        g58 g58Var3 = g.b;
        if (g58Var3 == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        String str7 = str4;
        String str8 = str6;
        long jLongValue3 = g58Var3.d(0L, dv9.k(lVar.A(), SubSlotAdStatusManager.SPLIT_S, str, "#account_login_dialog_timestamp")).longValue();
        if (!bool2.equals(Boolean.TRUE) || (jLongValue3 != 0 && ji1.a(jLongValue3) <= 0)) {
            function2.invoke(0, Boolean.FALSE);
            return;
        }
        ds5 ds5Var = (ds5) xl0Var.b;
        try {
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).observe(ds5Var, (wl0) xl0Var.c);
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).observe(ds5Var, (wl0) xl0Var.d);
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_CANCEL).observe(ds5Var, (wl0) xl0Var.e);
        } catch (Exception e) {
            e.printStackTrace();
            rv.B("BindEmailAndAccountLoginManager: register login event observer exception-->" + e);
        }
        if (str8.length() == 0) {
            str2 = str.equals("play_scene_") ? "chap_play_scene" : "main_scene";
        } else {
            str2 = str8;
        }
        if (str7.length() == 0) {
            str3 = str.equals("play_scene_") ? "player" : "store";
        } else {
            str3 = str7;
        }
        if (str5.length() == 0) {
            str5 = "pay_login_popup";
        }
        rm0 rm0Var = new rm0(context, str2, str3, str5);
        rm0Var.show();
        rm0Var.l = new c0(14, xl0Var, function2);
        g gVar2 = g.a;
        g.a0(System.currentTimeMillis(), str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        g58 g58Var4 = g.b;
        if (g58Var4 != null) {
            g58Var4.i(jCurrentTimeMillis, dv9.k(xxa.a.A(), SubSlotAdStatusManager.SPLIT_S, str, "#account_login_dialog_timestamp"));
        } else {
            Intrinsics.h("preferences");
            throw null;
        }
    }

    public k2a a(int i2) {
        k2a q92Var;
        HashMap map = (HashMap) this.c;
        k2a k2aVar = (k2a) map.get(Integer.valueOf(i2));
        if (k2aVar != null) {
            return k2aVar;
        }
        final j8c j8cVar = (j8c) this.e;
        j8cVar.getClass();
        final int i3 = 0;
        if (i2 != 0) {
            final int i4 = 1;
            if (i2 != 1) {
                final int i5 = 2;
                if (i2 == 2) {
                    final Class clsAsSubclass = HlsMediaSource$Factory.class.asSubclass(ve6.class);
                    q92Var = new k2a() { // from class: o92
                        @Override // defpackage.k2a
                        public final Object get() {
                            switch (i5) {
                                case 0:
                                    break;
                                case 1:
                                    break;
                            }
                            return s92.e(clsAsSubclass, j8cVar);
                        }
                    };
                } else if (i2 == 3) {
                    q92Var = new q92(0, Class.forName("io.bidmachine.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(ve6.class));
                } else {
                    if (i2 != 4) {
                        zg0.p(dv9.h("Unrecognized contentType: ", i2));
                        return null;
                    }
                    q92Var = new r92(i3, this, j8cVar);
                }
            } else {
                final Class<? extends U> clsAsSubclass2 = Class.forName("io.bidmachine.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(ve6.class);
                q92Var = new k2a() { // from class: o92
                    @Override // defpackage.k2a
                    public final Object get() {
                        switch (i4) {
                            case 0:
                                break;
                            case 1:
                                break;
                        }
                        return s92.e(clsAsSubclass2, j8cVar);
                    }
                };
            }
        } else {
            final Class clsAsSubclass3 = DashMediaSource$Factory.class.asSubclass(ve6.class);
            q92Var = new k2a() { // from class: o92
                @Override // defpackage.k2a
                public final Object get() {
                    switch (i3) {
                        case 0:
                            break;
                        case 1:
                            break;
                    }
                    return s92.e(clsAsSubclass3, j8cVar);
                }
            };
        }
        map.put(Integer.valueOf(i2), q92Var);
        return q92Var;
    }

    public void c() {
        try {
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).removeObserver((wl0) this.c);
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_SUCCESS).removeObserver((wl0) this.d);
            LiveEventBus.get(EventBusConfigKt.EVENT_USER_LOGIN_CANCEL).removeObserver((wl0) this.e);
        } catch (Exception e) {
            e.printStackTrace();
            rv.B("BindEmailAndAccountLoginManager: remove login event observer exception-->" + e);
        }
    }

    @Override // defpackage.gu8
    public void onError(eb3 eb3Var) {
        eb3Var.getClass();
    }

    @Override // defpackage.qx8
    public void onSuccess(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        bitmap.getClass();
        a aVar = (a) this.f;
        try {
            View view = (View) ((WeakReference) this.e).get();
            if (view == null) {
                return;
            }
            aVar.d(view, this.a, bitmap, (ScaleType) this.b, (Integer) this.c, (jq0) this.d);
            Unit unit = Unit.a;
        } catch (Throwable unused) {
        }
    }

    public xl0(a aVar, View view, boolean z, ScaleType scaleType, Integer num, jq0 jq0Var) {
        view.getClass();
        this.f = aVar;
        this.a = z;
        this.b = scaleType;
        this.c = num;
        this.d = jq0Var;
        this.e = new WeakReference(view);
    }

    public xl0(a82 a82Var, nl4 nl4Var) {
        this.b = a82Var;
        this.f = nl4Var;
        this.c = new HashMap();
        this.d = new HashMap();
        this.a = true;
    }
}
