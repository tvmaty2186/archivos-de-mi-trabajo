package defpackage;

import android.content.Context;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelInfo;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.a;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.f;
import com.newleaf.app.android.victor.manager.l;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class iw3 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ForYouNewFragment b;

    public /* synthetic */ iw3(ForYouNewFragment forYouNewFragment, int i2) {
        this.a = i2;
        this.b = forYouNewFragment;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0101  */
    /* JADX WARN: Code duplicated, block: B:75:0x0107  */
    /* JADX WARN: Code duplicated, block: B:78:0x010c  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iD;
        boolean z;
        int i2;
        HallBookBean hallBookBeanF;
        je0 je0VarG;
        HallBookBean hallBookBeanF2;
        wi wiVar;
        int i3 = this.a;
        ForYouNewFragment forYouNewFragment = this.b;
        switch (i3) {
            case 0:
                return (a) e94.v(forYouNewFragment, a.class);
            case 1:
                Context contextRequireContext = forYouNewFragment.requireContext();
                contextRequireContext.getClass();
                return new xw5(contextRequireContext);
            case 2:
                forYouNewFragment.z(false);
                return Unit.a;
            case 3:
                com.newleaf.app.android.victor.hall.foryou.manage.a aVar = forYouNewFragment.k;
                if (aVar != null) {
                    je0 je0VarG2 = aVar.g();
                    if (je0VarG2 != null) {
                        iD = je0VarG2.d();
                        wi wiVar2 = je0VarG2.e;
                        if (wiVar2 == null || (i2 = wiVar2.p) == 7 || i2 == 6 || wiVar2.A) {
                            z = true;
                        }
                        if (z) {
                            aVar.j = false;
                            aVar.w();
                        } else if (iD != 5 || iD == 4) {
                            aVar.j = true;
                            aVar.k("ForYouPlayerManage2.onPressClick");
                        }
                    } else {
                        iD = -1;
                    }
                    z = false;
                    if (z) {
                        aVar.j = false;
                        aVar.w();
                    } else if (iD != 5) {
                        aVar.j = true;
                        aVar.k("ForYouPlayerManage2.onPressClick");
                    } else {
                        aVar.j = true;
                        aVar.k("ForYouPlayerManage2.onPressClick");
                    }
                }
                return Unit.a;
            case 4:
                com.newleaf.app.android.victor.hall.foryou.manage.a aVar2 = forYouNewFragment.k;
                if (aVar2 != null) {
                    xxa.a.getClass();
                    if (l.e0() && (((hallBookBeanF = aVar2.f(aVar2.m)) == null || hallBookBeanF.getVideo_type() != 5) && (je0VarG = aVar2.g()) != null && je0VarG.d() == 5)) {
                        i2b.b();
                        LiveEventBus.get(EventBusConfigKt.EVENT_TWO_SPEED_PLAYING_FOR_YOU_REFRESH).post(Boolean.TRUE);
                        aVar2.E(true);
                        wi wiVar3 = je0VarG.e;
                        if (wiVar3 != null) {
                            wiVar3.A(2.0f);
                        }
                        HallBookBean hallBookBeanF3 = aVar2.f(aVar2.m);
                        if (hallBookBeanF3 != null) {
                            lt8.a.G0(hallBookBeanF3.getSerial_number(), "press_switch_speed", "main_play_scene", "for_you", hallBookBeanF3.getBook_id(), hallBookBeanF3.getChapter_id(), hallBookBeanF3.getT_book_id(), MBridgeConstans.NATIVE_VIDEO_VERSION);
                        }
                    }
                }
                return Unit.a;
            case 5:
                com.newleaf.app.android.victor.hall.foryou.manage.a aVar3 = forYouNewFragment.k;
                if (aVar3 != null) {
                    xxa.a.getClass();
                    if (l.e0() && ((hallBookBeanF2 = aVar3.f(aVar3.m)) == null || hallBookBeanF2.getVideo_type() != 5)) {
                        LiveEventBus.get(EventBusConfigKt.EVENT_TWO_SPEED_PLAYING_FOR_YOU_REFRESH).post(Boolean.FALSE);
                        aVar3.E(false);
                        je0 je0VarG3 = aVar3.g();
                        if (je0VarG3 != null && (wiVar = je0VarG3.e) != null) {
                            wiVar.A(1.0f);
                        }
                    }
                }
                return Unit.a;
            case 6:
                com.newleaf.app.android.victor.hall.foryou.manage.a aVar4 = forYouNewFragment.k;
                if (aVar4 != null) {
                    aVar4.k("ForYouNewFragment.audioBecomingNoisy");
                }
                return Unit.a;
            case 7:
                ForYouChannelInfo forYouChannelInfo = forYouNewFragment.m;
                if (forYouChannelInfo != null) {
                    f.l((f) forYouNewFragment.l(), forYouChannelInfo, null, 19);
                }
                return Unit.a;
            default:
                com.newleaf.app.android.victor.hall.foryou.manage.a aVar5 = forYouNewFragment.k;
                if (aVar5 != null) {
                    aVar5.w();
                }
                return Unit.a;
        }
    }
}
