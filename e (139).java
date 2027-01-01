package com.newleaf.app.android.victor.player.ad;

import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.player.ad.c;
import com.newleaf.app.android.victor.player.ad.d;
import com.newleaf.app.android.victor.player.ad.e;
import com.newleaf.app.android.victor.player.ad.view.BaseVideoCardView;
import com.newleaf.app.android.victor.player.bean.AdChapterFreeConfig;
import com.newleaf.app.android.victor.player.bean.CatalogBean;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.view.h;
import defpackage.ad8;
import defpackage.cd1;
import defpackage.dv9;
import defpackage.hd1;
import defpackage.k23;
import defpackage.k86;
import defpackage.ki;
import defpackage.ky8;
import defpackage.l7a;
import defpackage.oq7;
import defpackage.pe;
import defpackage.te;
import defpackage.tka;
import defpackage.tv7;
import defpackage.u3b;
import defpackage.uv7;
import defpackage.v3b;
import defpackage.w3b;
import defpackage.xxa;
import defpackage.yr1;
import defpackage.zu6;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e {
    public final h a;
    public final Lazy b = kotlin.a.b(new tka(20));
    public EpisodeEntity c;
    public EpisodeEntity d;
    public uv7 e;
    public tv7 f;
    public tv7 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f2169h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f2170i;
    public final Lazy j;
    public final Lazy k;
    public boolean l;
    public final Lazy m;

    public e(h hVar) {
        this.a = hVar;
        final int i2 = 0;
        this.f2169h = kotlin.a.b(new Function0(this) { // from class: r4b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                e eVar = this.b;
                switch (i3) {
                    case 0:
                        return new ki(eVar.a);
                    case 1:
                        return new te(eVar.a);
                    case 2:
                        return new c(eVar.a);
                    case 3:
                        return new d(eVar.a);
                    default:
                        return new s4b(eVar);
                }
            }
        });
        final int i3 = 1;
        this.f2170i = kotlin.a.b(new Function0(this) { // from class: r4b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                e eVar = this.b;
                switch (i4) {
                    case 0:
                        return new ki(eVar.a);
                    case 1:
                        return new te(eVar.a);
                    case 2:
                        return new c(eVar.a);
                    case 3:
                        return new d(eVar.a);
                    default:
                        return new s4b(eVar);
                }
            }
        });
        final int i4 = 2;
        this.j = kotlin.a.b(new Function0(this) { // from class: r4b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                e eVar = this.b;
                switch (i5) {
                    case 0:
                        return new ki(eVar.a);
                    case 1:
                        return new te(eVar.a);
                    case 2:
                        return new c(eVar.a);
                    case 3:
                        return new d(eVar.a);
                    default:
                        return new s4b(eVar);
                }
            }
        });
        final int i5 = 3;
        this.k = kotlin.a.b(new Function0(this) { // from class: r4b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                e eVar = this.b;
                switch (i6) {
                    case 0:
                        return new ki(eVar.a);
                    case 1:
                        return new te(eVar.a);
                    case 2:
                        return new c(eVar.a);
                    case 3:
                        return new d(eVar.a);
                    default:
                        return new s4b(eVar);
                }
            }
        });
        final int i6 = 4;
        this.m = kotlin.a.b(new Function0(this) { // from class: r4b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                e eVar = this.b;
                switch (i7) {
                    case 0:
                        return new ki(eVar.a);
                    case 1:
                        return new te(eVar.a);
                    case 2:
                        return new c(eVar.a);
                    case 3:
                        return new d(eVar.a);
                    default:
                        return new s4b(eVar);
                }
            }
        });
    }

    public static boolean k(EpisodeEntity episodeEntity, EpisodeEntity episodeEntity2) {
        if (episodeEntity != episodeEntity2) {
            return episodeEntity.getViewType() == episodeEntity2.getViewType() && episodeEntity.getNativeAdId().length() > 0 && Intrinsics.b(episodeEntity.getNativeAdId(), episodeEntity2.getNativeAdId());
        }
        return true;
    }

    public static boolean l(EpisodeEntity episodeEntity) {
        return episodeEntity.getViewType() == 1 || episodeEntity.getViewType() == 2;
    }

    public final void a() {
        int iC;
        List listG;
        EpisodeEntity episodeEntity;
        if (h().isEmpty() || (iC = c()) == -1 || (listG = g()) == null || (episodeEntity = (EpisodeEntity) CollectionsKt.R(iC, listG)) == null || !episodeEntity.getIsShowAd()) {
            return;
        }
        j().B(episodeEntity);
        c cVarI = i();
        cVarI.getClass();
        if (episodeEntity.getIsShowAd()) {
            if (!cVarI.c) {
                zu6 zu6Var = (zu6) cVarI.d().get(episodeEntity.getNativeAdId());
                Object obj = zu6Var != null ? zu6Var.a : null;
                NativeAd nativeAd = obj instanceof NativeAd ? (NativeAd) obj : null;
                ResponseInfo responseInfo = nativeAd != null ? nativeAd.getResponseInfo() : null;
                c.i(cVarI, "slide", episodeEntity.getNativeAdId(), cVarI.a.K(), responseInfo != null ? responseInfo.getResponseId() : null, null, null, null, null, null, responseInfo != null ? responseInfo.getMediationAdapterClassName() : null, 496);
            }
            cVarI.c = false;
            cVarI.c(episodeEntity.getNativeAdId());
            cVarI.f();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listG);
        arrayList.remove(iC);
        this.a.r.setValue(arrayList);
        hd1.w(new l7a(this, episodeEntity), h());
        uv7 uv7Var = this.e;
        if (uv7Var != null) {
            uv7Var.invoke(Integer.valueOf(iC));
        }
        tv7 tv7Var = this.f;
        if (tv7Var != null) {
            tv7Var.invoke();
        }
    }

    public final void b(String str) {
        u3b u3bVar;
        if (h().isEmpty()) {
            return;
        }
        for (EpisodeEntity episodeEntity : h()) {
            int viewType = episodeEntity.getViewType();
            if (viewType == 1) {
                c cVarI = i();
                cVarI.getClass();
                if (episodeEntity.getViewType() == 1 && episodeEntity.getNativeAdId().length() != 0) {
                    cVarI.d().containsKey(episodeEntity.getNativeAdId());
                    cVarI.c(episodeEntity.getNativeAdId());
                    if (episodeEntity.getIsShowAd()) {
                        cVarI.b(episodeEntity.getNativeAdId());
                        cVarI.f2166i = null;
                        cVarI.m = null;
                    }
                }
            } else if (viewType == 2) {
                d dVarJ = j();
                dVarJ.getClass();
                if (episodeEntity.getViewType() == 2 && episodeEntity.getNativeAdId().length() != 0 && (u3bVar = (u3b) dVarJ.p().get(episodeEntity.getNativeAdId())) != null) {
                    Iterator it = u3bVar.a().iterator();
                    while (it.hasNext()) {
                        ((BaseVideoCardView) it.next()).d();
                    }
                    u3bVar.a().clear();
                    BaseVideoCardView baseVideoCardView = u3bVar.f;
                    if (baseVideoCardView != null) {
                        baseVideoCardView.d();
                    }
                    u3bVar.f = null;
                    dVarJ.p().remove(episodeEntity.getNativeAdId());
                    if (episodeEntity.getIsShowAd()) {
                        dVarJ.m = false;
                    }
                    dVarJ.x(dVarJ.l());
                }
            }
        }
        h().clear();
        this.c = null;
        this.d = null;
    }

    public final int c() {
        List list;
        if (h().isEmpty() || (list = (List) this.a.s.getValue()) == null) {
            return -1;
        }
        int size = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            }
            if (l((EpisodeEntity) list.get(i2))) {
                break;
            }
            i2++;
        }
        if (i2 == -1) {
            b("findFirstInsetIndex no insert item in current list");
        }
        return i2;
    }

    public final te d() {
        return (te) this.f2170i.getValue();
    }

    public final ki e() {
        return (ki) this.f2169h.getValue();
    }

    public final int f(int i2) {
        int iC = c();
        if (iC == -1 || i2 < iC || (i2 = i2 - h().size()) >= 0) {
            return i2;
        }
        return 0;
    }

    public final List g() {
        return (List) this.a.s.getValue();
    }

    public final List h() {
        return (List) this.b.getValue();
    }

    public final c i() {
        return (c) this.j.getValue();
    }

    public final d j() {
        return (d) this.k.getValue();
    }

    public final List m(List list) {
        String chapter_id;
        int i2;
        String chapter_id2;
        Object next;
        list.getClass();
        if (!h().isEmpty()) {
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (l((EpisodeEntity) it.next())) {
                    }
                }
            }
            ArrayList arrayList = new ArrayList(list);
            List listQ0 = CollectionsKt.q0(h());
            EpisodeEntity episodeEntity = this.c;
            EpisodeEntity episodeEntity2 = null;
            if (episodeEntity == null || (chapter_id = episodeEntity.getChapter_id()) == null || chapter_id.length() <= 0) {
                chapter_id = null;
            }
            int i3 = 0;
            if (chapter_id == null) {
                i2 = -1;
                break;
            }
            int size = arrayList.size();
            i2 = 0;
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    i2 = -1;
                    break;
                }
                Object obj = arrayList.get(i4);
                i4++;
                EpisodeEntity episodeEntity3 = (EpisodeEntity) obj;
                if (episodeEntity3.getViewType() == 0 && Intrinsics.b(episodeEntity3.getChapter_id(), chapter_id)) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                k23 k23Var = new k23(arrayList.iterator());
                while (true) {
                    if (!k23Var.b.hasNext()) {
                        next = null;
                        break;
                    }
                    next = k23Var.next();
                    IndexedValue indexedValue = (IndexedValue) next;
                    if (indexedValue.a > i2 && ((EpisodeEntity) indexedValue.b).getViewType() == 0) {
                        break;
                    }
                }
                IndexedValue indexedValue2 = (IndexedValue) next;
                int i5 = indexedValue2 != null ? indexedValue2.a : -1;
                if (i5 == -1) {
                    b("list refresh pre anchor is tail");
                    return list;
                }
                int i6 = i2 + 1;
                int size2 = arrayList.size();
                if (i6 > size2) {
                    i6 = size2;
                }
                EpisodeEntity episodeEntity4 = (EpisodeEntity) CollectionsKt.R(i2, arrayList);
                if (episodeEntity4 == null || episodeEntity4.getViewType() != 0) {
                    episodeEntity4 = null;
                }
                this.c = episodeEntity4;
                EpisodeEntity episodeEntity5 = (EpisodeEntity) CollectionsKt.R(i5, arrayList);
                if (episodeEntity5 != null && episodeEntity5.getViewType() == 0) {
                    episodeEntity2 = episodeEntity5;
                }
                this.d = episodeEntity2;
                arrayList.addAll(i6, listQ0);
                return arrayList;
            }
            EpisodeEntity episodeEntity6 = this.d;
            if (episodeEntity6 == null || (chapter_id2 = episodeEntity6.getChapter_id()) == null || chapter_id2.length() <= 0) {
                chapter_id2 = null;
            }
            if (chapter_id2 == null) {
                i3 = -1;
                break;
            }
            int size3 = arrayList.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size3) {
                    i3 = -1;
                    break;
                }
                Object obj2 = arrayList.get(i7);
                i7++;
                EpisodeEntity episodeEntity7 = (EpisodeEntity) obj2;
                if (episodeEntity7.getViewType() == 0 && Intrinsics.b(episodeEntity7.getChapter_id(), chapter_id2)) {
                    break;
                }
                i3++;
            }
            if (i3 == -1) {
                b("list refresh no insert anchor item");
                return list;
            }
            k23 k23Var2 = new k23(arrayList.iterator());
            Object obj3 = null;
            while (k23Var2.b.hasNext()) {
                Object next2 = k23Var2.next();
                IndexedValue indexedValue3 = (IndexedValue) next2;
                if (indexedValue3.a < i3 && ((EpisodeEntity) indexedValue3.b).getViewType() == 0) {
                    obj3 = next2;
                }
            }
            IndexedValue indexedValue4 = (IndexedValue) obj3;
            int i8 = indexedValue4 != null ? indexedValue4.a : -1;
            if (i8 == -1) {
                b("list refresh next anchor is head");
                return list;
            }
            EpisodeEntity episodeEntity8 = (EpisodeEntity) CollectionsKt.R(i8, arrayList);
            if (episodeEntity8 == null || episodeEntity8.getViewType() != 0) {
                episodeEntity8 = null;
            }
            this.c = episodeEntity8;
            EpisodeEntity episodeEntity9 = (EpisodeEntity) CollectionsKt.R(i3, arrayList);
            if (episodeEntity9 != null && episodeEntity9.getViewType() == 0) {
                episodeEntity2 = episodeEntity9;
            }
            this.d = episodeEntity2;
            arrayList.addAll(i3, listQ0);
            return arrayList;
        }
        return list;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0211 A[PHI: r11
      0x0211: PHI (r11v38 int) = (r11v3 int), (r11v3 int), (r11v30 int) binds: [B:106:0x020f, B:109:0x021b, B:129:0x0265] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    /* JADX WARN: Code duplicated, block: B:159:0x02da  */
    /* JADX WARN: Code duplicated, block: B:161:0x02de  */
    /* JADX WARN: Code duplicated, block: B:164:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:166:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:169:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:171:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:172:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x003b A[PHI: r2
      0x003b: PHI (r2v60 com.newleaf.app.android.victor.player.bean.EpisodeEntity) = 
      (r2v3 com.newleaf.app.android.victor.player.bean.EpisodeEntity)
      (r2v64 com.newleaf.app.android.victor.player.bean.EpisodeEntity)
     binds: [B:18:0x0037, B:10:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:237:0x044b  */
    /* JADX WARN: Code duplicated, block: B:240:0x0454  */
    /* JADX WARN: Code duplicated, block: B:244:0x0475  */
    /* JADX WARN: Code duplicated, block: B:246:0x047b  */
    /* JADX WARN: Code duplicated, block: B:263:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:265:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:268:0x04af  */
    /* JADX WARN: Code duplicated, block: B:270:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:275:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:278:0x04c5 A[PHI: r2
      0x04c5: PHI (r2v51 java.lang.String) = (r2v39 java.lang.String), (r2v57 java.lang.String) binds: [B:276:0x04c0, B:261:0x04a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:280:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:289:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:292:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:294:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:296:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:299:0x0508  */
    /* JADX WARN: Code duplicated, block: B:301:0x050b  */
    /* JADX WARN: Code duplicated, block: B:303:0x0513  */
    /* JADX WARN: Code duplicated, block: B:306:0x051a  */
    /* JADX WARN: Code duplicated, block: B:309:0x054b  */
    /* JADX WARN: Code duplicated, block: B:312:0x055b  */
    /* JADX WARN: Code duplicated, block: B:315:0x056c  */
    /* JADX WARN: Code duplicated, block: B:317:0x0572  */
    /* JADX WARN: Code duplicated, block: B:323:0x0599  */
    /* JADX WARN: Code duplicated, block: B:325:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:327:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:332:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:337:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:340:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:341:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:347:0x058a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:0x058a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:0x05d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:0x05b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:374:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:375:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x018c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.ArrayList, java.util.Collection] */
    public final boolean n(Function0 function0) {
        EpisodeEntity episodeEntity;
        boolean zW;
        VideoCardDeliveryRules delivery_rules;
        boolean z;
        VideoCardConfig videoCardConfig;
        VideoCardDeliveryRules delivery_rules2;
        String strH;
        boolean z2;
        boolean z3;
        VideoCardDeliveryRules videoCardDeliveryRules;
        int i2;
        Object next;
        Object next2;
        EpisodeEntity episodeEntity2;
        int serial_number;
        Integer numValueOf;
        EpisodeEntity episodeEntity3;
        int i3;
        VideoCardData videoCardData;
        JsonObject card_data;
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        List listG;
        EpisodeEntity episodeEntity4;
        String chapter_id;
        boolean zEquals;
        List listG2;
        int i4;
        int size;
        d dVarJ;
        int size2;
        ?? r4;
        te teVarD;
        pe peVar;
        c cVarI;
        ArrayList arrayList;
        int size3;
        int i5;
        EpisodeEntity episodeEntity5;
        String nativeAdId;
        EpisodeEntity episodeEntity6;
        String nativeAdId2;
        u3b u3bVar;
        EpisodeEntity episodeEntityQ;
        te teVarD2;
        te teVarD3;
        CatalogBean catalogBean;
        String chapter_id2;
        EpisodeEntity episodeEntity7;
        EpisodeEntity episodeEntity8;
        a();
        int iIntValue = ((Number) function0.invoke()).intValue();
        List listG3 = g();
        h hVar = this.a;
        if (listG3 == null || (episodeEntity = (EpisodeEntity) CollectionsKt.R(iIntValue, listG3)) == null) {
            episodeEntity = hVar.F;
            if (episodeEntity != null || episodeEntity.getViewType() != 0) {
                episodeEntity = null;
            }
            if (episodeEntity == null) {
                zW = false;
            } else {
                zW = hVar.w(episodeEntity);
            }
        } else {
            if (episodeEntity.getViewType() != 0) {
                episodeEntity = null;
            }
            if (episodeEntity != null) {
                zW = hVar.w(episodeEntity);
            } else {
                episodeEntity = hVar.F;
                if (episodeEntity != null) {
                    episodeEntity = null;
                } else {
                    episodeEntity = null;
                }
                if (episodeEntity == null) {
                    zW = false;
                } else {
                    zW = hVar.w(episodeEntity);
                }
            }
        }
        if (!zW) {
            ki kiVarE = e();
            kiVarE.getClass();
            l lVar = xxa.a;
            if (lVar.I() != 1 && (episodeEntity8 = (EpisodeEntity) CollectionsKt.R(iIntValue, kiVarE.a.P())) != null) {
                if (episodeEntity8.getViewType() != 0 || episodeEntity8.getIs_lock() == 1) {
                    episodeEntity8.getChapter_id();
                    episodeEntity8.getViewType();
                    episodeEntity8.getIs_lock();
                } else {
                    String strValueOf = String.valueOf(lVar.z());
                    if (!Intrinsics.b(kiVarE.f, episodeEntity8.getBook_id()) || !Intrinsics.b(kiVarE.e, strValueOf)) {
                        kiVarE.h();
                        kiVarE.f = episodeEntity8.getBook_id();
                        kiVarE.e = strValueOf;
                    }
                    if (Intrinsics.b(kiVarE.f3496h, episodeEntity8.getChapter_id())) {
                        episodeEntity8.getChapter_id();
                    } else {
                        if (!Intrinsics.b(kiVarE.f3497i, episodeEntity8.getChapter_id())) {
                            kiVarE.f3497i = null;
                        }
                        kiVarE.f3496h = episodeEntity8.getChapter_id();
                        kiVarE.g++;
                        episodeEntity8.getChapter_id();
                        kiVarE.e();
                    }
                }
            }
            oq7 oq7Var = hVar.w1;
            AtomicBoolean atomicBoolean = oq7.o;
            boolean zE = oq7Var.e(null);
            if (!h().isEmpty()) {
                EpisodeEntity episodeEntityR = r();
                if (!zE && episodeEntityR != null && !episodeEntityR.getIsShowAd()) {
                    p(iIntValue);
                }
            }
            if (h().isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                d dVarJ2 = j();
                dVarJ2.getClass();
                ?? arrayList3 = new ArrayList();
                h hVar2 = dVarJ2.a;
                boolean zE2 = hVar2.w1.e(null);
                if (dVarJ2.c != null && !Intrinsics.b(dVarJ2.d, dVarJ2.k())) {
                    dVarJ2.c = null;
                    dVarJ2.d = null;
                    dVarJ2.e();
                }
                if (dVarJ2.c == null) {
                    dVarJ2.y(iIntValue, null);
                    dVarJ2.j();
                } else {
                    v3b v3bVarM = dVarJ2.m();
                    if (v3bVarM != null) {
                        String str = v3bVarM.a;
                        VideoCardConfig videoCardConfig2 = dVarJ2.c;
                        if (videoCardConfig2 != null && (delivery_rules = videoCardConfig2.getDelivery_rules()) != null) {
                            u3b u3bVar2 = (u3b) dVarJ2.p().get(str);
                            if (u3bVar2 == null) {
                                dVarJ2.y(iIntValue, delivery_rules);
                            } else {
                                z = false;
                                VideoCardConfigItem videoCardConfigItem = u3bVar2.b;
                                EpisodeEntity episodeEntityQ2 = dVarJ2.q(iIntValue);
                                u3b u3bVar3 = (u3b) dVarJ2.p().get(str);
                                if (u3bVar3 == null || (videoCardConfig = dVarJ2.c) == null || (delivery_rules2 = videoCardConfig.getDelivery_rules()) == null || delivery_rules2.getFrequency() <= 0) {
                                    zE = zE;
                                    z3 = zE2;
                                    videoCardDeliveryRules = delivery_rules;
                                    z2 = false;
                                } else {
                                    int paid_start = delivery_rules2.getPaid_start();
                                    if (dVarJ2.n().isEmpty()) {
                                        zE = zE;
                                        z3 = zE2;
                                        videoCardDeliveryRules = delivery_rules;
                                    } else {
                                        dVarJ2.n().size();
                                        if (episodeEntityQ2 != null) {
                                            String chapter_id3 = episodeEntityQ2.getChapter_id();
                                            strH = chapter_id3.length() == 0 ? dv9.h("serial_", episodeEntityQ2.getSerial_number()) : chapter_id3;
                                        } else {
                                            strH = null;
                                        }
                                        Iterator it = dVarJ2.n().entrySet().iterator();
                                        int i6 = 0;
                                        z2 = false;
                                        while (it.hasNext()) {
                                            Object next3 = it.next();
                                            next3.getClass();
                                            Map.Entry entry = (Map.Entry) next3;
                                            Object value = entry.getValue();
                                            value.getClass();
                                            it = it;
                                            w3b w3bVar = (w3b) value;
                                            zE2 = zE2;
                                            int iIntValue2 = w3bVar.b;
                                            if (iIntValue2 > 0) {
                                                delivery_rules = delivery_rules;
                                            } else {
                                                String str2 = w3bVar.a;
                                                if (str2.length() == 0) {
                                                    delivery_rules = delivery_rules;
                                                } else {
                                                    Iterator it2 = hVar2.P().iterator();
                                                    while (true) {
                                                        if (!it2.hasNext()) {
                                                            i2 = iIntValue2;
                                                            next = null;
                                                            break;
                                                        }
                                                        next = it2.next();
                                                        EpisodeEntity episodeEntity9 = (EpisodeEntity) next;
                                                        if (episodeEntity9.getViewType() == 0) {
                                                            i2 = iIntValue2;
                                                            if (Intrinsics.b(episodeEntity9.getChapter_id(), str2)) {
                                                                break;
                                                            }
                                                        } else {
                                                            i2 = iIntValue2;
                                                        }
                                                        iIntValue2 = i2;
                                                    }
                                                    EpisodeEntity episodeEntity10 = (EpisodeEntity) next;
                                                    if (episodeEntity10 != null) {
                                                        int serial_number2 = episodeEntity10.getSerial_number();
                                                        Integer numValueOf2 = Integer.valueOf(serial_number2);
                                                        if (serial_number2 < 0) {
                                                            numValueOf2 = null;
                                                        }
                                                        if (numValueOf2 != null) {
                                                            iIntValue2 = numValueOf2.intValue();
                                                            delivery_rules = delivery_rules;
                                                        }
                                                    }
                                                    Iterator it3 = hVar2.t.iterator();
                                                    while (true) {
                                                        if (!it3.hasNext()) {
                                                            delivery_rules = delivery_rules;
                                                            next2 = null;
                                                            break;
                                                        }
                                                        next2 = it3.next();
                                                        CatalogBean catalogBean2 = (CatalogBean) next2;
                                                        Iterator it4 = it3;
                                                        if (Intrinsics.b(catalogBean2.getChapter_id(), str2)) {
                                                            delivery_rules = delivery_rules;
                                                            if (hVar2.t.size() > 1 || catalogBean2.getVideo_id().length() > 0 || catalogBean2.getChapter_name().length() > 0 || catalogBean2.getCreate_time() > 0 || catalogBean2.getUpdate_time() > 0) {
                                                                break;
                                                            }
                                                        } else {
                                                            delivery_rules = delivery_rules;
                                                        }
                                                        it3 = it4;
                                                        delivery_rules = delivery_rules;
                                                    }
                                                    CatalogBean catalogBean3 = (CatalogBean) next2;
                                                    if (catalogBean3 != null) {
                                                        int serial_number3 = catalogBean3.getSerial_number();
                                                        Integer numValueOf3 = Integer.valueOf(serial_number3);
                                                        if (serial_number3 < 0) {
                                                            numValueOf3 = null;
                                                        }
                                                        if (numValueOf3 != null) {
                                                            iIntValue2 = numValueOf3.intValue();
                                                        } else {
                                                            episodeEntity2 = hVar2.F;
                                                            if (episodeEntity2 == null) {
                                                                iIntValue2 = i2;
                                                            } else {
                                                                if (!Intrinsics.b(episodeEntity2.getChapter_id(), str2)) {
                                                                    episodeEntity2 = null;
                                                                }
                                                                if (episodeEntity2 != null) {
                                                                    serial_number = episodeEntity2.getSerial_number();
                                                                    numValueOf = Integer.valueOf(serial_number);
                                                                    if (serial_number < 0) {
                                                                        numValueOf = null;
                                                                    }
                                                                    if (numValueOf != null) {
                                                                        iIntValue2 = numValueOf.intValue();
                                                                    } else {
                                                                        iIntValue2 = i2;
                                                                    }
                                                                } else {
                                                                    iIntValue2 = i2;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        episodeEntity2 = hVar2.F;
                                                        if (episodeEntity2 == null) {
                                                            iIntValue2 = i2;
                                                        } else {
                                                            if (!Intrinsics.b(episodeEntity2.getChapter_id(), str2)) {
                                                                episodeEntity2 = null;
                                                            }
                                                            if (episodeEntity2 != null) {
                                                                serial_number = episodeEntity2.getSerial_number();
                                                                numValueOf = Integer.valueOf(serial_number);
                                                                if (serial_number < 0) {
                                                                    numValueOf = null;
                                                                }
                                                                if (numValueOf != null) {
                                                                    iIntValue2 = numValueOf.intValue();
                                                                } else {
                                                                    iIntValue2 = i2;
                                                                }
                                                            } else {
                                                                iIntValue2 = i2;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            if (iIntValue2 >= 0) {
                                                it.remove();
                                                if (iIntValue2 >= paid_start) {
                                                    i6++;
                                                    if (Intrinsics.b(entry.getKey(), strH)) {
                                                        z2 = true;
                                                    }
                                                }
                                            }
                                        }
                                        z3 = zE2;
                                        videoCardDeliveryRules = delivery_rules;
                                        if (i6 > 0) {
                                            u3bVar3.e += i6;
                                        }
                                    }
                                    z2 = false;
                                }
                                if (u3bVar2.c || !((videoCardData = u3bVar2.a) == null || (card_data = videoCardData.getCard_data()) == null || (setEntrySet = card_data.entrySet()) == null || !(!setEntrySet.isEmpty()))) {
                                    int paid_start2 = videoCardDeliveryRules.getPaid_start();
                                    EpisodeEntity episodeEntityQ3 = dVarJ2.q(iIntValue);
                                    Integer numValueOf4 = episodeEntityQ3 != null ? Integer.valueOf(episodeEntityQ3.getSerial_number()) : null;
                                    if (numValueOf4 != null && numValueOf4.intValue() >= paid_start2) {
                                        int frequency = videoCardDeliveryRules.getFrequency();
                                        if (!z2 && (i3 = u3bVar2.e) < frequency) {
                                            u3bVar2.e = i3 + 1;
                                        }
                                        if (u3bVar2.e >= frequency && !z3) {
                                            if (u3bVar2.a().isEmpty()) {
                                                String strK = dVarJ2.k();
                                                if (strK != null) {
                                                    hVar2.h(null, null, new VideoCardManager$getItem$1(dVarJ2, strK, null));
                                                }
                                            } else {
                                                int component_type = videoCardConfigItem.getComponent_type();
                                                if (component_type == 1 || component_type == 2 || component_type == 4 || component_type == 5) {
                                                    episodeEntity3 = new EpisodeEntity(0, 0, 0, 0, 0, 0, null, 0, 0, 0, null, 0L, false, false, 0, false, 0, 0, 0, 0, 0, null, 0, 0, false, null, false, 0, 0, 0, 0, null, null, 0, 0L, false, 0, null, false, null, null, null, null, 0, null, 0, -1, 16383, null);
                                                    episodeEntity3.setViewType(2);
                                                    episodeEntity3.setChapter_id(str);
                                                    episodeEntity3.setNativeAdId(str);
                                                    episodeEntity3.setVideo_pic(str);
                                                    EpisodeEntity episodeEntity11 = hVar2.F;
                                                    episodeEntity3.setAspectRatio(episodeEntity11 != null ? episodeEntity11.getAspectRatio() : 0.0f);
                                                }
                                                if (episodeEntity3 != null) {
                                                    arrayList3.add(episodeEntity3);
                                                }
                                            }
                                            episodeEntity3 = null;
                                            if (episodeEntity3 != null) {
                                                arrayList3.add(episodeEntity3);
                                            }
                                        }
                                    }
                                } else {
                                    dVarJ2.r(str, videoCardConfigItem, u3bVar2);
                                    dVarJ2.x(dVarJ2.l());
                                }
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            arrayList2.addAll(arrayList3);
                        }
                        te teVarD4 = d();
                        ad8 ad8Var = new ad8(arrayList2, 1);
                        teVarD4.getClass();
                        teVarD4.h(((Number) function0.invoke()).intValue(), true, ad8Var);
                        if (zE) {
                            return z;
                        }
                        if (!arrayList2.isEmpty()) {
                            listG = g();
                            if (listG != null || (episodeEntity7 = (EpisodeEntity) CollectionsKt.R(iIntValue, listG)) == null) {
                                episodeEntity4 = hVar.F;
                                if (episodeEntity4 == null) {
                                    chapter_id = null;
                                } else {
                                    if (episodeEntity4.getViewType() != 0) {
                                        episodeEntity4 = null;
                                    }
                                    if (episodeEntity4 != null || (chapter_id = episodeEntity4.getChapter_id()) == null || chapter_id.length() <= 0) {
                                        chapter_id = null;
                                    }
                                }
                                if (chapter_id != null) {
                                    catalogBean = (CatalogBean) CollectionsKt.W(CollectionsKt.q0(hVar.t));
                                    if (catalogBean == null && (chapter_id2 = catalogBean.getChapter_id()) != null) {
                                        if (chapter_id2.length() <= 0) {
                                            chapter_id2 = null;
                                        }
                                        if (chapter_id2 != null) {
                                            zEquals = chapter_id.equals(chapter_id2);
                                        }
                                    }
                                }
                                if (zEquals) {
                                    teVarD3 = d();
                                    if (teVarD3.e == null) {
                                        return z;
                                    }
                                    teVarD3.e = null;
                                    return z;
                                }
                                listG2 = g();
                                if (listG2 == null) {
                                    teVarD2 = d();
                                    if (teVarD2.e == null) {
                                        return z;
                                    }
                                    teVarD2.e = null;
                                    return z;
                                }
                                i4 = iIntValue + 1;
                                size = listG2.size();
                                if (i4 > size) {
                                    i4 = size;
                                }
                                if (!arrayList2.isEmpty()) {
                                    this.c = (EpisodeEntity) CollectionsKt.R(iIntValue, listG2);
                                    this.d = (EpisodeEntity) CollectionsKt.R(i4, listG2);
                                }
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.addAll(listG2);
                                arrayList4.addAll(i4, arrayList2);
                                hVar.r.setValue(arrayList4);
                                dVarJ = j();
                                dVarJ.getClass();
                                size2 = arrayList3.size();
                                r4 = z;
                                while (r4 < size2) {
                                    Object obj = arrayList3.get(r4);
                                    int i7 = r4 + 1;
                                    episodeEntity6 = (EpisodeEntity) obj;
                                    if (episodeEntity6.getViewType() == 2) {
                                        nativeAdId2 = episodeEntity6.getNativeAdId();
                                        u3bVar = (u3b) dVarJ.p().get(nativeAdId2);
                                        if (u3bVar != null) {
                                            episodeEntityQ = dVarJ.q(iIntValue);
                                            if (episodeEntityQ != null) {
                                                episodeEntityQ.getSerial_number();
                                            }
                                            u3bVar.b.setHasInsert(true);
                                            ((LinkedHashSet) dVarJ.f.getValue()).add(nativeAdId2);
                                            u3bVar.e = z ? 1 : 0;
                                        }
                                    }
                                    z = false;
                                    r4 = i7;
                                }
                                teVarD = d();
                                teVarD.getClass();
                                peVar = teVarD.e;
                                if (peVar != null) {
                                    cVarI = teVarD.a.W().i();
                                    cVarI.getClass();
                                    arrayList = new ArrayList();
                                    size3 = arrayList2.size();
                                    i5 = 0;
                                    while (i5 < size3) {
                                        Object obj2 = arrayList2.get(i5);
                                        i5++;
                                        episodeEntity5 = (EpisodeEntity) obj2;
                                        nativeAdId = episodeEntity5.getNativeAdId();
                                        if (episodeEntity5.getViewType() == 1 || nativeAdId.length() <= 0 || !cVarI.d().containsKey(nativeAdId)) {
                                            nativeAdId = null;
                                        }
                                        if (nativeAdId != null) {
                                            arrayList.add(nativeAdId);
                                        }
                                    }
                                    if (!arrayList.isEmpty()) {
                                        cVarI.m = peVar;
                                        teVarD.e = null;
                                    } else if (teVarD.e != null) {
                                        teVarD.e = null;
                                    }
                                }
                                h().addAll(arrayList2);
                                return true;
                            }
                            if (episodeEntity7.getViewType() != 0) {
                                episodeEntity7 = null;
                            }
                            if (episodeEntity7 == null || (chapter_id = episodeEntity7.getChapter_id()) == null) {
                                episodeEntity4 = hVar.F;
                                if (episodeEntity4 == null) {
                                    chapter_id = null;
                                } else {
                                    if (episodeEntity4.getViewType() != 0) {
                                        episodeEntity4 = null;
                                    }
                                    if (episodeEntity4 != null) {
                                        chapter_id = null;
                                    } else {
                                        chapter_id = null;
                                    }
                                }
                                if (chapter_id != null) {
                                    catalogBean = (CatalogBean) CollectionsKt.W(CollectionsKt.q0(hVar.t));
                                    if (catalogBean == null) {
                                    }
                                }
                                if (zEquals) {
                                    teVarD3 = d();
                                    if (teVarD3.e == null) {
                                        return z;
                                    }
                                    teVarD3.e = null;
                                    return z;
                                }
                                listG2 = g();
                                if (listG2 == null) {
                                    teVarD2 = d();
                                    if (teVarD2.e == null) {
                                        return z;
                                    }
                                    teVarD2.e = null;
                                    return z;
                                }
                                i4 = iIntValue + 1;
                                size = listG2.size();
                                if (i4 > size) {
                                    i4 = size;
                                }
                                if (!arrayList2.isEmpty()) {
                                    this.c = (EpisodeEntity) CollectionsKt.R(iIntValue, listG2);
                                    this.d = (EpisodeEntity) CollectionsKt.R(i4, listG2);
                                }
                                ArrayList arrayList5 = new ArrayList();
                                arrayList5.addAll(listG2);
                                arrayList5.addAll(i4, arrayList2);
                                hVar.r.setValue(arrayList5);
                                dVarJ = j();
                                dVarJ.getClass();
                                size2 = arrayList3.size();
                                r4 = z;
                                while (r4 < size2) {
                                    Object obj3 = arrayList3.get(r4);
                                    int i8 = r4 + 1;
                                    episodeEntity6 = (EpisodeEntity) obj3;
                                    if (episodeEntity6.getViewType() == 2) {
                                        nativeAdId2 = episodeEntity6.getNativeAdId();
                                        u3bVar = (u3b) dVarJ.p().get(nativeAdId2);
                                        if (u3bVar != null) {
                                            episodeEntityQ = dVarJ.q(iIntValue);
                                            if (episodeEntityQ != null) {
                                                episodeEntityQ.getSerial_number();
                                            }
                                            u3bVar.b.setHasInsert(true);
                                            ((LinkedHashSet) dVarJ.f.getValue()).add(nativeAdId2);
                                            u3bVar.e = z ? 1 : 0;
                                        }
                                    }
                                    z = false;
                                    r4 = i8;
                                }
                                teVarD = d();
                                teVarD.getClass();
                                peVar = teVarD.e;
                                if (peVar != null) {
                                    cVarI = teVarD.a.W().i();
                                    cVarI.getClass();
                                    arrayList = new ArrayList();
                                    size3 = arrayList2.size();
                                    i5 = 0;
                                    while (i5 < size3) {
                                        Object obj4 = arrayList2.get(i5);
                                        i5++;
                                        episodeEntity5 = (EpisodeEntity) obj4;
                                        nativeAdId = episodeEntity5.getNativeAdId();
                                        if (episodeEntity5.getViewType() == 1) {
                                            nativeAdId = null;
                                        } else {
                                            nativeAdId = null;
                                        }
                                        if (nativeAdId != null) {
                                            arrayList.add(nativeAdId);
                                        }
                                    }
                                    if (!arrayList.isEmpty()) {
                                        cVarI.m = peVar;
                                        teVarD.e = null;
                                    } else if (teVarD.e != null) {
                                        teVarD.e = null;
                                    }
                                }
                                h().addAll(arrayList2);
                                return true;
                            }
                            if (chapter_id.length() <= 0) {
                                chapter_id = null;
                            }
                            if (chapter_id != null) {
                                catalogBean = (CatalogBean) CollectionsKt.W(CollectionsKt.q0(hVar.t));
                                if (catalogBean == null) {
                                }
                            } else {
                                episodeEntity4 = hVar.F;
                                if (episodeEntity4 == null) {
                                    chapter_id = null;
                                } else {
                                    if (episodeEntity4.getViewType() != 0) {
                                        episodeEntity4 = null;
                                    }
                                    if (episodeEntity4 != null) {
                                        chapter_id = null;
                                    } else {
                                        chapter_id = null;
                                    }
                                }
                                if (chapter_id != null) {
                                    catalogBean = (CatalogBean) CollectionsKt.W(CollectionsKt.q0(hVar.t));
                                    if (catalogBean == null) {
                                    }
                                }
                            }
                            if (zEquals) {
                                teVarD3 = d();
                                if (teVarD3.e == null) {
                                    return z;
                                }
                                teVarD3.e = null;
                                return z;
                            }
                            listG2 = g();
                            if (listG2 == null) {
                                teVarD2 = d();
                                if (teVarD2.e == null) {
                                    return z;
                                }
                                teVarD2.e = null;
                                return z;
                            }
                            i4 = iIntValue + 1;
                            size = listG2.size();
                            if (i4 > size) {
                                i4 = size;
                            }
                            if (!arrayList2.isEmpty()) {
                                this.c = (EpisodeEntity) CollectionsKt.R(iIntValue, listG2);
                                this.d = (EpisodeEntity) CollectionsKt.R(i4, listG2);
                            }
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.addAll(listG2);
                            arrayList6.addAll(i4, arrayList2);
                            hVar.r.setValue(arrayList6);
                            dVarJ = j();
                            dVarJ.getClass();
                            size2 = arrayList3.size();
                            r4 = z;
                            while (r4 < size2) {
                                Object obj5 = arrayList3.get(r4);
                                int i9 = r4 + 1;
                                episodeEntity6 = (EpisodeEntity) obj5;
                                if (episodeEntity6.getViewType() == 2) {
                                    nativeAdId2 = episodeEntity6.getNativeAdId();
                                    u3bVar = (u3b) dVarJ.p().get(nativeAdId2);
                                    if (u3bVar != null) {
                                        episodeEntityQ = dVarJ.q(iIntValue);
                                        if (episodeEntityQ != null) {
                                            episodeEntityQ.getSerial_number();
                                        }
                                        u3bVar.b.setHasInsert(true);
                                        ((LinkedHashSet) dVarJ.f.getValue()).add(nativeAdId2);
                                        u3bVar.e = z ? 1 : 0;
                                    }
                                }
                                z = false;
                                r4 = i9;
                            }
                            teVarD = d();
                            teVarD.getClass();
                            peVar = teVarD.e;
                            if (peVar != null) {
                                cVarI = teVarD.a.W().i();
                                cVarI.getClass();
                                arrayList = new ArrayList();
                                size3 = arrayList2.size();
                                i5 = 0;
                                while (i5 < size3) {
                                    Object obj6 = arrayList2.get(i5);
                                    i5++;
                                    episodeEntity5 = (EpisodeEntity) obj6;
                                    nativeAdId = episodeEntity5.getNativeAdId();
                                    if (episodeEntity5.getViewType() == 1) {
                                        nativeAdId = null;
                                    } else {
                                        nativeAdId = null;
                                    }
                                    if (nativeAdId != null) {
                                        arrayList.add(nativeAdId);
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    cVarI.m = peVar;
                                    teVarD.e = null;
                                } else if (teVarD.e != null) {
                                    teVarD.e = null;
                                }
                            }
                            h().addAll(arrayList2);
                            return true;
                            zEquals = z;
                            if (zEquals) {
                                teVarD3 = d();
                                if (teVarD3.e == null) {
                                    return z;
                                }
                                teVarD3.e = null;
                                return z;
                            }
                            listG2 = g();
                            if (listG2 == null) {
                                teVarD2 = d();
                                if (teVarD2.e == null) {
                                    return z;
                                }
                                teVarD2.e = null;
                                return z;
                            }
                            i4 = iIntValue + 1;
                            size = listG2.size();
                            if (i4 > size) {
                                i4 = size;
                            }
                            if (!arrayList2.isEmpty()) {
                                this.c = (EpisodeEntity) CollectionsKt.R(iIntValue, listG2);
                                this.d = (EpisodeEntity) CollectionsKt.R(i4, listG2);
                            }
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.addAll(listG2);
                            arrayList7.addAll(i4, arrayList2);
                            hVar.r.setValue(arrayList7);
                            dVarJ = j();
                            dVarJ.getClass();
                            size2 = arrayList3.size();
                            r4 = z;
                            while (r4 < size2) {
                                Object obj7 = arrayList3.get(r4);
                                int i10 = r4 + 1;
                                episodeEntity6 = (EpisodeEntity) obj7;
                                if (episodeEntity6.getViewType() == 2) {
                                    nativeAdId2 = episodeEntity6.getNativeAdId();
                                    u3bVar = (u3b) dVarJ.p().get(nativeAdId2);
                                    if (u3bVar != null) {
                                        episodeEntityQ = dVarJ.q(iIntValue);
                                        if (episodeEntityQ != null) {
                                            episodeEntityQ.getSerial_number();
                                        }
                                        u3bVar.b.setHasInsert(true);
                                        ((LinkedHashSet) dVarJ.f.getValue()).add(nativeAdId2);
                                        u3bVar.e = z ? 1 : 0;
                                    }
                                }
                                z = false;
                                r4 = i10;
                            }
                            teVarD = d();
                            teVarD.getClass();
                            peVar = teVarD.e;
                            if (peVar != null) {
                                cVarI = teVarD.a.W().i();
                                cVarI.getClass();
                                arrayList = new ArrayList();
                                size3 = arrayList2.size();
                                i5 = 0;
                                while (i5 < size3) {
                                    Object obj8 = arrayList2.get(i5);
                                    i5++;
                                    episodeEntity5 = (EpisodeEntity) obj8;
                                    nativeAdId = episodeEntity5.getNativeAdId();
                                    if (episodeEntity5.getViewType() == 1) {
                                        nativeAdId = null;
                                    } else {
                                        nativeAdId = null;
                                    }
                                    if (nativeAdId != null) {
                                        arrayList.add(nativeAdId);
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    cVarI.m = peVar;
                                    teVarD.e = null;
                                } else if (teVarD.e != null) {
                                    teVarD.e = null;
                                }
                            }
                            h().addAll(arrayList2);
                            return true;
                        }
                    } else if (!dVarJ2.n().isEmpty()) {
                        dVarJ2.n().clear();
                    }
                }
                zE = zE;
                z = false;
                if (!arrayList3.isEmpty()) {
                    arrayList2.addAll(arrayList3);
                }
                te teVarD5 = d();
                ad8 ad8Var2 = new ad8(arrayList2, 1);
                teVarD5.getClass();
                teVarD5.h(((Number) function0.invoke()).intValue(), true, ad8Var2);
                if (zE) {
                    return z;
                }
                if (!arrayList2.isEmpty()) {
                    listG = g();
                    if (listG != null) {
                        episodeEntity4 = hVar.F;
                        if (episodeEntity4 == null) {
                            chapter_id = null;
                        } else {
                            if (episodeEntity4.getViewType() != 0) {
                                episodeEntity4 = null;
                            }
                            if (episodeEntity4 != null) {
                                chapter_id = null;
                            } else {
                                chapter_id = null;
                            }
                        }
                        if (chapter_id != null) {
                            catalogBean = (CatalogBean) CollectionsKt.W(CollectionsKt.q0(hVar.t));
                            if (catalogBean == null) {
                            }
                        }
                        if (zEquals) {
                            teVarD3 = d();
                            if (teVarD3.e == null) {
                                return z;
                            }
                            teVarD3.e = null;
                            return z;
                        }
                        listG2 = g();
                        if (listG2 == null) {
                            teVarD2 = d();
                            if (teVarD2.e == null) {
                                return z;
                            }
                            teVarD2.e = null;
                            return z;
                        }
                        i4 = iIntValue + 1;
                        size = listG2.size();
                        if (i4 > size) {
                            i4 = size;
                        }
                        if (!arrayList2.isEmpty()) {
                            this.c = (EpisodeEntity) CollectionsKt.R(iIntValue, listG2);
                            this.d = (EpisodeEntity) CollectionsKt.R(i4, listG2);
                        }
                        ArrayList arrayList8 = new ArrayList();
                        arrayList8.addAll(listG2);
                        arrayList8.addAll(i4, arrayList2);
                        hVar.r.setValue(arrayList8);
                        dVarJ = j();
                        dVarJ.getClass();
                        size2 = arrayList3.size();
                        r4 = z;
                        while (r4 < size2) {
                            Object obj9 = arrayList3.get(r4);
                            int i11 = r4 + 1;
                            episodeEntity6 = (EpisodeEntity) obj9;
                            if (episodeEntity6.getViewType() == 2) {
                                nativeAdId2 = episodeEntity6.getNativeAdId();
                                u3bVar = (u3b) dVarJ.p().get(nativeAdId2);
                                if (u3bVar != null) {
                                    episodeEntityQ = dVarJ.q(iIntValue);
                                    if (episodeEntityQ != null) {
                                        episodeEntityQ.getSerial_number();
                                    }
                                    u3bVar.b.setHasInsert(true);
                                    ((LinkedHashSet) dVarJ.f.getValue()).add(nativeAdId2);
                                    u3bVar.e = z ? 1 : 0;
                                }
                            }
                            z = false;
                            r4 = i11;
                        }
                        teVarD = d();
                        teVarD.getClass();
                        peVar = teVarD.e;
                        if (peVar != null) {
                            cVarI = teVarD.a.W().i();
                            cVarI.getClass();
                            arrayList = new ArrayList();
                            size3 = arrayList2.size();
                            i5 = 0;
                            while (i5 < size3) {
                                Object obj10 = arrayList2.get(i5);
                                i5++;
                                episodeEntity5 = (EpisodeEntity) obj10;
                                nativeAdId = episodeEntity5.getNativeAdId();
                                if (episodeEntity5.getViewType() == 1) {
                                    nativeAdId = null;
                                } else {
                                    nativeAdId = null;
                                }
                                if (nativeAdId != null) {
                                    arrayList.add(nativeAdId);
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                cVarI.m = peVar;
                                teVarD.e = null;
                            } else if (teVarD.e != null) {
                                teVarD.e = null;
                            }
                        }
                        h().addAll(arrayList2);
                        return true;
                    }
                    episodeEntity4 = hVar.F;
                    if (episodeEntity4 == null) {
                        chapter_id = null;
                    } else {
                        if (episodeEntity4.getViewType() != 0) {
                            episodeEntity4 = null;
                        }
                        if (episodeEntity4 != null) {
                            chapter_id = null;
                        } else {
                            chapter_id = null;
                        }
                    }
                    if (chapter_id != null) {
                        catalogBean = (CatalogBean) CollectionsKt.W(CollectionsKt.q0(hVar.t));
                        if (catalogBean == null) {
                        }
                    }
                    if (zEquals) {
                        teVarD3 = d();
                        if (teVarD3.e == null) {
                            return z;
                        }
                        teVarD3.e = null;
                        return z;
                    }
                    listG2 = g();
                    if (listG2 == null) {
                        teVarD2 = d();
                        if (teVarD2.e == null) {
                            return z;
                        }
                        teVarD2.e = null;
                        return z;
                    }
                    i4 = iIntValue + 1;
                    size = listG2.size();
                    if (i4 > size) {
                        i4 = size;
                    }
                    if (!arrayList2.isEmpty()) {
                        this.c = (EpisodeEntity) CollectionsKt.R(iIntValue, listG2);
                        this.d = (EpisodeEntity) CollectionsKt.R(i4, listG2);
                    }
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.addAll(listG2);
                    arrayList9.addAll(i4, arrayList2);
                    hVar.r.setValue(arrayList9);
                    dVarJ = j();
                    dVarJ.getClass();
                    size2 = arrayList3.size();
                    r4 = z;
                    while (r4 < size2) {
                        Object obj11 = arrayList3.get(r4);
                        int i12 = r4 + 1;
                        episodeEntity6 = (EpisodeEntity) obj11;
                        if (episodeEntity6.getViewType() == 2) {
                            nativeAdId2 = episodeEntity6.getNativeAdId();
                            u3bVar = (u3b) dVarJ.p().get(nativeAdId2);
                            if (u3bVar != null) {
                                episodeEntityQ = dVarJ.q(iIntValue);
                                if (episodeEntityQ != null) {
                                    episodeEntityQ.getSerial_number();
                                }
                                u3bVar.b.setHasInsert(true);
                                ((LinkedHashSet) dVarJ.f.getValue()).add(nativeAdId2);
                                u3bVar.e = z ? 1 : 0;
                            }
                        }
                        z = false;
                        r4 = i12;
                    }
                    teVarD = d();
                    teVarD.getClass();
                    peVar = teVarD.e;
                    if (peVar != null) {
                        cVarI = teVarD.a.W().i();
                        cVarI.getClass();
                        arrayList = new ArrayList();
                        size3 = arrayList2.size();
                        i5 = 0;
                        while (i5 < size3) {
                            Object obj12 = arrayList2.get(i5);
                            i5++;
                            episodeEntity5 = (EpisodeEntity) obj12;
                            nativeAdId = episodeEntity5.getNativeAdId();
                            if (episodeEntity5.getViewType() == 1) {
                                nativeAdId = null;
                            } else {
                                nativeAdId = null;
                            }
                            if (nativeAdId != null) {
                                arrayList.add(nativeAdId);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            cVarI.m = peVar;
                            teVarD.e = null;
                        } else if (teVarD.e != null) {
                            teVarD.e = null;
                        }
                    }
                    h().addAll(arrayList2);
                    return true;
                    zEquals = z;
                    if (zEquals) {
                        teVarD3 = d();
                        if (teVarD3.e == null) {
                            return z;
                        }
                        teVarD3.e = null;
                        return z;
                    }
                    listG2 = g();
                    if (listG2 == null) {
                        teVarD2 = d();
                        if (teVarD2.e == null) {
                            return z;
                        }
                        teVarD2.e = null;
                        return z;
                    }
                    i4 = iIntValue + 1;
                    size = listG2.size();
                    if (i4 > size) {
                        i4 = size;
                    }
                    if (!arrayList2.isEmpty()) {
                        this.c = (EpisodeEntity) CollectionsKt.R(iIntValue, listG2);
                        this.d = (EpisodeEntity) CollectionsKt.R(i4, listG2);
                    }
                    ArrayList arrayList10 = new ArrayList();
                    arrayList10.addAll(listG2);
                    arrayList10.addAll(i4, arrayList2);
                    hVar.r.setValue(arrayList10);
                    dVarJ = j();
                    dVarJ.getClass();
                    size2 = arrayList3.size();
                    r4 = z;
                    while (r4 < size2) {
                        Object obj13 = arrayList3.get(r4);
                        int i13 = r4 + 1;
                        episodeEntity6 = (EpisodeEntity) obj13;
                        if (episodeEntity6.getViewType() == 2) {
                            nativeAdId2 = episodeEntity6.getNativeAdId();
                            u3bVar = (u3b) dVarJ.p().get(nativeAdId2);
                            if (u3bVar != null) {
                                episodeEntityQ = dVarJ.q(iIntValue);
                                if (episodeEntityQ != null) {
                                    episodeEntityQ.getSerial_number();
                                }
                                u3bVar.b.setHasInsert(true);
                                ((LinkedHashSet) dVarJ.f.getValue()).add(nativeAdId2);
                                u3bVar.e = z ? 1 : 0;
                            }
                        }
                        z = false;
                        r4 = i13;
                    }
                    teVarD = d();
                    teVarD.getClass();
                    peVar = teVarD.e;
                    if (peVar != null) {
                        cVarI = teVarD.a.W().i();
                        cVarI.getClass();
                        arrayList = new ArrayList();
                        size3 = arrayList2.size();
                        i5 = 0;
                        while (i5 < size3) {
                            Object obj14 = arrayList2.get(i5);
                            i5++;
                            episodeEntity5 = (EpisodeEntity) obj14;
                            nativeAdId = episodeEntity5.getNativeAdId();
                            if (episodeEntity5.getViewType() == 1) {
                                nativeAdId = null;
                            } else {
                                nativeAdId = null;
                            }
                            if (nativeAdId != null) {
                                arrayList.add(nativeAdId);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            cVarI.m = peVar;
                            teVarD.e = null;
                        } else if (teVarD.e != null) {
                            teVarD.e = null;
                        }
                    }
                    h().addAll(arrayList2);
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean o(String str, boolean z) {
        List listG = g();
        if (listG != null) {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            for (Object obj : listG) {
                int i3 = i2 + 1;
                Integer num = null;
                if (i2 < 0) {
                    cd1.n();
                    throw null;
                }
                EpisodeEntity episodeEntity = (EpisodeEntity) obj;
                Integer numValueOf = Integer.valueOf(i2);
                if (episodeEntity.getViewType() == 1 || (z && episodeEntity.getViewType() == 2)) {
                    num = numValueOf;
                }
                if (num != null) {
                    arrayList.add(num);
                }
                i2 = i3;
            }
            if (!arrayList.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(listG);
                Iterator it = new k86(arrayList).iterator();
                while (true) {
                    ListIterator listIterator = (ListIterator) ((ky8) it).b;
                    if (!listIterator.hasPrevious()) {
                        break;
                    }
                    int iIntValue = ((Number) listIterator.previous()).intValue();
                    EpisodeEntity episodeEntity2 = (EpisodeEntity) CollectionsKt.R(iIntValue, arrayList2);
                    if (episodeEntity2 != null) {
                        if (episodeEntity2.getViewType() == 2) {
                            j().B(episodeEntity2);
                        } else {
                            c cVarI = i();
                            cVarI.getClass();
                            cVarI.c(episodeEntity2.getNativeAdId());
                        }
                        arrayList2.remove(iIntValue);
                    }
                }
                this.a.r.setValue(arrayList2);
                Iterator it2 = new k86(arrayList).iterator();
                while (true) {
                    ListIterator listIterator2 = (ListIterator) ((ky8) it2).b;
                    if (!listIterator2.hasPrevious()) {
                        hd1.w(new yr1(z, 5), h());
                        return true;
                    }
                    int iIntValue2 = ((Number) listIterator2.previous()).intValue();
                    uv7 uv7Var = this.e;
                    if (uv7Var != null) {
                        uv7Var.invoke(Integer.valueOf(iIntValue2));
                    }
                }
            }
        }
        return false;
    }

    public final ArrayList p(int i2) {
        List listG;
        EpisodeEntity episodeEntity = null;
        if (!h().isEmpty() && (listG = g()) != null) {
            r();
            int iC = c();
            if (iC != -1) {
                int size = i2 + 1;
                int size2 = listG.size();
                if (size > size2) {
                    size = size2;
                }
                if (iC != size) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(listG);
                    for (EpisodeEntity episodeEntity2 : h()) {
                        EpisodeEntity episodeEntity3 = (EpisodeEntity) CollectionsKt.R(iC, arrayList);
                        if (episodeEntity3 != null && l(episodeEntity3)) {
                            arrayList.remove(iC);
                        }
                    }
                    if (size > arrayList.size()) {
                        size = arrayList.size();
                    }
                    EpisodeEntity episodeEntity4 = (EpisodeEntity) CollectionsKt.R(size - 1, arrayList);
                    if (episodeEntity4 == null || episodeEntity4.getViewType() != 0) {
                        episodeEntity4 = null;
                    }
                    this.c = episodeEntity4;
                    EpisodeEntity episodeEntity5 = (EpisodeEntity) CollectionsKt.R(size, arrayList);
                    if (episodeEntity5 != null && episodeEntity5.getViewType() == 0) {
                        episodeEntity = episodeEntity5;
                    }
                    this.d = episodeEntity;
                    arrayList.addAll(size, h());
                    this.a.r.setValue(arrayList);
                    return arrayList;
                }
            }
        }
        return null;
    }

    public final void q(VideoInsertCardManager$ResetScene videoInsertCardManager$ResetScene) {
        videoInsertCardManager$ResetScene.getClass();
        h().clear();
        te teVarD = d();
        boolean z = false;
        teVarD.b = 0;
        teVarD.c = -1;
        teVarD.d = null;
        teVarD.e = null;
        if (videoInsertCardManager$ResetScene != VideoInsertCardManager$ResetScene.DATA_REFRESH) {
            e().h();
        }
        c cVarI = i();
        cVarI.getClass();
        if (cVarI.b) {
            cVarI.b(null);
            Collection collectionValues = cVarI.d().values();
            collectionValues.getClass();
            for (zu6 zu6Var : CollectionsKt.q0(collectionValues)) {
                Object obj = zu6Var.a;
                if (obj instanceof NativeAd) {
                    ((NativeAd) obj).destroy();
                } else if (obj instanceof com.cms.ad.sdk.api.nativeAd.NativeAd) {
                    ((com.cms.ad.sdk.api.nativeAd.NativeAd) obj).destroy();
                }
                NativeAdView nativeAdView = zu6Var.c;
                if (nativeAdView != null) {
                    nativeAdView.destroy();
                }
            }
            cVarI.d().clear();
            tv7 tv7Var = cVarI.f2166i;
            if (tv7Var != null) {
                tv7Var.invoke();
            }
            cVarI.f2166i = null;
            cVarI.m = null;
            if (videoInsertCardManager$ResetScene.getReloadAfterReset()) {
                h hVar = cVarI.a;
                AdChapterFreeConfig adChapterFreeConfig = (AdChapterFreeConfig) hVar.I().getValue();
                if (adChapterFreeConfig == null) {
                    adChapterFreeConfig = (AdChapterFreeConfig) hVar.H().getValue();
                }
                if (adChapterFreeConfig != null && (adChapterFreeConfig.getAd_type() == 2 || adChapterFreeConfig.getReplace_ad_type() == 2)) {
                    cVarI.f();
                }
            }
        }
        d dVarJ = j();
        dVarJ.getClass();
        dVarJ.m = false;
        String str = dVarJ.d;
        if (str != null && !str.equals(dVarJ.k())) {
            z = true;
        }
        if (videoInsertCardManager$ResetScene.getClearVideoCardRuntime() || z) {
            dVarJ.c = null;
            dVarJ.d = null;
            dVarJ.e();
        } else {
            videoInsertCardManager$ResetScene.name();
            Iterator it = dVarJ.p().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                u3b u3bVar = (u3b) entry.getValue();
                if (((LinkedHashSet) dVarJ.f.getValue()).contains(str2) || u3bVar.b.getHasInsert() || u3bVar.f != null) {
                    Iterator it2 = u3bVar.a().iterator();
                    while (it2.hasNext()) {
                        ((BaseVideoCardView) it2.next()).d();
                    }
                    u3bVar.a().clear();
                    BaseVideoCardView baseVideoCardView = u3bVar.f;
                    if (baseVideoCardView != null) {
                        baseVideoCardView.d();
                    }
                    u3bVar.f = null;
                    it.remove();
                }
            }
            dVarJ.x(dVarJ.l());
        }
        if (videoInsertCardManager$ResetScene.getReloadAfterReset() && dVarJ.k() != null) {
            dVarJ.j();
        }
        tv7 tv7Var2 = this.g;
        if (tv7Var2 != null) {
            tv7Var2.invoke();
        }
    }

    public final EpisodeEntity r() {
        List listG;
        EpisodeEntity episodeEntity;
        int iC = c();
        int i2 = -1;
        if (iC != -1 && (listG = g()) != null && (episodeEntity = (EpisodeEntity) CollectionsKt.R(iC, listG)) != null) {
            if (!l(episodeEntity)) {
                episodeEntity = null;
            }
            if (episodeEntity != null) {
                Iterator it = h().iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    if (k((EpisodeEntity) it.next(), episodeEntity)) {
                        i2 = i3;
                        break;
                    }
                    i3++;
                }
                if (i2 > 0) {
                    h().add(0, (EpisodeEntity) h().remove(i2));
                }
                return episodeEntity;
            }
        }
        return null;
    }
}
