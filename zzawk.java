package com.google.android.gms.internal.ads;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class zzawk implements zzaxb {
    public static final /* synthetic */ zzawk zza;
    public static final /* synthetic */ zzawk zzb;
    public static final /* synthetic */ zzawk zzc;
    public static final /* synthetic */ zzawk zzd;
    public static final /* synthetic */ zzawk zze;
    public static final /* synthetic */ zzawk zzf;
    public static final /* synthetic */ zzawk zzg;
    public static final /* synthetic */ zzawk zzh;
    public static final /* synthetic */ zzawk zzi;
    public static final /* synthetic */ zzawk zzj;
    public static final /* synthetic */ zzawk zzk;
    public static final /* synthetic */ zzawk zzl;
    public static final /* synthetic */ zzawk zzm;
    public static final /* synthetic */ zzawk zzn;
    public static final /* synthetic */ zzawk zzo;
    public static final /* synthetic */ zzawk zzp;
    private final /* synthetic */ int zzq;

    static {
        int i2 = (((((~358984857) & 11257432) | 369424399) + ((358984857 & 615188052) | 873771151)) - 1245366369) ^ (1985433483 % 395279207);
        int i3 = (((((~1402492972) & 1009329808) | 1643537068) + ((1402492972 & 503911450) | 580170602)) - (-2136216298)) ^ (1489001354 % 953691761);
        int i4 = (((((~1389079342) & 405954790) | 5768193) + ((1389079342 & 967468022) | 1640566552)) - 1618010502) ^ (1588695568 % 1155465115);
        int i5 = (((((~1666231349) & 289538432) | 621649449) + ((1666231349 & 406985104) | 264059443)) - 1093855303) ^ (1698487330 % 272312086);
        int i6 = (((((~1953161956) & 2021553924) | 1308628610) + ((1953161956 & 813590916) | 134225131)) - 2074905685) ^ (1172063133 % 990526343);
        int i7 = (((((~1889804310) & 69748745) | 707083896) + ((1889804310 & 604795185) | 951435262)) - 1284100923) ^ (1663080928 % 610506582);
        int i8 = (((((~279121308) & 136482862) | 293951273) + ((279121308 & 1302561302) | 1440046744)) - 1857458389) ^ (1404515797 % 695748720);
        int i9 = (((((~1460082195) & 849562858) | 543970048) + ((1460082195 & 381881578) | 1279262981)) - 1872584419) ^ (1122336503 % 861109485);
        int i10 = (((((~70788355) & 1377181904) | 713084892) + ((70788355 & 1410740224) | 99160279)) - 1955016785) ^ (1156541312 % 318561886);
        int i11 = (((((~12895151) & 1277237303) | 185162640) + ((12895151 & 1411547303) | 306429832)) - 1475739783) ^ (1498617647 % 669908538);
        int i12 = (((((~1566288819) & 1018167620) | 793479703) + ((1566288819 & 284165456) | 1648575546)) - (-1895196318)) ^ (846942590 % 524688209);
        int i13 = (((((~1540846267) & 571107379) | 1484708373) + ((1540846267 & 709108258) | 1568035525)) - (-834164565)) ^ (2037335344 % 1874960596);
        zzp = new zzawk((((((~1245644428) & 268473430) | 2019232319) + ((1245644428 & 2266696) | 1693582250)) - (-827594116)) ^ (1308581515 % 354367395));
        zzo = new zzawk((((((~464837581) & 1181588952) | 603091067) + ((464837581 & 1544523140) | 967967255)) - (-2124025763)) ^ (1295815494 % 753959819));
        zzn = new zzawk(i13);
        zzm = new zzawk(i4);
        zzl = new zzawk(i5);
        zzk = new zzawk(i6);
        zzj = new zzawk(i3);
        zzi = new zzawk(i7);
        zzh = new zzawk(i8);
        zzg = new zzawk(i9);
        zzf = new zzawk(i2);
        zze = new zzawk(i10);
        zzd = new zzawk(i11);
        zzc = new zzawk(i12);
        zzb = new zzawk(1);
        zza = new zzawk(0);
    }

    private /* synthetic */ zzawk(int i2) {
        this.zzq = i2;
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        zzavt zzavtVar;
        zzaxj zzaxjVarZzc;
        int i2 = ((((~603123090) & 1079339320) | 204100681) + ((603123090 & 1131784560) | 52466888)) - 1316176740;
        int i3 = 1216803069 % 33252481;
        try {
            try {
                try {
                    try {
                        try {
                            switch (this.zzq) {
                                case 0:
                                    return ((zzaxe) obj).zza();
                                case 1:
                                    try {
                                        zzaxa zzaxaVar = ((zzaxe) obj).zzb;
                                        long jZzm = zzaxaVar.zzc().zzm();
                                        zzaxj zzaxjVarZzc2 = zzaxaVar.zzc();
                                        List listZzo = zzaxjVarZzc2.zzo();
                                        if (jZzm < 0) {
                                            jZzm += (long) listZzo.size();
                                        }
                                        if (jZzm < 0 || jZzm >= listZzo.size()) {
                                            throw new zzaxh();
                                        }
                                        listZzo.remove((int) jZzm);
                                        zzaxaVar.zzb(zzaxjVarZzc2);
                                        return Optional.empty();
                                    } catch (zzaxh unused) {
                                        zzavtVar = zzavt.zzI;
                                    }
                                    break;
                                case 2:
                                    zzaxe zzaxeVar = (zzaxe) obj;
                                    zzaxa zzaxaVar2 = zzaxeVar.zzb;
                                    zzaxj zzaxjVarZzc3 = zzaxaVar2.zzc();
                                    zzawn zzawnVarZzn = zzaxaVar2.zzc().zzn();
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    zzaxjVarZzc3.zzk(byteArrayOutputStream);
                                    zzaxeVar.zzb.zzb(zzaxj.zzd(zzawnVarZzn.zzd(zzawn.zze(byteArrayOutputStream.toByteArray()))));
                                    return Optional.empty();
                                case 3:
                                    zzaxe zzaxeVar2 = (zzaxe) obj;
                                    zzaxa zzaxaVar3 = zzaxeVar2.zzb;
                                    zzaxj zzaxjVarZzc4 = zzaxaVar3.zzc();
                                    zzawn zzawnVarZzn2 = zzaxaVar3.zzc().zzn();
                                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                                    zzawj.zzb(zzaxjVarZzc4.zzm(), new zzaxi(byteArrayOutputStream2, i2 ^ i3), false);
                                    zzaxeVar2.zzb.zzb(zzaxj.zzd(zzawnVarZzn2.zzd(zzawn.zze(byteArrayOutputStream2.toByteArray()))));
                                    return Optional.empty();
                                case 4:
                                    zzaxe zzaxeVar3 = (zzaxe) obj;
                                    zzaxeVar3.zzb.zze(-(zzaxeVar3.zzc.zzb().zzb + zzaxeVar3.zzd.zze()), zzaxeVar3.zzb.zzc());
                                    return Optional.empty();
                                case 5:
                                    zzaxa zzaxaVar4 = ((zzaxe) obj).zzb;
                                    zzaxaVar4.zzb(zzaxj.zzb(zzaxaVar4.zzc().zzm() << ((int) zzaxaVar4.zzc().zzm())));
                                    return Optional.empty();
                                case 6:
                                    zzaxa zzaxaVar5 = ((zzaxe) obj).zzb;
                                    zzaxaVar5.zzb(zzaxj.zzb(zzaxaVar5.zzc().zzm() >>> ((int) zzaxaVar5.zzc().zzm())));
                                    return Optional.empty();
                                case 7:
                                    zzaxa zzaxaVar6 = ((zzaxe) obj).zzb;
                                    zzaxaVar6.zzb(zzaxj.zzc(zzaxaVar6.zzc().zzq() - zzaxaVar6.zzc().zzq()));
                                    return Optional.empty();
                                case 8:
                                    zzaxa zzaxaVar7 = ((zzaxe) obj).zzb;
                                    zzaxaVar7.zzb(zzaxj.zzb(zzaxaVar7.zzc().zzm() - zzaxaVar7.zzc().zzm()));
                                    return Optional.empty();
                                case 9:
                                    zzaxe zzaxeVar4 = (zzaxe) obj;
                                    zzaxa zzaxaVar8 = zzaxeVar4.zzb;
                                    long jZzm2 = zzaxaVar8.zzc().zzm();
                                    zzaxj zzaxjVarZzc5 = zzaxaVar8.zzc();
                                    zzaxa zzaxaVar9 = zzaxeVar4.zzb;
                                    zzaxj zzaxjVarZzd = zzaxaVar9.zzd(jZzm2);
                                    zzaxaVar9.zze(jZzm2, zzaxjVarZzc5);
                                    zzaxaVar9.zzb(zzaxjVarZzd);
                                    return Optional.empty();
                                case 10:
                                    zzaxe zzaxeVar5 = (zzaxe) obj;
                                    zzaxa zzaxaVar10 = zzaxeVar5.zzb;
                                    long jZzm3 = zzaxeVar5.zzc.zzb().zzb + zzaxaVar10.zzc().zzm();
                                    zzaxj zzaxjVarZzc6 = zzaxaVar10.zzc();
                                    zzaxa zzaxaVar11 = zzaxeVar5.zzb;
                                    long j = -jZzm3;
                                    zzaxj zzaxjVarZzd2 = zzaxaVar11.zzd(j);
                                    zzaxaVar11.zze(j, zzaxjVarZzc6);
                                    zzaxaVar11.zzb(zzaxjVarZzd2);
                                    return Optional.empty();
                                case 11:
                                    zzaxe zzaxeVar6 = (zzaxe) obj;
                                    long jZze = zzaxeVar6.zzc.zzb().zzb + zzaxeVar6.zzd.zze();
                                    zzaxj zzaxjVarZzc7 = zzaxeVar6.zzb.zzc();
                                    zzaxa zzaxaVar12 = zzaxeVar6.zzb;
                                    long j2 = -jZze;
                                    zzaxj zzaxjVarZzd3 = zzaxaVar12.zzd(j2);
                                    zzaxaVar12.zze(j2, zzaxjVarZzc7);
                                    zzaxaVar12.zzb(zzaxjVarZzd3);
                                    return Optional.empty();
                                case 12:
                                    zzaxe zzaxeVar7 = (zzaxe) obj;
                                    long jZzm4 = zzaxeVar7.zzb.zzc().zzm();
                                    try {
                                        zzaxa zzaxaVar13 = zzaxeVar7.zzb;
                                        int i4 = ((((~1349029729) & 1683806466) | 298308136) + ((1349029729 & (-199751405)) | (-1830723495))) - 438321650;
                                        int i5 = 1478326644 % 593443203;
                                        if (jZzm4 == 0) {
                                            zzaxjVarZzc = zzaxaVar13.zzc();
                                        } else {
                                            int iZza = zzaxaVar13.zza(jZzm4);
                                            zzaxaVar13.zzb += i4 ^ i5;
                                            zzaxjVarZzc = (zzaxj) zzaxaVar13.zza.remove(iZza);
                                        }
                                        zzaxaVar13.zzb(zzaxjVarZzc);
                                        return Optional.empty();
                                    } catch (zzawy unused2) {
                                        zzavtVar = zzavt.zzg;
                                    }
                                    break;
                                case 13:
                                    zzaxe zzaxeVar8 = (zzaxe) obj;
                                    try {
                                        zzaxa zzaxaVar14 = zzaxeVar8.zzb;
                                        long jZzm5 = zzaxaVar14.zzc().zzm();
                                        long jZzm6 = zzaxaVar14.zzc().zzm();
                                        zzawx zzawxVar = zzaxeVar8.zzc;
                                        zzaws zzawsVar = zzaxeVar8.zzd;
                                        zzawxVar.zza(zzawsVar.zzb(), jZzm6, zzawxVar.zzb().zzb);
                                        zzawsVar.zza(jZzm5);
                                        return Optional.empty();
                                    } catch (zzawq | zzawr unused3) {
                                        zzavtVar = zzavt.zzr;
                                    } catch (zzawv unused4) {
                                        zzavtVar = zzavt.zzB;
                                    } catch (zzaww unused5) {
                                        zzavtVar = zzavt.zzw;
                                    }
                                    break;
                                case 14:
                                    zzaxe zzaxeVar9 = (zzaxe) obj;
                                    try {
                                        zzaxeVar9.zzb.zzb(zzaxj.zzg(zzaxeVar9.zzb.zzc().zzl()));
                                        return Optional.empty();
                                    } catch (zzaxg unused6) {
                                        zzavtVar = zzavt.zzp;
                                    }
                                    break;
                                default:
                                    try {
                                        zzaxa zzaxaVar15 = ((zzaxe) obj).zzb;
                                        Iterator it = zzaxaVar15.zzc().zzo().iterator();
                                        while (it.hasNext()) {
                                            zzaxaVar15.zzb((zzaxj) it.next());
                                        }
                                        return Optional.empty();
                                    } catch (zzawz unused7) {
                                        zzavtVar = zzavt.zza;
                                    }
                                    break;
                            }
                        } catch (zzawy unused8) {
                            zzavtVar = zzavt.zzh;
                        }
                    } catch (zzawz e) {
                        e = e;
                        throw new AssertionError(zzawl.zza("CEiv6BFfPnitUE+D"), e);
                    }
                } catch (zzawp | zzawr | zzaxg unused9) {
                    zzavtVar = zzavt.zzy;
                }
            } catch (zzaww | zzawy unused10) {
                zzavtVar = zzavt.zzx;
            }
        } catch (zzaxg unused11) {
            zzavtVar = zzavt.zzk;
        } catch (IOException e2) {
            e = e2;
            throw new AssertionError(zzawl.zza("CEiv6BFfPnitUE+D"), e);
        }
        return Optional.of(zzavtVar);
    }
}
