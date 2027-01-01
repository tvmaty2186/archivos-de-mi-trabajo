package com.newleaf.app.android.victor.task.main;

import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.impl.c;
import com.crazymaple.common.base.AppConfig;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.VictorApplication;
import com.newleaf.app.android.victor.ad.splash.b;
import com.newleaf.app.android.victor.common.h;
import com.newleaf.app.android.victor.hall.TabType;
import com.newleaf.app.android.victor.manager.e;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.notification.ForegroundServiceConfig;
import com.newleaf.app.android.victor.notification.ForegroundServiceItem;
import com.newleaf.app.android.victor.notification.PushChannel;
import com.newleaf.app.android.victor.util.g;
import defpackage.al4;
import defpackage.cx3;
import defpackage.dd8;
import defpackage.ds5;
import defpackage.eq9;
import defpackage.g58;
import defpackage.gr1;
import defpackage.id8;
import defpackage.ji1;
import defpackage.nk2;
import defpackage.nub;
import defpackage.oo7;
import defpackage.os6;
import defpackage.ox7;
import defpackage.po7;
import defpackage.q21;
import defpackage.qy9;
import defpackage.rv;
import defpackage.s;
import defpackage.t07;
import defpackage.wr5;
import defpackage.xh5;
import defpackage.xxa;
import defpackage.zy5;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements LifecycleEventObserver {
    public final /* synthetic */ Context a;

    public a(LifecycleInitializer lifecycleInitializer, Context context) {
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x025a  */
    /* JADX WARN: Code duplicated, block: B:108:0x025f  */
    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        ForegroundServiceConfig foregroundServiceConfig;
        ForegroundServiceItem foregroundServiceItem;
        Object next;
        ds5Var.getClass();
        lifecycle$Event.getClass();
        int i2 = wr5.$EnumSwitchMapping$0[lifecycle$Event.ordinal()];
        int i3 = 0;
        if (i2 == 1) {
            rv.S("VictorApplication", "enter foreground");
            com.newleaf.app.android.victor.marketing.a aVar = com.newleaf.app.android.victor.marketing.a.a;
            com.newleaf.app.android.victor.marketing.a.k = false;
            if (xxa.a.B() != null && com.newleaf.app.android.victor.marketing.a.c()) {
                long j = com.newleaf.app.android.victor.marketing.a.j;
                if (j > 0) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (jElapsedRealtime >= j) {
                        aVar.f("foreground", false);
                    } else if (com.newleaf.app.android.victor.marketing.a.b == null) {
                        long j2 = com.newleaf.app.android.victor.marketing.a.f2151h;
                        if (j2 <= 0 || jElapsedRealtime - j2 < ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) {
                            aVar.g(j - jElapsedRealtime);
                        } else {
                            aVar.f("foreground", false);
                        }
                    } else if (jElapsedRealtime - com.newleaf.app.android.victor.marketing.a.g >= com.newleaf.app.android.victor.marketing.a.e()) {
                        aVar.f("foreground", false);
                    } else {
                        aVar.g(j - jElapsedRealtime);
                    }
                }
            }
            if (VictorApplication.b.get()) {
                al4 al4Var = al4.a;
                al4.c = new LifecycleInitializer$create$1$onStateChanged$2(b.n);
                t07.j();
            }
            q21 q21Var = q21.a;
            ExecutorService executorService = q21.f3930h;
            if (executorService != null) {
                executorService.execute(new s(10));
            }
            h hVar = h.a;
            h.f(0);
            boolean zI = os6.a.i();
            g gVar = g.a;
            g.X(0L, AppConfig.SP_KEY_APP_BACKGROUND_ENTER_TIME);
            if (zI) {
                k.k.c();
                q21.e();
                Context context = this.a;
                try {
                    if (AppConfig.INSTANCE.isInitApp()) {
                        context.getClass();
                        androidx.work.impl.a aVarB = androidx.work.impl.a.b(context);
                        aVarB.getClass();
                        androidx.work.impl.utils.a.c(aVarB, AppConfig.TAG_BACK_TO_REPORT_WORKER);
                    }
                } catch (Exception unused) {
                }
                com.newleaf.app.android.victor.notification.a.d();
                return;
            }
            return;
        }
        if (i2 == 2) {
            al4.c = null;
            VictorApplication.b.set(false);
            g gVar2 = g.a;
            g.X(0L, AppConfig.SP_KEY_APP_BACKGROUND_ENTER_TIME);
            return;
        }
        if (i2 != 3) {
            return;
        }
        rv.S("VictorApplication", "enter background");
        synchronized (com.newleaf.app.android.victor.marketing.a.a) {
            try {
                com.newleaf.app.android.victor.marketing.a.k = true;
                xh5 xh5Var = com.newleaf.app.android.victor.marketing.a.f2152i;
                if (xh5Var != null) {
                    xh5Var.h(null);
                }
                com.newleaf.app.android.victor.marketing.a.f2152i = null;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        al4.c = null;
        VictorApplication.b.set(true);
        g gVar3 = g.a;
        g.X(Long.valueOf(SystemClock.elapsedRealtime()), AppConfig.SP_KEY_APP_BACKGROUND_ENTER_TIME);
        ExecutorService executorService2 = q21.f3930h;
        if (executorService2 != null) {
            executorService2.execute(new s(8));
        }
        HashMap map = nk2.a;
        nk2.a(TabType.HOME).f("toBack");
        AppConfig appConfig = AppConfig.INSTANCE;
        boolean z = appConfig.isKeyguardLocked() || !appConfig.isScreenOn();
        if (!z) {
            CopyOnWriteArrayList copyOnWriteArrayList = dd8.a;
            if (SystemClock.elapsedRealtime() - dd8.d > 2000) {
                Context context2 = this.a;
                try {
                    k.k.getClass();
                    g58 g58Var = g.b;
                    if (g58Var == null) {
                        Intrinsics.h("preferences");
                        throw null;
                    }
                    int iIntValue = g58Var.b(60, "workmanager_loop_minute").intValue();
                    if (iIntValue < 15) {
                        iIntValue = 15;
                    }
                    po7 po7Var = (po7) new oo7(iIntValue).c();
                    context2.getClass();
                    androidx.work.impl.a aVarB2 = androidx.work.impl.a.b(context2);
                    aVarB2.getClass();
                    if (ExistingPeriodicWorkPolicy.KEEP == ExistingPeriodicWorkPolicy.UPDATE) {
                        c.a(aVarB2, po7Var);
                    } else {
                        new nub(aVarB2, AppConfig.TAG_BACK_TO_REPORT_WORKER, ExistingWorkPolicy.KEEP, Collections.singletonList(po7Var)).a();
                    }
                    Integer num = com.newleaf.app.android.victor.notification.a.f2154i;
                    if ((num == null || num.intValue() != 2) && !com.newleaf.app.android.victor.notification.a.n && (foregroundServiceConfig = com.newleaf.app.android.victor.notification.a.d) != null) {
                        List<ForegroundServiceItem> conf_list = foregroundServiceConfig.getConf_list();
                        if (conf_list != null) {
                            Iterator<T> it = conf_list.iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (((ForegroundServiceItem) next).getType() != 1);
                            foregroundServiceItem = (ForegroundServiceItem) next;
                        } else {
                            foregroundServiceItem = null;
                        }
                        if (foregroundServiceItem != null && foregroundServiceItem.getTrigger_type() == 2) {
                            String strB = qy9.b(foregroundServiceItem.getId());
                            PushChannel pushChannel = PushChannel.REELSHORT_PUSH;
                            String title = foregroundServiceItem.getTitle();
                            String strO = ji1.o(R.string.push_welcome_title);
                            strO.getClass();
                            String strA = qy9.a(title, strO);
                            String content = foregroundServiceItem.getContent();
                            String strO2 = ji1.o(R.string.push_welcome_content);
                            strO2.getClass();
                            String strA2 = qy9.a(content, strO2);
                            String strB2 = qy9.b(foregroundServiceItem.getImage_url());
                            int style = foregroundServiceItem.getStyle();
                            int type = foregroundServiceItem.getType();
                            int trigger_type = foregroundServiceItem.getTrigger_type();
                            String button_text = foregroundServiceItem.getButton_text();
                            String strO3 = ji1.o(R.string.push_button_continue);
                            strO3.getClass();
                            String strA3 = qy9.a(button_text, strO3);
                            int image_type = foregroundServiceItem.getImage_type();
                            Bundle bundle = new Bundle();
                            bundle.putInt("cms.v.local.foreground_service_manager_tag", foregroundServiceItem.getType());
                            bundle.putString("config_id", foregroundServiceItem.getId());
                            bundle.putInt("trigger_type", foregroundServiceItem.getTrigger_type());
                            cx3 cx3Var = new cx3(strB, pushChannel, strA, strA2, strB2, image_type, style, type, trigger_type, bundle, strA3);
                            Object objD = os6.a.d();
                            if (objD == null) {
                                objD = AppConfig.INSTANCE.getApplication();
                            }
                            id8.a(new gr1(25, objD, cx3Var));
                        }
                    }
                } catch (Exception unused2) {
                }
            }
        }
        AppConfig.INSTANCE.setKeyguardLockedOrScreenOffToBackstage(z);
        eq9.b();
        e.e();
        if (ox7.b() && ox7.b > 0) {
            i3 = 1;
        }
        if (i3 != 0) {
            g58 g58Var2 = g.b;
            if (g58Var2 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            g58Var2.h(i3, "happened_active_kill_app");
            zy5.a.e("PlayerCore", "player error, kill app");
            os6.a.j();
            Process.killProcess(Process.myPid());
        }
    }
}
