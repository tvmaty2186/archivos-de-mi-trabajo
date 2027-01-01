package defpackage;

import android.graphics.Color;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.cms.ad.sdk.strategy.max.MaxStrategy;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.mapleAd.MapleAdActivity;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.cmsrn.bridge.report.NativeTrackModule;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.fragment.NewMyListWatchListFragment;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.manager.q;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.view.LandControlView;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.b;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c35 implements Function1 {
    public final /* synthetic */ int a;

    public /* synthetic */ c35(NewMyListWatchListFragment newMyListWatchListFragment) {
        this.a = 26;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d5  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String msg;
        String msg2;
        String msg3;
        String msg4;
        String msg5;
        switch (this.a) {
            case 0:
                ((ErrException) obj).getClass();
                return Unit.a;
            case 1:
                ErrException errException = (ErrException) obj;
                errException.getClass();
                rv.B("updateMsgRedPoint(),exception: " + errException);
                return Unit.a;
            case 2:
                d81 d81Var = (d81) obj;
                d81Var.getClass();
                d81.a(d81Var, "JsonPrimitive", new tj5(new uo4(21)));
                d81.a(d81Var, "JsonNull", new tj5(new uo4(22)));
                d81.a(d81Var, "JsonLiteral", new tj5(new uo4(23)));
                d81.a(d81Var, "JsonObject", new tj5(new uo4(24)));
                d81.a(d81Var, "JsonArray", new tj5(new uo4(25)));
                return Unit.a;
            case 3:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                String str = (String) entry.getKey();
                b bVar = (b) entry.getValue();
                StringBuilder sb = new StringBuilder();
                ty9.a(sb, str);
                sb.append(':');
                sb.append(bVar);
                return sb.toString();
            case 4:
                Thread thread = (Thread) obj;
                thread.getClass();
                return thread.getStackTrace();
            case 5:
                u23 u23Var = (u23) obj;
                int i2 = LandControlView.l;
                u23Var.getClass();
                u23Var.a(Color.parseColor("#99ffffff"));
                return Unit.a;
            case 6:
                u23 u23Var2 = (u23) obj;
                int i3 = LandControlView.l;
                u23Var2.getClass();
                u23Var2.a(ji1.g(R.color.texticon_tertiary));
                return Unit.a;
            case 7:
                u23 u23Var3 = (u23) obj;
                int i4 = LandControlView.l;
                u23Var3.getClass();
                u23Var3.a(Color.parseColor("#ffffff"));
                return Unit.a;
            case 8:
                String str2 = (String) obj;
                str2.getClass();
                int iS = StringsKt.S(str2, '=', 0, 6);
                Integer numValueOf = Integer.valueOf(iS);
                if (iS <= 0) {
                    numValueOf = null;
                }
                if (numValueOf == null) {
                    return null;
                }
                int iIntValue = numValueOf.intValue();
                return new Pair(str2.substring(0, iIntValue), str2.substring(iIntValue + 1));
            case 9:
                ErrException errException2 = (ErrException) obj;
                if (errException2 != null && (msg = errException2.getMsg()) != null && msg.length() != 0) {
                    rea.j(errException2.getMsg());
                }
                return Unit.a;
            case 10:
                v23 v23Var = (v23) obj;
                v23Var.getClass();
                l lVar = xxa.a;
                UserInfo userInfoB = lVar.B();
                v23Var.a(Marker.ANY_NON_NULL_MARKER + (userInfoB != null ? userInfoB.getWelcome_bonus() : 0) + " ", null);
                if (lVar.n0()) {
                    String strO = ji1.o(R.string.bonus_v2);
                    strO.getClass();
                    v23Var.a(strO, new c35(11));
                } else {
                    String strO2 = ji1.o(R.string.coins);
                    strO2.getClass();
                    v23Var.a(strO2, new c35(12));
                }
                return Unit.a;
            case 11:
                u23 u23Var4 = (u23) obj;
                u23Var4.getClass();
                u23Var4.b(0.7f);
                return Unit.a;
            case 12:
                u23 u23Var5 = (u23) obj;
                u23Var5.getClass();
                u23Var5.b(0.7f);
                return Unit.a;
            case 13:
                boolean z = MainActivity.P;
                ((v69) obj).getClass();
                return Unit.a;
            case 14:
                int i5 = MapleAdActivity.G;
                ((vd7) obj).getClass();
                return Unit.a;
            case 15:
                y76 y76Var = (y76) obj;
                y76Var.getClass();
                return Integer.valueOf(y76Var.d());
            case 16:
                return MaxStrategy.logLoadFailure$lambda$0((MaxNetworkResponseInfo) obj);
            case 17:
                ((xg6) obj).getClass();
                return Unit.a;
            case 18:
                ((LibraryBookBean) obj).getClass();
                return Boolean.FALSE;
            case 19:
                ErrException errException3 = (ErrException) obj;
                if (errException3 != null && (msg2 = errException3.getMsg()) != null && msg2.length() != 0) {
                    rea.j(errException3.getMsg());
                }
                return Unit.a;
            case 20:
                u23 u23Var6 = (u23) obj;
                u23Var6.getClass();
                u23Var6.a(ji1.g(R.color.texticon_primary));
                return Unit.a;
            case 21:
                yz0.o(obj);
                return NativeTrackModule.reporter$lambda$0(null);
            case 22:
                n07 n07Var = (n07) obj;
                n07 n07Var2 = hw6.g;
                hw6.g = n07Var;
                if (Intrinsics.b(n07Var2, n07Var)) {
                    return Unit.a;
                }
                if (n07Var2 != null) {
                    boolean z2 = n07Var2.b;
                    boolean z3 = n07Var.b;
                    if (z2 != z3 || (z3 && !Intrinsics.b(n07Var2.a, n07Var.a))) {
                        LiveEventBus.get(EventBusConfigKt.EVENT_NETWORK_AVAILABLE_STATE, Boolean.TYPE).post(Boolean.valueOf(n07Var.b));
                        if (n07Var.b) {
                            Lazy lazy = q.a;
                            zy5 zy5Var = zy5.a;
                            if (q.b) {
                                q.l();
                            }
                        }
                    }
                } else {
                    LiveEventBus.get(EventBusConfigKt.EVENT_NETWORK_AVAILABLE_STATE, Boolean.TYPE).post(Boolean.valueOf(n07Var.b));
                    if (n07Var.b) {
                        Lazy lazy2 = q.a;
                        zy5 zy5Var2 = zy5.a;
                        if (q.b) {
                            q.l();
                        }
                    }
                }
                LiveEventBus.get(EventBusConfigKt.EVENT_NETWORK_CHANGE_STATE).post("");
                return Unit.a;
            case 23:
                ErrException errException4 = (ErrException) obj;
                if (errException4 != null && (msg3 = errException4.getMsg()) != null && msg3.length() != 0) {
                    rea.j(errException4.getMsg());
                }
                return Unit.a;
            case 24:
                ErrException errException5 = (ErrException) obj;
                if (errException5 != null && (msg4 = errException5.getMsg()) != null) {
                    String str3 = StringsKt.V(msg4) ? null : msg4;
                    if (str3 != null) {
                        rea.j(str3);
                    }
                }
                return Unit.a;
            case 25:
                ErrException errException6 = (ErrException) obj;
                if (errException6 != null && (msg5 = errException6.getMsg()) != null && msg5.length() != 0) {
                    rea.j(errException6.getMsg());
                }
                return Unit.a;
            case 26:
                hr7 hr7Var = (hr7) obj;
                hr7Var.getClass();
                NewMyListWatchListFragment.x("click", hr7Var);
                return Unit.a;
            case 27:
                rea.j(((ErrException) obj).getMsg());
                return Unit.a;
            case 28:
                ((Boolean) obj).booleanValue();
                return Unit.a;
            default:
                ErrException errException7 = (ErrException) obj;
                errException7.getClass();
                rv.C("rs_novel", "novel heartbeat->>> " + errException7);
                return Unit.a;
        }
    }

    public /* synthetic */ c35(int i2) {
        this.a = i2;
    }
}
