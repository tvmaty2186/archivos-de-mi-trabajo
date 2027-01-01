package com.google.android.gms.internal.ads;

import defpackage.k5c;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class zzawh implements zzaxb {
    public static final /* synthetic */ zzawh zza;
    public static final /* synthetic */ zzawh zzb;
    public static final /* synthetic */ zzawh zzc;
    public static final /* synthetic */ zzawh zzd;
    public static final /* synthetic */ zzawh zze;
    public static final /* synthetic */ zzawh zzf;
    public static final /* synthetic */ zzawh zzg;
    public static final /* synthetic */ zzawh zzh;
    public static final /* synthetic */ zzawh zzi;
    public static final /* synthetic */ zzawh zzj;
    public static final /* synthetic */ zzawh zzk;
    public static final /* synthetic */ zzawh zzl;
    public static final /* synthetic */ zzawh zzm;
    public static final /* synthetic */ zzawh zzn;
    public static final /* synthetic */ zzawh zzo;
    public static final /* synthetic */ zzawh zzp;
    public static final /* synthetic */ zzawh zzq;
    public static final /* synthetic */ zzawh zzr;
    public static final /* synthetic */ zzawh zzs;
    public static final /* synthetic */ zzawh zzt;
    public static final /* synthetic */ zzawh zzu;
    private final /* synthetic */ int zzv;

    static {
        int i2 = (((((~574682290) & 203332142) | 828655825) + ((574682290 & 488280686) | 1367367889)) - 2039730118) ^ (1891066487 % 382926234);
        int i3 = (((((~138700754) & 1311190796) | 1098494210) + ((138700754 & 235277837) | 2126145)) - 1303500118) ^ (631340353 % 54449299);
        int i4 = (((((~429857344) & 761470753) | 244716435) + ((429857344 & 862030880) | 1585885407)) - (-1912977126)) ^ (1209597698 % 1200977805);
        int i5 = (((((~353056618) & 587352576) | 1209239528) + ((353056618 & 1728108930) | 1420269559)) - (-1847305937)) ^ (1896236448 % 1127167744);
        int i6 = (((((~899633766) & 123837830) | 368257288) + ((899633766 & 167810182) | 1023429240)) - 1335244442) ^ (2104001379 % 2013966848);
        int i7 = (((((~1451163042) & 1144033732) | 979119168) + ((1451163042 & 1142985108) | 17523737)) - 1635219142) ^ (1178835412 % 674426555);
        int i8 = (((((~2129768394) & 1627076842) | 1930240353) + ((2129768394 & 384997514) | 369722160)) - (-1995771891)) ^ (1450967523 % 42186306);
        zzu = new zzawh((((((~880944650) & 1717883648) | 10231720) + ((880944650 & 1718140932) | 277359766)) - 1470954277) ^ (2122533302 % 1588279465));
        zzt = new zzawh((((((~2105342203) & 63587109) | 1700430907) + ((2105342203 & 42025732) | 358031402)) - 2053339984) ^ (1059789835 % 1012707329));
        zzs = new zzawh((((((~217704412) & 144255288) | 1174857666) + ((217704412 & 1788447288) | 1667270208)) - (-1441824169)) ^ (1234644696 % 220282619));
        zzr = new zzawh(i8);
        zzq = new zzawh(i5);
        zzp = new zzawh(i6);
        zzawh zzawhVar = new zzawh(i7);
        int i9 = (((((~363159161) & 562794784) | 672605403) + ((363159161 & 25727904) | 2081572569)) - (-1616076716)) ^ (912078408 % 135177290);
        int i10 = (((((~1362243428) & 18451060) | 1179867339) + ((1362243428 & 558662325) | 550966467)) - 1623872455) ^ (1106211926 % 327305250);
        int i11 = (((((~1725362297) & 1360741300) | 1109702041) + ((1725362297 & 354116135) | 1147188355)) - (-1834394863)) ^ (1760481135 % 279527351);
        int i12 = (((((~167368542) & 67146177) | 1656237739) + ((167368542 & 1145098568) | 1113671327)) - (-1733089599)) ^ (1999038585 % 574620392);
        int i13 = (((((~1855103807) & 659964675) | 1290440236) + ((1855103807 & 588562691) | 482511980)) - 1987315200) ^ (988506952 % 614340012);
        int i14 = (((((~309667127) & 3230344) | 101519449) + ((309667127 & 607439488) | 793023522)) - 846909944) ^ (1953534826 % 1902736997);
        int i15 = (((((~682736626) & 1985796848) | 208315317) + ((682736626 & 1922324801) | 8464129)) - 2089727599) ^ (649022765 % 608034986);
        int i16 = (((((~2068224547) & 575179716) | 1587938398) + ((2068224547 & 1013484418) | 1605526586)) - (-1152499266)) ^ (1603386966 % 1010764797);
        int i17 = (((((~1281944976) & 1463473736) | 847256033) + ((1281944976 & 1698424328) | 948255187)) - (-1974214194)) ^ (1727952741 % 1091714937);
        zzo = zzawhVar;
        zzn = new zzawh(i4);
        zzm = new zzawh(i9);
        zzl = new zzawh(i10);
        zzk = new zzawh(i11);
        zzj = new zzawh(i3);
        zzi = new zzawh(i12);
        zzh = new zzawh(i13);
        zzg = new zzawh(i14);
        zzf = new zzawh(i2);
        zze = new zzawh(i15);
        zzd = new zzawh(i16);
        zzc = new zzawh(i17);
        zzb = new zzawh(1);
        zza = new zzawh(0);
    }

    private /* synthetic */ zzawh(int i2) {
        this.zzv = i2;
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        zzavt zzavtVar;
        long j = 1;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        switch (this.zzv) {
                                            case 0:
                                                zzaxe zzaxeVar = (zzaxe) obj;
                                                zzaxa zzaxaVar = zzaxeVar.zzb;
                                                long jZzm = zzaxaVar.zzc().zzm();
                                                if (zzaxaVar.zzc().zzm() != 0) {
                                                    zzaxeVar.zzd.zza(jZzm);
                                                }
                                                return Optional.empty();
                                            case 1:
                                                try {
                                                    zzaxa zzaxaVar2 = ((zzaxe) obj).zzb;
                                                    long jZzm2 = zzaxaVar2.zzc().zzm();
                                                    zzaxj zzaxjVarZzc = zzaxaVar2.zzc();
                                                    zzaxj zzaxjVarZzc2 = zzaxaVar2.zzc();
                                                    List listZzo = zzaxjVarZzc2.zzo();
                                                    if (jZzm2 < 0) {
                                                        jZzm2 += (long) (listZzo.size() + 1);
                                                    }
                                                    if (jZzm2 < 0 || jZzm2 >= listZzo.size() + 1) {
                                                        throw new zzaxh();
                                                    }
                                                    listZzo.add((int) jZzm2, zzaxjVarZzc);
                                                    zzaxaVar2.zzb(zzaxjVarZzc2);
                                                    return Optional.empty();
                                                } catch (zzaxh unused) {
                                                    zzavtVar = zzavt.zzI;
                                                }
                                                break;
                                            case 2:
                                                zzaxe zzaxeVar2 = (zzaxe) obj;
                                                zzaxa zzaxaVar3 = zzaxeVar2.zzb;
                                                long jZzm3 = zzaxaVar3.zzc().zzm();
                                                if (zzaxaVar3.zzc().zzm() == 0) {
                                                    zzaxeVar2.zzd.zza(jZzm3);
                                                }
                                                return Optional.empty();
                                            case 3:
                                                zzaxa zzaxaVar4 = ((zzaxe) obj).zzb;
                                                zzaxaVar4.zzb(zzaxj.zzb(zzaxaVar4.zzc().zzo().size()));
                                                return Optional.empty();
                                            case 4:
                                                zzaxa zzaxaVar5 = ((zzaxe) obj).zzb;
                                                zzaxaVar5.zzb(zzaxj.zzb(zzaxaVar5.zzc().zzn().zza.length));
                                                return Optional.empty();
                                            case 5:
                                                zzaxa zzaxaVar6 = ((zzaxe) obj).zzb;
                                                zzaxaVar6.zzb(zzaxj.zzc(Math.log(zzaxaVar6.zzc().zzq())));
                                                return Optional.empty();
                                            case 6:
                                                zzaxa zzaxaVar7 = ((zzaxe) obj).zzb;
                                                long jZzm4 = zzaxaVar7.zzc().zzm();
                                                long jZzm5 = zzaxaVar7.zzc().zzm();
                                                if (jZzm4 == 0 || jZzm5 == 0) {
                                                    j = 0;
                                                }
                                                zzaxaVar7.zzb(zzaxj.zzb(j));
                                                return Optional.empty();
                                            case 7:
                                                zzaxa zzaxaVar8 = ((zzaxe) obj).zzb;
                                                if (zzaxaVar8.zzc().zzm() != 0) {
                                                    j = 0;
                                                }
                                                zzaxaVar8.zzb(zzaxj.zzb(j));
                                                return Optional.empty();
                                            case 8:
                                                zzaxa zzaxaVar9 = ((zzaxe) obj).zzb;
                                                long jZzm6 = zzaxaVar9.zzc().zzm();
                                                long jZzm7 = zzaxaVar9.zzc().zzm();
                                                if (jZzm6 == 0 && jZzm7 == 0) {
                                                    j = 0;
                                                }
                                                zzaxaVar9.zzb(zzaxj.zzb(j));
                                                return Optional.empty();
                                            case 9:
                                                zzaxe zzaxeVar3 = (zzaxe) obj;
                                                zzaxa zzaxaVar10 = zzaxeVar3.zzb;
                                                try {
                                                    int iCompare = new zzaxf(false).compare(zzaxaVar10.zzc(), zzaxaVar10.zzc());
                                                    zzaxa zzaxaVar11 = zzaxeVar3.zzb;
                                                    if (iCompare >= 0) {
                                                        j = 0;
                                                    }
                                                    zzaxaVar11.zzb(zzaxj.zzb(j));
                                                    return Optional.empty();
                                                } catch (IllegalArgumentException unused2) {
                                                    return Optional.of(zzavt.zzd);
                                                }
                                            case 10:
                                                int[] iArr = {1944216249, 348137722, 926438168, 13122018, 1882968836, -1273372307, 246144337, 1723705710, 1677157265};
                                                int i2 = iArr[0];
                                                int i3 = iArr[1];
                                                int i4 = iArr[2];
                                                int i5 = iArr[3];
                                                int i6 = iArr[4];
                                                int i7 = iArr[5];
                                                int i8 = iArr[6];
                                                int i9 = iArr[7];
                                                int iB = k5c.B((i3 & (~i2)) | i4, (i2 & i5) | i6, i7, i8);
                                                int i10 = i9 % 1677157265;
                                                zzaxe zzaxeVar4 = (zzaxe) obj;
                                                try {
                                                    zzaxa zzaxaVar12 = zzaxeVar4.zzb;
                                                    long jZzm8 = zzaxaVar12.zzc().zzm();
                                                    zzavz zzavzVar = zzaxeVar4.zza;
                                                    zzaxa zzaxaVar13 = new zzaxa(i10 ^ iB);
                                                    for (int i11 = 0; i11 < zzaxaVar12.zzb; i11++) {
                                                        try {
                                                            zzaxaVar13.zzb(zzaxj.zzj((zzaxj) zzaxaVar12.zza.get(i11)));
                                                        } catch (zzawz e) {
                                                            throw new AssertionError(zzawl.zza("CEiv6BFfPnitUE+D"), e);
                                                        }
                                                    }
                                                    zzaws zzawsVar = zzaxeVar4.zzd;
                                                    new zzaxe(zzavzVar, zzaxaVar13, new zzaws(zzawsVar.zzb, zzawsVar.zza, zzawsVar.zzc.zzc(), zzawsVar.zzd)).zzd.zza(jZzm8);
                                                    zzaxaVar12.zzb(zzaxj.zza(new zzawj()));
                                                    return Optional.empty();
                                                } catch (zzawq | zzawr unused3) {
                                                    zzavtVar = zzavt.zzt;
                                                }
                                                break;
                                            case 11:
                                                try {
                                                    zzaxa zzaxaVar14 = ((zzaxe) obj).zzb;
                                                    zzaxaVar14.zzb(zzaxj.zza(zzaxaVar14.zzc().zzi((Class) zzaxaVar14.zzc().zzl())));
                                                    return Optional.empty();
                                                } catch (zzaxg unused4) {
                                                    zzavtVar = zzavt.zzp;
                                                }
                                                break;
                                            case 12:
                                                zzaxa zzaxaVar15 = ((zzaxe) obj).zzb;
                                                long jZzm9 = zzaxaVar15.zzc().zzm();
                                                long jZzm10 = zzaxaVar15.zzc().zzm();
                                                if (jZzm9 == 0) {
                                                    return Optional.of(zzavt.zzF);
                                                }
                                                zzaxaVar15.zzb(zzaxj.zzb(jZzm10 % jZzm9));
                                                return Optional.empty();
                                            case 13:
                                                zzaxa zzaxaVar16 = ((zzaxe) obj).zzb;
                                                zzaxaVar16.zzb(zzaxj.zzc(zzaxaVar16.zzc().zzq() * zzaxaVar16.zzc().zzq()));
                                                return Optional.empty();
                                            case 14:
                                                zzaxa zzaxaVar17 = ((zzaxe) obj).zzb;
                                                zzaxaVar17.zzb(zzaxj.zzb(zzaxaVar17.zzc().zzm() * zzaxaVar17.zzc().zzm()));
                                                return Optional.empty();
                                            case 15:
                                                zzaxa zzaxaVar18 = ((zzaxe) obj).zzb;
                                                long jZzm11 = zzaxaVar18.zzc().zzm();
                                                ArrayList arrayList = new ArrayList();
                                                for (long j2 = 0; j2 < jZzm11; j2++) {
                                                    arrayList.add(zzaxaVar18.zzc());
                                                }
                                                Collections.reverse(arrayList);
                                                zzaxaVar18.zzb(zzaxj.zze(arrayList));
                                                return Optional.empty();
                                            case 16:
                                                zzaxa zzaxaVar19 = ((zzaxe) obj).zzb;
                                                zzaxaVar19.zzb(zzaxj.zzc(Math.pow(zzaxaVar19.zzc().zzq(), zzaxaVar19.zzc().zzq())));
                                                return Optional.empty();
                                            case 17:
                                                ((zzaxe) obj).zzb.zzb(zzaxj.zza(null));
                                                return Optional.empty();
                                            case 18:
                                                zzaxe zzaxeVar5 = (zzaxe) obj;
                                                ByteBuffer byteBufferWrap = ByteBuffer.wrap(zzaxeVar5.zzd.zzf((((((~1201162069L) & 403189074) | 1043752718) + ((1201162069 & 95979632) | 900760100)) - 1766798336) ^ (507611410 % 329370448)).zza());
                                                byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                                                zzaxeVar5.zzb.zzb(zzaxj.zzc(Double.longBitsToDouble(byteBufferWrap.getLong())));
                                                return Optional.empty();
                                            case 19:
                                                zzaxe zzaxeVar6 = (zzaxe) obj;
                                                zzaxeVar6.zzb.zzb(zzaxj.zzb(zzaxeVar6.zzd.zze()));
                                                return Optional.empty();
                                            default:
                                                long j3 = ((((~346030096L) & 203234088) | 575197286) + ((346030096 & 2352425736L) | 2745332883L)) - 1505840317;
                                                long j4 = 1246101662 % 372004513;
                                                long j5 = ((((~1810821955L) & 1747262537) | 563863662) + ((1810821955 & 1295301633) | 94020008)) - 1690999106;
                                                long j6 = 1675644664 % 749217043;
                                                zzaxe zzaxeVar7 = (zzaxe) obj;
                                                zzaws zzawsVar2 = zzaxeVar7.zzd;
                                                long jZze = zzawsVar2.zze();
                                                if (jZze >= 0 && jZze <= (j3 ^ j4)) {
                                                    if (((j5 ^ j6) & jZze) != 0) {
                                                        return Optional.of(zzavt.zze);
                                                    }
                                                    zzaxeVar7.zzb.zzb(zzaxj.zzd(zzawsVar2.zzf(jZze)));
                                                    return Optional.empty();
                                                }
                                                return Optional.of(zzavt.zzz);
                                        }
                                    } catch (zzawz unused5) {
                                        zzavtVar = zzavt.zza;
                                    }
                                } catch (zzawr unused6) {
                                    zzavtVar = zzavt.zzz;
                                }
                            } catch (zzawz e2) {
                                e = e2;
                                throw new AssertionError(zzawl.zza("CEiv6BFfPnitUE+D"), e);
                            }
                        } catch (zzawq | zzawr unused7) {
                            zzavtVar = zzavt.zzi;
                        }
                    } catch (zzawq e3) {
                        e = e3;
                        throw new AssertionError(zzawl.zza("CEiv6BFfPnitUE+D"), e);
                    }
                } catch (zzawy unused8) {
                    zzavtVar = zzavt.zzx;
                }
            } catch (zzawp unused9) {
                zzavtVar = zzavt.zzD;
            }
        } catch (zzaxg unused10) {
            zzavtVar = zzavt.zzy;
        }
        return Optional.of(zzavtVar);
    }
}
