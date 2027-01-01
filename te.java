package defpackage;

import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.ad.c;
import com.newleaf.app.android.victor.player.bean.AdChapterFreeConfig;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.InsertAdStrategy;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.util.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class te {
    public final h a;
    public int b;
    public int c = -1;
    public se d;
    public pe e;

    public te(h hVar) {
        this.a = hVar;
    }

    public static void a(re reVar) {
        boolean z = reVar.a;
        String str = reVar.b;
        String str2 = reVar.c;
        int i2 = 0;
        if (z) {
            if (str2.length() == 0) {
                return;
            }
            String strJ0 = mq5.j0(System.currentTimeMillis());
            strJ0.getClass();
            qe qeVarD = d("episode_ad_chapter_free_cms_max_exposure_count", strJ0);
            Map users = qeVarD.getUsers();
            Object linkedHashMap = users.get(str);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                users.put(str, linkedHashMap);
            }
            Map map = (Map) linkedHashMap;
            Number number = (Number) map.get(str2);
            map.put(str2, Integer.valueOf((number != null ? number.intValue() : 0) + 1));
            g gVar = g.a;
            g.X(qc4.a.toJson(qeVarD), "episode_ad_chapter_free_cms_max_exposure_count");
            return;
        }
        String strF = jl5.f(reVar.d, "episode_ad_chapter_free_watch_count_", "_", str);
        g gVar2 = g.a;
        String str3 = (String) g.E("", strF);
        String strJ1 = mq5.j0(System.currentTimeMillis());
        if (StringsKt.M(str3, SubSlotAdStatusManager.SPLIT_S, false)) {
            List listSplit$default = StringsKt__StringsKt.split$default(str3, new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
            Integer intOrNull = StringsKt.toIntOrNull((String) listSplit$default.get(1));
            int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
            if (Intrinsics.b(strJ1, (String) listSplit$default.get(0))) {
                i2 = iIntValue;
            }
        }
        g.X(strJ1 + SubSlotAdStatusManager.SPLIT_S + (i2 + 1), strF);
    }

    public static void b(AdChapterFreeConfig adChapterFreeConfig, re reVar) {
        boolean zF = f(adChapterFreeConfig, reVar);
        String str = reVar.c;
        if (zF) {
            String strJ0 = mq5.j0(System.currentTimeMillis());
            strJ0.getClass();
            qe qeVarD = d("episode_ad_chapter_free_daily_show_count", strJ0);
            Map users = qeVarD.getUsers();
            String str2 = reVar.b;
            Object linkedHashMap = users.get(str2);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                users.put(str2, linkedHashMap);
            }
            Map map = (Map) linkedHashMap;
            Number number = (Number) map.get(str);
            map.put(str, Integer.valueOf((number != null ? number.intValue() : 0) + 1));
            g gVar = g.a;
            g.X(qc4.a.toJson(qeVarD), "episode_ad_chapter_free_daily_show_count");
        }
    }

    public static int c(re reVar) {
        Number number;
        String strJ0 = mq5.j0(System.currentTimeMillis());
        strJ0.getClass();
        Map map = (Map) d("episode_ad_chapter_free_daily_show_count", strJ0).getUsers().get(reVar.b);
        if (map == null || (number = (Number) map.get(reVar.c)) == null) {
            return 0;
        }
        return number.intValue();
    }

    public static qe d(String str, String str2) {
        Object objH;
        g gVar = g.a;
        String str3 = (String) g.E("", str);
        if (str3.length() == 0) {
            return new qe(str2, 2);
        }
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl((qe) qc4.a.fromJson(str3, qe.class));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        qe qeVar = (qe) objH;
        if (qeVar != null) {
            qe qeVar2 = Intrinsics.b(qeVar.getDate(), str2) ? qeVar : null;
            if (qeVar2 != null) {
                return qeVar2;
            }
        }
        return new qe(str2, 2);
    }

    public static int e(re reVar) {
        Number number;
        boolean z = reVar.a;
        String str = reVar.b;
        String str2 = reVar.c;
        if (!z) {
            g gVar = g.a;
            String str3 = (String) g.E("", "episode_ad_chapter_free_watch_count_" + reVar.d + "_" + str);
            if (StringsKt.M(str3, SubSlotAdStatusManager.SPLIT_S, false)) {
                List listSplit$default = StringsKt__StringsKt.split$default(str3, new String[]{SubSlotAdStatusManager.SPLIT_S}, false, 0, 6, null);
                String str4 = (String) listSplit$default.get(0);
                Integer intOrNull = StringsKt.toIntOrNull((String) listSplit$default.get(1));
                int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
                if (Intrinsics.b(mq5.j0(System.currentTimeMillis()), str4)) {
                    return iIntValue;
                }
            }
        } else if (str2.length() != 0) {
            String strJ0 = mq5.j0(System.currentTimeMillis());
            strJ0.getClass();
            Map map = (Map) d("episode_ad_chapter_free_cms_max_exposure_count", strJ0).getUsers().get(str);
            if (map != null && (number = (Number) map.get(str2)) != null) {
                return number.intValue();
            }
        }
        return 0;
    }

    public static boolean f(AdChapterFreeConfig adChapterFreeConfig, re reVar) {
        return reVar.a && adChapterFreeConfig.getDaily_limit() > 0 && reVar.c.length() > 0;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001a  */
    public final boolean g() {
        h hVar = this.a;
        boolean z = false;
        if (!hVar.W().e().e()) {
            l lVar = xxa.a;
            if ((lVar.I() != 1 && ((AdChapterFreeConfig) hVar.H().getValue()) != null) || (lVar.I() == 1 && lVar.F() == 2 && !lVar.m() && ((AdChapterFreeConfig) hVar.I().getValue()) != null)) {
                z = true;
            }
        } else if (xxa.a.I() != 1) {
            z = true;
        }
        return !z;
    }

    /* JADX WARN: Code duplicated, block: B:161:0x024c  */
    /* JADX WARN: Code duplicated, block: B:168:0x025b  */
    /* JADX WARN: Code duplicated, block: B:169:0x026e  */
    /* JADX WARN: Code duplicated, block: B:174:0x0279  */
    /* JADX WARN: Code duplicated, block: B:176:0x028d  */
    /* JADX WARN: Code duplicated, block: B:177:0x0290  */
    /* JADX WARN: Code duplicated, block: B:179:0x029e  */
    /* JADX WARN: Code duplicated, block: B:192:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:193:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:196:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:208:0x0398  */
    /* JADX WARN: Code duplicated, block: B:210:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:221:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:230:0x03df  */
    /* JADX WARN: Code duplicated, block: B:232:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:238:0x02fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x02e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:? A[RETURN, SYNTHETIC] */
    public final boolean h(int i2, boolean z, ad8 ad8Var) {
        String book_id;
        boolean z2;
        int iIntValue;
        c cVarI;
        h hVar;
        AdChapterFreeConfig adChapterFreeConfig;
        ArrayList arrayList;
        boolean zIsEmpty;
        ArrayList arrayList2;
        Object objL0;
        Collection collection;
        int size;
        int max_exposure;
        int daily_limit;
        Object objR;
        h hVar2 = this.a;
        boolean z3 = true;
        if (!hVar2.W().e().e()) {
            AdChapterFreeConfig adChapterFreeConfig2 = (AdChapterFreeConfig) hVar2.I().getValue();
            if (adChapterFreeConfig2 == null) {
                adChapterFreeConfig2 = (AdChapterFreeConfig) hVar2.H().getValue();
            }
            AdChapterFreeConfig adChapterFreeConfig3 = adChapterFreeConfig2;
            if (adChapterFreeConfig3 != null) {
                AdFromChannel adFromChannel = com.newleaf.app.android.victor.ad.cmsAd.c.a;
                boolean zI = com.newleaf.app.android.victor.ad.cmsAd.c.i();
                String strValueOf = String.valueOf(xxa.a.z());
                PlayletEntity playletEntity = hVar2.E;
                if (playletEntity == null || (book_id = playletEntity.getBook_id()) == null) {
                    EpisodeEntity episodeEntity = hVar2.F;
                    book_id = episodeEntity != null ? episodeEntity.getBook_id() : null;
                    if (book_id == null) {
                        book_id = "";
                    }
                }
                re reVar = new re(zI, strValueOf, book_id, adChapterFreeConfig3.getDisplay_position());
                if (!g() && (!f(adChapterFreeConfig3, reVar) || c(reVar) < adChapterFreeConfig3.getDaily_limit())) {
                    if (adChapterFreeConfig3.getWatch_ad() <= 0 || adChapterFreeConfig3.getUnlock_chapters() <= 0) {
                        z2 = true;
                    } else {
                        List listQ0 = CollectionsKt.q0(hVar2.P());
                        if (((AdChapterFreeConfig) hVar2.I().getValue()) != null) {
                            EpisodeEntity episodeEntity2 = (EpisodeEntity) gf8.z(i2, listQ0);
                            z2 = !(episodeEntity2 != null && episodeEntity2.getAd_vip_locked() == 1);
                        } else {
                            if (adChapterFreeConfig3.getDisplay_position() != 5) {
                                String max_free_chapter_id = adChapterFreeConfig3.getMax_free_chapter_id();
                                if (max_free_chapter_id != null) {
                                    int size2 = listQ0.size();
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 >= size2) {
                                            i3 = 0;
                                            break;
                                        }
                                        try {
                                            objR = CollectionsKt.R(i3, listQ0);
                                        } catch (IndexOutOfBoundsException unused) {
                                            objR = null;
                                        }
                                        EpisodeEntity episodeEntity3 = (EpisodeEntity) objR;
                                        if (Intrinsics.b(episodeEntity3 != null ? episodeEntity3.getChapter_id() : null, max_free_chapter_id)) {
                                            break;
                                        }
                                        i3++;
                                    }
                                    if (i2 > i3) {
                                    }
                                }
                                z2 = true;
                            }
                            z2 = false;
                        }
                    }
                    if (!z2) {
                        Pair pair = (adChapterFreeConfig3.getMax_exposure() == 0 || e(reVar) < adChapterFreeConfig3.getMax_exposure()) ? new Pair(Boolean.TRUE, Integer.valueOf(adChapterFreeConfig3.getAd_type())) : new Pair(Boolean.FALSE, Integer.valueOf(adChapterFreeConfig3.getReplace_ad_type()));
                        int i4 = this.b + 1;
                        oq7 oq7Var = hVar2.w1;
                        AtomicBoolean atomicBoolean = oq7.o;
                        boolean zE = oq7Var.e(null);
                        if (!z) {
                            iIntValue = ((Number) pair.getSecond()).intValue();
                            if (iIntValue != 2) {
                                if (iIntValue == 3 && !z && i4 > adChapterFreeConfig3.getUnlock_chapters()) {
                                    if (!zE) {
                                        this.d = new se(adChapterFreeConfig3, reVar, ((Boolean) pair.getFirst()).booleanValue());
                                        return true;
                                    }
                                }
                                return false;
                            }
                            if (z && i4 >= adChapterFreeConfig3.getUnlock_chapters()) {
                                if (!zE) {
                                    Pair pair2 = pair;
                                    pe peVar = new pe(pair2, this, reVar, adChapterFreeConfig3, 0);
                                    cVarI = hVar2.W().i();
                                    if (cVarI.b) {
                                        hVar = cVarI.a;
                                        adChapterFreeConfig = (AdChapterFreeConfig) hVar.I().getValue();
                                        if (adChapterFreeConfig == null) {
                                            adChapterFreeConfig = (AdChapterFreeConfig) hVar.H().getValue();
                                        }
                                        if (adChapterFreeConfig == null && adChapterFreeConfig.getWatch_ad() > 0 && adChapterFreeConfig.getUnlock_chapters() > 0 && !cVarI.g()) {
                                            if (cVarI.d().isEmpty()) {
                                                cVarI.f();
                                            } else {
                                                arrayList = new ArrayList();
                                                Set<String> setKeySet = cVarI.d().keySet();
                                                setKeySet.getClass();
                                                for (String str : setKeySet) {
                                                    if (arrayList.size() < adChapterFreeConfig.getWatch_ad()) {
                                                        EpisodeEntity episodeEntity4 = new EpisodeEntity(0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, 0L, false, false, 0, false, 0, 0, 0, 0, 0, null, 0, 0, false, null, false, 0, 0, 0, 0, null, null, 0, 0L, false, 0, null, false, null, null, null, null, 0, null, 0, -1, 16383, null);
                                                        episodeEntity4.setViewType(1);
                                                        str.getClass();
                                                        episodeEntity4.setChapter_id(str);
                                                        episodeEntity4.setNativeAdId(str);
                                                        episodeEntity4.setVideo_pic(str);
                                                        arrayList.add(episodeEntity4);
                                                    }
                                                }
                                                zIsEmpty = arrayList.isEmpty();
                                                arrayList2 = arrayList;
                                                if (zIsEmpty) {
                                                }
                                            }
                                            arrayList2 = null;
                                        } else {
                                            arrayList2 = null;
                                        }
                                    } else {
                                        arrayList2 = null;
                                    }
                                    boolean zBooleanValue = ((Boolean) pair2.getFirst()).booleanValue();
                                    objL0 = arrayList2;
                                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                                        size = arrayList2.size();
                                        if (f(adChapterFreeConfig3, reVar)) {
                                            daily_limit = adChapterFreeConfig3.getDaily_limit() - c(reVar);
                                            if (daily_limit < 0) {
                                                objL0 = arrayList2;
                                                daily_limit = 0;
                                            }
                                            objL0 = arrayList2;
                                            size = Math.min(size, daily_limit);
                                        }
                                        objL0 = arrayList2;
                                        if (reVar.a && zBooleanValue && adChapterFreeConfig3.getMax_exposure() > 0 && reVar.c.length() > 0) {
                                            max_exposure = adChapterFreeConfig3.getMax_exposure() - e(reVar);
                                            if (max_exposure < 0) {
                                                max_exposure = 0;
                                            }
                                            size = Math.min(size, max_exposure);
                                        }
                                        objL0 = CollectionsKt.l0(arrayList2, size);
                                    }
                                    objL0 = arrayList2;
                                    collection = (Collection) objL0;
                                    if (collection != null || collection.isEmpty()) {
                                        this.e = null;
                                        z3 = false;
                                    } else {
                                        this.e = peVar;
                                    }
                                    if (ad8Var != null) {
                                        return z3;
                                    }
                                    ad8Var.invoke(objL0);
                                    return z3;
                                }
                            }
                            return false;
                        }
                        if (i2 != this.c) {
                            this.c = i2;
                            this.b = i4;
                            iIntValue = ((Number) pair.getSecond()).intValue();
                            if (iIntValue != 2) {
                                if (iIntValue == 3) {
                                    if (!zE) {
                                        this.d = new se(adChapterFreeConfig3, reVar, ((Boolean) pair.getFirst()).booleanValue());
                                        return true;
                                    }
                                }
                                return false;
                            }
                            if (z) {
                                if (!zE) {
                                    Pair pair3 = pair;
                                    pe peVar2 = new pe(pair3, this, reVar, adChapterFreeConfig3, 0);
                                    cVarI = hVar2.W().i();
                                    if (cVarI.b) {
                                        arrayList2 = null;
                                    } else {
                                        hVar = cVarI.a;
                                        adChapterFreeConfig = (AdChapterFreeConfig) hVar.I().getValue();
                                        if (adChapterFreeConfig == null) {
                                            adChapterFreeConfig = (AdChapterFreeConfig) hVar.H().getValue();
                                        }
                                        if (adChapterFreeConfig == null) {
                                            arrayList2 = null;
                                        } else {
                                            if (cVarI.d().isEmpty()) {
                                                cVarI.f();
                                            } else {
                                                arrayList = new ArrayList();
                                                Set<String> setKeySet2 = cVarI.d().keySet();
                                                setKeySet2.getClass();
                                                while (r5.hasNext()) {
                                                    if (arrayList.size() < adChapterFreeConfig.getWatch_ad()) {
                                                        EpisodeEntity episodeEntity5 = new EpisodeEntity(0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, 0L, false, false, 0, false, 0, 0, 0, 0, 0, null, 0, 0, false, null, false, 0, 0, 0, 0, null, null, 0, 0L, false, 0, null, false, null, null, null, null, 0, null, 0, -1, 16383, null);
                                                        episodeEntity5.setViewType(1);
                                                        str.getClass();
                                                        episodeEntity5.setChapter_id(str);
                                                        episodeEntity5.setNativeAdId(str);
                                                        episodeEntity5.setVideo_pic(str);
                                                        arrayList.add(episodeEntity5);
                                                    }
                                                }
                                                zIsEmpty = arrayList.isEmpty();
                                                arrayList2 = arrayList;
                                                if (zIsEmpty) {
                                                }
                                            }
                                            arrayList2 = null;
                                        }
                                    }
                                    boolean zBooleanValue2 = ((Boolean) pair3.getFirst()).booleanValue();
                                    objL0 = arrayList2;
                                    if (arrayList2 != null) {
                                        size = arrayList2.size();
                                        if (f(adChapterFreeConfig3, reVar)) {
                                            daily_limit = adChapterFreeConfig3.getDaily_limit() - c(reVar);
                                            if (daily_limit < 0) {
                                                objL0 = arrayList2;
                                                daily_limit = 0;
                                            }
                                            objL0 = arrayList2;
                                            size = Math.min(size, daily_limit);
                                        }
                                        objL0 = arrayList2;
                                        if (reVar.a) {
                                            max_exposure = adChapterFreeConfig3.getMax_exposure() - e(reVar);
                                            if (max_exposure < 0) {
                                                max_exposure = 0;
                                            }
                                            size = Math.min(size, max_exposure);
                                        }
                                        objL0 = CollectionsKt.l0(arrayList2, size);
                                    }
                                    objL0 = arrayList2;
                                    collection = (Collection) objL0;
                                    if (collection != null) {
                                        this.e = null;
                                        z3 = false;
                                    } else {
                                        this.e = null;
                                        z3 = false;
                                    }
                                    if (ad8Var != null) {
                                        return z3;
                                    }
                                    ad8Var.invoke(objL0);
                                    return z3;
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        } else if (!z) {
            ki kiVarE = hVar2.W().e();
            h hVar3 = kiVarE.a;
            if (kiVarE.f()) {
                kiVarE.j(i2);
                return false;
            }
            if (!kiVarE.e()) {
                l lVar = xxa.a;
                if (lVar.I() != 1 && kiVarE.b != null) {
                    AdFromChannel adFromChannel2 = com.newleaf.app.android.victor.ad.cmsAd.c.a;
                    if (com.newleaf.app.android.victor.ad.cmsAd.c.i()) {
                        Intrinsics.b(kiVarE.e, String.valueOf(lVar.z()));
                    }
                }
                kiVarE.j(i2);
                return false;
            }
            l lVar2 = xxa.a;
            if (lVar2.I() == 1) {
                kiVarE.j(i2);
                return false;
            }
            if (lVar2.m()) {
                kiVarE.j(i2);
                return false;
            }
            if (k.k.q()) {
                kiVarE.j(i2);
                return false;
            }
            oq7 oq7Var2 = hVar3.w1;
            AtomicBoolean atomicBoolean2 = oq7.o;
            if (oq7Var2.e(null)) {
                kiVarE.j(i2);
                return false;
            }
            EpisodeEntity episodeEntity6 = (EpisodeEntity) CollectionsKt.R(i2, hVar3.P());
            if (episodeEntity6 == null) {
                kiVarE.j(i2);
                return false;
            }
            if (episodeEntity6.getViewType() != 0) {
                kiVarE.j(i2);
                return false;
            }
            if (episodeEntity6.getIs_lock() == 1) {
                kiVarE.f3497i = episodeEntity6.getChapter_id();
                kiVarE.j(i2);
                return false;
            }
            if (Intrinsics.b(episodeEntity6.getChapter_id(), kiVarE.f3496h)) {
                kiVarE.j(i2);
                return false;
            }
            if (Intrinsics.b(episodeEntity6.getChapter_id(), kiVarE.f3497i)) {
                kiVarE.j(i2);
                return false;
            }
            hi hiVar = kiVarE.b;
            if (hiVar == null) {
                kiVarE.j(i2);
                return false;
            }
            List<InsertAdStrategy> list = hiVar.a.getList();
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            InsertAdStrategy insertAdStrategy = (InsertAdStrategy) CollectionsKt.R(hiVar.b, list);
            if (insertAdStrategy == null) {
                kiVarE.j(i2);
                return false;
            }
            if (insertAdStrategy.getAd_type() != 3) {
                insertAdStrategy.getAd_type();
                kiVarE.j(i2);
                return false;
            }
            if (insertAdStrategy.getChapter_gap() <= 0) {
                kiVarE.j(i2);
                return false;
            }
            if (kiVarE.g < insertAdStrategy.getChapter_gap()) {
                kiVarE.j(i2);
                return false;
            }
            kiVarE.j = episodeEntity6.getChapter_id();
            return true;
        }
        return false;
    }

    public final void i() {
        se seVar;
        h hVar = this.a;
        if (hVar.W().e().e() || hVar.W().e().f() || (seVar = this.d) == null) {
            return;
        }
        re reVar = seVar.b;
        if (seVar.c) {
            a(reVar);
        }
        b(seVar.a, reVar);
        this.b = 0;
        this.d = null;
    }
}
