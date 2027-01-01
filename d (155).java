package com.newleaf.app.android.victor.hall.foryou.viewmodel;

import android.os.SystemClock;
import androidx.core.util.Pools$SimplePool;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.foryou.bean.ForYouChannelInfo;
import defpackage.e94;
import defpackage.ej;
import defpackage.hya;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.kt8;
import defpackage.lt8;
import defpackage.mr6;
import defpackage.pf0;
import defpackage.ps7;
import defpackage.qy9;
import defpackage.rf0;
import defpackage.v10;
import defpackage.yz0;
import defpackage.zy5;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d extends com.newleaf.app.android.victor.base.mvvm.a {
    public final b0 A;
    public final b0 B;
    public final mr6 C;
    public final mr6 D;
    public final b0 E;
    public final b0 F;
    public final LinkedHashMap G;
    public a H;
    public final c I;
    public final b J;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2049h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ForYouChannelInfo f2050i;
    public long j;
    public boolean l;
    public long o;
    public ej q;
    public boolean r;
    public boolean s;
    public long t;
    public long u;
    public final b0 y;
    public final b0 z;
    public final mr6 g = new mr6(UIStatus.STATE_HIDE_LOADING);
    public final ObservableArrayList k = new ObservableArrayList();
    public final int m = 10;
    public int n = 1;
    public String p = "";
    public int v = -1;
    public final ps7 w = new ps7();
    public final Pools$SimplePool x = new Pools$SimplePool(5);

    public d() {
        b0 b0VarD = e94.d(0, 0, null, 7);
        this.y = b0VarD;
        this.z = b0VarD;
        b0 b0VarD2 = e94.d(1, 0, null, 6);
        this.A = b0VarD2;
        this.B = b0VarD2;
        mr6 mr6Var = new mr6();
        this.C = mr6Var;
        this.D = mr6Var;
        b0 b0VarD3 = e94.d(1, 0, null, 6);
        this.E = b0VarD3;
        this.F = b0VarD3;
        this.G = new LinkedHashMap();
        this.I = new c(this);
        this.J = new b(this);
    }

    public static final void j(d dVar, String str) {
        dVar.getClass();
        if (str.equals("loading_start")) {
            ps7 ps7Var = dVar.w;
            ej ejVar = dVar.q;
            ps7Var.b(ejVar != null ? ejVar.r : 0);
        }
        zy5 zy5Var = zy5.a;
        ej ejVar2 = dVar.q;
        zy5Var.f("ForYouNewBookFragment", str + ",rea=" + (ejVar2 != null ? Integer.valueOf(ejVar2.r) : null));
    }

    public static void r(int i2, String str, String str2, String str3) {
        LinkedHashMap linkedHashMapN = v10.n("_scene_name", "main_scene", "_page_name", "for_you");
        linkedHashMapN.put("_element_name", str);
        linkedHashMapN.put("_story_id", str2);
        yz0.t(linkedHashMapN, "_chap_id", str3, i2, "_chap_order_id");
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        cVar.getClass();
        cVar.I("m_widget_click", "", linkedHashMapN);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.a, defpackage.xab
    public final void d() {
        ej ejVar = this.q;
        if (ejVar != null) {
            ejVar.x = null;
        }
        this.q = null;
    }

    public final void k(ForYouChannelInfo forYouChannelInfo, boolean z) {
        forYouChannelInfo.getClass();
        if (this.l) {
            return;
        }
        this.l = true;
        if (z || SystemClock.elapsedRealtime() - this.o >= 10000) {
            this.o = 0L;
            ki1.C(hya.L(this), null, null, new ForYouNewBookViewModel$getData$1(this, forYouChannelInfo, z, null), 3);
        } else {
            this.l = false;
            this.b.setValue(7);
        }
    }

    public final void l(boolean z) {
        ej ejVar = this.q;
        if (ejVar != null) {
            ejVar.p = z;
        }
        if (ejVar != null && !ejVar.v) {
            ejVar.e();
            zy5.a.f("ForYouNewBookFragment", "pausePlay=su,sid=" + this.t);
            ki1.C(hya.L(this), null, null, new ForYouNewBookViewModel$pausePlay$1(this, null), 3);
            o("pause_on", false);
        }
        zy5.a.f("ForYouNewBookFragment", "pausePlay=onClick,sid=" + this.t);
    }

    public final void m(int i2, int i3, String str) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "main_scene");
        yz0.t(linkedHashMapN, "_page_name", "for_you", i2, "sub_page_id");
        linkedHashMapN.put("sub_page_rank", Integer.valueOf(this.f2049h));
        if (i3 > 10) {
            linkedHashMapN.put("duration", Integer.valueOf(i3));
        }
        lt8.a.I("m_custom_event", "sub_page_click", linkedHashMapN);
    }

    public final void n(boolean z) {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = this.G;
        for (kt8 kt8Var : linkedHashMap.values()) {
            if (!kt8Var.g) {
                kt8Var.g = true;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("story_rank", Integer.valueOf(kt8Var.a));
                String str = kt8Var.b;
                if (str == null) {
                    str = "";
                }
                linkedHashMap2.put("story_id", str);
                linkedHashMap2.put("has_trailer", Integer.valueOf(kt8Var.c ? 1 : 0));
                linkedHashMap2.put("tag_list", kt8Var.d);
                linkedHashMap2.put("remind_status", Integer.valueOf(kt8Var.e));
                linkedHashMap2.put("coupons_status", Integer.valueOf(kt8Var.f));
                arrayList.add(linkedHashMap2);
            }
        }
        if (!arrayList.isEmpty()) {
            LinkedHashMap linkedHashMapN = v10.n("_scene_name", "main_scene", "_page_name", "for_you");
            linkedHashMapN.put("item_list", arrayList);
            lt8.a.I("m_custom_event", "page_item_impression", linkedHashMapN);
        }
        if (z) {
            linkedHashMap.clear();
        }
    }

    public final void o(String str, boolean z) {
        String str2;
        int i2 = this.v;
        ObservableArrayList observableArrayList = this.k;
        rf0 rf0Var = (rf0) CollectionsKt.R(i2, observableArrayList);
        if (rf0Var == null || !(rf0Var instanceof pf0)) {
            return;
        }
        HallBookBean hallBookBean = ((pf0) rf0Var).a;
        boolean zEquals = str.equals("begin");
        ps7 ps7Var = this.w;
        if (zEquals) {
            ps7Var.j();
        }
        if (str.equals("pause_off")) {
            ps7Var.m();
        }
        if (str.equals("begin")) {
            PlayInfo playInfo = hallBookBean.getPlayInfo();
            Integer numValueOf = playInfo != null ? Integer.valueOf(playInfo.getDpi()) : null;
            if (numValueOf == null) {
                numValueOf = 540;
            }
            ej ejVar = this.q;
            if (ejVar != null) {
                int iIntValue = numValueOf.intValue();
                int iIntValue2 = numValueOf.intValue();
                ejVar.f2811h = numValueOf.intValue();
                ejVar.f2812i = iIntValue;
                ejVar.j = iIntValue2;
            }
        }
        float duration = ((this.u / 1000.0f) * 100.0f) / hallBookBean.getDuration();
        float f = duration <= 100.0f ? duration : 100.0f;
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        String str3 = z ? "play_start" : "play_end";
        a aVar = this.H;
        if (aVar == null || (str2 = aVar.f) == null) {
            str2 = "";
        }
        String book_id = hallBookBean.getBook_id();
        Lazy lazy = qy9.a;
        if (book_id == null) {
            book_id = "";
        }
        String chapter_id = hallBookBean.getChapter_id();
        if (chapter_id == null) {
            chapter_id = "";
        }
        String str4 = str2;
        int serial_number = hallBookBean.getSerial_number();
        long jH = z ? 0L : ps7Var.h(Long.MAX_VALUE);
        long duration2 = hallBookBean.getDuration();
        String video_id = hallBookBean.getVideo_id();
        if (video_id == null) {
            video_id = "";
        }
        int i3 = (int) f;
        int video_type = hallBookBean.getVideo_type();
        String t_book_id = hallBookBean.getT_book_id();
        if (t_book_id == null) {
            t_book_id = "";
        }
        com.newleaf.app.android.victor.report.kissreport.c.B0(cVar, str3, "main_scene", "for_you", str4, book_id, chapter_id, serial_number, jH, 1, duration2, video_id, str, i3, 10009, video_type, t_book_id, this.v != observableArrayList.size() - 1 ? this.v + 1 : -1, hallBookBean.getVideo_level(), null, 1, ji1.j(1, 10009, this.v == observableArrayList.size() + (-1) ? -1 : this.v + 1), null, null, null, hallBookBean.getBook_type() == 2, null, 0L, null, null, null, hallBookBean.getRecall_level(), hallBookBean.getRank_level(), null, 0, null, null, null, null, String.valueOf(this.t), hallBookBean.getReport(), null, null, 0, Long.valueOf(((long) this.v) / 1000), 0, 0, 0, null, 0, null, 2111045632, 519806);
    }

    public final void p(boolean z) {
        ej ejVar = this.q;
        if (ejVar != null) {
            ejVar.p = false;
        }
        if (ejVar != null && ejVar.v && !this.r && z) {
            ejVar.g();
            zy5.a.f("ForYouNewBookFragment", "resumePlay=su,sid=" + this.t);
            ki1.C(hya.L(this), null, null, new ForYouNewBookViewModel$resumePlay$1(this, null), 3);
            if (!this.s) {
                o("pause_off", true);
            }
            this.s = false;
        }
        zy5.a.f("ForYouNewBookFragment", "resumePlay=onClick,sid=" + this.t);
    }

    public final void q(boolean z) {
        if (z) {
            this.r = false;
            ej ejVar = this.q;
            if (ejVar != null) {
                ejVar.j();
            }
            zy5.a.f("ForYouNewBookFragment", "stopPlay=su,sid=" + this.t);
        }
        zy5.a.f("ForYouNewBookFragment", "stopPlay=onClick,sid=" + this.t);
        this.t = 0L;
    }
}
