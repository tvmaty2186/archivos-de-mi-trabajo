package com.google.android.gms.internal.ads;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class zzawg implements zzaxb {
    public static final /* synthetic */ zzawg zza;
    public static final /* synthetic */ zzawg zzb;
    public static final /* synthetic */ zzawg zzc;
    public static final /* synthetic */ zzawg zzd;
    public static final /* synthetic */ zzawg zze;
    public static final /* synthetic */ zzawg zzf;
    public static final /* synthetic */ zzawg zzg;
    public static final /* synthetic */ zzawg zzh;
    public static final /* synthetic */ zzawg zzi;
    public static final /* synthetic */ zzawg zzj;
    public static final /* synthetic */ zzawg zzk;
    public static final /* synthetic */ zzawg zzl;
    public static final /* synthetic */ zzawg zzm;
    public static final /* synthetic */ zzawg zzn;
    public static final /* synthetic */ zzawg zzo;
    public static final /* synthetic */ zzawg zzp;
    public static final /* synthetic */ zzawg zzq;
    public static final /* synthetic */ zzawg zzr;
    public static final /* synthetic */ zzawg zzs;
    public static final /* synthetic */ zzawg zzt;
    public static final /* synthetic */ zzawg zzu;
    private final /* synthetic */ int zzv;

    static {
        int i2 = (((((~1272469786) & 1097507524) | 723881402) + ((1272469786 & 1078604356) | 746642480)) - (-1830851820)) ^ (1544617505 % 243268139);
        int i3 = (((((~1722060049) & 1087578905) | 70644109) + ((1722060049 & 1625428690) | 673239279)) - 1747544094) ^ (860516127 % 777720504);
        int i4 = (((((~168057522) & 567809569) | 2007585082) + ((168057522 & 1112917761) | 1200484666)) - (-1753249985)) ^ (1761250573 % 1089653714);
        int i5 = (((((~386839851) & 502322088) | 1879579687) + ((386839851 & 1341449096) | 1376723987)) - (-1804183292)) ^ (2118801173 % 1119399015);
        int i6 = (((((~627992393) & 399075139) | 1263590114) + ((627992393 & 1418280193) | 1644468862)) - (-1502362592)) ^ (1449228398 % 989241888);
        int i7 = (((((~1687776787) & 1627592001) | 771768986) + ((1687776787 & 1226806633) | 136094264)) - 1910482017) ^ (992028067 % 180785147);
        int i8 = (((((~1111088131) & 1881672142) | 1222111317) + ((1111088131 & 807995786) | 38123124)) - 1508183881) ^ (1348361729 % 788380902);
        zzu = new zzawg((((((~636453333) & 363983206) | 1075208291) + ((636453333 & 2146013964) | 1783382730)) - (-1139191409)) ^ (1564003050 % 99885196));
        zzt = new zzawg((((((~338346092) & 646267944) | 2030210865) + ((338346092 & 109431182) | 1768591350)) - (-956795148)) ^ (1912163036 % 671068506));
        zzs = new zzawg((((((~1374600938) & 269492393) | 962980710) + ((1374600938 & (-2079309685)) | (-1096234186))) - (-724963331)) ^ (1587992726 % 995234140));
        zzr = new zzawg(i8);
        zzq = new zzawg(i5);
        zzp = new zzawg(i6);
        zzawg zzawgVar = new zzawg(i7);
        int i9 = (((((~406011017) & 1269108768) | 73167649) + ((406011017 & 2074166272) | 872470299)) - 1878158194) ^ (1615935710 % 639806732);
        int i10 = (((((~257675105) & 286888065) | 1680106172) + ((257675105 & 353998857) | 216033710)) - (-2120570644)) ^ (2033505236 % 29777560);
        int i11 = (((((~2137100237) & 243279585) | 1476690352) + ((2137100237 & 1182836297) | 1215531406)) - (-1785612177)) ^ (1251300606 % 959372260);
        int i12 = (((((~1280321648) & 1509448282) | 1074834725) + ((1280321648 & 434689663) | 67544101)) - 1396684682) ^ (1309383303 % 1129033333);
        int i13 = (((((~1635905385) & 436500164) | 1627617040) + ((1635905385 & 1527677388) | 1092341018)) - (-1251599253)) ^ (1253207672 % 570073850);
        int i14 = (((((~2058657199) & 1077280871) | 426331554) + ((2058657199 & 1242960213) | 260153146)) - 1453981149) ^ (711845894 % 404158660);
        int i15 = (((((~2077486715) & 1348527492) | 196553360) + ((2077486715 & 1547749134) | 218380923)) - 1621461405) ^ (1713258270 % 1573363368);
        int i16 = (((((~1194953865) & 541827704) | 1410336387) + ((1194953865 & 676044922) | 221517442)) - 2090845028) ^ (485560280 % 402724286);
        int i17 = (((((~1424268980) & 433259076) | 136627722) + ((1424268980 & 299303110) | 33824130)) - 448747429) ^ (1129566413 % 184803526);
        zzo = zzawgVar;
        zzn = new zzawg(i4);
        zzm = new zzawg(i9);
        zzl = new zzawg(i10);
        zzk = new zzawg(i11);
        zzj = new zzawg(i3);
        zzi = new zzawg(i12);
        zzh = new zzawg(i13);
        zzg = new zzawg(i14);
        zzf = new zzawg(i2);
        zze = new zzawg(i15);
        zzd = new zzawg(i16);
        zzc = new zzawg(i17);
        zzb = new zzawg(1);
        zza = new zzawg(0);
    }

    private /* synthetic */ zzawg(int i2) {
        this.zzv = i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:97:0x01e1 A[Catch: zzawz -> 0x00ee, zzaww | zzawy -> 0x00f1, ClassNotFoundException -> 0x01f1, zzaxg -> 0x01f5, TryCatch #0 {zzawz -> 0x00ee, blocks: (B:5:0x0036, B:9:0x0052, B:11:0x005a, B:14:0x0064, B:16:0x006d, B:30:0x00df, B:17:0x0076, B:18:0x007b, B:19:0x007c, B:22:0x00a4, B:23:0x00a9, B:27:0x00b2, B:29:0x00ba, B:33:0x00e7, B:34:0x00ec, B:35:0x00ed, B:42:0x0100, B:43:0x0110, B:45:0x0116, B:51:0x0144, B:48:0x0125, B:49:0x012c, B:53:0x014b, B:60:0x016a, B:65:0x0188, B:98:0x01e5, B:69:0x0193, B:73:0x019e, B:80:0x01b2, B:84:0x01bd, B:88:0x01c8, B:92:0x01d3, B:96:0x01de, B:97:0x01e1, B:104:0x01fd, B:108:0x0214, B:113:0x0237, B:120:0x0265, B:125:0x0286, B:134:0x02ae, B:136:0x02c4, B:137:0x02c6, B:139:0x02cb, B:143:0x02dc, B:145:0x02f4, B:146:0x02f7, B:165:0x0419, B:191:0x04c1, B:193:0x04c9, B:197:0x04d5, B:200:0x04e5, B:198:0x04da, B:199:0x04df, B:212:0x0527, B:216:0x054a, B:220:0x0599, B:224:0x05b6, B:237:0x05fd, B:241:0x0623, B:245:0x0646), top: B:250:0x000f }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        zzavt zzavtVar;
        Object obj2;
        zzaxa zzaxaVar;
        zzaxj zzaxjVarZza;
        zzavt zzavtVar2;
        int i2 = this.zzv;
        long j = 1;
        Class<?> cls = Void.TYPE;
        Object obj3 = null;
        int i3 = 0;
        try {
            try {
                try {
                    try {
                        switch (i2) {
                            case 0:
                                zzaxa zzaxaVar2 = ((zzaxe) obj).zzb;
                                zzaxaVar2.zzb(zzaxj.zzb(zzaxaVar2.zzc().zzm() + zzaxaVar2.zzc().zzm()));
                                return Optional.empty();
                            case 1:
                                zzaxa zzaxaVar3 = ((zzaxe) obj).zzb;
                                zzaxaVar3.zzb(zzaxj.zzc(zzaxaVar3.zzc().zzq() + zzaxaVar3.zzc().zzq()));
                                return Optional.empty();
                            case 2:
                                zzaxa zzaxaVar4 = ((zzaxe) obj).zzb;
                                zzaxaVar4.zzb(zzaxj.zzd(zzaxaVar4.zzc().zzn().zzd(zzaxaVar4.zzc().zzn())));
                                return Optional.empty();
                            case 3:
                                zzaxe zzaxeVar = (zzaxe) obj;
                                try {
                                    long jZze = zzaxeVar.zzd.zze();
                                    for (long j2 = 0; j2 < jZze; j2++) {
                                        zzaxeVar.zzb.zzb(zzaxj.zza(null));
                                    }
                                    return Optional.empty();
                                } catch (zzawz unused) {
                                    zzavtVar = zzavt.zza;
                                    return Optional.of(zzavtVar);
                                }
                            case 4:
                                zzaxa zzaxaVar5 = ((zzaxe) obj).zzb;
                                zzaxaVar5.zzb(zzaxj.zzb(zzaxaVar5.zzc().zzm() & zzaxaVar5.zzc().zzm()));
                                return Optional.empty();
                            case 5:
                                long[] jArr = {916768482, 1259538933, 805446160, -15648283, -1266372608, 883303887, 6538657, 384868448, 102194872};
                                long j3 = jArr[0];
                                long j4 = jArr[1];
                                long j5 = jArr[2];
                                long j6 = jArr[3];
                                long j7 = jArr[4];
                                long j8 = jArr[5];
                                long j9 = jArr[6];
                                long j10 = jArr[7];
                                long j11 = (((((~j3) & j4) | j5) + ((j3 & j6) | j7)) - j8) + j9;
                                long j12 = j10 % 102194872;
                                zzaxa zzaxaVar6 = ((zzaxe) obj).zzb;
                                zzaxaVar6.zzb(zzaxj.zzb(zzaxaVar6.zzc().zzm() ^ (j11 ^ j12)));
                                return Optional.empty();
                            case 6:
                                zzaxa zzaxaVar7 = ((zzaxe) obj).zzb;
                                zzaxaVar7.zzb(zzaxj.zzb(zzaxaVar7.zzc().zzm() | zzaxaVar7.zzc().zzm()));
                                return Optional.empty();
                            case 7:
                                zzaxa zzaxaVar8 = ((zzaxe) obj).zzb;
                                zzaxaVar8.zzb(zzaxj.zzb(zzaxaVar8.zzc().zzm() ^ zzaxaVar8.zzc().zzm()));
                                return Optional.empty();
                            case 8:
                                zzaxe zzaxeVar2 = (zzaxe) obj;
                                try {
                                    zzaxa zzaxaVar9 = zzaxeVar2.zzb;
                                    long jZzm = zzaxaVar9.zzc().zzm();
                                    zzawx zzawxVar = zzaxeVar2.zzc;
                                    zzaws zzawsVar = zzaxeVar2.zzd;
                                    zzawxVar.zza(zzawsVar.zzb(), 0L, zzaxaVar9.zzb);
                                    zzawsVar.zza(jZzm);
                                    return Optional.empty();
                                } catch (zzawq | zzawr unused2) {
                                    zzavtVar = zzavt.zzr;
                                    return Optional.of(zzavtVar);
                                } catch (zzawv unused3) {
                                    zzavtVar = zzavt.zzB;
                                    return Optional.of(zzavtVar);
                                }
                            case 9:
                                zzaxe zzaxeVar3 = (zzaxe) obj;
                                try {
                                    zzaxa zzaxaVar10 = zzaxeVar3.zzb;
                                    long jZzm2 = zzaxaVar10.zzc().zzm();
                                    List listZzo = zzaxaVar10.zzc().zzo();
                                    int size = listZzo.size();
                                    Object objZzh = zzaxaVar10.zzc().zzh();
                                    Object objZzl = zzaxaVar10.zzc().zzl();
                                    if (objZzl instanceof Method) {
                                        Method method = (Method) objZzl;
                                        Class<?>[] parameterTypes = method.getParameterTypes();
                                        if (parameterTypes.length == size) {
                                            Object[] objArr = new Object[size];
                                            if (objZzh instanceof Constructor) {
                                                Class<?>[] parameterTypes2 = ((Constructor) objZzh).getParameterTypes();
                                                int length = parameterTypes2.length;
                                                Object[] objArr2 = new Object[length];
                                                List listZzo2 = ((zzaxj) listZzo.get(0)).zzo();
                                                if (listZzo2.size() == length) {
                                                    int i4 = 0;
                                                    while (i4 < listZzo2.size()) {
                                                        objArr2[i4] = ((zzaxj) listZzo2.get(i4)).zzi(parameterTypes2[i4]);
                                                        i4++;
                                                        obj3 = obj3;
                                                    }
                                                    obj2 = obj3;
                                                    objArr[0] = objArr2;
                                                }
                                            } else {
                                                obj2 = null;
                                                while (i3 < size) {
                                                    objArr[i3] = ((zzaxj) listZzo.get(i3)).zzi(parameterTypes[i3]);
                                                    i3++;
                                                }
                                            }
                                            try {
                                                Object objInvoke = method.invoke(objZzh, objArr);
                                                if (method.getReturnType() == Void.class || method.getReturnType() == cls) {
                                                    zzaxaVar = zzaxeVar3.zzb;
                                                    zzaxjVarZza = zzaxj.zza(obj2);
                                                } else {
                                                    zzaxaVar = zzaxeVar3.zzb;
                                                    zzaxjVarZza = jZzm2 != 0 ? zzaxj.zzg(objInvoke) : zzaxj.zza(objInvoke);
                                                }
                                                zzaxaVar.zzb(zzaxjVarZza);
                                                return Optional.empty();
                                            } catch (Throwable unused4) {
                                                zzavtVar = zzavt.zzq;
                                                return Optional.of(zzavtVar);
                                            }
                                        }
                                    }
                                    return Optional.of(zzavt.zzp);
                                } catch (zzaxg unused5) {
                                    zzavtVar = zzavt.zzp;
                                }
                                break;
                            case 10:
                                int i5 = ((((~2084546560) & 73475461) | 438076064) + ((2084546560 & 611428101) | 2023412224)) - (-1830321789);
                                int i6 = 1073781763 % 1003463633;
                                int i7 = ((((~461273879) & 107429921) | 378966045) + ((461273879 & 283197472) | 1937909388)) - 2133058944;
                                int i8 = 1917305981 % 575705360;
                                zzaxe zzaxeVar4 = (zzaxe) obj;
                                zzaxa zzaxaVar11 = zzaxeVar4.zzb;
                                int intExact = Math.toIntExact(zzaxaVar11.zzc().zzm());
                                zzawn zzawnVarZzn = zzaxaVar11.zzc().zzn();
                                zzawn zzawnVarZzn2 = zzaxaVar11.zzc().zzn();
                                if (zzawnVarZzn.zza.length != (i5 ^ i6)) {
                                    return Optional.of(zzavt.zzH);
                                }
                                int[] iArr = new int[i7 ^ i8];
                                ByteBuffer.wrap(zzawnVarZzn.zza()).asIntBuffer().get(iArr);
                                zzawf zzawfVar = new zzawf(intExact, iArr);
                                int i9 = ((((~1183912267) & 781500673) | 1683555012) + ((1183912267 & 180666625) | 541077750)) - (-1949988574);
                                int i10 = 1527793660 % 245277883;
                                int i11 = ((((~95266356) & 568641509) | 183483904) + ((95266356 & 553669093) | 504469010)) - 874379764;
                                int i12 = 2026478004 % 1659239833;
                                byte[] bArrZza = zzawnVarZzn2.zza();
                                int i13 = (((((~1787189168) & 1360184381) | 611517270) + ((1787189168 & 1426637867) | 612056018)) - 1771476931) ^ (1821115873 % 1010014811);
                                byte[] bArr = new byte[i13];
                                int i14 = 0;
                                while (i14 < bArrZza.length) {
                                    if (i14 % i13 == 0) {
                                        zzawfVar.zza(i14 >>> (i9 ^ i10), bArr);
                                    } else if (i14 == 0) {
                                        i14 = 0;
                                        zzawfVar.zza(i14 >>> (i9 ^ i10), bArr);
                                    }
                                    int i15 = i11 ^ i12;
                                    bArrZza[i14] = (byte) (((bArrZza[i14] ^ bArr[i14 % i13]) << i15) >> i15);
                                    i14++;
                                }
                                zzaxeVar4.zzb.zzb(zzaxj.zzd(zzawn.zze(bArrZza)));
                                return Optional.empty();
                            case 11:
                                zzaxa zzaxaVar12 = ((zzaxe) obj).zzb;
                                double dZzq = zzaxaVar12.zzc().zzq();
                                double dZzq2 = zzaxaVar12.zzc().zzq();
                                if (dZzq == 0.0d) {
                                    zzavtVar2 = zzavt.zzF;
                                    return Optional.of(zzavtVar2);
                                }
                                zzaxaVar12.zzb(zzaxj.zzc(dZzq2 / dZzq));
                                return Optional.empty();
                            case 12:
                                zzaxa zzaxaVar13 = ((zzaxe) obj).zzb;
                                long jZzm3 = zzaxaVar13.zzc().zzm();
                                long jZzm4 = zzaxaVar13.zzc().zzm();
                                if (jZzm3 == 0) {
                                    zzavtVar2 = zzavt.zzF;
                                    return Optional.of(zzavtVar2);
                                }
                                zzaxaVar13.zzb(zzaxj.zzb(jZzm4 / jZzm3));
                                return Optional.empty();
                            case 13:
                                try {
                                    ((zzaxe) obj).zzb.zzc();
                                    return Optional.empty();
                                } catch (zzawy unused6) {
                                    zzavtVar = zzavt.zzA;
                                    return Optional.of(zzavtVar);
                                }
                            case 14:
                                zzaxe zzaxeVar5 = (zzaxe) obj;
                                long jZzm5 = zzaxeVar5.zzb.zzc().zzm();
                                zzaxa zzaxaVar14 = zzaxeVar5.zzb;
                                zzaxaVar14.zzb(zzaxj.zzj(zzaxaVar14.zzd(jZzm5)));
                                return Optional.empty();
                            case 15:
                                zzaxe zzaxeVar6 = (zzaxe) obj;
                                long jZzm6 = zzaxeVar6.zzc.zzb().zzb + zzaxeVar6.zzb.zzc().zzm();
                                zzaxa zzaxaVar15 = zzaxeVar6.zzb;
                                zzaxaVar15.zzb(zzaxj.zzj(zzaxaVar15.zzd(-jZzm6)));
                                return Optional.empty();
                            case 16:
                                zzaxe zzaxeVar7 = (zzaxe) obj;
                                long jZze2 = zzaxeVar7.zzc.zzb().zzb + zzaxeVar7.zzd.zze();
                                zzaxa zzaxaVar16 = zzaxeVar7.zzb;
                                zzaxaVar16.zzb(zzaxj.zzj(zzaxaVar16.zzd(-jZze2)));
                                return Optional.empty();
                            case 17:
                                try {
                                    zzaxa zzaxaVar17 = ((zzaxe) obj).zzb;
                                    if (new zzaxf(true).compare(zzaxaVar17.zzc(), zzaxaVar17.zzc()) != 0) {
                                        j = 0;
                                    }
                                    zzaxaVar17.zzb(zzaxj.zzb(j));
                                    return Optional.empty();
                                } catch (IllegalArgumentException unused7) {
                                    zzavtVar = zzavt.zzd;
                                    return Optional.of(zzavtVar);
                                }
                            case 18:
                                try {
                                    zzaxa zzaxaVar18 = ((zzaxe) obj).zzb;
                                    String strZzc = zzaxaVar18.zzc().zzn().zzc();
                                    switch (strZzc.hashCode()) {
                                        case -1325958191:
                                            if (strZzc.equals("double")) {
                                                cls = Double.TYPE;
                                            } else {
                                                cls = Class.forName(strZzc);
                                            }
                                            break;
                                        case 104431:
                                            if (strZzc.equals("int")) {
                                                cls = Integer.TYPE;
                                            } else {
                                                cls = Class.forName(strZzc);
                                            }
                                            break;
                                        case 3039496:
                                            if (strZzc.equals("byte")) {
                                                cls = Byte.TYPE;
                                            } else {
                                                cls = Class.forName(strZzc);
                                            }
                                            break;
                                        case 3052374:
                                            if (strZzc.equals("char")) {
                                                cls = Character.TYPE;
                                            } else {
                                                cls = Class.forName(strZzc);
                                            }
                                            break;
                                        case 3327612:
                                            if (strZzc.equals("long")) {
                                                cls = Long.TYPE;
                                            } else {
                                                cls = Class.forName(strZzc);
                                            }
                                            break;
                                        case 3625364:
                                            if (!strZzc.equals("void")) {
                                                cls = Class.forName(strZzc);
                                            }
                                            break;
                                        case 64711720:
                                            if (strZzc.equals("boolean")) {
                                                cls = Boolean.TYPE;
                                            } else {
                                                cls = Class.forName(strZzc);
                                            }
                                            break;
                                        case 97526364:
                                            if (strZzc.equals("float")) {
                                                cls = Float.TYPE;
                                            } else {
                                                cls = Class.forName(strZzc);
                                            }
                                            break;
                                        case 109413500:
                                            if (strZzc.equals("short")) {
                                                cls = Short.TYPE;
                                            } else {
                                                cls = Class.forName(strZzc);
                                            }
                                            break;
                                        default:
                                            cls = Class.forName(strZzc);
                                            break;
                                    }
                                    zzaxaVar18.zzb(zzaxj.zza(cls));
                                    return Optional.empty();
                                } catch (zzaxg unused8) {
                                    zzavtVar = zzavt.zzl;
                                    return Optional.of(zzavtVar);
                                } catch (ClassNotFoundException unused9) {
                                    zzavtVar = zzavt.zzm;
                                    return Optional.of(zzavtVar);
                                }
                            case 19:
                                try {
                                    zzaxa zzaxaVar19 = ((zzaxe) obj).zzb;
                                    List listZzo3 = zzaxaVar19.zzc().zzo();
                                    Class<?>[] clsArr = new Class[listZzo3.size()];
                                    while (true) {
                                        if (i3 >= listZzo3.size()) {
                                            String strZzc2 = zzaxaVar19.zzc().zzn().zzc();
                                            Object objZzl2 = zzaxaVar19.zzc().zzl();
                                            if (!(objZzl2 instanceof Class)) {
                                                break;
                                            }
                                            zzaxaVar19.zzb(zzaxj.zza(((Class) objZzl2).getMethod(strZzc2, clsArr)));
                                            return Optional.empty();
                                        }
                                        Object objZzl3 = ((zzaxj) listZzo3.get(i3)).zzl();
                                        if (!(objZzl3 instanceof Class)) {
                                            break;
                                        }
                                        clsArr[i3] = (Class) objZzl3;
                                        i3++;
                                    }
                                    return Optional.of(zzavt.zzn);
                                } catch (zzaxg unused10) {
                                    zzavtVar = zzavt.zzn;
                                    return Optional.of(zzavtVar);
                                } catch (NoSuchMethodException unused11) {
                                    zzavtVar = zzavt.zzo;
                                    return Optional.of(zzavtVar);
                                } catch (SecurityException unused12) {
                                    zzavtVar = zzavt.zzC;
                                    return Optional.of(zzavtVar);
                                }
                            default:
                                int i16 = ((((~306851320) & 2040670728) | 1372152390) + ((306851320 & (-1473639347)) | (-2036492681))) - 244167092;
                                int i17 = 1764892438 % 764851988;
                                zzaxa zzaxaVar20 = ((zzaxe) obj).zzb;
                                long jZzm7 = zzaxaVar20.zzc().zzm();
                                zzaxj zzaxjVarZzc = zzaxaVar20.zzc();
                                zzaxj zzaxjVarZzc2 = zzaxaVar20.zzc();
                                int i18 = zzaxjVarZzc2.zza;
                                int i19 = (i16 ^ i17) + i18;
                                if (i18 == 0) {
                                    throw null;
                                }
                                if (i19 == 3) {
                                    zzawn zzawnVarZzn3 = zzaxjVarZzc2.zzn();
                                    int i20 = ((((~284327308) & 44384696) | 1708231444) + ((284327308 & 1647591593) | 1951966997)) - (-1088446899);
                                    int i21 = 2085308422 % 531900034;
                                    if (jZzm7 < 0) {
                                        jZzm7 += (long) zzawnVarZzn3.zza.length;
                                    }
                                    if (zzaxjVarZzc.zza != (i20 ^ i21)) {
                                        throw new zzaxg();
                                    }
                                    if (jZzm7 >= 0 && jZzm7 < zzawnVarZzn3.zza.length) {
                                        char cCharAt = zzawnVarZzn3.zzc().charAt((int) jZzm7);
                                        StringBuilder sb = new StringBuilder(String.valueOf(cCharAt).length());
                                        sb.append(cCharAt);
                                        zzaxjVarZzc = zzaxj.zzd(zzawn.zzf(sb.toString()));
                                    }
                                } else {
                                    if (i19 != 4) {
                                        throw new zzaxg();
                                    }
                                    List listZzo4 = zzaxjVarZzc2.zzo();
                                    if (jZzm7 < 0) {
                                        jZzm7 += (long) listZzo4.size();
                                    }
                                    if (jZzm7 >= 0 && jZzm7 < listZzo4.size()) {
                                        zzaxjVarZzc = (zzaxj) listZzo4.get((int) jZzm7);
                                    }
                                }
                                zzaxaVar20.zzb(zzaxjVarZzc);
                                return Optional.empty();
                        }
                    } catch (zzawz e) {
                        throw new AssertionError(zzawl.zza("CEiv6BFfPnitUE+D"), e);
                    }
                } catch (zzawy unused13) {
                    zzavtVar = zzavt.zzf;
                }
            } catch (zzawp | zzawr | zzaxg unused14) {
                zzavtVar = zzavt.zzy;
            }
        } catch (zzaww | zzawy unused15) {
            zzavtVar = zzavt.zzx;
        }
    }
}
