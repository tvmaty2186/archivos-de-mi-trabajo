package com.newleaf.app.android.victor.player.statistics;

import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle$State;
import com.cms.ad.sdk.api.Const;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.lottery.LotteryFloatingView;
import com.newleaf.app.android.victor.player.statistics.PlayStatisticsFloatChildView;
import com.newleaf.app.android.victor.player.statistics.PlayStatisticsFloatContainer;
import com.newleaf.app.android.victor.player.statistics.PlayStatisticsFloatView;
import com.newleaf.app.android.victor.player.statistics.c;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.view.floatview.WatchTaskFloatContainer;
import defpackage.aa;
import defpackage.at7;
import defpackage.bbb;
import defpackage.bt7;
import defpackage.c81;
import defpackage.cw1;
import defpackage.cw7;
import defpackage.do3;
import defpackage.ds5;
import defpackage.dv9;
import defpackage.e16;
import defpackage.e61;
import defpackage.e92;
import defpackage.ebb;
import defpackage.ga;
import defpackage.gb6;
import defpackage.hya;
import defpackage.ij6;
import defpackage.jc7;
import defpackage.js1;
import defpackage.jt7;
import defpackage.ki1;
import defpackage.kr1;
import defpackage.kt7;
import defpackage.kw3;
import defpackage.oq7;
import defpackage.pq;
import defpackage.qr5;
import defpackage.slb;
import defpackage.ss7;
import defpackage.v10;
import defpackage.wq8;
import defpackage.xxa;
import defpackage.yt9;
import defpackage.yz0;
import defpackage.zg0;
import defpackage.zs7;
import defpackage.zy5;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c implements e92 {
    public final AppCompatActivity a;
    public final h b;
    public final PlayStatisticsFloatContainer c;
    public final WatchTaskFloatContainer d;
    public final cw7 e;
    public final cw7 f;
    public final e g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final slb f2236h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2237i;
    public boolean j;
    public String k;
    public String l;
    public final ga m;
    public final zs7 n;
    public final zs7 o;
    public final zs7 p;
    public final zs7 q;
    public final zs7 r;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [jc7, zs7] */
    /* JADX WARN: Type inference failed for: r12v11, types: [jc7, zs7] */
    /* JADX WARN: Type inference failed for: r13v5, types: [jc7, zs7] */
    /* JADX WARN: Type inference failed for: r1v3, types: [jc7, zs7] */
    /* JADX WARN: Type inference failed for: r2v3, types: [jc7, zs7] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public c(AppCompatActivity appCompatActivity, h hVar, PlayStatisticsFloatContainer playStatisticsFloatContainer, WatchTaskFloatContainer watchTaskFloatContainer, cw7 cw7Var, cw7 cw7Var2) {
        qr5 lifecycle;
        hVar.getClass();
        playStatisticsFloatContainer.getClass();
        watchTaskFloatContainer.getClass();
        this.a = appCompatActivity;
        this.b = hVar;
        this.c = playStatisticsFloatContainer;
        this.d = watchTaskFloatContainer;
        this.e = cw7Var;
        this.f = cw7Var2;
        ebb viewModelStore = appCompatActivity.getViewModelStore();
        bbb defaultViewModelProviderFactory = appCompatActivity.getDefaultViewModelProviderFactory();
        cw1 defaultViewModelCreationExtras = appCompatActivity.getDefaultViewModelCreationExtras();
        viewModelStore.getClass();
        defaultViewModelProviderFactory.getClass();
        defaultViewModelCreationExtras.getClass();
        pq pqVar = new pq(viewModelStore, defaultViewModelProviderFactory, defaultViewModelCreationExtras);
        c81 c81VarA = wq8.a(e.class);
        String qualifiedName = c81VarA.getQualifiedName();
        if (qualifiedName == null) {
            zg0.p("Local and anonymous classes can not be ViewModels");
            throw null;
        }
        e eVar = (e) pqVar.f(c81VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(qualifiedName));
        this.g = eVar;
        slb slbVar = new slb();
        slbVar.a = hVar;
        this.f2236h = slbVar;
        oq7 oq7Var = hVar.w1;
        AtomicBoolean atomicBoolean = oq7.o;
        this.j = oq7Var.e(null);
        this.k = xxa.a.A();
        final int i2 = 2;
        this.m = appCompatActivity.getActivityResultRegistry().c("play_statistics_reward", new aa(i2), new kw3(this, 24));
        final int i3 = 0;
        ?? r12 = new jc7(this) { // from class: zs7
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                Function0 function0;
                int i4 = i3;
                c cVar = this.b;
                switch (i4) {
                    case 0:
                        ts7 ts7Var = (ts7) obj;
                        ts7Var.getClass();
                        if (!cVar.f2237i && Intrinsics.b(ts7Var.b, xxa.a.A())) {
                            String str = ts7Var.b;
                            cVar.k = str;
                            cVar.g.k(ts7Var.a, str, ts7Var.c, ts7Var.d, ts7Var.e);
                            break;
                        }
                        break;
                    case 1:
                        ht7 ht7Var = (ht7) obj;
                        ht7Var.getClass();
                        if (!cVar.f2237i) {
                            PlayStatisticsFloatContainer playStatisticsFloatContainer2 = cVar.c;
                            PlayStatisticsFloatView playStatisticsFloatView = playStatisticsFloatContainer2.s;
                            int i5 = ht7Var.b;
                            String str2 = ht7Var.a;
                            String str3 = ht7Var.c;
                            if (!playStatisticsFloatContainer2.B) {
                                boolean hasDisplayPriority = playStatisticsFloatContainer2.getHasDisplayPriority();
                                ht7 ht7Var2 = playStatisticsFloatContainer2.y;
                                boolean z = (ht7Var2 != null && Intrinsics.b(ht7Var2.c, str3) && ht7Var2.a.equals(str2) && ht7Var2.b == i5) ? false : true;
                                boolean z2 = (ht7Var2 != null && ht7Var2.d == ht7Var.d && ht7Var2.f2957h == ht7Var.f2957h) ? false : true;
                                boolean z3 = (z || !hasDisplayPriority || ht7Var2 == null || ht7Var2.f2958i || !ht7Var.f2958i) ? false : true;
                                playStatisticsFloatContainer2.y = ht7Var;
                                if (z) {
                                    playStatisticsFloatContainer2.C = false;
                                }
                                if (z || z2) {
                                    playStatisticsFloatContainer2.A = xs7.b(i5, str3, str2);
                                }
                                if (!playStatisticsFloatContainer2.getHasDisplayPriority()) {
                                    playStatisticsFloatView.setActive(false);
                                }
                                playStatisticsFloatView.getClass();
                                PlayStatisticsFloatChildView playStatisticsFloatChildView = playStatisticsFloatView.A;
                                if (playStatisticsFloatChildView != null) {
                                    playStatisticsFloatChildView.e(ht7Var);
                                }
                                playStatisticsFloatContainer2.v();
                                if (z3) {
                                    LinkedHashMap linkedHashMapN = v10.n("_scene_name", "chap_play_scene", "_page_name", "player");
                                    linkedHashMapN.put("_action", "hide");
                                    linkedHashMapN.put("ui_type", "2");
                                    lt8.a.I("m_custom_event", "task_suspended_window", linkedHashMapN);
                                }
                                if (z || z2) {
                                    playStatisticsFloatContainer2.u();
                                }
                                if (hasDisplayPriority != playStatisticsFloatContainer2.getHasDisplayPriority() && (function0 = playStatisticsFloatContainer2.F) != null) {
                                    function0.invoke();
                                }
                            }
                            cVar.d();
                        }
                        break;
                    case 2:
                        if (((Boolean) obj).booleanValue()) {
                            cVar.c();
                        }
                        cVar.d();
                        break;
                    case 3:
                        obj.getClass();
                        cVar.a();
                        break;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        if (!cVar.f2237i && zBooleanValue) {
                            cVar.g.t();
                            break;
                        }
                        break;
                }
            }
        };
        this.n = r12;
        final int i4 = 1;
        ?? r13 = new jc7(this) { // from class: zs7
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                Function0 function0;
                int i5 = i4;
                c cVar = this.b;
                switch (i5) {
                    case 0:
                        ts7 ts7Var = (ts7) obj;
                        ts7Var.getClass();
                        if (!cVar.f2237i && Intrinsics.b(ts7Var.b, xxa.a.A())) {
                            String str = ts7Var.b;
                            cVar.k = str;
                            cVar.g.k(ts7Var.a, str, ts7Var.c, ts7Var.d, ts7Var.e);
                            break;
                        }
                        break;
                    case 1:
                        ht7 ht7Var = (ht7) obj;
                        ht7Var.getClass();
                        if (!cVar.f2237i) {
                            PlayStatisticsFloatContainer playStatisticsFloatContainer2 = cVar.c;
                            PlayStatisticsFloatView playStatisticsFloatView = playStatisticsFloatContainer2.s;
                            int i6 = ht7Var.b;
                            String str2 = ht7Var.a;
                            String str3 = ht7Var.c;
                            if (!playStatisticsFloatContainer2.B) {
                                boolean hasDisplayPriority = playStatisticsFloatContainer2.getHasDisplayPriority();
                                ht7 ht7Var2 = playStatisticsFloatContainer2.y;
                                boolean z = (ht7Var2 != null && Intrinsics.b(ht7Var2.c, str3) && ht7Var2.a.equals(str2) && ht7Var2.b == i6) ? false : true;
                                boolean z2 = (ht7Var2 != null && ht7Var2.d == ht7Var.d && ht7Var2.f2957h == ht7Var.f2957h) ? false : true;
                                boolean z3 = (z || !hasDisplayPriority || ht7Var2 == null || ht7Var2.f2958i || !ht7Var.f2958i) ? false : true;
                                playStatisticsFloatContainer2.y = ht7Var;
                                if (z) {
                                    playStatisticsFloatContainer2.C = false;
                                }
                                if (z || z2) {
                                    playStatisticsFloatContainer2.A = xs7.b(i6, str3, str2);
                                }
                                if (!playStatisticsFloatContainer2.getHasDisplayPriority()) {
                                    playStatisticsFloatView.setActive(false);
                                }
                                playStatisticsFloatView.getClass();
                                PlayStatisticsFloatChildView playStatisticsFloatChildView = playStatisticsFloatView.A;
                                if (playStatisticsFloatChildView != null) {
                                    playStatisticsFloatChildView.e(ht7Var);
                                }
                                playStatisticsFloatContainer2.v();
                                if (z3) {
                                    LinkedHashMap linkedHashMapN = v10.n("_scene_name", "chap_play_scene", "_page_name", "player");
                                    linkedHashMapN.put("_action", "hide");
                                    linkedHashMapN.put("ui_type", "2");
                                    lt8.a.I("m_custom_event", "task_suspended_window", linkedHashMapN);
                                }
                                if (z || z2) {
                                    playStatisticsFloatContainer2.u();
                                }
                                if (hasDisplayPriority != playStatisticsFloatContainer2.getHasDisplayPriority() && (function0 = playStatisticsFloatContainer2.F) != null) {
                                    function0.invoke();
                                }
                            }
                            cVar.d();
                        }
                        break;
                    case 2:
                        if (((Boolean) obj).booleanValue()) {
                            cVar.c();
                        }
                        cVar.d();
                        break;
                    case 3:
                        obj.getClass();
                        cVar.a();
                        break;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        if (!cVar.f2237i && zBooleanValue) {
                            cVar.g.t();
                            break;
                        }
                        break;
                }
            }
        };
        this.o = r13;
        ?? r1 = new jc7(this) { // from class: zs7
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                Function0 function0;
                int i5 = i2;
                c cVar = this.b;
                switch (i5) {
                    case 0:
                        ts7 ts7Var = (ts7) obj;
                        ts7Var.getClass();
                        if (!cVar.f2237i && Intrinsics.b(ts7Var.b, xxa.a.A())) {
                            String str = ts7Var.b;
                            cVar.k = str;
                            cVar.g.k(ts7Var.a, str, ts7Var.c, ts7Var.d, ts7Var.e);
                            break;
                        }
                        break;
                    case 1:
                        ht7 ht7Var = (ht7) obj;
                        ht7Var.getClass();
                        if (!cVar.f2237i) {
                            PlayStatisticsFloatContainer playStatisticsFloatContainer2 = cVar.c;
                            PlayStatisticsFloatView playStatisticsFloatView = playStatisticsFloatContainer2.s;
                            int i6 = ht7Var.b;
                            String str2 = ht7Var.a;
                            String str3 = ht7Var.c;
                            if (!playStatisticsFloatContainer2.B) {
                                boolean hasDisplayPriority = playStatisticsFloatContainer2.getHasDisplayPriority();
                                ht7 ht7Var2 = playStatisticsFloatContainer2.y;
                                boolean z = (ht7Var2 != null && Intrinsics.b(ht7Var2.c, str3) && ht7Var2.a.equals(str2) && ht7Var2.b == i6) ? false : true;
                                boolean z2 = (ht7Var2 != null && ht7Var2.d == ht7Var.d && ht7Var2.f2957h == ht7Var.f2957h) ? false : true;
                                boolean z3 = (z || !hasDisplayPriority || ht7Var2 == null || ht7Var2.f2958i || !ht7Var.f2958i) ? false : true;
                                playStatisticsFloatContainer2.y = ht7Var;
                                if (z) {
                                    playStatisticsFloatContainer2.C = false;
                                }
                                if (z || z2) {
                                    playStatisticsFloatContainer2.A = xs7.b(i6, str3, str2);
                                }
                                if (!playStatisticsFloatContainer2.getHasDisplayPriority()) {
                                    playStatisticsFloatView.setActive(false);
                                }
                                playStatisticsFloatView.getClass();
                                PlayStatisticsFloatChildView playStatisticsFloatChildView = playStatisticsFloatView.A;
                                if (playStatisticsFloatChildView != null) {
                                    playStatisticsFloatChildView.e(ht7Var);
                                }
                                playStatisticsFloatContainer2.v();
                                if (z3) {
                                    LinkedHashMap linkedHashMapN = v10.n("_scene_name", "chap_play_scene", "_page_name", "player");
                                    linkedHashMapN.put("_action", "hide");
                                    linkedHashMapN.put("ui_type", "2");
                                    lt8.a.I("m_custom_event", "task_suspended_window", linkedHashMapN);
                                }
                                if (z || z2) {
                                    playStatisticsFloatContainer2.u();
                                }
                                if (hasDisplayPriority != playStatisticsFloatContainer2.getHasDisplayPriority() && (function0 = playStatisticsFloatContainer2.F) != null) {
                                    function0.invoke();
                                }
                            }
                            cVar.d();
                        }
                        break;
                    case 2:
                        if (((Boolean) obj).booleanValue()) {
                            cVar.c();
                        }
                        cVar.d();
                        break;
                    case 3:
                        obj.getClass();
                        cVar.a();
                        break;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        if (!cVar.f2237i && zBooleanValue) {
                            cVar.g.t();
                            break;
                        }
                        break;
                }
            }
        };
        this.p = r1;
        final int i5 = 3;
        ?? r0 = new jc7(this) { // from class: zs7
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                Function0 function0;
                int i6 = i5;
                c cVar = this.b;
                switch (i6) {
                    case 0:
                        ts7 ts7Var = (ts7) obj;
                        ts7Var.getClass();
                        if (!cVar.f2237i && Intrinsics.b(ts7Var.b, xxa.a.A())) {
                            String str = ts7Var.b;
                            cVar.k = str;
                            cVar.g.k(ts7Var.a, str, ts7Var.c, ts7Var.d, ts7Var.e);
                            break;
                        }
                        break;
                    case 1:
                        ht7 ht7Var = (ht7) obj;
                        ht7Var.getClass();
                        if (!cVar.f2237i) {
                            PlayStatisticsFloatContainer playStatisticsFloatContainer2 = cVar.c;
                            PlayStatisticsFloatView playStatisticsFloatView = playStatisticsFloatContainer2.s;
                            int i7 = ht7Var.b;
                            String str2 = ht7Var.a;
                            String str3 = ht7Var.c;
                            if (!playStatisticsFloatContainer2.B) {
                                boolean hasDisplayPriority = playStatisticsFloatContainer2.getHasDisplayPriority();
                                ht7 ht7Var2 = playStatisticsFloatContainer2.y;
                                boolean z = (ht7Var2 != null && Intrinsics.b(ht7Var2.c, str3) && ht7Var2.a.equals(str2) && ht7Var2.b == i7) ? false : true;
                                boolean z2 = (ht7Var2 != null && ht7Var2.d == ht7Var.d && ht7Var2.f2957h == ht7Var.f2957h) ? false : true;
                                boolean z3 = (z || !hasDisplayPriority || ht7Var2 == null || ht7Var2.f2958i || !ht7Var.f2958i) ? false : true;
                                playStatisticsFloatContainer2.y = ht7Var;
                                if (z) {
                                    playStatisticsFloatContainer2.C = false;
                                }
                                if (z || z2) {
                                    playStatisticsFloatContainer2.A = xs7.b(i7, str3, str2);
                                }
                                if (!playStatisticsFloatContainer2.getHasDisplayPriority()) {
                                    playStatisticsFloatView.setActive(false);
                                }
                                playStatisticsFloatView.getClass();
                                PlayStatisticsFloatChildView playStatisticsFloatChildView = playStatisticsFloatView.A;
                                if (playStatisticsFloatChildView != null) {
                                    playStatisticsFloatChildView.e(ht7Var);
                                }
                                playStatisticsFloatContainer2.v();
                                if (z3) {
                                    LinkedHashMap linkedHashMapN = v10.n("_scene_name", "chap_play_scene", "_page_name", "player");
                                    linkedHashMapN.put("_action", "hide");
                                    linkedHashMapN.put("ui_type", "2");
                                    lt8.a.I("m_custom_event", "task_suspended_window", linkedHashMapN);
                                }
                                if (z || z2) {
                                    playStatisticsFloatContainer2.u();
                                }
                                if (hasDisplayPriority != playStatisticsFloatContainer2.getHasDisplayPriority() && (function0 = playStatisticsFloatContainer2.F) != null) {
                                    function0.invoke();
                                }
                            }
                            cVar.d();
                        }
                        break;
                    case 2:
                        if (((Boolean) obj).booleanValue()) {
                            cVar.c();
                        }
                        cVar.d();
                        break;
                    case 3:
                        obj.getClass();
                        cVar.a();
                        break;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        if (!cVar.f2237i && zBooleanValue) {
                            cVar.g.t();
                            break;
                        }
                        break;
                }
            }
        };
        this.q = r0;
        final int i6 = 4;
        ?? r2 = new jc7(this) { // from class: zs7
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                Function0 function0;
                int i7 = i6;
                c cVar = this.b;
                switch (i7) {
                    case 0:
                        ts7 ts7Var = (ts7) obj;
                        ts7Var.getClass();
                        if (!cVar.f2237i && Intrinsics.b(ts7Var.b, xxa.a.A())) {
                            String str = ts7Var.b;
                            cVar.k = str;
                            cVar.g.k(ts7Var.a, str, ts7Var.c, ts7Var.d, ts7Var.e);
                            break;
                        }
                        break;
                    case 1:
                        ht7 ht7Var = (ht7) obj;
                        ht7Var.getClass();
                        if (!cVar.f2237i) {
                            PlayStatisticsFloatContainer playStatisticsFloatContainer2 = cVar.c;
                            PlayStatisticsFloatView playStatisticsFloatView = playStatisticsFloatContainer2.s;
                            int i8 = ht7Var.b;
                            String str2 = ht7Var.a;
                            String str3 = ht7Var.c;
                            if (!playStatisticsFloatContainer2.B) {
                                boolean hasDisplayPriority = playStatisticsFloatContainer2.getHasDisplayPriority();
                                ht7 ht7Var2 = playStatisticsFloatContainer2.y;
                                boolean z = (ht7Var2 != null && Intrinsics.b(ht7Var2.c, str3) && ht7Var2.a.equals(str2) && ht7Var2.b == i8) ? false : true;
                                boolean z2 = (ht7Var2 != null && ht7Var2.d == ht7Var.d && ht7Var2.f2957h == ht7Var.f2957h) ? false : true;
                                boolean z3 = (z || !hasDisplayPriority || ht7Var2 == null || ht7Var2.f2958i || !ht7Var.f2958i) ? false : true;
                                playStatisticsFloatContainer2.y = ht7Var;
                                if (z) {
                                    playStatisticsFloatContainer2.C = false;
                                }
                                if (z || z2) {
                                    playStatisticsFloatContainer2.A = xs7.b(i8, str3, str2);
                                }
                                if (!playStatisticsFloatContainer2.getHasDisplayPriority()) {
                                    playStatisticsFloatView.setActive(false);
                                }
                                playStatisticsFloatView.getClass();
                                PlayStatisticsFloatChildView playStatisticsFloatChildView = playStatisticsFloatView.A;
                                if (playStatisticsFloatChildView != null) {
                                    playStatisticsFloatChildView.e(ht7Var);
                                }
                                playStatisticsFloatContainer2.v();
                                if (z3) {
                                    LinkedHashMap linkedHashMapN = v10.n("_scene_name", "chap_play_scene", "_page_name", "player");
                                    linkedHashMapN.put("_action", "hide");
                                    linkedHashMapN.put("ui_type", "2");
                                    lt8.a.I("m_custom_event", "task_suspended_window", linkedHashMapN);
                                }
                                if (z || z2) {
                                    playStatisticsFloatContainer2.u();
                                }
                                if (hasDisplayPriority != playStatisticsFloatContainer2.getHasDisplayPriority() && (function0 = playStatisticsFloatContainer2.F) != null) {
                                    function0.invoke();
                                }
                            }
                            cVar.d();
                        }
                        break;
                    case 2:
                        if (((Boolean) obj).booleanValue()) {
                            cVar.c();
                        }
                        cVar.d();
                        break;
                    case 3:
                        obj.getClass();
                        cVar.a();
                        break;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        if (!cVar.f2237i && zBooleanValue) {
                            cVar.g.t();
                            break;
                        }
                        break;
                }
            }
        };
        this.r = r2;
        PlayStatisticsPlayerBinding$1 playStatisticsPlayerBinding$1 = new PlayStatisticsPlayerBinding$1(this);
        PlayStatisticsPlayerBinding$2 playStatisticsPlayerBinding$2 = new PlayStatisticsPlayerBinding$2(this);
        kr1 kr1Var = playStatisticsFloatContainer.H;
        if (!playStatisticsFloatContainer.B) {
            AppCompatActivity appCompatActivity2 = playStatisticsFloatContainer.x;
            if (appCompatActivity2 != null && (lifecycle = appCompatActivity2.getLifecycle()) != null) {
                lifecycle.c(kr1Var);
            }
            playStatisticsFloatContainer.x = appCompatActivity;
            playStatisticsFloatContainer.F = playStatisticsPlayerBinding$2;
            playStatisticsFloatContainer.E = playStatisticsPlayerBinding$1;
            appCompatActivity.getLifecycle().a(kr1Var);
            playStatisticsFloatContainer.s.setOnFloatClickListener(new gb6(playStatisticsFloatContainer));
            playStatisticsFloatContainer.s();
        }
        eVar.f2238h.observe(appCompatActivity, r13);
        hVar.p.observe(appCompatActivity, r12);
        hVar.N1.observe(appCompatActivity, r1);
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).observe(appCompatActivity, r0);
        LiveEventBus.get(EventBusConfigKt.EVENT_NETWORK_AVAILABLE_STATE, Boolean.TYPE).observe(appCompatActivity, r2);
        appCompatActivity.getLifecycle().a(this);
        d();
    }

    public final void a() {
        if (this.f2237i) {
            return;
        }
        String strA = xxa.a.A();
        if (Intrinsics.b(this.k, strA)) {
            return;
        }
        this.k = strA;
        this.b.q = null;
        this.g.k(this.f2236h.a(), strA, null, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime());
    }

    public final void b(long j) {
        String str;
        String str2;
        kt7 kt7Var;
        boolean z;
        boolean z2;
        long jMin;
        Long l;
        e eVar;
        if (this.f2237i) {
            return;
        }
        a();
        d();
        if (!((Boolean) this.e.invoke()).booleanValue()) {
            str = "paused_or_buffering";
        } else if (((Boolean) this.f.invoke()).booleanValue()) {
            str = "video_ad";
        } else if (Intrinsics.b(this.b.N1.getValue(), Boolean.TRUE)) {
            str = "native_ad";
        } else {
            str = (this.a.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED) || this.j) ? "allowed" : "background";
        }
        boolean zB = Intrinsics.b(this.l, str);
        slb slbVar = this.f2236h;
        if (!zB) {
            zy5 zy5Var = zy5.a;
            String strA = slbVar.a();
            String strB = slbVar.b();
            boolean z3 = this.j;
            StringBuilder sbO = dv9.o("[playback] 计时门控 gate=", str, ", book=", strA, ", chapter=");
            sbO.append(strB);
            sbO.append(", pip=");
            sbO.append(z3);
            zy5Var.f("PlayStatistics", sbO.toString());
            this.l = str;
        }
        boolean zEquals = str.equals("allowed");
        e eVar2 = this.g;
        if (!zEquals) {
            eVar2.u();
            return;
        }
        String strA2 = slbVar.a();
        String strB2 = slbVar.b();
        long jC = slbVar.c();
        LinkedHashMap linkedHashMap = eVar2.m;
        e61 e61Var = eVar2.k;
        kt7 kt7Var2 = eVar2.o;
        if (kt7Var2 == null) {
            return;
        }
        ss7 ss7Var = kt7Var2.c;
        bt7 bt7Var = kt7Var2.e;
        if (eVar2.v || !eVar2.o(kt7Var2)) {
            e61Var.c = null;
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i2 = eVar2.r ? 2 : 1;
        long jC2 = bt7Var.c(i2, kt7Var2.f, strA2);
        if (eVar2.P || !Intrinsics.b(eVar2.q, strA2) || StringsKt.V(strB2) || jC <= 0 || jC > 9223372036854775L || kt7Var2.j || kt7Var2.f3526h || jC2 <= 0) {
            e61Var.c = null;
            return;
        }
        int i3 = i2;
        jt7 jt7Var = new jt7(eVar2.p, strA2, strB2, ss7Var);
        if (Intrinsics.b(eVar2.s, jt7Var)) {
            str2 = "PlayStatistics";
        } else {
            eVar2.u();
            yt9 yt9Var = eVar2.t;
            if (yt9Var != null) {
                yt9Var.h(null);
            }
            eVar2.s = jt7Var;
            zy5 zy5Var2 = zy5.a;
            StringBuilder sbO2 = dv9.o("[chapter] 切换剧集 book=", strA2, ", chapter=", strB2, ", durationSeconds=");
            sbO2.append(jC);
            str2 = "PlayStatistics";
            zy5Var2.f(str2, sbO2.toString());
        }
        if (eVar2.n.contains(jt7Var)) {
            return;
        }
        Long l2 = (Long) linkedHashMap.get(jt7Var);
        if (l2 == null) {
            e61Var.c = null;
            yt9 yt9Var2 = eVar2.t;
            if (yt9Var2 == null || !yt9Var2.isActive()) {
                eVar2.t = ki1.C(hya.L(eVar2), null, null, new PlayStatisticsViewModel$onProgress$1(eVar2.O, eVar2, jt7Var, kt7Var2, jC, null), 3);
                return;
            }
            return;
        }
        long jB = e.B(kt7Var2);
        long j2 = bt7Var.d;
        long j3 = jC * 1000;
        long jLongValue = j3 - l2.longValue();
        long j4 = kt7Var2.g;
        Long l3 = (Long) e61Var.c;
        long j5 = e61Var.b;
        e61Var.c = Long.valueOf(jElapsedRealtime);
        e61Var.b = j;
        if (l3 == null) {
            kt7Var = kt7Var2;
            jMin = 0;
            z = false;
            z2 = true;
        } else {
            long jLongValue2 = jElapsedRealtime - l3.longValue();
            long j6 = j - j5;
            if (1 > jLongValue2 || jLongValue2 >= 701 || j6 <= 0) {
                kt7Var = kt7Var2;
                z = false;
            } else {
                z = false;
                kt7Var = kt7Var2;
                if (j6 <= Math.max(2000L, jLongValue2 * 4)) {
                    long jLongValue3 = j4 - l3.longValue();
                    if (jLongValue3 < 0) {
                        jLongValue3 = 0;
                    }
                    if (jLongValue < 0) {
                        jLongValue = 0;
                    }
                    if (jC2 < 0) {
                        jC2 = 0;
                    }
                    z2 = true;
                    long[] jArr = {jLongValue3, jLongValue, jC2};
                    int i4 = 0;
                    jMin = jLongValue2;
                    for (int i5 = 3; i4 < i5; i5 = 3) {
                        long[] jArr2 = jArr;
                        jMin = Math.min(jMin, jArr2[i4]);
                        i4++;
                        jArr = jArr2;
                    }
                }
            }
            z2 = true;
            jMin = 0;
        }
        if (jMin <= 0) {
            eVar2.q(jElapsedRealtime);
            return;
        }
        linkedHashMap.put(jt7Var, Long.valueOf(l2.longValue() + jMin));
        if (jMin <= 0) {
            zg0.p("Failed requirement.");
            return;
        }
        long j7 = bt7Var.d;
        bt7Var.d = j7 + jMin;
        bt7Var.c = (((long) i3) * jMin) + bt7Var.c;
        at7 at7Var = new at7(strA2, strB2, i3);
        LinkedHashMap linkedHashMap2 = bt7Var.a;
        Long l4 = (Long) linkedHashMap2.get(at7Var);
        linkedHashMap2.put(at7Var, Long.valueOf((l4 != null ? l4.longValue() : 0L) + jMin));
        boolean z4 = bt7Var.d / 30000 > j7 / 30000 ? z2 : z;
        long jB2 = (e.B(kt7Var) / 30000) - (jB / 30000);
        if (jB2 > 0) {
            eVar2.J += jB2;
        }
        long jB3 = e.B(kt7Var);
        kt7 kt7Var3 = kt7Var;
        long j8 = kt7Var3.f;
        boolean z5 = (jB3 < j8 || bt7Var.c(i3, j8, strA2) != 0) ? z : z2;
        if (j2 / Const.REPORT_TIME_INTERVAL != bt7Var.d / Const.REPORT_TIME_INTERVAL || z5) {
            zy5 zy5Var3 = zy5.a;
            long j9 = kt7Var3.b;
            l = l2;
            String str3 = ss7Var.a;
            int i6 = ss7Var.b;
            long jLongValue4 = l.longValue() + jMin;
            long jB4 = e.B(kt7Var3);
            long j10 = kt7Var3.f;
            long jB5 = bt7Var.b();
            StringBuilder sb = new StringBuilder("[progress] 有效累计 cycle=");
            sb.append(j9);
            sb.append(", task=");
            sb.append(str3);
            v10.r(i6, ", index=", ", book=", strA2, sb);
            js1.s(sb, ", chapter=", strB2, ", incrementMs=");
            yz0.r(sb, jMin, ", multiplier=", i3);
            ij6.y(sb, jLongValue4, ", watchedMs=", ", rewardMs=");
            sb.append(jB4);
            ij6.y(sb, j10, ", targetMs=", ", laps=");
            sb.append(jB2);
            zy5Var3.f(str2, do3.l(sb, jB5, ", pendingMs=", ", mock=false"));
        } else {
            l = l2;
        }
        if (l.longValue() + jMin >= j3) {
            zy5 zy5Var4 = zy5.a;
            long jLongValue5 = l.longValue() + jMin;
            StringBuilder sbO3 = dv9.o("[chapter] 本活动剧集额度耗尽 book=", strA2, ", chapter=", strB2, ", watchedMs=");
            sbO3.append(jLongValue5);
            zy5Var4.f(str2, sbO3.toString());
        }
        eVar2.w();
        if (jB2 > 0 || z4 || z5) {
            eVar = eVar2;
            eVar.A(jt7Var);
        } else {
            eVar = eVar2;
        }
        if (jElapsedRealtime < kt7Var3.g && (z4 || z5)) {
            eVar.y(kt7Var3, z5);
        }
        eVar.q(jElapsedRealtime);
    }

    public final void c() {
        if (this.f2237i) {
            return;
        }
        zy5 zy5Var = zy5.a;
        slb slbVar = this.f2236h;
        zy5Var.f("PlayStatistics", do3.j("[pause] 播放事件结算 book=", slbVar.a(), ", chapter=", slbVar.b()));
        this.l = null;
        this.g.u();
    }

    public final void d() {
        LotteryFloatingView lotteryFloatingView;
        if (this.f2237i) {
            return;
        }
        h hVar = this.b;
        Object value = hVar.N1.getValue();
        Boolean bool = Boolean.TRUE;
        boolean z = false;
        boolean z2 = Intrinsics.b(value, bool) || ((Boolean) this.f.invoke()).booleanValue();
        e16 e16Var = e16.a;
        WeakHashMap weakHashMap = e16.m;
        AppCompatActivity appCompatActivity = this.a;
        if (Intrinsics.b(weakHashMap.get(appCompatActivity), bool) != z2) {
            if (z2) {
                weakHashMap.put(appCompatActivity, bool);
            } else {
                weakHashMap.remove(appCompatActivity);
            }
            if (z2 && (lotteryFloatingView = (LotteryFloatingView) e16.l.get(appCompatActivity)) != null) {
                lotteryFloatingView.setVisibility(8);
            }
            if (e16.k.get() == appCompatActivity) {
                e16Var.j();
            }
        }
        if (appCompatActivity.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED) && !this.j && hVar.F1 != 2 && hVar.k1 != 1 && !z2) {
            z = true;
        }
        PlayStatisticsFloatContainer playStatisticsFloatContainer = this.c;
        playStatisticsFloatContainer.setPageActive(z);
        boolean hasDisplayPriority = playStatisticsFloatContainer.getHasDisplayPriority();
        WatchTaskFloatContainer watchTaskFloatContainer = this.d;
        watchTaskFloatContainer.setSuppressedByPlayStatistics(hasDisplayPriority);
        watchTaskFloatContainer.setPageActive(z);
    }

    public final void e() {
        if (this.f2237i) {
            return;
        }
        this.f2237i = true;
        WatchTaskFloatContainer watchTaskFloatContainer = this.d;
        watchTaskFloatContainer.setPageActive(false);
        PlayStatisticsFloatContainer playStatisticsFloatContainer = this.c;
        playStatisticsFloatContainer.setPageActive(false);
        AppCompatActivity appCompatActivity = this.a;
        boolean zIsChangingConfigurations = appCompatActivity.isChangingConfigurations();
        e eVar = this.g;
        if (zIsChangingConfigurations) {
            eVar.u();
        } else {
            eVar.m();
        }
        h hVar = this.b;
        hVar.p.removeObserver(this.n);
        hVar.N1.removeObserver(this.p);
        eVar.f2238h.removeObserver(this.o);
        LiveEventBus.get(EventBusConfigKt.EVENT_USER_UID_CHANGE).removeObserver(this.q);
        LiveEventBus.get(EventBusConfigKt.EVENT_NETWORK_AVAILABLE_STATE, Boolean.TYPE).removeObserver(this.r);
        appCompatActivity.getLifecycle().c(this);
        this.m.c();
        playStatisticsFloatContainer.t();
        watchTaskFloatContainer.setSuppressedByPlayStatistics(false);
    }

    @Override // defpackage.e92
    public final void onDestroy(ds5 ds5Var) {
        ds5Var.getClass();
        e();
    }

    @Override // defpackage.e92
    public final void onPause(ds5 ds5Var) {
        ds5Var.getClass();
        if (!this.j) {
            oq7 oq7Var = this.b.w1;
            AtomicBoolean atomicBoolean = oq7.o;
            if (!oq7Var.e(null)) {
                c();
            }
        }
        d();
    }

    @Override // defpackage.e92
    public final void onResume(ds5 ds5Var) {
        ds5Var.getClass();
        a();
        this.g.t();
        d();
    }
}
