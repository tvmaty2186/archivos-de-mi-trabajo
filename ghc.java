package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.measurement.zzad;
import com.google.android.gms.internal.measurement.zzfw;
import com.google.android.gms.internal.measurement.zzgf;
import com.google.android.gms.internal.measurement.zzhi;
import com.google.android.gms.internal.measurement.zzhu;
import com.google.android.gms.internal.measurement.zzjt;
import com.google.android.gms.internal.measurement.zzkg;
import com.google.android.gms.internal.measurement.zzlp;
import com.google.android.gms.internal.measurement.zzoy;
import com.google.android.gms.internal.measurement.zzpf;
import com.google.android.gms.measurement.internal.zzbg;
import com.google.android.gms.measurement.internal.zzbl;
import com.google.android.gms.measurement.internal.zzog;
import com.mbridge.msdk.MBridgeConstans;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ghc extends ugc {
    public static int P(zzgf.zzk.zza zzaVar, String str) {
        if (zzaVar == null) {
            return -1;
        }
        for (int i2 = 0; i2 < zzaVar.zzd(); i2++) {
            if (str.equals(zzaVar.zzk(i2).zzg())) {
                return i2;
            }
        }
        return -1;
    }

    public static Bundle R(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzgf.zzh zzhVar = (zzgf.zzh) it.next();
            String strZzg = zzhVar.zzg();
            if (zzhVar.zzj()) {
                bundle.putDouble(strZzg, zzhVar.zza());
            } else if (zzhVar.zzk()) {
                bundle.putFloat(strZzg, zzhVar.zzb());
            } else if (zzhVar.zzn()) {
                bundle.putString(strZzg, zzhVar.zzh());
            } else if (zzhVar.zzl()) {
                bundle.putLong(strZzg, zzhVar.zzd());
            }
        }
        return bundle;
    }

    public static Bundle S(Map map, boolean z) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    arrayList2.add(S((Map) obj2, false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    public static zzgf.zzh V(zzgf.zzf zzfVar, String str) {
        for (zzgf.zzh zzhVar : zzfVar.zzh()) {
            if (zzhVar.zzg().equals(str)) {
                return zzhVar;
            }
        }
        return null;
    }

    public static zzlp W(zzkg.zza zzaVar, byte[] bArr) {
        zzjt zzjtVarZza = zzjt.zza();
        return zzjtVarZza != null ? zzaVar.zza(bArr, zzjtVarZza) : zzaVar.zza(bArr);
    }

    public static zzbl X(zzad zzadVar) {
        Object obj;
        Bundle bundleS = S(zzadVar.zzc(), true);
        String string = (!bundleS.containsKey("_o") || (obj = bundleS.get("_o")) == null) ? MBridgeConstans.DYNAMIC_VIEW_WX_APP : obj.toString();
        String strE0 = qhc.e0(zzadVar.zzb(), c94.m, c94.o);
        if (strE0 == null) {
            strE0 = zzadVar.zzb();
        }
        return new zzbl(strE0, new zzbg(bundleS), string, zzadVar.zza());
    }

    public static String a0(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    public static ArrayList b0(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i2 = 0; i2 < length; i2++) {
            long j = 0;
            for (int i3 = 0; i3 < 64; i3++) {
                int i4 = (i2 << 6) + i3;
                if (i4 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i4)) {
                    j |= 1 << i3;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static HashMap c0(Bundle bundle, boolean z) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z2 = obj instanceof Parcelable[];
            if (z2 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z) {
                    ArrayList arrayList = new ArrayList();
                    if (z2) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(c0((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            if (obj2 instanceof Bundle) {
                                arrayList.add(c0((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(c0((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    public static void e0(Uri.Builder builder, String str, String str2, Set set) {
        if (set.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    public static void f0(Uri.Builder builder, String[] strArr, Bundle bundle, Set set) {
        for (String str : strArr) {
            String[] strArrSplit = str.split(",");
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[strArrSplit.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                e0(builder, str3, string, set);
            }
        }
    }

    public static void g0(zzgf.zzf.zza zzaVar, String str, Long l) {
        List<zzgf.zzh> listZzf = zzaVar.zzf();
        int i2 = 0;
        while (true) {
            if (i2 >= listZzf.size()) {
                i2 = -1;
                break;
            } else if (str.equals(listZzf.get(i2).zzg())) {
                break;
            } else {
                i2++;
            }
        }
        zzgf.zzh.zza zzaVarZza = zzgf.zzh.zze().zza(str);
        if (l != null) {
            zzaVarZza.zza(l.longValue());
        }
        if (i2 >= 0) {
            zzaVar.zza(i2, zzaVarZza);
        } else {
            zzaVar.zza(zzaVarZza);
        }
    }

    public static void j0(StringBuilder sb, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append("  ");
        }
    }

    public static void l0(StringBuilder sb, int i2, String str, zzfw.zzd zzdVar) {
        if (zzdVar == null) {
            return;
        }
        j0(sb, i2);
        sb.append(str);
        sb.append(" {\n");
        if (zzdVar.zzh()) {
            m0(sb, i2, "comparison_type", zzdVar.zza().name());
        }
        if (zzdVar.zzj()) {
            m0(sb, i2, "match_as_float", Boolean.valueOf(zzdVar.zzg()));
        }
        if (zzdVar.zzi()) {
            m0(sb, i2, "comparison_value", zzdVar.zzd());
        }
        if (zzdVar.zzl()) {
            m0(sb, i2, "min_comparison_value", zzdVar.zzf());
        }
        if (zzdVar.zzk()) {
            m0(sb, i2, "max_comparison_value", zzdVar.zze());
        }
        j0(sb, i2);
        sb.append("}\n");
    }

    public static void m0(StringBuilder sb, int i2, String str, Object obj) {
        if (obj == null) {
            return;
        }
        j0(sb, i2 + 1);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    public static void o0(StringBuilder sb, String str, zzgf.zzm zzmVar) {
        if (zzmVar == null) {
            return;
        }
        j0(sb, 3);
        sb.append(str);
        sb.append(" {\n");
        if (zzmVar.zzb() != 0) {
            j0(sb, 4);
            sb.append("results: ");
            int i2 = 0;
            for (Long l : zzmVar.zzi()) {
                int i3 = i2 + 1;
                if (i2 != 0) {
                    sb.append(", ");
                }
                sb.append(l);
                i2 = i3;
            }
            sb.append('\n');
        }
        if (zzmVar.zzd() != 0) {
            j0(sb, 4);
            sb.append("status: ");
            int i4 = 0;
            for (Long l2 : zzmVar.zzk()) {
                int i5 = i4 + 1;
                if (i4 != 0) {
                    sb.append(", ");
                }
                sb.append(l2);
                i4 = i5;
            }
            sb.append('\n');
        }
        if (zzmVar.zza() != 0) {
            j0(sb, 4);
            sb.append("dynamic_filter_timestamps: {");
            int i6 = 0;
            for (zzgf.zze zzeVar : zzmVar.zzh()) {
                int i7 = i6 + 1;
                if (i6 != 0) {
                    sb.append(", ");
                }
                sb.append(zzeVar.zzf() ? Integer.valueOf(zzeVar.zza()) : null);
                sb.append(":");
                sb.append(zzeVar.zze() ? Long.valueOf(zzeVar.zzb()) : null);
                i6 = i7;
            }
            sb.append("}\n");
        }
        if (zzmVar.zzc() != 0) {
            j0(sb, 4);
            sb.append("sequence_filter_timestamps: {");
            int i8 = 0;
            for (zzgf.zzn zznVar : zzmVar.zzj()) {
                int i9 = i8 + 1;
                if (i8 != 0) {
                    sb.append(", ");
                }
                sb.append(zznVar.zzf() ? Integer.valueOf(zznVar.zzb()) : null);
                sb.append(": [");
                Iterator<Long> it = zznVar.zze().iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    long jLongValue = it.next().longValue();
                    int i11 = i10 + 1;
                    if (i10 != 0) {
                        sb.append(", ");
                    }
                    sb.append(jLongValue);
                    i10 = i11;
                }
                sb.append("]");
                i8 = i9;
            }
            sb.append("}\n");
        }
        j0(sb, 3);
        sb.append("}\n");
    }

    public static boolean p0(int i2, List list) {
        if (i2 < (list.size() << 6)) {
            return ((1 << (i2 % 64)) & ((Long) list.get(i2 / 64)).longValue()) != 0;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [android.os.Bundle[], java.io.Serializable] */
    public static Serializable r0(zzgf.zzf zzfVar, String str) {
        zzgf.zzh zzhVarV = V(zzfVar, str);
        if (zzhVarV == null) {
            return null;
        }
        if (zzhVarV.zzn()) {
            return zzhVarV.zzh();
        }
        if (zzhVarV.zzl()) {
            return Long.valueOf(zzhVarV.zzd());
        }
        if (zzhVarV.zzj()) {
            return Double.valueOf(zzhVarV.zza());
        }
        if (zzhVarV.zzc() > 0) {
            return u0(zzhVarV.zzi());
        }
        return null;
    }

    public static boolean s0(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    public static Bundle[] u0(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzgf.zzh zzhVar = (zzgf.zzh) it.next();
            if (zzhVar != null) {
                Bundle bundle = new Bundle();
                for (zzgf.zzh zzhVar2 : zzhVar.zzi()) {
                    if (zzhVar2.zzn()) {
                        bundle.putString(zzhVar2.zzg(), zzhVar2.zzh());
                    } else if (zzhVar2.zzl()) {
                        bundle.putLong(zzhVar2.zzg(), zzhVar2.zzd());
                    } else if (zzhVar2.zzj()) {
                        bundle.putDouble(zzhVar2.zzg(), zzhVar2.zza());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    @Override // defpackage.ugc
    public final boolean O() {
        return false;
    }

    public final long Q(byte[] bArr) {
        Preconditions.checkNotNull(bArr);
        H().I();
        MessageDigest messageDigestT0 = hhc.T0();
        if (messageDigestT0 != null) {
            return hhc.Q(messageDigestT0.digest(bArr));
        }
        zzj().g.a("Failed to get MD5");
        return 0L;
    }

    public final Parcelable T(byte[] bArr, Parcelable.Creator creator) {
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return (Parcelable) creator.createFromParcel(parcelObtain);
        } catch (SafeParcelReader.ParseException unused) {
            zzj().g.a("Failed to load parcelable from buffer");
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }

    public final zzgf.zzf U(y62 y62Var) {
        zzgf.zzf.zza zzaVarZze = zzgf.zzf.zze();
        long j = y62Var.c;
        String str = (String) y62Var.f;
        zzgf.zzf.zza zzaVarZza = zzaVarZze.zza(j);
        zzbg zzbgVar = (zzbg) y62Var.g;
        for (String str2 : zzbgVar) {
            zzgf.zzh.zza zzaVarZza2 = zzgf.zzh.zze().zza(str2);
            Object objP = zzbgVar.p(str2);
            Preconditions.checkNotNull(objP);
            h0(zzaVarZza2, objP);
            zzaVarZza.zza(zzaVarZza2);
        }
        if (!TextUtils.isEmpty(str) && zzbgVar.p("_o") == null) {
            zzaVarZza.zza((zzgf.zzh) ((zzkg) zzgf.zzh.zze().zza("_o").zzb(str).zzaj()));
        }
        return (zzgf.zzf) ((zzkg) zzaVarZza.zzaj());
    }

    public final zzog Y(String str, zzgf.zzk.zza zzaVar, zzgf.zzf.zza zzaVar2, String str2) {
        int iIndexOf;
        oec oecVar = (oec) this.b;
        if (zzoy.zza()) {
            fac facVar = oecVar.g;
            fac facVar2 = oecVar.g;
            if (facVar.R(str, vbc.P0)) {
                long jCurrentTimeMillis = oecVar.n.currentTimeMillis();
                String[] strArrSplit = facVar2.P(str, vbc.o0).split(",");
                HashSet hashSet = new HashSet(strArrSplit.length);
                for (String str3 : strArrSplit) {
                    Objects.requireNonNull(str3);
                    if (!hashSet.add(str3)) {
                        ho3.g(str3, "duplicate element: ");
                        return null;
                    }
                }
                Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
                tgc tgcVar = this.c.j;
                cec cecVarL = tgcVar.L();
                oec oecVar2 = (oec) tgcVar.b;
                String strD0 = cecVarL.d0(str);
                Uri.Builder builder = new Uri.Builder();
                fac facVar3 = oecVar2.g;
                fac facVar4 = oecVar2.g;
                builder.scheme(facVar3.P(str, vbc.h0));
                if (TextUtils.isEmpty(strD0)) {
                    builder.authority(facVar4.P(str, vbc.i0));
                } else {
                    builder.authority(strD0 + "." + facVar4.P(str, vbc.i0));
                }
                builder.path(facVar4.P(str, vbc.j0));
                e0(builder, "gmp_app_id", zzaVar.zzy(), setUnmodifiableSet);
                e0(builder, "gmp_version", "114010", setUnmodifiableSet);
                String strZzv = zzaVar.zzv();
                zcc zccVar = vbc.S0;
                if (facVar2.R(str, zccVar) && L().e0(str)) {
                    strZzv = "";
                }
                e0(builder, "app_instance_id", strZzv, setUnmodifiableSet);
                e0(builder, "rdid", zzaVar.zzaa(), setUnmodifiableSet);
                e0(builder, "bundle_id", zzaVar.zzu(), setUnmodifiableSet);
                String strZze = zzaVar2.zze();
                String strL = c94.L(strZze);
                if (!TextUtils.isEmpty(strL)) {
                    strZze = strL;
                }
                e0(builder, "app_event_name", strZze, setUnmodifiableSet);
                e0(builder, "app_version", String.valueOf(zzaVar.zzb()), setUnmodifiableSet);
                String strZzz = zzaVar.zzz();
                if (facVar2.R(str, zccVar) && L().f0(str) && !TextUtils.isEmpty(strZzz) && (iIndexOf = strZzz.indexOf(".")) != -1) {
                    strZzz = strZzz.substring(0, iIndexOf);
                }
                e0(builder, "os_version", strZzz, setUnmodifiableSet);
                e0(builder, "timestamp", String.valueOf(zzaVar2.zzc()), setUnmodifiableSet);
                if (zzaVar.zzae()) {
                    e0(builder, "lat", "1", setUnmodifiableSet);
                }
                e0(builder, "privacy_sandbox_version", String.valueOf(zzaVar.zza()), setUnmodifiableSet);
                e0(builder, "trigger_uri_source", "1", setUnmodifiableSet);
                e0(builder, "trigger_uri_timestamp", String.valueOf(jCurrentTimeMillis), setUnmodifiableSet);
                e0(builder, "request_uuid", str2, setUnmodifiableSet);
                List<zzgf.zzh> listZzf = zzaVar2.zzf();
                Bundle bundle = new Bundle();
                for (zzgf.zzh zzhVar : listZzf) {
                    String strZzg = zzhVar.zzg();
                    if (zzhVar.zzj()) {
                        bundle.putString(strZzg, String.valueOf(zzhVar.zza()));
                    } else if (zzhVar.zzk()) {
                        bundle.putString(strZzg, String.valueOf(zzhVar.zzb()));
                    } else if (zzhVar.zzn()) {
                        bundle.putString(strZzg, zzhVar.zzh());
                    } else if (zzhVar.zzl()) {
                        bundle.putString(strZzg, String.valueOf(zzhVar.zzd()));
                    }
                }
                f0(builder, facVar2.P(str, vbc.n0).split("\\|"), bundle, setUnmodifiableSet);
                List<zzgf.zzp> listZzac = zzaVar.zzac();
                Bundle bundle2 = new Bundle();
                for (zzgf.zzp zzpVar : listZzac) {
                    String strZzg2 = zzpVar.zzg();
                    if (zzpVar.zzi()) {
                        bundle2.putString(strZzg2, String.valueOf(zzpVar.zza()));
                    } else if (zzpVar.zzj()) {
                        bundle2.putString(strZzg2, String.valueOf(zzpVar.zzb()));
                    } else if (zzpVar.zzm()) {
                        bundle2.putString(strZzg2, zzpVar.zzh());
                    } else if (zzpVar.zzk()) {
                        bundle2.putString(strZzg2, String.valueOf(zzpVar.zzc()));
                    }
                }
                f0(builder, facVar2.P(str, vbc.m0).split("\\|"), bundle2, setUnmodifiableSet);
                e0(builder, "dma", zzaVar.zzad() ? "1" : MBridgeConstans.ENDCARD_URL_TYPE_PL, setUnmodifiableSet);
                if (!zzaVar.zzx().isEmpty()) {
                    e0(builder, "dma_cps", zzaVar.zzx(), setUnmodifiableSet);
                }
                if (facVar2.R(null, vbc.U0) && zzaVar.zzaf()) {
                    zzgf.zza zzaVarZzg = zzaVar.zzg();
                    if (!zzaVarZzg.zzh().isEmpty()) {
                        e0(builder, "dl_gclid", zzaVarZzg.zzh(), setUnmodifiableSet);
                    }
                    if (!zzaVarZzg.zzg().isEmpty()) {
                        e0(builder, "dl_gbraid", zzaVarZzg.zzg(), setUnmodifiableSet);
                    }
                    if (!zzaVarZzg.zzf().isEmpty()) {
                        e0(builder, "dl_gs", zzaVarZzg.zzf(), setUnmodifiableSet);
                    }
                    if (zzaVarZzg.zza() > 0) {
                        e0(builder, "dl_ss_ts", String.valueOf(zzaVarZzg.zza()), setUnmodifiableSet);
                    }
                    if (!zzaVarZzg.zzk().isEmpty()) {
                        e0(builder, "mr_gclid", zzaVarZzg.zzk(), setUnmodifiableSet);
                    }
                    if (!zzaVarZzg.zzj().isEmpty()) {
                        e0(builder, "mr_gbraid", zzaVarZzg.zzj(), setUnmodifiableSet);
                    }
                    if (!zzaVarZzg.zzi().isEmpty()) {
                        e0(builder, "mr_gs", zzaVarZzg.zzi(), setUnmodifiableSet);
                    }
                    if (zzaVarZzg.zzb() > 0) {
                        e0(builder, "mr_click_ts", String.valueOf(zzaVarZzg.zzb()), setUnmodifiableSet);
                    }
                }
                return new zzog(builder.build().toString(), jCurrentTimeMillis, 1);
            }
        }
        return null;
    }

    public final String Z(zzgf.zzj zzjVar) {
        zzgf.zzc zzcVarZzw;
        oec oecVar = (oec) this.b;
        if (zzjVar == null) {
            return "";
        }
        StringBuilder sbN = js1.n("\nbatch {\n");
        if (zzjVar.zzh()) {
            m0(sbN, 0, "upload_subdomain", zzjVar.zze());
        }
        if (zzjVar.zzg()) {
            m0(sbN, 0, "sgtm_join_id", zzjVar.zzd());
        }
        for (zzgf.zzk zzkVar : zzjVar.zzf()) {
            if (zzkVar != null) {
                j0(sbN, 1);
                sbN.append("bundle {\n");
                if (zzkVar.zzbs()) {
                    m0(sbN, 1, "protocol_version", Integer.valueOf(zzkVar.zzf()));
                }
                if (zzpf.zza() && oecVar.g.R(zzkVar.zzab(), vbc.G0) && zzkVar.zzbv()) {
                    m0(sbN, 1, "session_stitching_token", zzkVar.zzaq());
                }
                m0(sbN, 1, "platform", zzkVar.zzao());
                if (zzkVar.zzbn()) {
                    m0(sbN, 1, "gmp_version", Long.valueOf(zzkVar.zzo()));
                }
                if (zzkVar.zzcb()) {
                    m0(sbN, 1, "uploading_gmp_version", Long.valueOf(zzkVar.zzu()));
                }
                if (zzkVar.zzbl()) {
                    m0(sbN, 1, "dynamite_version", Long.valueOf(zzkVar.zzm()));
                }
                if (zzkVar.zzbe()) {
                    m0(sbN, 1, "config_version", Long.valueOf(zzkVar.zzk()));
                }
                m0(sbN, 1, "gmp_app_id", zzkVar.i_());
                m0(sbN, 1, "admob_app_id", zzkVar.zzaa());
                m0(sbN, 1, MBridgeConstans.APP_ID, zzkVar.zzab());
                m0(sbN, 1, "app_version", zzkVar.zzae());
                if (zzkVar.zzba()) {
                    m0(sbN, 1, "app_version_major", Integer.valueOf(zzkVar.zzb()));
                }
                m0(sbN, 1, "firebase_instance_id", zzkVar.zzak());
                if (zzkVar.zzbj()) {
                    m0(sbN, 1, "dev_cert_hash", Long.valueOf(zzkVar.zzl()));
                }
                m0(sbN, 1, "app_store", zzkVar.zzad());
                if (zzkVar.zzca()) {
                    m0(sbN, 1, "upload_timestamp_millis", Long.valueOf(zzkVar.zzt()));
                }
                if (zzkVar.zzbx()) {
                    m0(sbN, 1, "start_timestamp_millis", Long.valueOf(zzkVar.zzr()));
                }
                if (zzkVar.zzbm()) {
                    m0(sbN, 1, "end_timestamp_millis", Long.valueOf(zzkVar.zzn()));
                }
                if (zzkVar.zzbr()) {
                    m0(sbN, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(zzkVar.zzq()));
                }
                if (zzkVar.zzbq()) {
                    m0(sbN, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(zzkVar.zzp()));
                }
                m0(sbN, 1, "app_instance_id", zzkVar.zzac());
                m0(sbN, 1, "resettable_device_id", zzkVar.zzap());
                m0(sbN, 1, "ds_id", zzkVar.zzaj());
                if (zzkVar.zzbp()) {
                    m0(sbN, 1, "limited_ad_tracking", Boolean.valueOf(zzkVar.zzax()));
                }
                m0(sbN, 1, "os_version", zzkVar.zzan());
                m0(sbN, 1, "device_model", zzkVar.zzai());
                m0(sbN, 1, "user_default_language", zzkVar.zzar());
                if (zzkVar.zzbz()) {
                    m0(sbN, 1, "time_zone_offset_minutes", Integer.valueOf(zzkVar.zzh()));
                }
                if (zzkVar.zzbd()) {
                    m0(sbN, 1, "bundle_sequential_index", Integer.valueOf(zzkVar.zzc()));
                }
                if (zzkVar.zzbi()) {
                    m0(sbN, 1, "delivery_index", Integer.valueOf(zzkVar.zzd()));
                }
                if (zzkVar.zzbu()) {
                    m0(sbN, 1, "service_upload", Boolean.valueOf(zzkVar.zzay()));
                }
                m0(sbN, 1, "health_monitor", zzkVar.zzam());
                if (zzkVar.zzbt()) {
                    m0(sbN, 1, "retry_counter", Integer.valueOf(zzkVar.zzg()));
                }
                if (zzkVar.zzbg()) {
                    m0(sbN, 1, "consent_signals", zzkVar.zzag());
                }
                if (zzkVar.zzbo()) {
                    m0(sbN, 1, "is_dma_region", Boolean.valueOf(zzkVar.zzaw()));
                }
                if (zzkVar.zzbh()) {
                    m0(sbN, 1, "core_platform_services", zzkVar.zzah());
                }
                if (zzkVar.zzbf()) {
                    m0(sbN, 1, "consent_diagnostics", zzkVar.zzaf());
                }
                if (zzkVar.zzby()) {
                    m0(sbN, 1, "target_os_version", Long.valueOf(zzkVar.zzs()));
                }
                if (zzoy.zza() && oecVar.g.R(zzkVar.zzab(), vbc.P0)) {
                    m0(sbN, 1, "ad_services_version", Integer.valueOf(zzkVar.zza()));
                    if (zzkVar.zzbb() && (zzcVarZzw = zzkVar.zzw()) != null) {
                        j0(sbN, 2);
                        sbN.append("attribution_eligibility_status {\n");
                        m0(sbN, 2, "eligible", Boolean.valueOf(zzcVarZzw.zzf()));
                        m0(sbN, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(zzcVarZzw.zzh()));
                        m0(sbN, 2, "pre_r", Boolean.valueOf(zzcVarZzw.zzi()));
                        m0(sbN, 2, "r_extensions_too_old", Boolean.valueOf(zzcVarZzw.zzj()));
                        m0(sbN, 2, "adservices_extension_too_old", Boolean.valueOf(zzcVarZzw.zze()));
                        m0(sbN, 2, "ad_storage_not_allowed", Boolean.valueOf(zzcVarZzw.zzd()));
                        m0(sbN, 2, "measurement_manager_disabled", Boolean.valueOf(zzcVarZzw.zzg()));
                        j0(sbN, 2);
                        sbN.append("}\n");
                    }
                }
                if (zzkVar.zzaz()) {
                    zzgf.zza zzaVarZzv = zzkVar.zzv();
                    j0(sbN, 2);
                    sbN.append("ad_campaign_info {\n");
                    if (zzaVarZzv.zzn()) {
                        m0(sbN, 2, "deep_link_gclid", zzaVarZzv.zzh());
                    }
                    if (zzaVarZzv.zzm()) {
                        m0(sbN, 2, "deep_link_gbraid", zzaVarZzv.zzg());
                    }
                    if (zzaVarZzv.zzl()) {
                        m0(sbN, 2, "deep_link_gad_source", zzaVarZzv.zzf());
                    }
                    if (zzaVarZzv.zzo()) {
                        m0(sbN, 2, "deep_link_session_millis", Long.valueOf(zzaVarZzv.zza()));
                    }
                    if (zzaVarZzv.zzs()) {
                        m0(sbN, 2, "market_referrer_gclid", zzaVarZzv.zzk());
                    }
                    if (zzaVarZzv.zzr()) {
                        m0(sbN, 2, "market_referrer_gbraid", zzaVarZzv.zzj());
                    }
                    if (zzaVarZzv.zzq()) {
                        m0(sbN, 2, "market_referrer_gad_source", zzaVarZzv.zzi());
                    }
                    if (zzaVarZzv.zzp()) {
                        m0(sbN, 2, "market_referrer_click_millis", Long.valueOf(zzaVarZzv.zzb()));
                    }
                    j0(sbN, 2);
                    sbN.append("}\n");
                }
                if (zzkVar.zzbc()) {
                    m0(sbN, 1, "batching_timestamp_millis", Long.valueOf(zzkVar.zzj()));
                }
                if (zzkVar.zzbw()) {
                    zzgf.zzo zzoVarZzz = zzkVar.zzz();
                    j0(sbN, 2);
                    sbN.append("sgtm_diagnostics {\n");
                    m0(sbN, 2, "upload_type", zzoVarZzz.zzd().name());
                    m0(sbN, 2, "client_upload_eligibility", zzoVarZzz.zzb().name());
                    m0(sbN, 2, "service_upload_eligibility", zzoVarZzz.zzc().name());
                    j0(sbN, 2);
                    sbN.append("}\n");
                }
                List<zzgf.zzp> listZzau = zzkVar.zzau();
                if (listZzau != null) {
                    for (zzgf.zzp zzpVar : listZzau) {
                        if (zzpVar != null) {
                            j0(sbN, 2);
                            sbN.append("user_property {\n");
                            m0(sbN, 2, "set_timestamp_millis", zzpVar.zzl() ? Long.valueOf(zzpVar.zzd()) : null);
                            m0(sbN, 2, "name", oecVar.m.g(zzpVar.zzg()));
                            m0(sbN, 2, "string_value", zzpVar.zzh());
                            m0(sbN, 2, "int_value", zzpVar.zzk() ? Long.valueOf(zzpVar.zzc()) : null);
                            m0(sbN, 2, "double_value", zzpVar.zzi() ? Double.valueOf(zzpVar.zza()) : null);
                            j0(sbN, 2);
                            sbN.append("}\n");
                        }
                    }
                }
                List<zzgf.zzd> listZzas = zzkVar.zzas();
                zzkVar.zzab();
                if (listZzas != null) {
                    for (zzgf.zzd zzdVar : listZzas) {
                        if (zzdVar != null) {
                            j0(sbN, 2);
                            sbN.append("audience_membership {\n");
                            if (zzdVar.zzg()) {
                                m0(sbN, 2, "audience_id", Integer.valueOf(zzdVar.zza()));
                            }
                            if (zzdVar.zzh()) {
                                m0(sbN, 2, "new_audience", Boolean.valueOf(zzdVar.zzf()));
                            }
                            o0(sbN, "current_data", zzdVar.zzd());
                            if (zzdVar.zzi()) {
                                o0(sbN, "previous_data", zzdVar.zze());
                            }
                            j0(sbN, 2);
                            sbN.append("}\n");
                        }
                    }
                }
                List<zzgf.zzf> listZzat = zzkVar.zzat();
                if (listZzat != null) {
                    for (zzgf.zzf zzfVar : listZzat) {
                        if (zzfVar != null) {
                            j0(sbN, 2);
                            sbN.append("event {\n");
                            m0(sbN, 2, "name", oecVar.m.c(zzfVar.zzg()));
                            if (zzfVar.zzk()) {
                                m0(sbN, 2, "timestamp_millis", Long.valueOf(zzfVar.zzd()));
                            }
                            if (zzfVar.zzj()) {
                                m0(sbN, 2, "previous_timestamp_millis", Long.valueOf(zzfVar.zzc()));
                            }
                            if (zzfVar.zzi()) {
                                m0(sbN, 2, "count", Integer.valueOf(zzfVar.zza()));
                            }
                            if (zzfVar.zzb() != 0) {
                                n0(sbN, 2, zzfVar.zzh());
                            }
                            j0(sbN, 2);
                            sbN.append("}\n");
                        }
                    }
                }
                j0(sbN, 1);
                sbN.append("}\n");
            }
        }
        sbN.append("} // End-of-batch\n");
        return sbN.toString();
    }

    public final List d0(List list, List list2) {
        int i2;
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                zzj().j.b("Ignoring negative bit index to be cleared", num);
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    zzj().j.c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i3 = size2;
            i2 = size;
            size = i3;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i2);
    }

    public final void h0(zzgf.zzh.zza zzaVar, Object obj) {
        Preconditions.checkNotNull(obj);
        zzaVar.zze().zzc().zzb().zzd();
        if (obj instanceof String) {
            zzaVar.zzb((String) obj);
            return;
        }
        if (obj instanceof Long) {
            zzaVar.zza(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            zzaVar.zza(((Double) obj).doubleValue());
            return;
        }
        if (!(obj instanceof Bundle[])) {
            zzj().g.b("Ignoring invalid (type) event param value", obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                zzgf.zzh.zza zzaVarZze = zzgf.zzh.zze();
                for (String str : bundle.keySet()) {
                    zzgf.zzh.zza zzaVarZza = zzgf.zzh.zze().zza(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        zzaVarZza.zza(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        zzaVarZza.zzb((String) obj2);
                    } else if (obj2 instanceof Double) {
                        zzaVarZza.zza(((Double) obj2).doubleValue());
                    }
                    zzaVarZze.zza(zzaVarZza);
                }
                if (zzaVarZze.zza() > 0) {
                    arrayList.add((zzgf.zzh) ((zzkg) zzaVarZze.zzaj()));
                }
            }
        }
        zzaVar.zza(arrayList);
    }

    public final void i0(zzgf.zzp.zza zzaVar, Object obj) {
        Preconditions.checkNotNull(obj);
        zzaVar.zzc().zzb().zza();
        if (obj instanceof String) {
            zzaVar.zzb((String) obj);
            return;
        }
        if (obj instanceof Long) {
            zzaVar.zza(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            zzaVar.zza(((Double) obj).doubleValue());
        } else {
            zzj().g.b("Ignoring invalid (type) user attribute value", obj);
        }
    }

    public final void k0(StringBuilder sb, int i2, zzfw.zzc zzcVar) {
        if (zzcVar == null) {
            return;
        }
        j0(sb, i2);
        sb.append("filter {\n");
        if (zzcVar.zzg()) {
            m0(sb, i2, "complement", Boolean.valueOf(zzcVar.zzf()));
        }
        if (zzcVar.zzi()) {
            m0(sb, i2, "param_name", ((oec) this.b).m.f(zzcVar.zze()));
        }
        if (zzcVar.zzj()) {
            int i3 = i2 + 1;
            zzfw.zzf zzfVarZzd = zzcVar.zzd();
            if (zzfVarZzd != null) {
                j0(sb, i3);
                sb.append("string_filter");
                sb.append(" {\n");
                if (zzfVarZzd.zzj()) {
                    m0(sb, i3, "match_type", zzfVarZzd.zzb().name());
                }
                if (zzfVarZzd.zzi()) {
                    m0(sb, i3, "expression", zzfVarZzd.zze());
                }
                if (zzfVarZzd.zzh()) {
                    m0(sb, i3, "case_sensitive", Boolean.valueOf(zzfVarZzd.zzg()));
                }
                if (zzfVarZzd.zza() > 0) {
                    j0(sb, i2 + 2);
                    sb.append("expression_list {\n");
                    for (String str : zzfVarZzd.zzf()) {
                        j0(sb, i2 + 3);
                        sb.append(str);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                j0(sb, i3);
                sb.append("}\n");
            }
        }
        if (zzcVar.zzh()) {
            l0(sb, i2 + 1, "number_filter", zzcVar.zzc());
        }
        j0(sb, i2);
        sb.append("}\n");
    }

    public final void n0(StringBuilder sb, int i2, List list) {
        if (list == null) {
            return;
        }
        int i3 = i2 + 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzgf.zzh zzhVar = (zzgf.zzh) it.next();
            if (zzhVar != null) {
                j0(sb, i3);
                sb.append("param {\n");
                m0(sb, i3, "name", zzhVar.zzm() ? ((oec) this.b).m.f(zzhVar.zzg()) : null);
                m0(sb, i3, "string_value", zzhVar.zzn() ? zzhVar.zzh() : null);
                m0(sb, i3, "int_value", zzhVar.zzl() ? Long.valueOf(zzhVar.zzd()) : null);
                m0(sb, i3, "double_value", zzhVar.zzj() ? Double.valueOf(zzhVar.zza()) : null);
                if (zzhVar.zzc() > 0) {
                    n0(sb, i3, zzhVar.zzi());
                }
                j0(sb, i3);
                sb.append("}\n");
            }
        }
    }

    public final boolean q0(long j, long j2) {
        return j == 0 || j2 <= 0 || Math.abs(((oec) this.b).n.currentTimeMillis() - j) > j2;
    }

    public final byte[] t0(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            zzj().g.b("Failed to gzip content", e);
            throw e;
        }
    }

    public final byte[] v0(byte[] bArr) throws IOException {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[1024];
            while (true) {
                int i2 = gZIPInputStream.read(bArr2);
                if (i2 <= 0) {
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr2, 0, i2);
            }
        } catch (IOException e) {
            zzj().g.b("Failed to ungzip content", e);
            throw e;
        }
    }

    public final ArrayList w0() {
        Context context = this.c.l.a;
        List list = vbc.a;
        zzhi zzhiVarZza = zzhi.zza(context.getContentResolver(), zzhu.zza("com.google.android.gms.measurement"), new ii2(6));
        Map<String, String> mapZza = zzhiVarZza == null ? Collections.EMPTY_MAP : zzhiVarZza.zza();
        if (mapZza != null && !mapZza.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            int iIntValue = ((Integer) vbc.Z.a(null)).intValue();
            for (Map.Entry<String, String> entry : mapZza.entrySet()) {
                if (entry.getKey().startsWith("measurement.id.")) {
                    try {
                        int i2 = Integer.parseInt(entry.getValue());
                        if (i2 != 0) {
                            arrayList.add(Integer.valueOf(i2));
                            if (arrayList.size() >= iIntValue) {
                                zzj().j.b("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList.size()));
                                break;
                            }
                            continue;
                        } else {
                            continue;
                        }
                    } catch (NumberFormatException e) {
                        zzj().j.b("Experiment ID NumberFormatException", e);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }
}
