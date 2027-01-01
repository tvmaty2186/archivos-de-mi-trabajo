package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.j;
import com.android.billingclient.api.k;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzcv;
import com.google.android.gms.internal.play_billing.zzjd;
import com.newleaf.app.android.victor.ad.f;
import com.newleaf.app.android.victor.paylib.iap.a;
import defpackage.dv9;
import defpackage.qc;
import defpackage.rv;
import io.adjoe.sdk.PlaytimeCatalogLaunchListener;
import io.adjoe.sdk.PlaytimeException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeoutException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.channels.BufferOverflow;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b17 implements PlaytimeCatalogLaunchListener, zzcv {
    public static b17 f;
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public Object d;
    public Object e;

    public b17(Context context) {
        this.a = 0;
        this.c = new Handler(Looper.getMainLooper());
        this.d = new CopyOnWriteArrayList();
        this.e = new Object();
        this.b = 0;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        iya.C(context, new au(this, 3), intentFilter);
    }

    public static void a(int i2, b17 b17Var) {
        synchronized (b17Var.e) {
            try {
                if (b17Var.b == i2) {
                    return;
                }
                b17Var.b = i2;
                for (WeakReference weakReference : (CopyOnWriteArrayList) b17Var.d) {
                    l62 l62Var = (l62) weakReference.get();
                    if (l62Var != null) {
                        l62Var.a(i2);
                    } else {
                        ((CopyOnWriteArrayList) b17Var.d).remove(weakReference);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized b17 b(Context context) {
        try {
            if (f == null) {
                f = new b17(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f;
    }

    public int c() {
        int i2;
        synchronized (this.e) {
            i2 = this.b;
        }
        return i2;
    }

    public int d() {
        int i2 = this.b;
        if (i2 != 2) {
            return i2 != 3 ? 0 : 512;
        }
        return VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
    }

    public void e() {
        HandlerThread handlerThread;
        synchronized (this.e) {
            try {
                bxb.m(this.b > 0);
                int i2 = this.b - 1;
                this.b = i2;
                if (i2 == 0 && (handlerThread = (HandlerThread) this.d) != null) {
                    handlerThread.quit();
                    this.d = null;
                    this.c = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(float f2) {
        Paint paint = (Paint) this.c;
        paint.getClass();
        paint.setAlpha((int) Math.rint(f2 * 255.0f));
    }

    public void g(int i2) {
        this.b = i2;
        Paint paint = (Paint) this.c;
        paint.getClass();
        if (Build.VERSION.SDK_INT >= 29) {
            bwb.a.a(paint, i2);
        } else {
            paint.setXfermode(new PorterDuffXfermode(nk.t(i2)));
        }
    }

    public void h(long j) {
        Paint paint = (Paint) this.c;
        paint.getClass();
        paint.setColor(in7.I0(j));
    }

    public void i(od1 od1Var) {
        this.e = od1Var;
        Paint paint = (Paint) this.c;
        paint.getClass();
        paint.setColorFilter(od1Var != null ? od1Var.a : null);
    }

    public void j(int i2) {
        Paint paint = (Paint) this.c;
        paint.getClass();
        paint.setStyle(i2 == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    @Override // io.adjoe.sdk.PlaytimeCatalogLaunchListener
    public void onCatalogLaunched() {
        LinkedHashSet linkedHashSet = f.a;
        f.k(new qb(this.b, (qc) this.c, (pc) this.d, (Context) this.e));
    }

    @Override // io.adjoe.sdk.PlaytimeCatalogLaunchListener
    public void onError(final PlaytimeException playtimeException) {
        playtimeException.getClass();
        LinkedHashSet linkedHashSet = f.a;
        final qc qcVar = (qc) this.c;
        f.k(new Function0() { // from class: com.newleaf.app.android.victor.ad.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LinkedHashSet linkedHashSet2 = f.a;
                AdJoeOfferWallManager$ShowResult adJoeOfferWallManager$ShowResult = AdJoeOfferWallManager$ShowResult.LAUNCH_FAILED;
                qc qcVar2 = qcVar;
                boolean zC = f.c(qcVar2, adJoeOfferWallManager$ShowResult, "onError");
                String str = qcVar2.c;
                PlaytimeException playtimeException2 = playtimeException;
                String code = playtimeException2.getCode();
                PlaytimeException.ErrorType errorType = playtimeException2.getErrorType();
                boolean isRetryable = playtimeException2.getIsRetryable();
                String message = playtimeException2.getMessage();
                StringBuilder sbO = dv9.o("showAdJoe onError, ", str, ", code=", code, ", type=");
                sbO.append(errorType);
                sbO.append(", retryable=");
                sbO.append(isRetryable);
                sbO.append(", msg=");
                sbO.append(message);
                String string = sbO.toString();
                if (zC) {
                    rv.C("AdJoeOfferWallManager", string);
                    f.l("show_fail");
                } else {
                    rv.S("AdJoeOfferWallManager", "showAdJoe onError ignored, ".concat(string));
                }
                return Unit.a;
            }
        });
    }

    public String toString() {
        switch (this.a) {
            case 3:
                try {
                    String strJ = a.j((Purchase) this.d);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("data", strJ);
                    jSONObject.put("code", this.b);
                    jSONObject.put("message", (String) this.c);
                    return jSONObject.toString();
                } catch (JSONException e) {
                    e.printStackTrace();
                    return "";
                }
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzcv
    public void zza(Throwable th) {
        boolean z = th instanceof TimeoutException;
        j jVar = (j) this.e;
        if (z) {
            jVar.T(28, k.E, zzjd.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT);
            zzc.zzp("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            jVar.T(28, k.E, zzjd.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION);
            zzc.zzp("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.d).run();
    }

    @Override // com.google.android.gms.internal.play_billing.zzcv
    public void zzb(Object obj) {
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        j jVar = (j) this.e;
        if (iIntValue <= 0) {
            ((Runnable) this.d).run();
            return;
        }
        int i2 = this.b;
        int iIntValue2 = num.intValue();
        jVar.getClass();
        BillingResult billingResultA = k.a(iIntValue2, "Billing override value was set by a license tester.");
        jVar.T(i2, billingResultA, zzjd.LICENSE_TESTER_BILLING_OVERRIDE);
        ((ap1) this.c).accept(billingResultA);
    }

    public b17(j jVar, int i2, ap1 ap1Var, Runnable runnable) {
        this.a = 8;
        this.b = i2;
        this.c = ap1Var;
        this.d = runnable;
        this.e = jVar;
    }

    public b17(int i2, Purchase purchase, String str) {
        this.a = 3;
        this.b = i2;
        this.c = str;
        this.d = purchase;
    }

    public b17(int i2) {
        this.a = i2;
        switch (i2) {
            case 4:
                this.e = new Object();
                this.c = null;
                this.d = null;
                this.b = 0;
                break;
        }
    }

    public b17(int i2, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = 7;
        this.b = i2;
        this.e = str;
        this.c = arrayList;
        this.d = arrayList2;
    }

    public b17(int i2, String str, int i3, ArrayList arrayList, byte[] bArr) {
        List listUnmodifiableList;
        this.a = 6;
        this.c = str;
        this.b = i3;
        if (arrayList == null) {
            listUnmodifiableList = Collections.EMPTY_LIST;
        } else {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        this.d = listUnmodifiableList;
        this.e = bArr;
    }

    public b17(int i2, gr3 gr3Var, CoroutineContext coroutineContext, BufferOverflow bufferOverflow) {
        this.a = 5;
        this.c = gr3Var;
        this.b = i2;
        this.d = bufferOverflow;
        this.e = coroutineContext;
    }

    public b17(int i2, qc qcVar, pc pcVar, Context context) {
        this.a = 1;
        this.b = i2;
        this.c = qcVar;
        this.d = pcVar;
        this.e = context;
    }
}
