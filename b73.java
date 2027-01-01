package defpackage;

import android.content.Intent;
import android.graphics.Color;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerControlView;
import com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerOptionsView;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.unity3d.ads.adplayer.FullScreenWebViewDisplay;
import io.ktor.client.HttpClient;
import io.ktor.client.engine.HttpClientEngineConfig;
import io.ktor.client.plugins.DefaultTransformKt;
import io.ktor.http.ContentType;
import io.ktor.http.FileContentTypeKt;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.text.d;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b73 implements Function1 {
    public final /* synthetic */ int a;

    /* JADX WARN: Code duplicated, block: B:94:0x019d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws JSONException {
        String msg;
        String msg2;
        boolean z = false;
        switch (this.a) {
            case 0:
                bxb.E((ErrException) obj);
                return Unit.a;
            case 1:
                bxb.E((ErrException) obj);
                return Unit.a;
            case 2:
                bxb.E((ErrException) obj);
                return Unit.a;
            case 3:
                bxb.E((ErrException) obj);
                return Unit.a;
            case 4:
                String message = ((ErrException) obj).getMessage();
                if (message != null && message.length() > 0) {
                    rea.j(message);
                }
                return Unit.a;
            case 5:
                CoroutineContext.Element element = (CoroutineContext.Element) obj;
                if (element instanceof zd3) {
                    return (zd3) element;
                }
                return null;
            case 6:
                u23 u23Var = (u23) obj;
                u23Var.getClass();
                u23Var.b(1.3f);
                u23Var.a(Color.parseColor("#FF8332"));
                return Unit.a;
            case 7:
                u23 u23Var2 = (u23) obj;
                u23Var2.getClass();
                u23Var2.b(1.3f);
                u23Var2.g = true;
                u23Var2.f4253h = 1;
                u23Var2.a(Color.parseColor("#FC353F"));
                return Unit.a;
            case 8:
                String str = (String) obj;
                str.getClass();
                switch (str.hashCode()) {
                    case -2017066897:
                        if (str.equals("cms.v.local.fcm_local_push_click_button_id")) {
                            z = true;
                        }
                        break;
                    case -481251108:
                        if (str.equals("cms.v.local.fcm_local_push_type")) {
                            z = true;
                        }
                        break;
                    case 943915068:
                        if (str.equals("cms.v.local.fcm_local_push_extend")) {
                            z = true;
                        }
                        break;
                    case 1016954786:
                        if (str.equals("cms.v.local.fcm_local_push_is_full_intent_click")) {
                            z = true;
                        }
                        break;
                    case 2112266765:
                        if (str.equals("cms.v.local.fcm_local_push_notification_id")) {
                            z = true;
                        }
                        break;
                }
                return Boolean.valueOf(z);
            case 9:
                Pair pair = (Pair) obj;
                Lazy lazy = FileContentTypeKt.a;
                pair.getClass();
                return new Pair((ContentType) pair.component2(), (String) pair.component1());
            case 10:
                c cVar = lt8.a;
                LinkedHashMap linkedHashMapO = jl5.o("app_instance_id", (String) obj);
                Unit unit = Unit.a;
                cVar.v0("m_custom_event", "app_instance_id_get", linkedHashMapO);
                return Unit.a;
            case 11:
                ErrException errException = (ErrException) obj;
                if (errException != null && (msg = errException.getMsg()) != null && msg.length() != 0) {
                    rea.j(errException.getMsg());
                }
                return Unit.a;
            case 12:
                LiveEventBus.get(EventBusConfigKt.EVENT_SHOW_PREFERENCE_SAVED_TIP).post(Boolean.TRUE);
                return Unit.a;
            case 13:
                return Boolean.valueOf(((HallBookBean) obj).getItem_type() != 9);
            case 14:
                bxb.E((ErrException) obj);
                return Unit.a;
            case 15:
                return FullScreenWebViewDisplay.onCreate$lambda$8((vd7) obj);
            case 16:
                String str2 = (String) obj;
                str2.getClass();
                return d.y(str2, SubSlotAdStatusManager.SPLIT_S, false) ? str2 : SubSlotAdStatusManager.SPLIT_S.concat(str2);
            case 17:
                ((Boolean) obj).booleanValue();
                return Unit.a;
            case 18:
                HallBookBean hallBookBean = (HallBookBean) obj;
                hallBookBean.getClass();
                String book_id = hallBookBean.getBook_id();
                Lazy lazy2 = qy9.a;
                return book_id == null ? "" : book_id;
            case 19:
                Intent intent = (Intent) obj;
                intent.getClass();
                intent.addFlags(131072);
                return Unit.a;
            case 20:
                ErrException errException2 = (ErrException) obj;
                if (errException2 != null && (msg2 = errException2.getMsg()) != null && msg2.length() != 0) {
                    rea.j(errException2.getMsg());
                }
                return Unit.a;
            case 21:
                u23 u23Var3 = (u23) obj;
                u23Var3.getClass();
                u23Var3.a(ji1.g(R.color.texticon_primary));
                return Unit.a;
            case 22:
                HttpClient httpClient = (HttpClient) obj;
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = HttpClient.l;
                httpClient.getClass();
                DefaultTransformKt.a(httpClient);
                return Unit.a;
            case 23:
                ((HttpClientEngineConfig) obj).getClass();
                return Unit.a;
            case 24:
                obj.getClass();
                return Unit.a;
            case 25:
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.getClass();
                jSONObject.put("event_queued", true);
                return Unit.a;
            case 26:
                u23 u23Var4 = (u23) obj;
                int i2 = InteractPlayerControlView.f;
                u23Var4.getClass();
                u23Var4.a(ji1.g(R.color.color_white50));
                return Unit.a;
            case 27:
                ErrException errException3 = (ErrException) obj;
                String msg3 = errException3.getMsg();
                if (msg3 != null && msg3.length() != 0) {
                    rea.j(errException3.getMsg());
                }
                return Unit.a;
            case 28:
                u23 u23Var5 = (u23) obj;
                int i3 = InteractPlayerOptionsView.D;
                u23Var5.getClass();
                u23Var5.a(ji1.g(R.color.color_ff3d5d));
                return Unit.a;
            default:
                u23 u23Var6 = (u23) obj;
                u23Var6.getClass();
                u23Var6.a(ji1.g(R.color.color_ffffff_alpha_50));
                return Unit.a;
        }
    }

    public /* synthetic */ b73(int i2) {
        this.a = i2;
    }
}
