package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import com.newleaf.app.android.victor.common.HeadsetReceiver;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.hall.foryou.manage.a;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.f;
import com.newleaf.app.android.victor.manager.p;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qw3 implements LifecycleEventObserver {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public qw3(LifecycleObserver lifecycleObserver) {
        this.a = 4;
        this.b = lifecycleObserver;
        i81 i81Var = i81.c;
        Class<?> cls = lifecycleObserver.getClass();
        g81 g81Var = (g81) i81Var.a.get(cls);
        this.c = g81Var == null ? i81Var.a(cls, null) : g81Var;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        int i2;
        int i3 = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (i3) {
            case 0:
                f fVar = (f) obj2;
                ds5Var.getClass();
                lifecycle$Event.getClass();
                a aVar = (a) obj;
                aVar.l = lifecycle$Event;
                int i4 = pw3.$EnumSwitchMapping$0[lifecycle$Event.ordinal()];
                if (i4 == 1) {
                    aVar.g();
                    if (!aVar.e && !aVar.j && !aVar.g) {
                        HashMap map = nk2.a;
                        TabType tabType = TabType.FOR_YOU;
                        if (!nk2.a(tabType).e) {
                            aVar.w();
                            fVar.p.a();
                            rv.S("PlayForYou", "Event.ON_RESUME resumePlay isShowForceUpdate=" + aVar.e + ",hasDialogShowing=" + nk2.a(tabType).e + ",isClickPausePlay=" + aVar.j);
                        }
                    }
                    Integer num = aVar.C;
                    if (num == null || num.intValue() != 0) {
                        Integer num2 = aVar.C;
                        if (num2 != null && num2.intValue() == 1) {
                            aVar.z();
                        }
                    } else {
                        aVar.v(true);
                    }
                    break;
                } else if (i4 == 2) {
                    if (aVar.g() != null) {
                        if (aVar.s) {
                            aVar.j = false;
                            aVar.s = false;
                            if (!aVar.r && (i2 = aVar.A) != 7 && i2 != 6) {
                                aVar.o("other");
                            }
                            aVar.D();
                            dv9.s(fVar.u, "Event.ON_PAUSE goActivity sessionId=", "PlayForYou");
                        } else {
                            aVar.k("ForYouPlayerManage2.lifecyclePause");
                            dv9.s(fVar.u, "Event.ON_PAUSE pausePlay sessionId=", "PlayForYou");
                        }
                        fVar.r.c();
                    }
                    break;
                } else if (i4 == 3) {
                    if (aVar.s) {
                        aVar.j = false;
                        aVar.s = false;
                        dv9.s(fVar.u, "Event.ON_STOP stopPlay sessionId=", "PlayForYou");
                    }
                    break;
                } else if (i4 == 4) {
                    aVar.f2934h = null;
                    aVar.p = null;
                    aVar.q = null;
                    dv9.s(fVar.u, "Event.ON_DESTROY destroy sessionId=", "PlayForYou");
                    break;
                }
                break;
            case 1:
                o24 o24Var = (o24) obj;
                q14 q14Var = (q14) obj2;
                if (!q14Var.j.N()) {
                    ds5Var.getLifecycle().c(this);
                    FrameLayout frameLayout = (FrameLayout) o24Var.itemView;
                    WeakHashMap weakHashMap = d7b.a;
                    if (frameLayout.isAttachedToWindow()) {
                        q14Var.f(o24Var);
                    }
                    break;
                }
                break;
            case 2:
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    ((Handler) obj).removeCallbacks((c6) obj2);
                    ds5Var.getLifecycle().c(this);
                }
                break;
            case 3:
                ds5Var.getClass();
                lifecycle$Event.getClass();
                if (lifecycle$Event == Lifecycle$Event.ON_START) {
                    ((qr5) obj).c(this);
                    ((n59) obj2).d();
                }
                break;
            case 4:
                HashMap map2 = ((g81) obj2).a;
                g81.a((List) map2.get(lifecycle$Event), ds5Var, lifecycle$Event, obj);
                g81.a((List) map2.get(Lifecycle$Event.ON_ANY), ds5Var, lifecycle$Event, obj);
                break;
            case 5:
                ds5Var.getClass();
                lifecycle$Event.getClass();
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    ((Context) obj).unregisterReceiver((HeadsetReceiver) obj2);
                }
                break;
            case 6:
                ds5Var.getClass();
                lifecycle$Event.getClass();
                if (lifecycle$Event == Lifecycle$Event.ON_PAUSE) {
                    AudioManager audioManager = x20.f4537i;
                    if (audioManager != null) {
                        audioManager.abandonAudioFocus((AudioManager.OnAudioFocusChangeListener) obj);
                    }
                    x20.f4536h = null;
                    ((qr5) obj2).c(this);
                }
                break;
            default:
                AppCompatActivity appCompatActivity = (AppCompatActivity) obj2;
                ds5Var.getClass();
                lifecycle$Event.getClass();
                try {
                    if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                        p pVar = p.a;
                        p.h((xw5) obj, appCompatActivity);
                        yt9 yt9Var = p.f2148i;
                        if (yt9Var != null) {
                            yt9Var.h(null);
                        }
                        p.f2148i = null;
                        appCompatActivity.getLifecycle().c(this);
                        rv.S("VipLimitTimeDiscountManager", "--requestVipLimitTimePopupData  ON_DESTROY --");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    rv.C("VipLimitTimeDiscountManager", "--requestVipLimitTimePopupData  Exception=" + e + " --");
                }
                break;
        }
    }

    public /* synthetic */ qw3(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    public qw3(q14 q14Var, o24 o24Var) {
        this.a = 1;
        this.c = q14Var;
        this.b = o24Var;
    }
}
