package defpackage;

import android.util.AtomicFile;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.ad.cmsAd.c;
import com.newleaf.app.android.victor.manager.e;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.ad.a;
import com.newleaf.app.android.victor.player.bean.AdStrategyReportInfo;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.InsertAdStrategy;
import com.newleaf.app.android.victor.player.bean.InsertAdStrategyList;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.view.h;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ki {
    public final h a;
    public hi b;
    public String c = "";
    public long d;
    public String e;
    public String f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f3496h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f3497i;
    public String j;
    public int k;
    public ji l;
    public int m;
    public AdStrategyReportInfo n;

    public ki(h hVar) {
        this.a = hVar;
        Object obj = e.a;
        this.d = e.b;
        this.e = "";
        this.f = "";
    }

    public static Object g(String str, SuspendLambda suspendLambda) {
        return a.a.c("player_algorithm_insert_" + xxa.a.z() + "_" + str, suspendLambda);
    }

    public final boolean a(int i2, String str, String str2) {
        str.getClass();
        if (this.m != i2 || !str.equals(String.valueOf(xxa.a.z()))) {
            return false;
        }
        PlayletEntity playletEntity = this.a.E;
        return Intrinsics.b(str2, playletEntity != null ? playletEntity.getBook_id() : null) && !f();
    }

    public final ji b(int i2) {
        ji jiVar = this.l;
        if (jiVar != null && jiVar.a == i2 && Intrinsics.b(jiVar.b, String.valueOf(xxa.a.z()))) {
            String str = jiVar.c;
            PlayletEntity playletEntity = this.a.E;
            if (Intrinsics.b(str, playletEntity != null ? playletEntity.getBook_id() : null) && jiVar.d == this.b) {
                return jiVar;
            }
        }
        return null;
    }

    public final Map c(String str, AdStrategyReportInfo adStrategyReportInfo, Integer num) {
        ji jiVarB;
        Boolean boolIs_hit_cache;
        Integer fail_type;
        InsertAdStrategy insertAdStrategy;
        String strategy_id;
        InsertAdStrategyList insertAdStrategyList;
        boolean z = str != null && !StringsKt.V(str) && Intrinsics.b(this.f, str) && Intrinsics.b(this.e, String.valueOf(xxa.a.z()));
        AdStrategyReportInfo adStrategyReportInfo2 = this.n;
        Integer num2 = null;
        if (!z) {
            adStrategyReportInfo2 = null;
        }
        hi hiVar = this.b;
        if (!z) {
            hiVar = null;
        }
        List<InsertAdStrategy> list = (hiVar == null || (insertAdStrategyList = hiVar.a) == null) ? null : insertAdStrategyList.getList();
        if (list == null) {
            list = EmptyList.INSTANCE;
        }
        if (num == null || (jiVarB = b(num.intValue())) == null || !Intrinsics.b(jiVarB.c, str)) {
            jiVarB = null;
        }
        if (adStrategyReportInfo == null || (boolIs_hit_cache = adStrategyReportInfo.is_hit_cache()) == null) {
            boolIs_hit_cache = adStrategyReportInfo2 != null ? adStrategyReportInfo2.is_hit_cache() : null;
        }
        if (adStrategyReportInfo == null || (fail_type = adStrategyReportInfo.getFail_type()) == null) {
            fail_type = adStrategyReportInfo2 != null ? adStrategyReportInfo2.getFail_type() : null;
        }
        MapBuilder mapBuilder = new MapBuilder();
        if (jiVarB != null) {
            mapBuilder.put("ad_progress", Integer.valueOf(this.g));
            List<InsertAdStrategy> list2 = jiVarB.d.a.getList();
            if (list2 != null && (insertAdStrategy = (InsertAdStrategy) CollectionsKt.R(jiVarB.e, list2)) != null && (strategy_id = insertAdStrategy.getStrategy_id()) != null) {
                if (StringsKt.V(strategy_id)) {
                    strategy_id = null;
                }
                if (strategy_id != null) {
                    mapBuilder.put("algorithmic_strategy_id", strategy_id);
                }
            }
        }
        String strI = kotlin.sequences.a.i(",", kotlin.sequences.a.k(CollectionsKt.F(list), new cb(8)));
        if (strI.length() > 0) {
            mapBuilder.put("strategy_id_alg_list", strI);
        }
        if (list.isEmpty() && !Intrinsics.b(boolIs_hit_cache, Boolean.TRUE) && fail_type != null) {
            int iIntValue = fail_type.intValue();
            if (1 <= iIntValue && iIntValue < 4) {
                num2 = fail_type;
            }
            if (num2 != null) {
                mapBuilder.put("fail_type", Integer.valueOf(num2.intValue()));
            }
        }
        if (boolIs_hit_cache != null) {
            mapBuilder.put("is_hit_cache", Integer.valueOf(boolIs_hit_cache.booleanValue() ? 1 : 0));
        }
        return mapBuilder.build();
    }

    public final Map d(String str, AdStrategyReportInfo adStrategyReportInfo) {
        Boolean boolIs_hit_cache;
        Integer fail_type;
        InsertAdStrategyList insertAdStrategyList;
        List<InsertAdStrategy> list;
        if (!Intrinsics.b(this.e, String.valueOf(xxa.a.z())) || !Intrinsics.b(this.f, str)) {
            return b.d();
        }
        hi hiVar = this.b;
        InsertAdStrategy insertAdStrategy = (hiVar == null || (insertAdStrategyList = hiVar.a) == null || (list = insertAdStrategyList.getList()) == null) ? null : (InsertAdStrategy) CollectionsKt.R(hiVar.b, list);
        if (adStrategyReportInfo == null) {
            adStrategyReportInfo = this.n;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (hiVar != null && insertAdStrategy != null) {
            linkedHashMap.put("ad_progress", Integer.valueOf(this.g));
            String strategy_id = insertAdStrategy.getStrategy_id();
            if (strategy_id != null) {
                linkedHashMap.put("algorithmic_strategy_id", strategy_id);
            }
            String strategy_version = hiVar.a.getStrategy_version();
            if (strategy_version != null) {
                linkedHashMap.put("strategy_id_alg_list", strategy_version);
            }
        }
        if (adStrategyReportInfo != null && (fail_type = adStrategyReportInfo.getFail_type()) != null) {
            linkedHashMap.put("fail_type", Integer.valueOf(fail_type.intValue()));
        }
        if (adStrategyReportInfo != null && (boolIs_hit_cache = adStrategyReportInfo.is_hit_cache()) != null) {
            linkedHashMap.put("is_hit_cache", Integer.valueOf(boolIs_hit_cache.booleanValue() ? 1 : 0));
        }
        return linkedHashMap;
    }

    public final boolean e() {
        l lVar = xxa.a;
        if (lVar.I() == 1 || this.b == null) {
            return false;
        }
        AdFromChannel adFromChannel = c.a;
        if (!c.i() || !Intrinsics.b(this.e, String.valueOf(lVar.z()))) {
            return false;
        }
        String str = this.f;
        PlayletEntity playletEntity = this.a.E;
        return Intrinsics.b(str, playletEntity != null ? playletEntity.getBook_id() : null);
    }

    public final boolean f() {
        ji jiVar = this.l;
        return (jiVar == null || b(jiVar.a) == null) ? false : true;
    }

    public final void h() {
        this.m++;
        this.b = null;
        this.c = "";
        this.e = "";
        this.f = "";
        this.g = 0;
        this.f3496h = null;
        this.f3497i = null;
        this.j = null;
        this.l = null;
        this.k++;
        this.n = null;
    }

    public final void i() {
        InsertAdStrategy insertAdStrategy;
        hi hiVar = this.b;
        if (hiVar == null) {
            return;
        }
        InsertAdStrategyList insertAdStrategyList = hiVar.a;
        List<InsertAdStrategy> list = insertAdStrategyList.getList();
        hiVar.c = (list == null || (insertAdStrategy = (InsertAdStrategy) CollectionsKt.R(hiVar.b, list)) == null) ? null : insertAdStrategy.getStrategy_id();
        a aVar = a.a;
        final String str = this.c;
        final long j = this.d;
        List<InsertAdStrategy> list2 = insertAdStrategyList.getList();
        InsertAdStrategyList insertAdStrategyListCopy$default = InsertAdStrategyList.copy$default(insertAdStrategyList, null, null, list2 != null ? CollectionsKt.q0(list2) : null, 3, null);
        int i2 = hiVar.b;
        String str2 = hiVar.c;
        insertAdStrategyListCopy$default.getClass();
        final hi hiVar2 = new hi(insertAdStrategyListCopy$default, i2, str2);
        a.c.f(new Function0() { // from class: ii
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object objM806constructorimpl;
                long j2 = j;
                hi hiVar3 = hiVar2;
                String str3 = str;
                synchronized (e.a) {
                    if (j2 == e.b) {
                        a aVar2 = a.a;
                        try {
                            px8 px8Var = Result.Companion;
                            String json = qc4.a.toJson(hiVar3);
                            a.b();
                            File fileB = e.b();
                            if (!fileB.isDirectory() && !fileB.mkdirs()) {
                                throw new IllegalStateException("Cannot create strategy directory");
                            }
                            File fileA = a.a(str3);
                            AtomicFile atomicFile = new AtomicFile(fileA);
                            FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
                            try {
                                json.getClass();
                                byte[] bytes = json.getBytes(Charsets.UTF_8);
                                bytes.getClass();
                                fileOutputStreamStartWrite.write(bytes);
                                atomicFile.finishWrite(fileOutputStreamStartWrite);
                                fileA.getName().getClass();
                                objM806constructorimpl = Result.m806constructorimpl(Unit.a);
                            } catch (Exception e) {
                                atomicFile.failWrite(fileOutputStreamStartWrite);
                                throw e;
                            }
                        } catch (Throwable th) {
                            px8 px8Var2 = Result.Companion;
                            objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
                        }
                        Result.m809exceptionOrNullimpl(objM806constructorimpl);
                    }
                }
                return Unit.a;
            }
        });
    }

    public final void j(int i2) {
        EpisodeEntity episodeEntity = (EpisodeEntity) CollectionsKt.R(i2, this.a.P());
        if (episodeEntity != null) {
            episodeEntity.getChapter_id();
        }
    }

    /* JADX WARN: Code duplicated, block: B:71:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:90:0x0118  */
    public final void k(String str, InsertAdStrategyList insertAdStrategyList, AdStrategyReportInfo adStrategyReportInfo, gi giVar) {
        InsertAdStrategyList insertAdStrategyList2;
        boolean z;
        InsertAdStrategyList insertAdStrategyList3;
        InsertAdStrategyList insertAdStrategyList4;
        List<InsertAdStrategy> list;
        str.getClass();
        giVar.getClass();
        String strValueOf = String.valueOf(xxa.a.z());
        if (!Intrinsics.b(this.f, str) || !Intrinsics.b(this.e, strValueOf)) {
            h();
            this.f = str;
            this.e = strValueOf;
        }
        if (insertAdStrategyList != null) {
            insertAdStrategyList.getStrategy_version();
        }
        if (insertAdStrategyList != null && (list = insertAdStrategyList.getList()) != null) {
            list.size();
        }
        if (insertAdStrategyList != null) {
            insertAdStrategyList.getAdv_unlock_chapter_id();
        }
        AdFromChannel adFromChannel = c.a;
        c.i();
        this.n = adStrategyReportInfo;
        List<InsertAdStrategy> list2 = insertAdStrategyList != null ? insertAdStrategyList.getList() : null;
        if (list2 == null || list2.isEmpty()) {
            this.b = null;
            this.l = null;
            this.k++;
            return;
        }
        if (insertAdStrategyList == null) {
            return;
        }
        this.c = do3.j("player_algorithm_insert_", strValueOf, "_", str);
        Object obj = e.a;
        long j = e.b;
        hi hiVar = giVar.a;
        if (giVar.b != j) {
            hiVar = null;
        }
        hi hiVar2 = this.b;
        if (this.d != j || hiVar == null) {
            hiVar2 = null;
        }
        if (hiVar2 != null) {
            hiVar = hiVar2;
        }
        this.d = j;
        int i2 = 0;
        if (Intrinsics.b((hiVar == null || (insertAdStrategyList4 = hiVar.a) == null) ? null : insertAdStrategyList4.getStrategy_version(), insertAdStrategyList.getStrategy_version())) {
            List<InsertAdStrategy> list3 = (hiVar == null || (insertAdStrategyList3 = hiVar.a) == null) ? null : insertAdStrategyList3.getList();
            if (list3 == null || list3.isEmpty()) {
                if (hiVar != null) {
                    insertAdStrategyList2.getStrategy_version();
                }
                insertAdStrategyList.getStrategy_version();
                this.b = new hi(insertAdStrategyList, 0, null);
                this.l = null;
                this.k++;
                i();
            } else {
                if (hiVar != null) {
                    List<InsertAdStrategy> list4 = hiVar.a.getList();
                    if (list4 == null) {
                        list4 = EmptyList.INSTANCE;
                    }
                    int i3 = hiVar.b;
                    String str2 = hiVar.c;
                    if (str2 != null && str2.length() != 0) {
                        InsertAdStrategy insertAdStrategy = (InsertAdStrategy) CollectionsKt.R(i3, list4);
                        z = Intrinsics.b(insertAdStrategy != null ? insertAdStrategy.getStrategy_id() : null, str2);
                    }
                    int i4 = -1;
                    if (str2 != null && str2.length() != 0) {
                        Iterator<InsertAdStrategy> it = list4.iterator();
                        int i5 = 0;
                        while (it.hasNext()) {
                            if (Intrinsics.b(it.next().getStrategy_id(), str2)) {
                                i4 = i5;
                                break;
                            }
                            i5++;
                        }
                    }
                    if (z) {
                        i2 = i3;
                    } else if (i4 >= 0) {
                        i2 = i4;
                    }
                    hiVar.b = i2;
                }
                this.b = hiVar;
            }
        } else {
            if (hiVar != null && (insertAdStrategyList2 = hiVar.a) != null) {
                insertAdStrategyList2.getStrategy_version();
            }
            insertAdStrategyList.getStrategy_version();
            this.b = new hi(insertAdStrategyList, 0, null);
            this.l = null;
            this.k++;
            i();
        }
        e();
    }
}
