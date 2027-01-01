package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzb;
import com.google.android.gms.internal.measurement.zzc;
import com.google.android.gms.internal.measurement.zzfw;
import com.google.android.gms.internal.measurement.zzgc;
import com.google.android.gms.internal.measurement.zzgr;
import com.google.android.gms.internal.measurement.zzkg;
import com.google.android.gms.internal.measurement.zzkp;
import com.google.android.gms.measurement.internal.b;
import com.google.android.gms.measurement.internal.zzjj$zza;
import com.google.android.gms.measurement.internal.zzjm;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class cec extends ugc implements gac {
    public final uy e;
    public final uy f;
    public final uy g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final uy f430h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final uy f431i;
    public final uy j;
    public final pn8 k;
    public final g5c l;
    public final uy m;
    public final uy n;
    public final uy o;

    public cec(b bVar) {
        super(bVar);
        this.e = new uy(0);
        this.f = new uy(0);
        this.g = new uy(0);
        this.f430h = new uy(0);
        this.f431i = new uy(0);
        this.m = new uy(0);
        this.n = new uy(0);
        this.o = new uy(0);
        this.j = new uy(0);
        this.k = new pn8(this);
        g5c g5cVar = new g5c();
        g5cVar.a = this;
        this.l = g5cVar;
    }

    public static uy Q(zzgc.zzd zzdVar) {
        uy uyVar = new uy(0);
        if (zzdVar != null) {
            for (zzgc.zzh zzhVar : zzdVar.zzn()) {
                uyVar.put(zzhVar.zzb(), zzhVar.zzc());
            }
        }
        return uyVar;
    }

    public static zzjj$zza S(zzgc.zza.zze zzeVar) {
        int i2 = eec.b[zzeVar.ordinal()];
        if (i2 == 1) {
            return zzjj$zza.AD_STORAGE;
        }
        if (i2 == 2) {
            return zzjj$zza.ANALYTICS_STORAGE;
        }
        if (i2 == 3) {
            return zzjj$zza.AD_USER_DATA;
        }
        if (i2 != 4) {
            return null;
        }
        return zzjj$zza.AD_PERSONALIZATION;
    }

    @Override // defpackage.ugc
    public final boolean O() {
        return false;
    }

    public final long P(String str) {
        String strF = f(str, "measurement.account.time_zone_offset_minutes");
        if (TextUtils.isEmpty(strF)) {
            return 0L;
        }
        try {
            return Long.parseLong(strF);
        } catch (NumberFormatException e) {
            zzj().j.c("Unable to parse timezone offset. appId", odc.O(str), e);
            return 0L;
        }
    }

    public final zzgc.zzd R(String str, byte[] bArr) {
        if (bArr == null) {
            return zzgc.zzd.zzg();
        }
        try {
            zzgc.zzd zzdVar = (zzgc.zzd) ((zzkg) ((zzgc.zzd.zza) ghc.W(zzgc.zzd.zze(), bArr)).zzaj());
            zzj().o.c("Parsed config. version, gmp_app_id", zzdVar.zzr() ? Long.valueOf(zzdVar.zzc()) : null, zzdVar.zzp() ? zzdVar.zzi() : null);
            return zzdVar;
        } catch (zzkp e) {
            zzj().j.c("Unable to merge remote config. appId", odc.O(str), e);
            return zzgc.zzd.zzg();
        } catch (RuntimeException e2) {
            zzj().j.c("Unable to merge remote config. appId", odc.O(str), e2);
            return zzgc.zzd.zzg();
        }
    }

    public final zzjm T(String str, zzjj$zza zzjj_zza) {
        I();
        g0(str);
        zzgc.zza zzaVarY = Y(str);
        if (zzaVarY == null) {
            return zzjm.UNINITIALIZED;
        }
        for (zzgc.zza.zzb zzbVar : zzaVarY.zzf()) {
            if (S(zzbVar.zzc()) == zzjj_zza) {
                int i2 = eec.c[zzbVar.zzb().ordinal()];
                if (i2 != 1) {
                    return i2 != 2 ? zzjm.UNINITIALIZED : zzjm.GRANTED;
                }
                return zzjm.DENIED;
            }
        }
        return zzjm.UNINITIALIZED;
    }

    public final void U(String str, zzgc.zzd.zza zzaVar) {
        HashSet hashSet = new HashSet();
        uy uyVar = new uy(0);
        uy uyVar2 = new uy(0);
        uy uyVar3 = new uy(0);
        if (zzaVar != null) {
            Iterator<zzgc.zzb> it = zzaVar.zze().iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().zzb());
            }
            for (int i2 = 0; i2 < zzaVar.zza(); i2++) {
                zzgc.zzc.zza zzaVarZzch = zzaVar.zza(i2).zzch();
                if (zzaVarZzch.zzb().isEmpty()) {
                    zzj().j.a("EventConfig contained null event name");
                } else {
                    String strZzb = zzaVarZzch.zzb();
                    String strE0 = qhc.e0(zzaVarZzch.zzb(), c94.m, c94.o);
                    if (!TextUtils.isEmpty(strE0)) {
                        zzaVarZzch = zzaVarZzch.zza(strE0);
                        zzaVar.zza(i2, zzaVarZzch);
                    }
                    if (zzaVarZzch.zze() && zzaVarZzch.zzc()) {
                        uyVar.put(strZzb, Boolean.TRUE);
                    }
                    if (zzaVarZzch.zzf() && zzaVarZzch.zzd()) {
                        uyVar2.put(zzaVarZzch.zzb(), Boolean.TRUE);
                    }
                    if (zzaVarZzch.zzg()) {
                        if (zzaVarZzch.zza() < 2 || zzaVarZzch.zza() > 65535) {
                            zzj().j.c("Invalid sampling rate. Event name, sample rate", zzaVarZzch.zzb(), Integer.valueOf(zzaVarZzch.zza()));
                        } else {
                            uyVar3.put(zzaVarZzch.zzb(), Integer.valueOf(zzaVarZzch.zza()));
                        }
                    }
                }
            }
        }
        this.f.put(str, hashSet);
        this.g.put(str, uyVar);
        this.f430h.put(str, uyVar2);
        this.j.put(str, uyVar3);
    }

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
    public final void V(String str, zzgc.zzd zzdVar) {
        int iZza = zzdVar.zza();
        pn8 pn8Var = this.k;
        if (iZza == 0) {
            pn8Var.remove(str);
            return;
        }
        zzj().o.b("EES programs found", Integer.valueOf(zzdVar.zza()));
        int i2 = 0;
        zzgr.zzc zzcVar = zzdVar.zzm().get(0);
        try {
            zzb zzbVar = new zzb();
            dec decVar = new dec(1);
            decVar.b = this;
            decVar.c = str;
            zzbVar.zza("internal.remoteConfig", decVar);
            dec decVar2 = new dec(i2);
            decVar2.b = this;
            decVar2.c = str;
            zzbVar.zza("internal.appMetadata", decVar2);
            wv2 wv2Var = new wv2();
            wv2Var.b = this;
            zzbVar.zza("internal.logger", wv2Var);
            zzbVar.zza(zzcVar);
            pn8Var.put(str, zzbVar);
            zzj().o.c("EES program loaded for appId, activities", str, Integer.valueOf(zzcVar.zza().zza()));
            Iterator<zzgr.zzb> it = zzcVar.zza().zzd().iterator();
            while (it.hasNext()) {
                zzj().o.b("EES program activity", it.next().zzb());
            }
        } catch (zzc unused) {
            zzj().g.b("Failed to load EES program. appId", str);
        }
    }

    public final boolean W(String str, String str2, String str3, byte[] bArr) {
        byte[] bArrZzce;
        boolean z;
        boolean z2;
        M();
        I();
        Preconditions.checkNotEmpty(str);
        zzgc.zzd.zza zzaVarZzch = R(str, bArr).zzch();
        int i2 = 0;
        if (zzaVarZzch == null) {
            return false;
        }
        U(str, zzaVarZzch);
        V(str, (zzgc.zzd) ((zzkg) zzaVarZzch.zzaj()));
        zzgc.zzd zzdVar = (zzgc.zzd) ((zzkg) zzaVarZzch.zzaj());
        uy uyVar = this.f431i;
        uyVar.put(str, zzdVar);
        this.m.put(str, zzaVarZzch.zzc());
        this.n.put(str, str2);
        this.o.put(str, str3);
        this.e.put(str, Q((zzgc.zzd) ((zzkg) zzaVarZzch.zzaj())));
        kac kacVarK = K();
        ArrayList arrayList = new ArrayList(zzaVarZzch.zzd());
        Preconditions.checkNotNull(arrayList);
        int i3 = 0;
        while (i3 < arrayList.size()) {
            zzfw.zza.C0164zza c0164zzaZzch = ((zzfw.zza) arrayList.get(i3)).zzch();
            if (c0164zzaZzch.zza() != 0) {
                while (i2 < c0164zzaZzch.zza()) {
                    zzfw.zzb.zza zzaVarZzch2 = c0164zzaZzch.zza(i2).zzch();
                    zzfw.zzb.zza zzaVar = (zzfw.zzb.zza) ((zzkg.zza) zzaVarZzch2.clone());
                    zzgc.zzd.zza zzaVar2 = zzaVarZzch;
                    uy uyVar2 = uyVar;
                    String strE0 = qhc.e0(zzaVarZzch2.zzb(), c94.m, c94.o);
                    if (strE0 != null) {
                        zzaVar.zza(strE0);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    int i4 = 0;
                    while (i4 < zzaVarZzch2.zza()) {
                        zzfw.zzc zzcVarZza = zzaVarZzch2.zza(i4);
                        zzfw.zzb.zza zzaVar3 = zzaVarZzch2;
                        boolean z3 = z2;
                        String strE1 = qhc.e0(zzcVarZza.zze(), w34.f4450i, w34.j);
                        if (strE1 != null) {
                            zzaVar.zza(i4, (zzfw.zzc) ((zzkg) zzcVarZza.zzch().zza(strE1).zzaj()));
                            z2 = true;
                        } else {
                            z2 = z3;
                        }
                        i4++;
                        zzaVarZzch2 = zzaVar3;
                    }
                    if (z2) {
                        zzfw.zza.C0164zza c0164zzaZza = c0164zzaZzch.zza(i2, zzaVar);
                        arrayList.set(i3, (zzfw.zza) ((zzkg) c0164zzaZza.zzaj()));
                        c0164zzaZzch = c0164zzaZza;
                    }
                    i2++;
                    zzaVarZzch = zzaVar2;
                    uyVar = uyVar2;
                }
            }
            zzgc.zzd.zza zzaVar4 = zzaVarZzch;
            uy uyVar3 = uyVar;
            if (c0164zzaZzch.zzb() != 0) {
                for (int i5 = 0; i5 < c0164zzaZzch.zzb(); i5++) {
                    zzfw.zze zzeVarZzb = c0164zzaZzch.zzb(i5);
                    String strE2 = qhc.e0(zzeVarZzb.zze(), ki1.k, ki1.l);
                    if (strE2 != null) {
                        zzfw.zza.C0164zza c0164zzaZza2 = c0164zzaZzch.zza(i5, zzeVarZzb.zzch().zza(strE2));
                        arrayList.set(i3, (zzfw.zza) ((zzkg) c0164zzaZza2.zzaj()));
                        c0164zzaZzch = c0164zzaZza2;
                    }
                }
            }
            i3++;
            zzaVarZzch = zzaVar4;
            uyVar = uyVar3;
            i2 = 0;
        }
        zzgc.zzd.zza zzaVar5 = zzaVarZzch;
        uy uyVar4 = uyVar;
        kacVarK.M();
        kacVarK.I();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(arrayList);
        SQLiteDatabase sQLiteDatabaseP = kacVarK.P();
        sQLiteDatabaseP.beginTransaction();
        try {
            kacVarK.M();
            kacVarK.I();
            Preconditions.checkNotEmpty(str);
            SQLiteDatabase sQLiteDatabaseP2 = kacVarK.P();
            sQLiteDatabaseP2.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseP2.delete("event_filters", "app_id=?", new String[]{str});
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                zzfw.zza zzaVar6 = (zzfw.zza) obj;
                kacVarK.M();
                kacVarK.I();
                Preconditions.checkNotEmpty(str);
                Preconditions.checkNotNull(zzaVar6);
                if (zzaVar6.zzg()) {
                    int iZza = zzaVar6.zza();
                    Iterator<zzfw.zzb> it = zzaVar6.zze().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!it.next().zzl()) {
                                kacVarK.zzj().j.c("Event filter with no ID. Audience definition ignored. appId, audienceId", odc.O(str), Integer.valueOf(iZza));
                                break;
                            }
                        } else {
                            Iterator<zzfw.zze> it2 = zzaVar6.zzf().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    Iterator<zzfw.zzb> it3 = zzaVar6.zze().iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            z = true;
                                            break;
                                        }
                                        if (!kacVarK.r0(str, iZza, it3.next())) {
                                            z = false;
                                            break;
                                        }
                                    }
                                    if (z) {
                                        Iterator<zzfw.zze> it4 = zzaVar6.zzf().iterator();
                                        while (it4.hasNext()) {
                                            if (!kacVarK.s0(str, iZza, it4.next())) {
                                                z = false;
                                                break;
                                            }
                                        }
                                    }
                                    if (!z) {
                                        kacVarK.M();
                                        kacVarK.I();
                                        Preconditions.checkNotEmpty(str);
                                        SQLiteDatabase sQLiteDatabaseP3 = kacVarK.P();
                                        sQLiteDatabaseP3.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iZza)});
                                        sQLiteDatabaseP3.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iZza)});
                                        break;
                                    }
                                    break;
                                }
                                if (!it2.next().zzi()) {
                                    kacVarK.zzj().j.c("Property filter with no ID. Audience definition ignored. appId, audienceId", odc.O(str), Integer.valueOf(iZza));
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    kacVarK.zzj().j.b("Audience with no ID. appId", odc.O(str));
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size2 = arrayList.size();
            int i7 = 0;
            while (i7 < size2) {
                Object obj2 = arrayList.get(i7);
                i7++;
                zzfw.zza zzaVar7 = (zzfw.zza) obj2;
                arrayList2.add(zzaVar7.zzg() ? Integer.valueOf(zzaVar7.zza()) : null);
            }
            kacVarK.C0(str, arrayList2);
            sQLiteDatabaseP.setTransactionSuccessful();
            sQLiteDatabaseP.endTransaction();
            try {
                zzaVar5.zzb();
                bArrZzce = ((zzgc.zzd) ((zzkg) zzaVar5.zzaj())).zzce();
            } catch (RuntimeException e) {
                zzj().j.c("Unable to serialize reduced-size config. Storing full config instead. appId", odc.O(str), e);
                bArrZzce = bArr;
            }
            kac kacVarK2 = K();
            Preconditions.checkNotEmpty(str);
            kacVarK2.I();
            kacVarK2.M();
            ContentValues contentValues = new ContentValues();
            contentValues.put("remote_config", bArrZzce);
            contentValues.put("config_last_modified_time", str2);
            contentValues.put("e_tag", str3);
            try {
                if (kacVarK2.P().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                    kacVarK2.zzj().g.b("Failed to update remote config (got 0). appId", odc.O(str));
                }
            } catch (SQLiteException e2) {
                kacVarK2.zzj().g.c("Error storing remote config. appId", odc.O(str), e2);
            }
            uyVar4.put(str, (zzgc.zzd) ((zzkg) zzaVar5.zzaj()));
            return true;
        } catch (Throwable th) {
            sQLiteDatabaseP.endTransaction();
            throw th;
        }
    }

    public final int X(String str, String str2) {
        Integer num;
        I();
        g0(str);
        Map map = (Map) this.j.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    public final zzgc.zza Y(String str) {
        I();
        g0(str);
        zzgc.zzd zzdVarZ = Z(str);
        if (zzdVarZ == null || !zzdVarZ.zzo()) {
            return null;
        }
        return zzdVarZ.zzd();
    }

    public final zzgc.zzd Z(String str) {
        M();
        I();
        Preconditions.checkNotEmpty(str);
        g0(str);
        return (zzgc.zzd) this.f431i.get(str);
    }

    public final boolean a0(String str, zzjj$zza zzjj_zza) {
        I();
        g0(str);
        zzgc.zza zzaVarY = Y(str);
        if (zzaVarY == null) {
            return false;
        }
        for (zzgc.zza.zzb zzbVar : zzaVarY.zzd()) {
            if (zzjj_zza == S(zzbVar.zzc())) {
                return zzbVar.zzb() == zzgc.zza.zzd.GRANTED;
            }
        }
        return false;
    }

    public final boolean b0(String str, String str2) {
        Boolean bool;
        I();
        g0(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.f430h.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean c0(String str, String str2) {
        Boolean bool;
        I();
        g0(str);
        if ("1".equals(f(str, "measurement.upload.blacklist_internal")) && hhc.M0(str2)) {
            return true;
        }
        if ("1".equals(f(str, "measurement.upload.blacklist_public")) && hhc.O0(str2)) {
            return true;
        }
        Map map = (Map) this.g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final String d0(String str) {
        I();
        g0(str);
        return (String) this.m.get(str);
    }

    public final boolean e0(String str) {
        I();
        g0(str);
        uy uyVar = this.f;
        return uyVar.get(str) != null && ((Set) uyVar.get(str)).contains("app_instance_id");
    }

    @Override // defpackage.gac
    public final String f(String str, String str2) {
        I();
        g0(str);
        Map map = (Map) this.e.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    public final boolean f0(String str) {
        I();
        g0(str);
        uy uyVar = this.f;
        if (uyVar.get(str) != null) {
            return ((Set) uyVar.get(str)).contains("os_version") || ((Set) uyVar.get(str)).contains("device_info");
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:37:0x011b  */
    /* JADX WARN: Code duplicated, block: B:45:? A[SYNTHETIC] */
    public final void g0(String str) {
        Throwable th;
        Cursor cursorQuery;
        rl7 rl7Var;
        uy uyVar;
        uy uyVar2;
        uy uyVar3;
        uy uyVar4;
        M();
        I();
        Preconditions.checkNotEmpty(str);
        uy uyVar5 = this.f431i;
        if (uyVar5.get(str) == null) {
            kac kacVarK = K();
            Preconditions.checkNotEmpty(str);
            kacVarK.I();
            kacVarK.M();
            Cursor cursor = null;
            try {
                cursorQuery = kacVarK.P().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            byte[] blob = cursorQuery.getBlob(0);
                            String string = cursorQuery.getString(1);
                            String string2 = cursorQuery.getString(2);
                            if (cursorQuery.moveToNext()) {
                                kacVarK.zzj().g.b("Got multiple records for app config, expected one. appId", odc.O(str));
                            }
                            if (blob == null) {
                                cursorQuery.close();
                            } else {
                                rl7Var = new rl7(blob, 29, string, string2);
                                cursorQuery.close();
                            }
                            uyVar = this.o;
                            uyVar2 = this.n;
                            uyVar3 = this.m;
                            uyVar4 = this.e;
                            if (rl7Var == null) {
                                zzgc.zzd.zza zzaVarZzch = R(str, (byte[]) rl7Var.b).zzch();
                                U(str, zzaVarZzch);
                                uyVar4.put(str, Q((zzgc.zzd) ((zzkg) zzaVarZzch.zzaj())));
                                uyVar5.put(str, (zzgc.zzd) ((zzkg) zzaVarZzch.zzaj()));
                                V(str, (zzgc.zzd) ((zzkg) zzaVarZzch.zzaj()));
                                uyVar3.put(str, zzaVarZzch.zzc());
                                uyVar2.put(str, (String) rl7Var.c);
                                uyVar.put(str, (String) rl7Var.d);
                                return;
                            }
                            uyVar4.put(str, null);
                            this.g.put(str, null);
                            this.f.put(str, null);
                            this.f430h.put(str, null);
                            uyVar5.put(str, null);
                            uyVar3.put(str, null);
                            uyVar2.put(str, null);
                            uyVar.put(str, null);
                            this.j.put(str, null);
                        }
                        cursorQuery.close();
                    } catch (SQLiteException e) {
                        e = e;
                        kacVarK.zzj().g.c("Error querying remote config. appId", odc.O(str), e);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        throw th;
                    }
                    cursor.close();
                    throw th;
                }
            } catch (SQLiteException e2) {
                e = e2;
                cursorQuery = null;
            } catch (Throwable th3) {
                th = th3;
                if (cursor != null) {
                    throw th;
                }
                cursor.close();
                throw th;
            }
            rl7Var = null;
            uyVar = this.o;
            uyVar2 = this.n;
            uyVar3 = this.m;
            uyVar4 = this.e;
            if (rl7Var == null) {
                zzgc.zzd.zza zzaVarZzch2 = R(str, (byte[]) rl7Var.b).zzch();
                U(str, zzaVarZzch2);
                uyVar4.put(str, Q((zzgc.zzd) ((zzkg) zzaVarZzch2.zzaj())));
                uyVar5.put(str, (zzgc.zzd) ((zzkg) zzaVarZzch2.zzaj()));
                V(str, (zzgc.zzd) ((zzkg) zzaVarZzch2.zzaj()));
                uyVar3.put(str, zzaVarZzch2.zzc());
                uyVar2.put(str, (String) rl7Var.c);
                uyVar.put(str, (String) rl7Var.d);
                return;
            }
            uyVar4.put(str, null);
            this.g.put(str, null);
            this.f.put(str, null);
            this.f430h.put(str, null);
            uyVar5.put(str, null);
            uyVar3.put(str, null);
            uyVar2.put(str, null);
            uyVar.put(str, null);
            this.j.put(str, null);
        }
    }
}
