package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzfw;
import com.google.android.gms.internal.measurement.zzgf;
import com.google.android.gms.internal.measurement.zzkg;
import com.google.android.gms.internal.measurement.zzoh;
import com.mbridge.msdk.MBridgeConstans;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zhc extends ugc {
    public String e;
    public HashSet f;
    public uy g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Long f4741h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Long f4742i;

    @Override // defpackage.ugc
    public final boolean O() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:378:0x0a45  */
    /* JADX WARN: Code duplicated, block: B:63:0x0172  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v71 */
    /* JADX WARN: Type inference failed for: r3v72, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v73 */
    /* JADX WARN: Type inference failed for: r3v91 */
    /* JADX WARN: Type inference failed for: r3v92, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v93 */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.google.android.gms.internal.measurement.zzgf$zzm$zza] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v2, types: [com.google.android.gms.internal.measurement.zzgf$zzd$zza, com.google.android.gms.internal.measurement.zzkg$zza] */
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
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final ArrayList P(String str, List list, List list2, Long l, Long l2, boolean z) throws Throwable {
        int i2;
        boolean z2;
        Object obj;
        ?? r3;
        Cursor cursorQuery;
        Map map;
        ArrayList arrayList;
        ?? arrayList2;
        boolean z3;
        int i3;
        qbc qbcVar;
        qbc qbcVar2;
        uy uyVar;
        Iterator it;
        Map map2;
        List list3;
        boolean z4;
        ?? r4;
        Cursor cursorRawQuery;
        Map map3;
        Map map4;
        Iterator it2;
        ?? r5;
        Cursor cursorQuery2;
        String[] strArr;
        oec oecVar = (oec) this.b;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(list);
        Preconditions.checkNotNull(list2);
        this.e = str;
        this.f = new HashSet();
        int i4 = 0;
        this.g = new uy(0);
        this.f4741h = l;
        this.f4742i = l2;
        Iterator it3 = list.iterator();
        while (true) {
            i2 = 1;
            if (!it3.hasNext()) {
                z2 = false;
                break;
            }
            if ("_s".equals(((zzgf.zzf) it3.next()).zzg())) {
                z2 = true;
                break;
            }
        }
        boolean z5 = zzoh.zza() && oecVar.g.R(this.e, vbc.z0);
        boolean z6 = zzoh.zza() && oecVar.g.R(this.e, vbc.y0);
        if (z2) {
            kac kacVarK = K();
            String str2 = this.e;
            kacVarK.M();
            kacVarK.I();
            Preconditions.checkNotEmpty(str2);
            ContentValues contentValues = new ContentValues();
            contentValues.put("current_session_count", (Integer) 0);
            try {
                SQLiteDatabase sQLiteDatabaseP = kacVarK.P();
                strArr = new String[]{str2};
                sQLiteDatabaseP.update("events", contentValues, "app_id = ?", strArr);
                obj = sQLiteDatabaseP;
            } catch (SQLiteException e) {
                kacVarK.zzj().g.c("Error resetting session-scoped event counts. appId", odc.O(str2), e);
                obj = "Error resetting session-scoped event counts. appId";
            }
        }
        Map map5 = Collections.EMPTY_MAP;
        Object obj2 = obj;
        obj2 = obj;
        if (z6 && z5) {
            kac kacVarK2 = K();
            String str3 = this.e;
            Preconditions.checkNotEmpty(str3);
            uy uyVar2 = new uy(0);
            try {
                try {
                    cursorQuery2 = kacVarK2.P().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str3}, null, null, null);
                    try {
                        if (cursorQuery2.moveToFirst()) {
                            while (true) {
                                try {
                                    zzfw.zzb zzbVar = (zzfw.zzb) ((zzkg) ((zzfw.zzb.zza) ghc.W(zzfw.zzb.zzc(), cursorQuery2.getBlob(i2))).zzaj());
                                    if (zzbVar.zzk()) {
                                        int i5 = cursorQuery2.getInt(i4);
                                        List arrayList3 = (List) uyVar2.get(Integer.valueOf(i5));
                                        if (arrayList3 == null) {
                                            arrayList3 = new ArrayList();
                                            uyVar2.put(Integer.valueOf(i5), arrayList3);
                                        }
                                        arrayList3.add(zzbVar);
                                    }
                                } catch (IOException e2) {
                                    kacVarK2.zzj().g.c("Failed to merge filter. appId", odc.O(str3), e2);
                                }
                                if (!cursorQuery2.moveToNext()) {
                                    break;
                                }
                                i4 = 0;
                                i2 = 1;
                            }
                            cursorQuery2.close();
                            map5 = uyVar2;
                            obj2 = str3;
                        } else {
                            cursorQuery2.close();
                            obj2 = str3;
                        }
                    } catch (SQLiteException e3) {
                        e = e3;
                        pdc pdcVar = kacVarK2.zzj().g;
                        qdc qdcVarO = odc.O(str3);
                        pdcVar.c("Database error querying filters. appId", qdcVarO, e);
                        map5 = Collections.EMPTY_MAP;
                        obj2 = qdcVarO;
                        if (cursorQuery2 != null) {
                            cursorQuery2.close();
                            obj2 = qdcVarO;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    r5 = strArr;
                    if (r5 != 0) {
                        r5.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e4) {
                e = e4;
                cursorQuery2 = null;
            } catch (Throwable th2) {
                th = th2;
                r5 = 0;
                if (r5 != 0) {
                    r5.close();
                }
                throw th;
            }
        }
        Map map6 = map5;
        kac kacVarK3 = K();
        String str4 = this.e;
        kacVarK3.M();
        kacVarK3.I();
        Preconditions.checkNotEmpty(str4);
        try {
            try {
                cursorQuery = kacVarK3.P().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str4}, null, null, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        int i6 = 0;
                        uy uyVar3 = new uy(0);
                        while (true) {
                            int i7 = cursorQuery.getInt(i6);
                            try {
                                uyVar3.put(Integer.valueOf(i7), (zzgf.zzm) ((zzkg) ((zzgf.zzm.zza) ghc.W(zzgf.zzm.zze(), cursorQuery.getBlob(1))).zzaj()));
                            } catch (IOException e5) {
                                kacVarK3.zzj().g.d("Failed to merge filter results. appId, audienceId, error", odc.O(str4), Integer.valueOf(i7), e5);
                            }
                            try {
                                if (!cursorQuery.moveToNext()) {
                                    break;
                                }
                                z2 = z2;
                                kacVarK3 = kacVarK3;
                                i6 = 0;
                            } catch (SQLiteException e6) {
                                e = e6;
                                kacVarK3.zzj().g.c("Database error querying filter results. appId", odc.O(str4), e);
                                Map map7 = Collections.EMPTY_MAP;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                map = map7;
                            }
                        }
                        cursorQuery.close();
                        map = uyVar3;
                    } else {
                        Map map8 = Collections.EMPTY_MAP;
                        cursorQuery.close();
                        map = map8;
                        z2 = z2;
                    }
                } catch (SQLiteException e7) {
                    e = e7;
                    z2 = z2;
                    kacVarK3 = kacVarK3;
                }
            } catch (Throwable th3) {
                th = th3;
                r3 = obj2;
                if (r3 != 0) {
                    r3.close();
                }
                throw th;
            }
        } catch (SQLiteException e8) {
            e = e8;
            z2 = z2;
            kacVarK3 = kacVarK3;
            cursorQuery = null;
        } catch (Throwable th4) {
            th = th4;
            r3 = 0;
            if (r3 != 0) {
                r3.close();
            }
            throw th;
        }
        if (!map.isEmpty()) {
            HashSet<Integer> hashSet = new HashSet(map.keySet());
            if (z2) {
                String str5 = this.e;
                kac kacVarK4 = K();
                String str6 = this.e;
                kacVarK4.M();
                kacVarK4.I();
                Preconditions.checkNotEmpty(str6);
                uy uyVar4 = new uy(0);
                try {
                    try {
                        cursorRawQuery = kacVarK4.P().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str6, str6});
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                                do {
                                    int i8 = cursorRawQuery.getInt(0);
                                    List arrayList4 = (List) uyVar4.get(Integer.valueOf(i8));
                                    if (arrayList4 == null) {
                                        arrayList4 = new ArrayList();
                                        uyVar4.put(Integer.valueOf(i8), arrayList4);
                                    }
                                    arrayList4.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                } while (cursorRawQuery.moveToNext());
                                cursorRawQuery.close();
                                map3 = uyVar4;
                            } else {
                                Map map9 = Collections.EMPTY_MAP;
                                cursorRawQuery.close();
                                map3 = map9;
                            }
                        } catch (SQLiteException e9) {
                            e = e9;
                            kacVarK4.zzj().g.c("Database error querying scoped filters. appId", odc.O(str6), e);
                            Map map10 = Collections.EMPTY_MAP;
                            map3 = map10;
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                                map3 = map10;
                            }
                        }
                    } catch (SQLiteException e10) {
                        e = e10;
                        cursorRawQuery = null;
                    } catch (Throwable th5) {
                        th = th5;
                        r4 = 0;
                        if (r4 != 0) {
                            r4.close();
                        }
                        throw th;
                    }
                    Preconditions.checkNotEmpty(str5);
                    Preconditions.checkNotNull(map);
                    uy uyVar5 = new uy(0);
                    if (!map.isEmpty()) {
                        Iterator it4 = map.keySet().iterator();
                        while (it4.hasNext()) {
                            Integer num = (Integer) it4.next();
                            num.getClass();
                            zzgf.zzm zzmVar = (zzgf.zzm) map.get(num);
                            List list4 = (List) map3.get(num);
                            if (list4 == null || list4.isEmpty()) {
                                map4 = map3;
                                it2 = it4;
                                uyVar5.put(num, zzmVar);
                                map3 = map4;
                                it4 = it2;
                            } else {
                                Map map11 = map3;
                                List listD0 = J().d0(zzmVar.zzi(), list4);
                                if (listD0.isEmpty()) {
                                    map3 = map11;
                                } else {
                                    zzgf.zzm.zza zzaVarZzb = zzmVar.zzch().zzb().zzb(listD0);
                                    zzaVarZzb.zzd().zzd(J().d0(zzmVar.zzk(), list4));
                                    ArrayList arrayList5 = new ArrayList();
                                    Iterator<zzgf.zze> it5 = zzmVar.zzh().iterator();
                                    while (it5.hasNext()) {
                                        Iterator it6 = it4;
                                        zzgf.zze next = it5.next();
                                        Iterator<zzgf.zze> it7 = it5;
                                        if (!list4.contains(Integer.valueOf(next.zza()))) {
                                            arrayList5.add(next);
                                        }
                                        it4 = it6;
                                        it5 = it7;
                                    }
                                    it2 = it4;
                                    zzaVarZzb.zza().zza(arrayList5);
                                    ArrayList arrayList6 = new ArrayList();
                                    for (zzgf.zzn zznVar : zzmVar.zzj()) {
                                        if (!list4.contains(Integer.valueOf(zznVar.zzb()))) {
                                            arrayList6.add(zznVar);
                                        }
                                    }
                                    zzaVarZzb.zzc().zzc(arrayList6);
                                    uyVar5.put(num, (zzgf.zzm) ((zzkg) zzaVarZzb.zzaj()));
                                    map4 = map11;
                                    map3 = map4;
                                    it4 = it2;
                                }
                            }
                        }
                    }
                    map2 = uyVar5;
                } catch (Throwable th6) {
                    th = th6;
                    r4 = hashSet;
                }
            } else {
                map2 = map;
            }
            for (Integer num2 : hashSet) {
                num2.getClass();
                zzgf.zzm zzmVar2 = (zzgf.zzm) map2.get(num2);
                BitSet bitSet = new BitSet();
                BitSet bitSet2 = new BitSet();
                uy uyVar6 = new uy(0);
                if (zzmVar2 != null && zzmVar2.zza() != 0) {
                    for (zzgf.zze zzeVar : zzmVar2.zzh()) {
                        if (zzeVar.zzf()) {
                            uyVar6.put(Integer.valueOf(zzeVar.zza()), zzeVar.zze() ? Long.valueOf(zzeVar.zzb()) : null);
                        } else {
                            zzmVar2 = zzmVar2;
                        }
                        zzmVar2 = zzmVar2;
                        map2 = map2;
                    }
                }
                Map map12 = map2;
                zzgf.zzm zzmVar3 = zzmVar2;
                uy uyVar7 = new uy(0);
                if (zzmVar3 != null && zzmVar3.zzc() != 0) {
                    Iterator<zzgf.zzn> it8 = zzmVar3.zzj().iterator();
                    while (it8.hasNext()) {
                        zzgf.zzn next2 = it8.next();
                        if (next2.zzf() && next2.zza() > 0) {
                            uyVar7.put(Integer.valueOf(next2.zzb()), Long.valueOf(next2.zza(next2.zza() - 1)));
                        }
                        it8 = it8;
                        z5 = z5;
                    }
                }
                boolean z7 = z5;
                if (zzmVar3 != null) {
                    int i9 = 0;
                    while (i9 < (zzmVar3.zzd() << 6)) {
                        if (ghc.p0(i9, zzmVar3.zzk())) {
                            z4 = z6;
                            zzj().o.c("Filter already evaluated. audience ID, filter ID", num2, Integer.valueOf(i9));
                            bitSet2.set(i9);
                            if (ghc.p0(i9, zzmVar3.zzi())) {
                                bitSet.set(i9);
                            }
                            i9++;
                            z6 = z4;
                        } else {
                            z4 = z6;
                        }
                        uyVar6.remove(Integer.valueOf(i9));
                        i9++;
                        z6 = z4;
                    }
                }
                boolean z8 = z6;
                zzgf.zzm zzmVar4 = (zzgf.zzm) map.get(num2);
                if (z8 && z7 && (list3 = (List) map6.get(num2)) != null && this.f4742i != null && this.f4741h != null) {
                    Iterator it9 = list3.iterator();
                    while (it9.hasNext()) {
                        zzfw.zzb zzbVar2 = (zzfw.zzb) it9.next();
                        int iZzb = zzbVar2.zzb();
                        Iterator it10 = it9;
                        long jLongValue = this.f4742i.longValue() / 1000;
                        if (zzbVar2.zzi()) {
                            jLongValue = this.f4741h.longValue() / 1000;
                        }
                        if (uyVar6.containsKey(Integer.valueOf(iZzb))) {
                            uyVar6.put(Integer.valueOf(iZzb), Long.valueOf(jLongValue));
                        }
                        if (uyVar7.containsKey(Integer.valueOf(iZzb))) {
                            uyVar7.put(Integer.valueOf(iZzb), Long.valueOf(jLongValue));
                        }
                        it9 = it10;
                    }
                }
                this.g.put(num2, new cic(this, this.e, zzmVar4, bitSet, bitSet2, uyVar6, uyVar7));
                z6 = z8;
                map2 = map12;
                z5 = z7;
            }
        }
        String str7 = "Skipping failed audience ID";
        if (!list.isEmpty()) {
            bic bicVar = new bic(this);
            uy uyVar8 = new uy(0);
            Iterator it11 = list.iterator();
            while (it11.hasNext()) {
                zzgf.zzf zzfVar = (zzgf.zzf) it11.next();
                zzgf.zzf zzfVarA = bicVar.a(zzfVar, this.e);
                if (zzfVarA != null) {
                    kac kacVarK5 = K();
                    String str8 = this.e;
                    String strZzg = zzfVarA.zzg();
                    qbc qbcVarG0 = kacVarK5.G0("events", str8, zzfVar.zzg());
                    if (qbcVarG0 == null) {
                        kacVarK5.zzj().j.c("Event aggregate wasn't created during raw event logging. appId, event", odc.O(str8), ((oec) kacVarK5.b).m.c(strZzg));
                        qbcVar = new qbc(str8, zzfVar.zzg(), 1L, 1L, 1L, zzfVar.zzd(), 0L, null, null, null, null);
                    } else {
                        qbcVar = new qbc(qbcVarG0.a, qbcVarG0.b, qbcVarG0.c + 1, qbcVarG0.d + 1, qbcVarG0.e + 1, qbcVarG0.f, qbcVarG0.g, qbcVarG0.f3950h, qbcVarG0.f3951i, qbcVarG0.j, qbcVarG0.k);
                    }
                    K().l0("events", qbcVar);
                    if (!z) {
                        String strZzg2 = zzfVarA.zzg();
                        Map mapJ0 = (Map) uyVar8.get(strZzg2);
                        if (mapJ0 == null) {
                            mapJ0 = K().J0(this.e, strZzg2);
                            uyVar8.put(strZzg2, mapJ0);
                        }
                        Iterator it12 = mapJ0.keySet().iterator();
                        while (it12.hasNext()) {
                            Integer num3 = (Integer) it12.next();
                            int iIntValue = num3.intValue();
                            if (this.f.contains(num3)) {
                                zzj().o.b("Skipping failed audience ID", num3);
                            } else {
                                Iterator it13 = ((List) mapJ0.get(num3)).iterator();
                                boolean zG = true;
                                while (true) {
                                    if (!it13.hasNext()) {
                                        qbcVar2 = qbcVar;
                                        uyVar = uyVar8;
                                        it = it12;
                                        break;
                                    }
                                    zzfw.zzb zzbVar3 = (zzfw.zzb) it13.next();
                                    z9c z9cVar = new z9c(this, this.e, iIntValue, zzbVar3);
                                    Long l3 = this.f4741h;
                                    uyVar = uyVar8;
                                    Long l4 = this.f4742i;
                                    int iZzb2 = zzbVar3.zzb();
                                    cic cicVar = (cic) this.g.get(num3);
                                    it = it12;
                                    qbcVar2 = qbcVar;
                                    zG = z9cVar.g(l3, l4, zzfVarA, qbcVar.c, qbcVar2, cicVar == null ? false : cicVar.d.get(iZzb2));
                                    if (!zG) {
                                        this.f.add(num3);
                                        break;
                                    }
                                    Q(num3).a(z9cVar);
                                    qbcVar = qbcVar2;
                                    uyVar8 = uyVar;
                                    it12 = it;
                                }
                                if (!zG) {
                                    this.f.add(num3);
                                }
                                qbcVar = qbcVar2;
                                uyVar8 = uyVar;
                                it12 = it;
                            }
                        }
                    }
                    it11 = it11;
                    bicVar = bicVar;
                }
            }
        }
        if (z) {
            return new ArrayList();
        }
        if (!list2.isEmpty()) {
            uy uyVar9 = new uy(0);
            Iterator it14 = list2.iterator();
            while (it14.hasNext()) {
                zzgf.zzp zzpVar = (zzgf.zzp) it14.next();
                String strZzg3 = zzpVar.zzg();
                Map mapK0 = (Map) uyVar9.get(strZzg3);
                if (mapK0 == null) {
                    mapK0 = K().K0(this.e, strZzg3);
                    uyVar9.put(strZzg3, mapK0);
                }
                Iterator it15 = mapK0.keySet().iterator();
                while (it15.hasNext()) {
                    Integer num4 = (Integer) it15.next();
                    int iIntValue2 = num4.intValue();
                    if (this.f.contains(num4)) {
                        zzj().o.b(str7, num4);
                        break;
                    }
                    Iterator it16 = ((List) mapK0.get(num4)).iterator();
                    boolean zG2 = true;
                    while (true) {
                        if (!it16.hasNext()) {
                            uyVar9 = uyVar9;
                            str7 = str7;
                            it14 = it14;
                            it15 = it15;
                            break;
                        }
                        zzfw.zze zzeVar2 = (zzfw.zze) it16.next();
                        if (zzj().Q(2)) {
                            zzj().o.d("Evaluating filter. audience, filter, property", num4, zzeVar2.zzi() ? Integer.valueOf(zzeVar2.zza()) : null, oecVar.m.g(zzeVar2.zze()));
                            pdc pdcVar2 = zzj().o;
                            ghc ghcVarJ = J();
                            StringBuilder sbN = js1.n("\nproperty_filter {\n");
                            if (zzeVar2.zzi()) {
                                i3 = 0;
                                ghc.m0(sbN, 0, "filter_id", Integer.valueOf(zzeVar2.zza()));
                            } else {
                                i3 = 0;
                            }
                            ghc.m0(sbN, i3, "property_name", ((oec) ghcVarJ.b).m.g(zzeVar2.zze()));
                            String strA0 = ghc.a0(zzeVar2.zzf(), zzeVar2.zzg(), zzeVar2.zzh());
                            if (strA0.isEmpty()) {
                                z3 = false;
                            } else {
                                z3 = false;
                                ghc.m0(sbN, 0, "filter_type", strA0);
                            }
                            ghcVarJ.k0(sbN, 1, zzeVar2.zzb());
                            sbN.append("}\n");
                            pdcVar2.b("Filter definition", sbN.toString());
                        } else {
                            it14 = it14;
                            it15 = it15;
                            z3 = false;
                        }
                        if (!zzeVar2.zzi() || zzeVar2.zza() > 256) {
                            zzj().j.c("Invalid property filter ID. appId, id", odc.O(this.e), String.valueOf(zzeVar2.zzi() ? Integer.valueOf(zzeVar2.zza()) : null));
                            zG2 = z3;
                            break;
                        }
                        bac bacVar = new bac(this, this.e, iIntValue2, zzeVar2);
                        Long l5 = this.f4741h;
                        Long l6 = this.f4742i;
                        int iZza = zzeVar2.zza();
                        cic cicVar2 = (cic) this.g.get(num4);
                        zG2 = bacVar.g(l5, l6, zzpVar, cicVar2 == null ? z3 : cicVar2.d.get(iZza));
                        if (!zG2) {
                            this.f.add(num4);
                            break;
                        }
                        Q(num4).a(bacVar);
                        uyVar9 = uyVar9;
                        it14 = it14;
                        str7 = str7;
                        it15 = it15;
                    }
                    if (!zG2) {
                        this.f.add(num4);
                    }
                    uyVar9 = uyVar9;
                    it14 = it14;
                    str7 = str7;
                    it15 = it15;
                }
            }
        }
        ArrayList arrayList7 = new ArrayList();
        qy<Integer> qyVar = (qy) this.g.keySet();
        qyVar.removeAll(this.f);
        for (Integer num5 : qyVar) {
            int iIntValue3 = num5.intValue();
            cic cicVar3 = (cic) this.g.get(num5);
            Preconditions.checkNotNull(cicVar3);
            uy uyVar10 = cicVar3.g;
            uy uyVar11 = cicVar3.f;
            ?? Zzb = zzgf.zzd.zzb();
            Zzb.zza(iIntValue3);
            Zzb.zza(cicVar3.b);
            zzgf.zzm zzmVar5 = cicVar3.c;
            if (zzmVar5 != null) {
                Zzb.zza(zzmVar5);
            }
            ?? Zzd = zzgf.zzm.zze().zzb(ghc.b0(cicVar3.d)).zzd(ghc.b0(cicVar3.e));
            if (uyVar11 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(uyVar11.c);
                for (Integer num6 : (qy) uyVar11.keySet()) {
                    int iIntValue4 = num6.intValue();
                    Long l7 = (Long) uyVar11.get(num6);
                    if (l7 != null) {
                        arrayList.add((zzgf.zze) ((zzkg) zzgf.zze.zzc().zza(iIntValue4).zza(l7.longValue()).zzaj()));
                    }
                }
            }
            if (arrayList != null) {
                Zzd.zza(arrayList);
            }
            if (uyVar10 != null) {
                arrayList2 = new ArrayList(uyVar10.c);
                Iterator it17 = ((qy) uyVar10.keySet()).iterator();
                while (true) {
                    bx4 bx4Var = (bx4) it17;
                    if (!bx4Var.hasNext()) {
                        break;
                    }
                    Integer num7 = (Integer) bx4Var.next();
                    zzgf.zzn.zza zzaVarZza = zzgf.zzn.zzc().zza(num7.intValue());
                    List list5 = (List) uyVar10.get(num7);
                    if (list5 != null) {
                        Collections.sort(list5);
                        zzaVarZza.zza(list5);
                    }
                    arrayList2.add((zzgf.zzn) ((zzkg) zzaVarZza.zzaj()));
                }
            } else {
                arrayList2 = Collections.EMPTY_LIST;
            }
            Zzd.zzc(arrayList2);
            Zzb.zza(Zzd);
            zzgf.zzd zzdVar = (zzgf.zzd) ((zzkg) Zzb.zzaj());
            arrayList7.add(zzdVar);
            kac kacVarK6 = K();
            String str9 = this.e;
            zzgf.zzm zzmVarZzd = zzdVar.zzd();
            kacVarK6.M();
            kacVarK6.I();
            Preconditions.checkNotEmpty(str9);
            Preconditions.checkNotNull(zzmVarZzd);
            byte[] bArrZzce = zzmVarZzd.zzce();
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put(MBridgeConstans.APP_ID, str9);
            contentValues2.put("audience_id", num5);
            contentValues2.put("current_results", bArrZzce);
            try {
                try {
                    if (kacVarK6.P().insertWithOnConflict("audience_filter_values", null, contentValues2, 5) == -1) {
                        kacVarK6.zzj().g.b("Failed to insert filter results (got -1). appId", odc.O(str9));
                    }
                } catch (SQLiteException e11) {
                    e = e11;
                    kacVarK6.zzj().g.c("Error storing filter results. appId", odc.O(str9), e);
                }
            } catch (SQLiteException e12) {
                e = e12;
            }
        }
        return arrayList7;
    }

    public final cic Q(Integer num) {
        if (this.g.containsKey(num)) {
            return (cic) this.g.get(num);
        }
        cic cicVar = new cic(this, this.e);
        this.g.put(num, cicVar);
        return cicVar;
    }
}
