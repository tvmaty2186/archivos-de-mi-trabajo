package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.q;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.MutableTypes;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.base.multitype.Type;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.dialog.web.LotteryWebDialog;
import com.newleaf.app.android.victor.fcm.FcmPushParam;
import com.newleaf.app.android.victor.hall.MainFragment;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewPlayerPanelView;
import com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractPlayerOptionsViewModel;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.dialog.HDExperienceBottomHintDialog;
import com.newleaf.app.android.victor.profile.message.MessageCenterActivity;
import com.newleaf.app.android.victor.profile.myprops.coupons.MyCouponsFragment;
import com.newleaf.app.android.victor.startup.MainActivityStartupTaskOrchestrator$Priority;
import com.newleaf.app.android.victor.startup.MainActivityStartupTaskOrchestrator$RunMode;
import com.unity3d.ads.core.domain.events.LifecycleEventObserver;
import io.ktor.client.HttpClient;
import io.ktor.client.engine.HttpClientEngine;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.client.plugins.HttpRequestLifecycleKt;
import io.ktor.client.plugins.HttpRequestRetryKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.ContentType;
import io.ktor.http.MimesKt;
import io.ktor.http.cio.HttpHeadersMap;
import io.ktor.http.cio.MultipartEvent;
import io.ktor.util.Attributes;
import io.ktor.util.TextKt;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.c;
import kotlinx.coroutines.sync.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class nd4 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nd4(a aVar, gs6 gs6Var) {
        this.a = 28;
        this.b = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws IOException {
        String message;
        Integer num;
        q adapter;
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                HDExperienceBottomHintDialog hDExperienceBottomHintDialog = (HDExperienceBottomHintDialog) obj2;
                Integer num2 = (Integer) obj;
                num2.getClass();
                hDExperienceBottomHintDialog.dismissAllowingStateLoss();
                Function1 function1 = hDExperienceBottomHintDialog.m;
                if (function1 != null) {
                    function1.invoke(num2);
                }
                return Unit.a;
            case 1:
                ((dq2) obj2).getClass();
                HashMap map = nk2.a;
                TabType tabType = TabType.HOME;
                nk2.a(tabType).o();
                nk2.a(tabType).s();
                return Unit.a;
            case 2:
                com.newleaf.app.android.victor.library.viewmodel.a aVar = (com.newleaf.app.android.victor.library.viewmodel.a) obj2;
                ((ErrException) obj).getClass();
                aVar.m.setValue(12);
                aVar.k.setValue(Boolean.TRUE);
                aVar.c.setValue(new ErrException("", ji1.o(R.string.network_exception_des), null, 4, null));
                return Unit.a;
            case 3:
                ij4 ij4Var = (ij4) obj2;
                ErrException errException = (ErrException) obj;
                errException.getClass();
                ij4Var.b.setValue(5);
                ij4Var.c.setValue(errException);
                return Unit.a;
            case 4:
                QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) obj2;
                Drawable drawable = (Drawable) obj;
                if (drawable != null) {
                    TextView textView = ((z75) holder.getDataBinding()).s;
                    textView.getClass();
                    goa.i(textView);
                    ImageView imageView = ((z75) holder.getDataBinding()).r;
                    imageView.getClass();
                    goa.s(imageView);
                    ((z75) holder.getDataBinding()).r.setImageDrawable(drawable);
                }
                return Unit.a;
            case 5:
                HttpClient httpClient = (HttpClient) obj2;
                if (((Throwable) obj) != null) {
                    abc.m(httpClient.a, null);
                } else {
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = HttpClient.l;
                }
                return Unit.a;
            case 6:
                HttpClientPlugin httpClientPlugin = (HttpClientPlugin) obj2;
                HttpClient httpClient2 = (HttpClient) obj;
                httpClient2.getClass();
                Attributes attributes = (Attributes) httpClient2.f3282i.g(HttpClientPluginKt.a, new qy3(25));
                Object obj3 = httpClient2.k.b.get(httpClientPlugin.getC());
                obj3.getClass();
                Object objA = httpClientPlugin.a((Function1) obj3);
                httpClientPlugin.b(objA, httpClient2);
                attributes.a(httpClientPlugin.getC(), objA);
                return Unit.a;
            case 7:
                ((HttpClientEngine) obj2).close();
                return Unit.a;
            case 8:
                j2a j2aVar = (j2a) obj2;
                Throwable th = (Throwable) obj;
                cz5 cz5Var = HttpRequestLifecycleKt.a;
                if (th != null) {
                    cz5Var.trace("Cancelling request because engine Job failed with error: " + th);
                    c.b("Engine failed", th, j2aVar);
                } else {
                    cz5Var.trace("Cancelling request because engine Job completed");
                    j2aVar.x0();
                }
                return Unit.a;
            case 9:
                cz5 cz5Var2 = HttpRequestLifecycleKt.a;
                ((dx2) obj2).dispose();
                return Unit.a;
            case 10:
                Throwable th2 = (Throwable) obj;
                cz5 cz5Var3 = HttpRequestRetryKt.a;
                j2a j2aVar2 = ((HttpRequestBuilder) obj2).e;
                j2aVar2.getClass();
                if (th2 == null) {
                    j2aVar2.x0();
                } else {
                    j2aVar2.e0(new sj1(th2));
                }
                return Unit.a;
            case 11:
                jw4 jw4Var = (jw4) obj2;
                as5 as5Var = (as5) obj;
                as5Var.getClass();
                Boolean bool = jw4Var.g;
                boolean z = as5Var.a;
                if (!Intrinsics.b(bool, Boolean.valueOf(z))) {
                    jw4Var.g = Boolean.valueOf(z);
                    kr.b().execute(new iw4(jw4Var, 0));
                }
                return Unit.a;
            case 12:
                InteractNewPlayerPanelView interactNewPlayerPanelView = (InteractNewPlayerPanelView) obj2;
                Throwable th3 = (Throwable) obj;
                xw5 xw5Var = interactNewPlayerPanelView.loadingDialog;
                if (xw5Var != null) {
                    xw5Var.dismiss();
                }
                if (ji1.w(interactNewPlayerPanelView.getContext())) {
                    if (th3 == null || (message = th3.getMessage()) == null) {
                        message = "Service failed, please try again";
                    }
                    rea.j(message);
                } else {
                    rea.g(R.string.no_network_check_network);
                }
                return Unit.a;
            case 13:
                ((bv7) obj2).s.i();
                return Unit.a;
            case 14:
                InteractPlayerOptionsViewModel interactPlayerOptionsViewModel = (InteractPlayerOptionsViewModel) obj2;
                ErrException errException2 = (ErrException) obj;
                errException2.getClass();
                interactPlayerOptionsViewModel.g.setValue(UIStatus.STATE_HIDE_LOADING);
                interactPlayerOptionsViewModel.c.setValue(errException2);
                interactPlayerOptionsViewModel.f2097h.postValue(Boolean.FALSE);
                return Unit.a;
            case 15:
                com.crazymaple.apm.stability.a aVar2 = (com.crazymaple.apm.stability.a) obj2;
                ((Throwable) obj).getClass();
                try {
                    px8 px8Var = Result.Companion;
                    aVar2.f.invoke(null);
                    Result.m806constructorimpl(Unit.a);
                    break;
                } catch (Throwable th4) {
                    px8 px8Var2 = Result.Companion;
                    js1.u(th4);
                }
                return Unit.a;
            case 16:
                return LifecycleEventObserver.invoke$lambda$1((LifecycleEventObserver) obj2, (Throwable) obj);
            case 17:
                LotteryWebDialog lotteryWebDialog = (LotteryWebDialog) obj2;
                lotteryWebDialog.m = lotteryWebDialog.m || ((Boolean) obj).booleanValue();
                return Unit.a;
            case 18:
                MainActivityStartupTaskOrchestrator$Priority mainActivityStartupTaskOrchestrator$Priority = (MainActivityStartupTaskOrchestrator$Priority) obj2;
                w36 w36Var = (w36) obj;
                w36Var.getClass();
                return Boolean.valueOf(w36Var.b == mainActivityStartupTaskOrchestrator$Priority);
            case 19:
                MainActivityStartupTaskOrchestrator$RunMode mainActivityStartupTaskOrchestrator$RunMode = (MainActivityStartupTaskOrchestrator$RunMode) obj2;
                w36 w36Var2 = (w36) obj;
                w36Var2.getClass();
                return Boolean.valueOf(w36Var2.d == mainActivityStartupTaskOrchestrator$RunMode);
            case 20:
                Arguments arguments = (Arguments) obj;
                LinkedHashSet linkedHashSet = MainFragment.L;
                arguments.getClass();
                String voteId = ((FcmPushParam) obj2).getVoteId();
                if (voteId == null) {
                    voteId = "";
                }
                arguments.setVoteId(voteId);
                arguments.setAppEntry("push");
                return Unit.a;
            case 21:
                HashMap map2 = (HashMap) obj2;
                y76 y76Var = (y76) obj;
                y76Var.getClass();
                String strA = y76Var.a();
                if (strA == null || (num = (Integer) map2.get(strA)) == null) {
                    return Integer.MAX_VALUE;
                }
                return num;
            case 22:
                return ((n1) obj2).b(((Integer) obj).intValue());
            case 23:
                int iIntValue = ((Integer) obj).intValue();
                int i3 = MessageCenterActivity.F;
                ((m8) ((MessageCenterActivity) obj2).B()).s.c(iIntValue);
                return Unit.a;
            case 24:
                String str = (String) obj;
                Lazy lazy = MimesKt.a;
                str.getClass();
                return new Pair(TextKt.a(str), (ContentType) obj2);
            case 25:
                yn6 yn6Var = (yn6) obj2;
                gw2 gw2Var = (gw2) obj;
                gw2Var.getClass();
                if (d12.c.enableFabricLogs()) {
                    kl4.i(gw2Var, "dispatchMountItems: Executing viewCommandMountItem");
                }
                try {
                    yn6Var.d(gw2Var);
                    break;
                } catch (RetryableMountingLayerException e) {
                    if (gw2Var.a == 0) {
                        gw2Var.a++;
                        yn6Var.a(gw2Var);
                    } else {
                        ReactSoftExceptionLogger.logSoftException("MountItemDispatcher", new ReactNoCrashSoftException("Caught exception executing ViewCommand: " + gw2Var, e));
                    }
                } catch (Throwable th5) {
                    ReactSoftExceptionLogger.logSoftException("MountItemDispatcher", new RuntimeException("Caught exception executing ViewCommand: " + gw2Var, th5));
                }
                return Unit.a;
            case 26:
                MultipartEvent.MultipartPart multipartPart = (MultipartEvent.MultipartPart) obj2;
                if (((Throwable) obj) != null) {
                    ((HttpHeadersMap) multipartPart.a.N()).e();
                }
                return Unit.a;
            case 27:
                return Boolean.valueOf(MutableTypes.unregister$lambda$0((Class) obj2, (Type) obj));
            case 28:
                ((a) obj2).b(null);
                return Unit.a;
            default:
                MyCouponsFragment myCouponsFragment = (MyCouponsFragment) obj2;
                if (((Boolean) obj).booleanValue() && (adapter = ((v04) myCouponsFragment.k()).r.getAdapter()) != null) {
                    adapter.notifyDataSetChanged();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ nd4(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
