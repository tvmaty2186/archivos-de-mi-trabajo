package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Rect;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.os.StrictMode;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.activity.b;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.d0;
import androidx.work.impl.a;
import com.appsflyer.AppsFlyerLib;
import com.cms.ad.sdk.api.Const;
import com.cms.ad.sdk.splashfullscreen.CmsSplashFullScreenAdActivity;
import com.crazymaple.common.base.AppConfig;
import com.crazymaple.im.callback.TokenCallback;
import com.crazymaple.im.client.Client;
import com.crazymaple.im.client.ClientState;
import com.crazymaple.im.client.WebSocketTransport;
import com.crazymaple.im.event.ConnectionTokenEvent;
import com.crazymaple.im.internal.protocol.Protocol;
import com.crazymaple.im.token.ConnectionTokenGetter;
import com.crazymaple.im.tracking.CmImEventTrackingDatabase;
import com.crazymaple.reelshort.common.pay.BookRechargeDialog;
import com.facebook.appevents.k;
import com.facebook.j0;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.blob.BlobCollector;
import com.facebook.react.modules.blob.BlobModule;
import com.facebook.x0;
import com.facebook.y0;
import com.google.android.material.datepicker.g;
import com.google.android.material.textfield.TextInputLayout;
import com.google.protobuf.ByteString;
import com.mbridge.msdk.config.component.cal.CalCpt;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.VictorApplication;
import com.newleaf.app.android.victor.cmsrn.CMSReactActivity;
import com.newleaf.app.android.victor.database.DatabaseHelper;
import com.newleaf.app.android.victor.dialog.ChooseUidDialog;
import com.newleaf.app.android.victor.hall.bean.ContinueWatchCardInfo;
import com.newleaf.app.android.victor.hall.foryou.view.ContinueWatchCardView;
import com.newleaf.app.android.victor.rewards.bindemail.BindEmailV2Activity;
import com.newleaf.app.android.victor.view.LoadFailView;
import com.newleaf.app.android.victor.view.MaxDialogHeightNestedScrollView;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import defpackage.q91;
import defpackage.r91;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicMarkableReference;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class im0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ im0(e24 e24Var, View view, Rect rect) {
        this.a = 27;
        this.b = view;
        this.c = rect;
    }

    private final void a() {
        AudioTrack audioTrack = (AudioTrack) this.b;
        pm1 pm1Var = (pm1) this.c;
        try {
            audioTrack.flush();
            audioTrack.release();
            pm1Var.c();
            synchronized (j62.d0) {
                try {
                    int i2 = j62.f0 - 1;
                    j62.f0 = i2;
                    if (i2 == 0) {
                        j62.e0.shutdown();
                        j62.e0 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            pm1Var.c();
            synchronized (j62.d0) {
                try {
                    int i3 = j62.f0 - 1;
                    j62.f0 = i3;
                    if (i3 == 0) {
                        j62.e0.shutdown();
                        j62.e0 = null;
                    }
                    throw th2;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        double d;
        double d2;
        lc2 lc2Var;
        int i2 = 2;
        boolean zEquals = false;
        int i3 = 0;
        Unit unit = null;
        switch (this.a) {
            case 0:
                t6 t6Var = (t6) this.b;
                BindEmailV2Activity bindEmailV2Activity = (BindEmailV2Activity) this.c;
                int i4 = BindEmailV2Activity.G;
                AppCompatEditText appCompatEditText = t6Var.r;
                appCompatEditText.requestFocus();
                Object systemService = bindEmailV2Activity.getSystemService("input_method");
                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(appCompatEditText, 1);
                    return;
                }
                return;
            case 1:
                BlobCollector.a((ReactApplicationContext) this.b, (BlobModule) this.c);
                return;
            case 2:
                ((BookRechargeDialog) this.b).L((MaxHeightRecyclerView) this.c);
                return;
            case 3:
                String str = (String) this.b;
                CMSReactActivity cMSReactActivity = (CMSReactActivity) this.c;
                int i5 = CMSReactActivity.L;
                zy5.a.e("CMSReactActivity", jl5.h("showErrorPage: ", str));
                LoadFailView loadFailViewX = cMSReactActivity.x();
                loadFailViewX.setShowButtonToFail(rw0.a.contains(str));
                loadFailViewX.setFailErrorMsg(null);
                loadFailViewX.i();
                return;
            case 4:
                ((CalCpt) this.b).e((HashMap) this.c);
                return;
            case 5:
                a aVar = (a) this.b;
                String string = ((UUID) this.c).toString();
                string.getClass();
                androidx.work.impl.utils.a.a(aVar, string);
                return;
            case 6:
                p61 p61Var = (p61) this.b;
                ChooseUidDialog chooseUidDialog = (ChooseUidDialog) this.c;
                TextView textView = p61Var.J;
                MaxDialogHeightNestedScrollView maxDialogHeightNestedScrollView = p61Var.w;
                float fG = goa.g(24.0f) + goa.g(8.0f) + goa.g(17.0f) + p61Var.I.getHeight() + textView.getHeight();
                float fG2 = goa.g(34.0f) + goa.g(24.0f) + p61Var.x.getHeight();
                FragmentActivity activity = chooseUidDialog.getActivity();
                if (activity == null || !u8b.n(activity)) {
                    maxDialogHeightNestedScrollView.z(0.8f, (int) (fG + fG2));
                } else {
                    maxDialogHeightNestedScrollView.z(0.9f, (int) (fG + fG2));
                }
                maxDialogHeightNestedScrollView.requestLayout();
                return;
            case 7:
                final Client client = (Client) this.b;
                ConnectionTokenGetter connectionTokenGetter = (ConnectionTokenGetter) this.c;
                Client.Companion companion = Client.INSTANCE;
                final WebSocketTransport webSocketTransport = client.c;
                connectionTokenGetter.getConnectionToken(new ConnectionTokenEvent(), new TokenCallback() { // from class: com.crazymaple.im.client.Client$sendRefresh$1$1
                    @Override // com.crazymaple.im.callback.TokenCallback
                    public void onFail(@NotNull Throwable error) {
                        error.getClass();
                        Client client2 = client;
                        client2.p.submit(new r91(client2, webSocketTransport, error, 1));
                    }

                    @Override // com.crazymaple.im.callback.TokenCallback
                    public void onSuccess(@NotNull String token) {
                        token.getClass();
                        Client client2 = client;
                        client2.p.submit(new q91(client2, webSocketTransport, token, 1));
                    }
                });
                return;
            case 8:
                Client client2 = (Client) this.b;
                Protocol.Command command = (Protocol.Command) this.c;
                Client.Companion companion2 = Client.INSTANCE;
                if (client2.getJ() != ClientState.CONNECTED) {
                    return;
                }
                client2.f.remove(Integer.valueOf(command.getId()));
                Client.processDisconnect$default(client2, 3, "subscribe timeout", true, null, 8, null);
                return;
            case 9:
                Client client3 = (Client) this.b;
                byte[] bArr = (byte[]) this.c;
                Client.Companion companion3 = Client.INSTANCE;
                client3.e = bArr != null ? ByteString.copyFrom(bArr) : null;
                client3.b.setData(bArr);
                return;
            case 10:
                Function0 function0 = (Function0) this.b;
                CmImEventTrackingDatabase cmImEventTrackingDatabase = (CmImEventTrackingDatabase) this.c;
                function0.getClass();
                try {
                    px8 px8Var = Result.Companion;
                    if (cmImEventTrackingDatabase != null) {
                        cmImEventTrackingDatabase.close();
                        unit = Unit.a;
                    }
                    Result.m806constructorimpl(unit);
                    break;
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    js1.u(th);
                }
                function0.invoke();
                return;
            case 11:
                CmsSplashFullScreenAdActivity.onCreate$lambda$4$0((CmsSplashFullScreenAdActivity) this.b, (String) this.c);
                return;
            case 12:
                String str2 = (String) this.b;
                Bundle bundle = (Bundle) this.c;
                if (st1.a.contains(gc1.class)) {
                    return;
                }
                try {
                    str2.getClass();
                    new k(j0.a(), (String) null).d(bundle, str2);
                    return;
                } catch (Throwable th2) {
                    st1.a(gc1.class, th2);
                    return;
                }
            case 13:
                rj2 rj2Var = (rj2) this.b;
                vj1 vj1Var = (vj1) this.c;
                int iH = z69.h();
                TextView textView2 = rj2Var.A;
                MaxDialogHeightNestedScrollView maxDialogHeightNestedScrollView2 = rj2Var.v;
                float fG3 = goa.g(27.0f) + goa.g(13.0f) + rj2Var.B.getHeight() + textView2.getHeight();
                Activity activityD = goa.d(vj1Var);
                if (activityD == null || !u8b.n(activityD)) {
                    d = iH;
                    d2 = 0.8d;
                } else {
                    d = iH;
                    d2 = 0.9d;
                }
                maxDialogHeightNestedScrollView2.setMaxHeight(Math.max(0, (int) (((int) (d * d2)) - fG3)));
                maxDialogHeightNestedScrollView2.requestLayout();
                rj2Var.r.requestLayout();
                Set set = x94.a;
                String bookPic = vj1Var.j.getBookPic();
                ImageView imageView = rj2Var.u;
                imageView.getClass();
                x94.m(bookPic, imageView, z69.a(10.0f), Integer.valueOf(R.drawable.icon_poster_default), null, null, null, vj1Var.l, false, false, false, null, 15984);
                return;
            case 14:
                ComponentActivity componentActivity = (ComponentActivity) this.b;
                componentActivity.getLifecycle().a(new gk1(0, (b) this.c, componentActivity));
                return;
            case 15:
                hh7 hh7Var = (hh7) this.b;
                tb8 tb8Var = (tb8) this.c;
                if (hh7Var.b != hh7.d) {
                    j2b.h("provide() can be called only once.");
                    return;
                }
                synchronized (hh7Var) {
                    lc2Var = hh7Var.a;
                    hh7Var.a = null;
                    hh7Var.b = tb8Var;
                    break;
                }
                lc2Var.g(tb8Var);
                return;
            case 16:
                eq5 eq5Var = (eq5) this.b;
                tb8 tb8Var2 = (tb8) this.c;
                synchronized (eq5Var) {
                    try {
                        if (eq5Var.b == null) {
                            eq5Var.a.add(tb8Var2);
                        } else {
                            eq5Var.b.add(tb8Var2.get());
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
            case 17:
                List list = (List) this.b;
                ho1 ho1Var = (ho1) this.c;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((id0) it.next()).a(ho1Var.e);
                }
                return;
            case 18:
                ContinueWatchCardView.q((ContinueWatchCardView) this.b, (ContinueWatchCardInfo) this.c);
                return;
            case 19:
                ((com.google.firebase.crashlytics.internal.common.a) this.b).c((String) this.c, Boolean.FALSE);
                return;
            case 20:
                au1 au1Var = (au1) this.b;
                String str3 = (String) this.c;
                em3 em3Var = au1Var.f294h.d;
                em3Var.getClass();
                String strA = pm5.a(1024, str3);
                synchronized (((AtomicMarkableReference) em3Var.g)) {
                    try {
                        String str4 = (String) ((AtomicMarkableReference) em3Var.g).getReference();
                        if (strA != null) {
                            zEquals = strA.equals(str4);
                        } else if (str4 == null) {
                            zEquals = true;
                        }
                        if (zEquals) {
                            return;
                        }
                        ((AtomicMarkableReference) em3Var.g).set(strA, true);
                        ((com.google.firebase.crashlytics.internal.concurrency.a) em3Var.c).b.a(new rz9(em3Var, 14));
                        return;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            case 21:
                gz1 gz1Var = (gz1) this.b;
                Runnable runnable = (Runnable) this.c;
                Process.setThreadPriority(gz1Var.c);
                StrictMode.ThreadPolicy threadPolicy = gz1Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 22:
                g gVar = (g) this.b;
                String str5 = (String) this.c;
                TextInputLayout textInputLayout = gVar.a;
                DateFormat dateFormat = gVar.c;
                Context context = textInputLayout.getContext();
                textInputLayout.setError(do3.k(context.getString(R.string.mtrl_picker_invalid_format), "\n", String.format(context.getString(R.string.mtrl_picker_invalid_format_use), str5.replace(' ', (char) 160)), "\n", String.format(context.getString(R.string.mtrl_picker_invalid_format_example), dateFormat.format(new Date(bya.f().getTimeInMillis())).replace(' ', (char) 160))));
                gVar.a();
                return;
            case 23:
                VictorApplication victorApplication = (VictorApplication) this.b;
                com.newleaf.app.android.victor.deeplink.b bVar = (com.newleaf.app.android.victor.deeplink.b) this.c;
                Process.setThreadPriority(10);
                DatabaseHelper.init(victorApplication);
                ij3 ij3VarI = bVar.i();
                ij3VarI.getClass();
                j0.k(AppConfig.INSTANCE.getApplication());
                y0 y0Var = y0.a;
                if (!st1.a.contains(y0.class)) {
                    try {
                        x0 x0Var = y0.d;
                        x0Var.c = Boolean.TRUE;
                        x0Var.d = System.currentTimeMillis();
                        if (y0.b.get()) {
                            y0Var.l(x0Var);
                        } else {
                            y0Var.e();
                        }
                    } catch (Throwable th5) {
                        st1.a(y0.class, th5);
                    }
                    break;
                }
                j0.t = true;
                j0.t = true;
                Application application = AppConfig.INSTANCE.getApplication();
                com.facebook.appevents.g.n(application, "context");
                com.facebook.appevents.g.n(application, "context");
                j0.d().execute(new com.facebook.applinks.a(application.getApplicationContext(), j0.b(), ij3VarI));
                ox oxVarG = bVar.g();
                oxVarG.getClass();
                ((AppsFlyerLib) oxVarG.c.getValue()).setMinTimeBetweenSessions(0);
                ((AppsFlyerLib) oxVarG.c.getValue()).setDebugLog(false);
                ((AppsFlyerLib) oxVarG.c.getValue()).subscribeForDeepLink(oxVarG);
                ((AppsFlyerLib) oxVarG.c.getValue()).init(Const.Appsflyer.DEV_KEY, oxVarG, victorApplication);
                ((AppsFlyerLib) oxVarG.c.getValue()).start(victorApplication);
                String str6 = jp.b;
                VictorApplication victorApplication2 = jp.a;
                if (victorApplication2 == null) {
                    Intrinsics.h(MimeTypes.BASE_TYPE_APPLICATION);
                    throw null;
                }
                if (Intrinsics.b(str6, victorApplication2.getPackageName())) {
                    AtomicBoolean atomicBoolean = mb1.a;
                    if (fi4.g == null) {
                        c0 c0Var = new c0(24, victorApplication, new gd7(29));
                        if (fi4.g == null) {
                            try {
                                if (mb1.a.compareAndSet(false, true)) {
                                    try {
                                        Object[] objArr = (victorApplication.getApplicationInfo().flags & 2) != 0;
                                        if (objArr != false) {
                                            try {
                                                xz8.G("init.begin");
                                                Process.myPid();
                                                SystemClock.elapsedRealtime();
                                                break;
                                            } catch (Throwable unused) {
                                            }
                                        }
                                        fi4.f.v(victorApplication, ((tq) c0Var.invoke()).a(victorApplication));
                                        if (objArr != false) {
                                            try {
                                                xz8.G("init.submitted");
                                                Process.myPid();
                                                SystemClock.elapsedRealtime();
                                                break;
                                            } catch (Throwable unused2) {
                                            }
                                        }
                                    } catch (Exception e) {
                                        if ((2 & victorApplication.getApplicationInfo().flags) != 0) {
                                            throw e;
                                        }
                                        Log.e("CmsApm", "APM initialization disabled: ".concat(e.getClass().getSimpleName()));
                                    }
                                    mb1.a.set(false);
                                }
                            } catch (Throwable th6) {
                                mb1.a.set(false);
                                throw th6;
                            }
                        }
                        abc.f47i = new zg0(26);
                    }
                    if (fi4.g != null) {
                        synchronized (l8c.e) {
                            l8c.f = true;
                            if (l8c.g && !l8c.f3546h) {
                                l8c.f3546h = true;
                                Unit unit2 = Unit.a;
                                mb1.a();
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 24:
                a();
                return;
            case 25:
                du4 du4Var = (du4) this.b;
                m3 m3Var = (m3) this.c;
                j30 j30Var = ((ub6) du4Var.a).D0;
                Handler handler = j30Var.a;
                if (handler != null) {
                    handler.post(new g30(j30Var, m3Var, i2));
                    return;
                }
                return;
            case 26:
                l82 l82Var = (l82) this.b;
                Uri uri = (Uri) this.c;
                l82Var.f3545i = false;
                l82Var.d(uri);
                return;
            case 27:
                e24.j((Rect) this.c, (View) this.b);
                return;
            case 28:
                androidx.fragment.app.g gVar2 = (androidx.fragment.app.g) this.b;
                ViewGroup viewGroup = (ViewGroup) this.c;
                gVar2.getClass();
                viewGroup.getClass();
                ArrayList arrayList = gVar2.c;
                int size = arrayList.size();
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    d0 d0Var = ((za2) obj).a;
                    View view = d0Var.c.getView();
                    if (view != null) {
                        d0Var.a.applyState(view, viewGroup);
                    }
                }
                return;
            default:
                Callable callable = (Callable) this.b;
                oz6 oz6Var = (oz6) this.c;
                try {
                    oz6Var.F(callable.call());
                    return;
                } catch (Exception e2) {
                    oz6Var.H(e2);
                    return;
                }
        }
    }

    public /* synthetic */ im0(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }
}
