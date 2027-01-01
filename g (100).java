package com.newleaf.app.android.victor.common;

import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverContentFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverWebFragment;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment;
import com.newleaf.app.android.victor.manager.l;
import defpackage.cu8;
import defpackage.jl5;
import defpackage.o04;
import defpackage.su9;
import defpackage.xxa;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends o04 {
    public final /* synthetic */ AppCompatActivity a;

    public g(AppCompatActivity appCompatActivity) {
        this.a = appCompatActivity;
    }

    @Override // defpackage.o04
    public final void c(w wVar, Fragment fragment) {
        String str;
        fragment.getClass();
        if (h.d == ReportStartupTimeHelper$StartupState.TIMEOUT || h.f1928h) {
            this.a.getSupportFragmentManager().h0(this);
            return;
        }
        String simpleName = fragment.getClass().getSimpleName();
        l lVar = xxa.a;
        String strS0 = lVar.s0();
        if (strS0.equals("Home") || strS0.equals("index_guidebar") ? !((fragment instanceof DiscoverContentFragment) || (fragment instanceof DiscoverCategoryFragment) || (fragment instanceof DiscoverFilterRankingFragment) || (fragment instanceof DiscoverWebFragment)) : !(fragment instanceof ForYouNewFragment)) {
            HashMap map = h.l;
            if (map.size() >= 10 || map.containsKey(simpleName)) {
                return;
            }
            map.put(fragment.getClass().getSimpleName(), Long.valueOf(SystemClock.elapsedRealtime() - h.e));
            return;
        }
        h.f1928h = true;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - h.e;
        h.m = jElapsedRealtime;
        Object obj = su9.a;
        LinkedHashMap linkedHashMapO = jl5.o("startup_stage", "home_create_completed");
        linkedHashMapO.put("HomeCreateCompleted", Long.valueOf(jElapsedRealtime));
        linkedHashMapO.put("HomePageName", fragment.getClass().getSimpleName());
        com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
        linkedHashMapO.put("hook_open", Boolean.valueOf(com.newleaf.app.android.victor.util.g.B()));
        linkedHashMapO.put("adDelayInit", Boolean.valueOf(lVar.a()));
        AdFromChannel adFromChannel = com.newleaf.app.android.victor.ad.cmsAd.c.a;
        linkedHashMapO.put("adIsInit", Boolean.valueOf(com.newleaf.app.android.victor.ad.cmsAd.c.j()));
        linkedHashMapO.put("_cpu_hertz", Integer.valueOf(cu8.b()));
        linkedHashMapO.put("_device_ram", Long.valueOf(cu8.d()));
        linkedHashMapO.put("device_level", Integer.valueOf(cu8.c()));
        if (!com.newleaf.app.android.victor.util.g.T() || (str = com.newleaf.app.android.victor.util.g.e) == null) {
            str = "";
        }
        linkedHashMapO.put("player_gpu_info", str);
        linkedHashMapO.put("cpu_hard_ware", cu8.a());
        for (Map.Entry entry : h.l.entrySet()) {
            linkedHashMapO.put(entry.getKey(), entry.getValue());
        }
        Unit unit = Unit.a;
        su9.d("launch_star", linkedHashMapO);
    }
}
