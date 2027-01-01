package com.google.android.gms.internal.pal;

import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.dv9;
import defpackage.gx8;
import defpackage.k5c;
import defpackage.m53;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaei<T> implements zzaer<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzafs.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzaef zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzadt zzn;
    private final zzafi zzo;
    private final zzacn zzp;
    private final zzaek zzq;
    private final zzaea zzr;

    private zzaei(int[] iArr, Object[] objArr, int i2, int i3, zzaef zzaefVar, boolean z, boolean z2, int[] iArr2, int i4, int i5, zzaek zzaekVar, zzadt zzadtVar, zzafi zzafiVar, zzacn zzacnVar, zzaea zzaeaVar, byte[] bArr) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i2;
        this.zzf = i3;
        this.zzi = zzaefVar instanceof zzacz;
        this.zzj = z;
        boolean z3 = false;
        if (zzacnVar != null && zzacnVar.zzh(zzaefVar)) {
            z3 = true;
        }
        this.zzh = z3;
        this.zzk = iArr2;
        this.zzl = i4;
        this.zzm = i5;
        this.zzq = zzaekVar;
        this.zzn = zzadtVar;
        this.zzo = zzafiVar;
        this.zzp = zzacnVar;
        this.zzg = zzaefVar;
        this.zzr = zzaeaVar;
    }

    private final int zzA(int i2, int i3) {
        int length = (this.zzc.length / 3) - 1;
        while (i3 <= length) {
            int i4 = (length + i3) >>> 1;
            int i5 = i4 * 3;
            int i6 = this.zzc[i5];
            if (i2 == i6) {
                return i5;
            }
            if (i2 < i6) {
                length = i4 - 1;
            } else {
                i3 = i4 + 1;
            }
        }
        return -1;
    }

    private static int zzB(int i2) {
        return (i2 >>> 20) & 255;
    }

    private final int zzC(int i2) {
        return this.zzc[i2 + 1];
    }

    private static long zzD(Object obj, long j) {
        return ((Long) zzafs.zzf(obj, j)).longValue();
    }

    private final zzadd zzE(int i2) {
        int i3 = i2 / 3;
        return (zzadd) this.zzd[i3 + i3 + 1];
    }

    private final zzaer zzF(int i2) {
        int i3 = i2 / 3;
        int i4 = i3 + i3;
        zzaer zzaerVar = (zzaer) this.zzd[i4];
        if (zzaerVar != null) {
            return zzaerVar;
        }
        zzaer zzaerVarZzb = zzaen.zza().zzb((Class) this.zzd[i4 + 1]);
        this.zzd[i4] = zzaerVarZzb;
        return zzaerVarZzb;
    }

    private final Object zzG(Object obj, int i2, Object obj2, zzafi zzafiVar) {
        int i3 = this.zzc[i2];
        Object objZzf = zzafs.zzf(obj, zzC(i2) & 1048575);
        if (objZzf == null || zzE(i2) == null) {
            return obj2;
        }
        throw null;
    }

    private final Object zzH(int i2) {
        int i3 = i2 / 3;
        return this.zzd[i3 + i3];
    }

    private static Field zzI(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            m53.k(dv9.o("Field ", str, " for ", cls.getName(), " not found. Known fields are "), Arrays.toString(declaredFields));
            return null;
        }
    }

    private final void zzJ(Object obj, Object obj2, int i2) {
        long jZzC = zzC(i2) & 1048575;
        if (zzS(obj2, i2)) {
            Object objZzf = zzafs.zzf(obj, jZzC);
            Object objZzf2 = zzafs.zzf(obj2, jZzC);
            if (objZzf != null && objZzf2 != null) {
                zzafs.zzs(obj, jZzC, zzadg.zzg(objZzf, objZzf2));
                zzM(obj, i2);
            } else if (objZzf2 != null) {
                zzafs.zzs(obj, jZzC, objZzf2);
                zzM(obj, i2);
            }
        }
    }

    private final void zzK(Object obj, Object obj2, int i2) {
        int iZzC = zzC(i2);
        int i3 = this.zzc[i2];
        long j = iZzC & 1048575;
        if (zzV(obj2, i3, i2)) {
            Object objZzf = zzV(obj, i3, i2) ? zzafs.zzf(obj, j) : null;
            Object objZzf2 = zzafs.zzf(obj2, j);
            if (objZzf != null && objZzf2 != null) {
                zzafs.zzs(obj, j, zzadg.zzg(objZzf, objZzf2));
                zzN(obj, i3, i2);
            } else if (objZzf2 != null) {
                zzafs.zzs(obj, j, objZzf2);
                zzN(obj, i3, i2);
            }
        }
    }

    private final void zzL(Object obj, int i2, zzaeq zzaeqVar) throws IOException {
        if (zzR(i2)) {
            zzafs.zzs(obj, i2 & 1048575, zzaeqVar.zzu());
        } else if (this.zzi) {
            zzafs.zzs(obj, i2 & 1048575, zzaeqVar.zzt());
        } else {
            zzafs.zzs(obj, i2 & 1048575, zzaeqVar.zzp());
        }
    }

    private final void zzM(Object obj, int i2) {
        int iZzz = zzz(i2);
        long j = 1048575 & iZzz;
        if (j == 1048575) {
            return;
        }
        zzafs.zzq(obj, j, (1 << (iZzz >>> 20)) | zzafs.zzc(obj, j));
    }

    private final void zzN(Object obj, int i2, int i3) {
        zzafs.zzq(obj, zzz(i3) & 1048575, i2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final void zzO(Object obj, zzaga zzagaVar) throws IOException {
        int i2;
        boolean z;
        if (this.zzh) {
            this.zzp.zza(obj);
            throw null;
        }
        int length = this.zzc.length;
        Unsafe unsafe = zzb;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            int iZzC = zzC(i5);
            int[] iArr = this.zzc;
            int i7 = iArr[i5];
            int iZzB = zzB(iZzC);
            if (iZzB <= 17) {
                int i8 = iArr[i5 + 2];
                int i9 = i8 & i3;
                if (i9 != i4) {
                    i6 = unsafe.getInt(obj, i9);
                    i4 = i9;
                }
                i2 = 1 << (i8 >>> 20);
            } else {
                i2 = 0;
            }
            long j = iZzC & i3;
            switch (iZzB) {
                case 0:
                    if ((i6 & i2) != 0) {
                        zzagaVar.zzf(i7, zzafs.zza(obj, j));
                    }
                    break;
                case 1:
                    if ((i6 & i2) != 0) {
                        zzagaVar.zzo(i7, zzafs.zzb(obj, j));
                    }
                    break;
                case 2:
                    if ((i6 & i2) != 0) {
                        zzagaVar.zzt(i7, unsafe.getLong(obj, j));
                    }
                    break;
                case 3:
                    if ((i6 & i2) != 0) {
                        zzagaVar.zzJ(i7, unsafe.getLong(obj, j));
                    }
                    break;
                case 4:
                    if ((i6 & i2) != 0) {
                        zzagaVar.zzr(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 5:
                    if ((i6 & i2) != 0) {
                        zzagaVar.zzm(i7, unsafe.getLong(obj, j));
                    }
                    break;
                case 6:
                    if ((i6 & i2) != 0) {
                        zzagaVar.zzk(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 7:
                    if ((i6 & i2) != 0) {
                        zzagaVar.zzb(i7, zzafs.zzw(obj, j));
                    }
                    break;
                case 8:
                    if ((i6 & i2) != 0) {
                        zzX(i7, unsafe.getObject(obj, j), zzagaVar);
                    }
                    break;
                case 9:
                    if ((i6 & i2) != 0) {
                        zzagaVar.zzv(i7, unsafe.getObject(obj, j), zzF(i5));
                    }
                    break;
                case 10:
                    if ((i6 & i2) != 0) {
                        zzagaVar.zzd(i7, (zzaby) unsafe.getObject(obj, j));
                    }
                    break;
                case 11:
                    if ((i6 & i2) != 0) {
                        zzagaVar.zzH(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 12:
                    if ((i6 & i2) != 0) {
                        zzagaVar.zzi(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 13:
                    if ((i6 & i2) != 0) {
                        zzagaVar.zzw(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 14:
                    if ((i6 & i2) != 0) {
                        zzagaVar.zzy(i7, unsafe.getLong(obj, j));
                    }
                    break;
                case 15:
                    if ((i6 & i2) != 0) {
                        zzagaVar.zzA(i7, unsafe.getInt(obj, j));
                    }
                    break;
                case 16:
                    if ((i6 & i2) != 0) {
                        zzagaVar.zzC(i7, unsafe.getLong(obj, j));
                    }
                    break;
                case 17:
                    if ((i6 & i2) != 0) {
                        zzagaVar.zzq(i7, unsafe.getObject(obj, j), zzF(i5));
                    }
                    break;
                case 18:
                    zzaet.zzJ(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, false);
                    break;
                case 19:
                    zzaet.zzN(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, false);
                    break;
                case 20:
                    zzaet.zzQ(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, false);
                    break;
                case 21:
                    zzaet.zzY(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, false);
                    break;
                case 22:
                    zzaet.zzP(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, false);
                    break;
                case 23:
                    zzaet.zzM(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, false);
                    break;
                case 24:
                    zzaet.zzL(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, false);
                    break;
                case 25:
                    zzaet.zzH(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, false);
                    break;
                case 26:
                    zzaet.zzW(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar);
                    break;
                case 27:
                    zzaet.zzR(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, zzF(i5));
                    break;
                case 28:
                    zzaet.zzI(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar);
                    break;
                case 29:
                    z = false;
                    zzaet.zzX(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, false);
                    break;
                case 30:
                    z = false;
                    zzaet.zzK(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, false);
                    break;
                case 31:
                    z = false;
                    zzaet.zzS(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, false);
                    break;
                case 32:
                    z = false;
                    zzaet.zzT(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, false);
                    break;
                case 33:
                    z = false;
                    zzaet.zzU(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, false);
                    break;
                case 34:
                    z = false;
                    zzaet.zzV(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, false);
                    break;
                case 35:
                    zzaet.zzJ(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, true);
                    break;
                case 36:
                    zzaet.zzN(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, true);
                    break;
                case 37:
                    zzaet.zzQ(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, true);
                    break;
                case 38:
                    zzaet.zzY(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, true);
                    break;
                case 39:
                    zzaet.zzP(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, true);
                    break;
                case 40:
                    zzaet.zzM(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, true);
                    break;
                case 41:
                    zzaet.zzL(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, true);
                    break;
                case 42:
                    zzaet.zzH(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, true);
                    break;
                case 43:
                    zzaet.zzX(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, true);
                    break;
                case 44:
                    zzaet.zzK(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, true);
                    break;
                case 45:
                    zzaet.zzS(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, true);
                    break;
                case 46:
                    zzaet.zzT(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, true);
                    break;
                case 47:
                    zzaet.zzU(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, true);
                    break;
                case 48:
                    zzaet.zzV(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, true);
                    break;
                case 49:
                    zzaet.zzO(this.zzc[i5], (List) unsafe.getObject(obj, j), zzagaVar, zzF(i5));
                    break;
                case 50:
                    zzP(zzagaVar, i7, unsafe.getObject(obj, j), i5);
                    break;
                case 51:
                    if (zzV(obj, i7, i5)) {
                        zzagaVar.zzf(i7, zzo(obj, j));
                    }
                    break;
                case 52:
                    if (zzV(obj, i7, i5)) {
                        zzagaVar.zzo(i7, zzp(obj, j));
                    }
                    break;
                case 53:
                    if (zzV(obj, i7, i5)) {
                        zzagaVar.zzt(i7, zzD(obj, j));
                    }
                    break;
                case 54:
                    if (zzV(obj, i7, i5)) {
                        zzagaVar.zzJ(i7, zzD(obj, j));
                    }
                    break;
                case 55:
                    if (zzV(obj, i7, i5)) {
                        zzagaVar.zzr(i7, zzs(obj, j));
                    }
                    break;
                case 56:
                    if (zzV(obj, i7, i5)) {
                        zzagaVar.zzm(i7, zzD(obj, j));
                    }
                    break;
                case 57:
                    if (zzV(obj, i7, i5)) {
                        zzagaVar.zzk(i7, zzs(obj, j));
                    }
                    break;
                case 58:
                    if (zzV(obj, i7, i5)) {
                        zzagaVar.zzb(i7, zzW(obj, j));
                    }
                    break;
                case 59:
                    if (zzV(obj, i7, i5)) {
                        zzX(i7, unsafe.getObject(obj, j), zzagaVar);
                    }
                    break;
                case 60:
                    if (zzV(obj, i7, i5)) {
                        zzagaVar.zzv(i7, unsafe.getObject(obj, j), zzF(i5));
                    }
                    break;
                case 61:
                    if (zzV(obj, i7, i5)) {
                        zzagaVar.zzd(i7, (zzaby) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (zzV(obj, i7, i5)) {
                        zzagaVar.zzH(i7, zzs(obj, j));
                    }
                    break;
                case 63:
                    if (zzV(obj, i7, i5)) {
                        zzagaVar.zzi(i7, zzs(obj, j));
                    }
                    break;
                case 64:
                    if (zzV(obj, i7, i5)) {
                        zzagaVar.zzw(i7, zzs(obj, j));
                    }
                    break;
                case 65:
                    if (zzV(obj, i7, i5)) {
                        zzagaVar.zzy(i7, zzD(obj, j));
                    }
                    break;
                case 66:
                    if (zzV(obj, i7, i5)) {
                        zzagaVar.zzA(i7, zzs(obj, j));
                    }
                    break;
                case 67:
                    if (zzV(obj, i7, i5)) {
                        zzagaVar.zzC(i7, zzD(obj, j));
                    }
                    break;
                case 68:
                    if (zzV(obj, i7, i5)) {
                        zzagaVar.zzq(i7, unsafe.getObject(obj, j), zzF(i5));
                    }
                    break;
                default:
                    break;
            }
            i5 += 3;
            i3 = 1048575;
        }
        zzafi zzafiVar = this.zzo;
        zzafiVar.zzp(zzafiVar.zzd(obj), zzagaVar);
    }

    private final void zzP(zzaga zzagaVar, int i2, Object obj, int i3) throws IOException {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private final boolean zzQ(Object obj, Object obj2, int i2) {
        return zzS(obj, i2) == zzS(obj2, i2);
    }

    private static boolean zzR(int i2) {
        return (i2 & 536870912) != 0;
    }

    private final boolean zzS(Object obj, int i2) {
        int iZzz = zzz(i2);
        long j = iZzz & 1048575;
        if (j != 1048575) {
            return (zzafs.zzc(obj, j) & (1 << (iZzz >>> 20))) != 0;
        }
        int iZzC = zzC(i2);
        long j2 = iZzC & 1048575;
        switch (zzB(iZzC)) {
            case 0:
                return Double.doubleToRawLongBits(zzafs.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzafs.zzb(obj, j2)) != 0;
            case 2:
                return zzafs.zzd(obj, j2) != 0;
            case 3:
                return zzafs.zzd(obj, j2) != 0;
            case 4:
                return zzafs.zzc(obj, j2) != 0;
            case 5:
                return zzafs.zzd(obj, j2) != 0;
            case 6:
                return zzafs.zzc(obj, j2) != 0;
            case 7:
                return zzafs.zzw(obj, j2);
            case 8:
                Object objZzf = zzafs.zzf(obj, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzaby) {
                    return !zzaby.zzb.equals(objZzf);
                }
                gx8.c();
                return false;
            case 9:
                return zzafs.zzf(obj, j2) != null;
            case 10:
                return !zzaby.zzb.equals(zzafs.zzf(obj, j2));
            case 11:
                return zzafs.zzc(obj, j2) != 0;
            case 12:
                return zzafs.zzc(obj, j2) != 0;
            case 13:
                return zzafs.zzc(obj, j2) != 0;
            case 14:
                return zzafs.zzd(obj, j2) != 0;
            case 15:
                return zzafs.zzc(obj, j2) != 0;
            case 16:
                return zzafs.zzd(obj, j2) != 0;
            case 17:
                return zzafs.zzf(obj, j2) != null;
            default:
                gx8.c();
                return false;
        }
    }

    private final boolean zzT(Object obj, int i2, int i3, int i4, int i5) {
        if (i3 == 1048575) {
            return zzS(obj, i2);
        }
        return (i4 & i5) != 0;
    }

    private static boolean zzU(Object obj, int i2, zzaer zzaerVar) {
        return zzaerVar.zzl(zzafs.zzf(obj, i2 & 1048575));
    }

    private final boolean zzV(Object obj, int i2, int i3) {
        return zzafs.zzc(obj, (long) (zzz(i3) & 1048575)) == i2;
    }

    private static boolean zzW(Object obj, long j) {
        return ((Boolean) zzafs.zzf(obj, j)).booleanValue();
    }

    private static final void zzX(int i2, Object obj, zzaga zzagaVar) throws IOException {
        if (obj instanceof String) {
            zzagaVar.zzF(i2, (String) obj);
        } else {
            zzagaVar.zzd(i2, (zzaby) obj);
        }
    }

    public static zzafj zzd(Object obj) {
        zzacz zzaczVar = (zzacz) obj;
        zzafj zzafjVar = zzaczVar.zzc;
        if (zzafjVar != zzafj.zzc()) {
            return zzafjVar;
        }
        zzafj zzafjVarZze = zzafj.zze();
        zzaczVar.zzc = zzafjVarZze;
        return zzafjVarZze;
    }

    public static zzaei zzm(Class cls, zzaec zzaecVar, zzaek zzaekVar, zzadt zzadtVar, zzafi zzafiVar, zzacn zzacnVar, zzaea zzaeaVar) {
        if (zzaecVar instanceof zzaep) {
            return zzn((zzaep) zzaecVar, zzaekVar, zzadtVar, zzafiVar, zzacnVar, zzaeaVar);
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0260  */
    /* JADX WARN: Code duplicated, block: B:124:0x0263  */
    /* JADX WARN: Code duplicated, block: B:127:0x027c  */
    /* JADX WARN: Code duplicated, block: B:128:0x027f  */
    /* JADX WARN: Code duplicated, block: B:162:0x033d  */
    /* JADX WARN: Code duplicated, block: B:177:0x038e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0399  */
    public static zzaei zzn(zzaep zzaepVar, zzaek zzaekVar, zzadt zzadtVar, zzafi zzafiVar, zzacn zzacnVar, zzaea zzaeaVar) {
        int i2;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        char cCharAt;
        int i7;
        char cCharAt2;
        int i8;
        char cCharAt3;
        int i9;
        char cCharAt4;
        int i10;
        char cCharAt5;
        int i11;
        char cCharAt6;
        int i12;
        char cCharAt7;
        int i13;
        char cCharAt8;
        int i14;
        int i15;
        int i16;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i17;
        int i18;
        int i19;
        int i20;
        Field fieldZzI;
        int i21;
        char cCharAt9;
        int i22;
        int i23;
        int i24;
        int i25;
        Object obj;
        Field fieldZzI2;
        int i26;
        Object obj2;
        Field fieldZzI3;
        int i27;
        char cCharAt10;
        int i28;
        int i29;
        char cCharAt11;
        int i30;
        char cCharAt12;
        int i31;
        char cCharAt13;
        boolean z = zzaepVar.zzc() == 2;
        String strZzd = zzaepVar.zzd();
        int length = strZzd.length();
        int i32 = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i33 = 1;
            while (true) {
                i2 = i33 + 1;
                if (strZzd.charAt(i33) < 55296) {
                    break;
                }
                i33 = i2;
            }
        } else {
            i2 = 1;
        }
        int i34 = i2 + 1;
        int iCharAt5 = strZzd.charAt(i2);
        if (iCharAt5 >= 55296) {
            int i35 = iCharAt5 & 8191;
            int i36 = 13;
            while (true) {
                i31 = i34 + 1;
                cCharAt13 = strZzd.charAt(i34);
                if (cCharAt13 < 55296) {
                    break;
                }
                i35 |= (cCharAt13 & 8191) << i36;
                i36 += 13;
                i34 = i31;
            }
            iCharAt5 = i35 | (cCharAt13 << i36);
            i34 = i31;
        }
        if (iCharAt5 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            iCharAt3 = 0;
            i4 = 0;
            iCharAt4 = 0;
            i3 = 0;
            iArr = zza;
            i5 = 0;
        } else {
            int i37 = i34 + 1;
            int iCharAt6 = strZzd.charAt(i34);
            if (iCharAt6 >= 55296) {
                int i38 = iCharAt6 & 8191;
                int i39 = 13;
                while (true) {
                    i13 = i37 + 1;
                    cCharAt8 = strZzd.charAt(i37);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt8 & 8191) << i39;
                    i39 += 13;
                    i37 = i13;
                }
                iCharAt6 = i38 | (cCharAt8 << i39);
                i37 = i13;
            }
            int i40 = i37 + 1;
            int iCharAt7 = strZzd.charAt(i37);
            if (iCharAt7 >= 55296) {
                int i41 = iCharAt7 & 8191;
                int i42 = 13;
                while (true) {
                    i12 = i40 + 1;
                    cCharAt7 = strZzd.charAt(i40);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt7 & 8191) << i42;
                    i42 += 13;
                    i40 = i12;
                }
                iCharAt7 = i41 | (cCharAt7 << i42);
                i40 = i12;
            }
            int i43 = i40 + 1;
            iCharAt = strZzd.charAt(i40);
            if (iCharAt >= 55296) {
                int i44 = iCharAt & 8191;
                int i45 = 13;
                while (true) {
                    i11 = i43 + 1;
                    cCharAt6 = strZzd.charAt(i43);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt6 & 8191) << i45;
                    i45 += 13;
                    i43 = i11;
                }
                iCharAt = i44 | (cCharAt6 << i45);
                i43 = i11;
            }
            int i46 = i43 + 1;
            iCharAt2 = strZzd.charAt(i43);
            if (iCharAt2 >= 55296) {
                int i47 = iCharAt2 & 8191;
                int i48 = 13;
                while (true) {
                    i10 = i46 + 1;
                    cCharAt5 = strZzd.charAt(i46);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt5 & 8191) << i48;
                    i48 += 13;
                    i46 = i10;
                }
                iCharAt2 = i47 | (cCharAt5 << i48);
                i46 = i10;
            }
            int i49 = i46 + 1;
            iCharAt3 = strZzd.charAt(i46);
            if (iCharAt3 >= 55296) {
                int i50 = iCharAt3 & 8191;
                int i51 = 13;
                while (true) {
                    i9 = i49 + 1;
                    cCharAt4 = strZzd.charAt(i49);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i9;
                }
                iCharAt3 = i50 | (cCharAt4 << i51);
                i49 = i9;
            }
            int i52 = i49 + 1;
            int iCharAt8 = strZzd.charAt(i49);
            if (iCharAt8 >= 55296) {
                int i53 = iCharAt8 & 8191;
                int i54 = 13;
                while (true) {
                    i8 = i52 + 1;
                    cCharAt3 = strZzd.charAt(i52);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt3 & 8191) << i54;
                    i54 += 13;
                    i52 = i8;
                }
                iCharAt8 = i53 | (cCharAt3 << i54);
                i52 = i8;
            }
            int i55 = i52 + 1;
            int iCharAt9 = strZzd.charAt(i52);
            if (iCharAt9 >= 55296) {
                int i56 = iCharAt9 & 8191;
                int i57 = 13;
                while (true) {
                    i7 = i55 + 1;
                    cCharAt2 = strZzd.charAt(i55);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt2 & 8191) << i57;
                    i57 += 13;
                    i55 = i7;
                }
                iCharAt9 = i56 | (cCharAt2 << i57);
                i55 = i7;
            }
            int i58 = i55 + 1;
            iCharAt4 = strZzd.charAt(i55);
            if (iCharAt4 >= 55296) {
                int i59 = iCharAt4 & 8191;
                int i60 = 13;
                while (true) {
                    i6 = i58 + 1;
                    cCharAt = strZzd.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i59 |= (cCharAt & 8191) << i60;
                    i60 += 13;
                    i58 = i6;
                }
                iCharAt4 = i59 | (cCharAt << i60);
                i58 = i6;
            }
            int[] iArr2 = new int[iCharAt4 + iCharAt8 + iCharAt9];
            i3 = iCharAt6 + iCharAt6 + iCharAt7;
            i4 = iCharAt8;
            iArr = iArr2;
            i5 = iCharAt6;
            i34 = i58;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzaepVar.zze();
        Class<?> cls = zzaepVar.zza().getClass();
        int[] iArr3 = new int[iCharAt3 * 3];
        Object[] objArr = new Object[iCharAt3 + iCharAt3];
        int i61 = i4 + iCharAt4;
        int i62 = i61;
        int i63 = iCharAt4;
        int i64 = 0;
        int i65 = 0;
        while (i34 < length) {
            int i66 = i34 + 1;
            int iCharAt10 = strZzd.charAt(i34);
            if (iCharAt10 >= i32) {
                int i67 = iCharAt10 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i30 = i68 + 1;
                    cCharAt12 = strZzd.charAt(i68);
                    i14 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i67 |= (cCharAt12 & 8191) << i69;
                    i69 += 13;
                    i68 = i30;
                    length = i14;
                }
                iCharAt10 = i67 | (cCharAt12 << i69);
                i15 = i30;
            } else {
                i14 = length;
                i15 = i66;
            }
            int i70 = i15 + 1;
            int iCharAt11 = strZzd.charAt(i15);
            int i71 = iCharAt10;
            char c = 55296;
            if (iCharAt11 >= 55296) {
                int i72 = iCharAt11 & 8191;
                int i73 = 13;
                while (true) {
                    i29 = i70 + 1;
                    cCharAt11 = strZzd.charAt(i70);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i72 |= (cCharAt11 & 8191) << i73;
                    i73 += 13;
                    i70 = i29;
                    c = 55296;
                }
                iCharAt11 = i72 | (cCharAt11 << i73);
                i70 = i29;
            }
            int i74 = iCharAt11 & 255;
            int i75 = i5;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i65] = i64;
                i65++;
            }
            if (i74 >= 51) {
                int i76 = i70 + 1;
                int iCharAt12 = strZzd.charAt(i70);
                if (iCharAt12 >= 55296) {
                    int i77 = iCharAt12 & 8191;
                    int i78 = i76;
                    int i79 = 13;
                    while (true) {
                        i27 = i78 + 1;
                        cCharAt10 = strZzd.charAt(i78);
                        i28 = i77;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i77 = i28 | ((cCharAt10 & 8191) << i79);
                        i79 += 13;
                        i78 = i27;
                    }
                    iCharAt12 = i28 | (cCharAt10 << i79);
                    i23 = i27;
                } else {
                    i23 = i76;
                }
                int i80 = iCharAt12;
                int i81 = i74 - 51;
                int i82 = i23;
                if (i81 == 9 || i81 == 17) {
                    int i83 = i64 / 3;
                    i24 = i3 + 1;
                    objArr[i83 + i83 + 1] = objArrZze[i3];
                } else {
                    if (i81 == 12 && !z) {
                        int i84 = i64 / 3;
                        i24 = i3 + 1;
                        objArr[i84 + i84 + 1] = objArrZze[i3];
                    }
                    i25 = i80 + i80;
                    obj = objArrZze[i25];
                    if (obj instanceof Field) {
                        fieldZzI2 = (Field) obj;
                    } else {
                        fieldZzI2 = zzI(cls, (String) obj);
                        objArrZze[i25] = fieldZzI2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzI2);
                    i26 = i25 + 1;
                    obj2 = objArrZze[i26];
                    if (obj2 instanceof Field) {
                        fieldZzI3 = (Field) obj2;
                    } else {
                        fieldZzI3 = zzI(cls, (String) obj2);
                        objArrZze[i26] = fieldZzI3;
                    }
                    i64 = i64;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzI3);
                    i16 = i3;
                    i20 = iObjectFieldOffset3;
                    iCharAt = iCharAt;
                    i17 = i82;
                    strZzd = strZzd;
                    cls = cls;
                    i19 = 0;
                }
                i3 = i24;
                i25 = i80 + i80;
                obj = objArrZze[i25];
                if (obj instanceof Field) {
                    fieldZzI2 = (Field) obj;
                } else {
                    fieldZzI2 = zzI(cls, (String) obj);
                    objArrZze[i25] = fieldZzI2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzI2);
                i26 = i25 + 1;
                obj2 = objArrZze[i26];
                if (obj2 instanceof Field) {
                    fieldZzI3 = (Field) obj2;
                } else {
                    fieldZzI3 = zzI(cls, (String) obj2);
                    objArrZze[i26] = fieldZzI3;
                }
                i64 = i64;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzI3);
                i16 = i3;
                i20 = iObjectFieldOffset4;
                iCharAt = iCharAt;
                i17 = i82;
                strZzd = strZzd;
                cls = cls;
                i19 = 0;
            } else {
                int i85 = i3 + 1;
                Field fieldZzI4 = zzI(cls, (String) objArrZze[i3]);
                if (i74 == 9 || i74 == 17) {
                    objArr[k5c.x(i64, 3, 1)] = fieldZzI4.getType();
                } else {
                    if (i74 == 27 || i74 == 49) {
                        int i86 = i64 / 3;
                        i22 = i3 + 2;
                        objArr[i86 + i86 + 1] = objArrZze[i85];
                    } else if (i74 != 12 && i74 != 30 && i74 != 44) {
                        if (i74 == 50) {
                            int i87 = i63 + 1;
                            iArr[i63] = i64;
                            int i88 = i64 / 3;
                            int i89 = i88 + i88;
                            i16 = i3 + 2;
                            objArr[i89] = objArrZze[i85];
                            if ((iCharAt11 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0) {
                                objArr[i89 + 1] = objArrZze[i16];
                                i16 = i3 + 3;
                            }
                            iCharAt = iCharAt;
                            i63 = i87;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzI4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & 4096) == 4096 || i74 > 17) {
                            i17 = i70;
                            i18 = 0;
                        } else {
                            i17 = i70 + 1;
                            int iCharAt13 = strZzd.charAt(i70);
                            if (iCharAt13 >= 55296) {
                                int i90 = iCharAt13 & 8191;
                                int i91 = 13;
                                while (true) {
                                    i21 = i17 + 1;
                                    cCharAt9 = strZzd.charAt(i17);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i90 |= (cCharAt9 & 8191) << i91;
                                    i91 += 13;
                                    i17 = i21;
                                }
                                iCharAt13 = i90 | (cCharAt9 << i91);
                                i17 = i21;
                            }
                            int i92 = (iCharAt13 / 32) + i75 + i75;
                            Object obj3 = objArrZze[i92];
                            if (obj3 instanceof Field) {
                                fieldZzI = (Field) obj3;
                            } else {
                                fieldZzI = zzI(cls, (String) obj3);
                                objArrZze[i92] = fieldZzI;
                            }
                            i18 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzI);
                        }
                        if (i74 >= 18 && i74 <= 49) {
                            iArr[i62] = iObjectFieldOffset;
                            i62++;
                        }
                        i19 = i18;
                        i20 = iObjectFieldOffset;
                    } else if (!z) {
                        int i93 = i64 / 3;
                        i22 = i3 + 2;
                        objArr[i93 + i93 + 1] = objArrZze[i85];
                    }
                    i16 = i22;
                    iCharAt = iCharAt;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzI4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt11 & 4096) == 4096) {
                        i17 = i70;
                        i18 = 0;
                    } else {
                        i17 = i70;
                        i18 = 0;
                    }
                    if (i74 >= 18) {
                        iArr[i62] = iObjectFieldOffset;
                        i62++;
                    }
                    i19 = i18;
                    i20 = iObjectFieldOffset;
                }
                i16 = i85;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzI4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & 4096) == 4096) {
                    i17 = i70;
                    i18 = 0;
                } else {
                    i17 = i70;
                    i18 = 0;
                }
                if (i74 >= 18) {
                    iArr[i62] = iObjectFieldOffset;
                    i62++;
                }
                i19 = i18;
                i20 = iObjectFieldOffset;
            }
            int i94 = i64 + 1;
            iArr3[i64] = i71;
            int i95 = i64 + 2;
            iArr3[i94] = ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | (i74 << 20) | i20;
            i64 += 3;
            iArr3[i95] = (i19 << 20) | iObjectFieldOffset2;
            cls = cls;
            i34 = i17;
            iCharAt = iCharAt;
            i5 = i75;
            length = i14;
            iArr3 = iArr3;
            i3 = i16;
            strZzd = strZzd;
            i32 = 55296;
        }
        return new zzaei(iArr3, objArr, iCharAt, iCharAt2, zzaepVar.zza(), z, false, iArr, iCharAt4, i61, zzaekVar, zzadtVar, zzafiVar, zzacnVar, zzaeaVar, null);
    }

    private static double zzo(Object obj, long j) {
        return ((Double) zzafs.zzf(obj, j)).doubleValue();
    }

    private static float zzp(Object obj, long j) {
        return ((Float) zzafs.zzf(obj, j)).floatValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final int zzq(Object obj) {
        int i2;
        int iZzA;
        int iZzB;
        int iZzA2;
        int iZzv;
        int iZzo;
        int iZzu;
        int iZzu2;
        boolean z;
        int iZzd;
        int iZzA3;
        int iZzB2;
        int iZzA4;
        int iZzv2;
        int iZzu3;
        Unsafe unsafe = zzb;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int iA = 0;
        int i6 = 0;
        while (i5 < this.zzc.length) {
            int iZzC = zzC(i5);
            int[] iArr = this.zzc;
            int i7 = iArr[i5];
            int iZzB3 = zzB(iZzC);
            if (iZzB3 <= 17) {
                int i8 = iArr[i5 + 2];
                int i9 = i8 & i3;
                i2 = 1 << (i8 >>> 20);
                if (i9 != i4) {
                    i6 = unsafe.getInt(obj, i9);
                    i4 = i9;
                }
            } else {
                i2 = 0;
            }
            long j = iZzC & i3;
            switch (iZzB3) {
                case 0:
                    if ((i6 & i2) != 0) {
                        iA = k5c.A(i7 << 3, 8, iA);
                    }
                    break;
                case 1:
                    if ((i6 & i2) != 0) {
                        iA = k5c.A(i7 << 3, 4, iA);
                    }
                    break;
                case 2:
                    if ((i6 & i2) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        iZzA = zzach.zzA(i7 << 3);
                        iZzB = zzach.zzB(j2);
                        iZzu = iZzB + iZzA;
                        iA += iZzu;
                    }
                    break;
                case 3:
                    if ((i6 & i2) != 0) {
                        long j3 = unsafe.getLong(obj, j);
                        iZzA = zzach.zzA(i7 << 3);
                        iZzB = zzach.zzB(j3);
                        iZzu = iZzB + iZzA;
                        iA += iZzu;
                    }
                    break;
                case 4:
                    if ((i6 & i2) != 0) {
                        int i10 = unsafe.getInt(obj, j);
                        iZzA2 = zzach.zzA(i7 << 3);
                        iZzv = zzach.zzv(i10);
                        iZzu = iZzv + iZzA2;
                        iA += iZzu;
                    }
                    break;
                case 5:
                    if ((i6 & i2) != 0) {
                        iA = k5c.A(i7 << 3, 8, iA);
                    }
                    break;
                case 6:
                    if ((i6 & i2) != 0) {
                        iA = k5c.A(i7 << 3, 4, iA);
                    }
                    break;
                case 7:
                    if ((i6 & i2) != 0) {
                        iA = k5c.A(i7 << 3, 1, iA);
                    }
                    break;
                case 8:
                    if ((i6 & i2) != 0) {
                        Object object = unsafe.getObject(obj, j);
                        if (!(object instanceof zzaby)) {
                            iZzA2 = zzach.zzA(i7 << 3);
                            iZzv = zzach.zzy((String) object);
                            iZzu = iZzv + iZzA2;
                            iA += iZzu;
                        } else {
                            int iZzA5 = zzach.zzA(i7 << 3);
                            int iZzd2 = ((zzaby) object).zzd();
                            iA = k5c.y(iZzd2, iZzd2, iZzA5, iA);
                        }
                    }
                    break;
                case 9:
                    if ((i6 & i2) != 0) {
                        iZzo = zzaet.zzo(i7, unsafe.getObject(obj, j), zzF(i5));
                        iA += iZzo;
                    }
                    break;
                case 10:
                    if ((i6 & i2) != 0) {
                        zzaby zzabyVar = (zzaby) unsafe.getObject(obj, j);
                        int iZzA6 = zzach.zzA(i7 << 3);
                        int iZzd3 = zzabyVar.zzd();
                        iA = k5c.y(iZzd3, iZzd3, iZzA6, iA);
                    }
                    break;
                case 11:
                    if ((i6 & i2) != 0) {
                        iA = k5c.A(unsafe.getInt(obj, j), zzach.zzA(i7 << 3), iA);
                    }
                    break;
                case 12:
                    if ((i6 & i2) != 0) {
                        int i11 = unsafe.getInt(obj, j);
                        iZzA2 = zzach.zzA(i7 << 3);
                        iZzv = zzach.zzv(i11);
                        iZzu = iZzv + iZzA2;
                        iA += iZzu;
                    }
                    break;
                case 13:
                    if ((i6 & i2) != 0) {
                        iA = k5c.A(i7 << 3, 4, iA);
                    }
                    break;
                case 14:
                    if ((i6 & i2) != 0) {
                        iA = k5c.A(i7 << 3, 8, iA);
                    }
                    break;
                case 15:
                    if ((i6 & i2) != 0) {
                        int i12 = unsafe.getInt(obj, j);
                        iA = k5c.A((i12 >> 31) ^ (i12 + i12), zzach.zzA(i7 << 3), iA);
                    }
                    break;
                case 16:
                    if ((i6 & i2) != 0) {
                        long j4 = unsafe.getLong(obj, j);
                        iZzA = zzach.zzA(i7 << 3);
                        iZzB = zzach.zzB((j4 >> 63) ^ (j4 + j4));
                        iZzu = iZzB + iZzA;
                        iA += iZzu;
                    }
                    break;
                case 17:
                    if ((i6 & i2) != 0) {
                        iZzu = zzach.zzu(i7, (zzaef) unsafe.getObject(obj, j), zzF(i5));
                        iA += iZzu;
                    }
                    break;
                case 18:
                    iZzo = zzaet.zzh(i7, (List) unsafe.getObject(obj, j), false);
                    iA += iZzo;
                    break;
                case 19:
                    iZzo = zzaet.zzf(i7, (List) unsafe.getObject(obj, j), false);
                    iA += iZzo;
                    break;
                case 20:
                    iZzo = zzaet.zzm(i7, (List) unsafe.getObject(obj, j), false);
                    iA += iZzo;
                    break;
                case 21:
                    iZzo = zzaet.zzx(i7, (List) unsafe.getObject(obj, j), false);
                    iA += iZzo;
                    break;
                case 22:
                    iZzo = zzaet.zzk(i7, (List) unsafe.getObject(obj, j), false);
                    iA += iZzo;
                    break;
                case 23:
                    iZzo = zzaet.zzh(i7, (List) unsafe.getObject(obj, j), false);
                    iA += iZzo;
                    break;
                case 24:
                    iZzo = zzaet.zzf(i7, (List) unsafe.getObject(obj, j), false);
                    iA += iZzo;
                    break;
                case 25:
                    iZzo = zzaet.zza(i7, (List) unsafe.getObject(obj, j), false);
                    iA += iZzo;
                    break;
                case 26:
                    iZzu2 = zzaet.zzu(i7, (List) unsafe.getObject(obj, j));
                    iA += iZzu2;
                    break;
                case 27:
                    iZzu2 = zzaet.zzp(i7, (List) unsafe.getObject(obj, j), zzF(i5));
                    iA += iZzu2;
                    break;
                case 28:
                    iZzu2 = zzaet.zzc(i7, (List) unsafe.getObject(obj, j));
                    iA += iZzu2;
                    break;
                case 29:
                    iZzu2 = zzaet.zzv(i7, (List) unsafe.getObject(obj, j), false);
                    iA += iZzu2;
                    break;
                case 30:
                    z = false;
                    iZzd = zzaet.zzd(i7, (List) unsafe.getObject(obj, j), false);
                    iA += iZzd;
                    break;
                case 31:
                    z = false;
                    iZzd = zzaet.zzf(i7, (List) unsafe.getObject(obj, j), false);
                    iA += iZzd;
                    break;
                case 32:
                    z = false;
                    iZzd = zzaet.zzh(i7, (List) unsafe.getObject(obj, j), false);
                    iA += iZzd;
                    break;
                case 33:
                    z = false;
                    iZzd = zzaet.zzq(i7, (List) unsafe.getObject(obj, j), false);
                    iA += iZzd;
                    break;
                case 34:
                    z = false;
                    iZzd = zzaet.zzs(i7, (List) unsafe.getObject(obj, j), false);
                    iA += iZzd;
                    break;
                case 35:
                    int iZzi = zzaet.zzi((List) unsafe.getObject(obj, j));
                    if (iZzi > 0) {
                        iA = k5c.y(iZzi, zzach.zzz(i7), iZzi, iA);
                    }
                    break;
                case 36:
                    int iZzg = zzaet.zzg((List) unsafe.getObject(obj, j));
                    if (iZzg > 0) {
                        iA = k5c.y(iZzg, zzach.zzz(i7), iZzg, iA);
                    }
                    break;
                case 37:
                    int iZzn = zzaet.zzn((List) unsafe.getObject(obj, j));
                    if (iZzn > 0) {
                        iA = k5c.y(iZzn, zzach.zzz(i7), iZzn, iA);
                    }
                    break;
                case 38:
                    int iZzy = zzaet.zzy((List) unsafe.getObject(obj, j));
                    if (iZzy > 0) {
                        iA = k5c.y(iZzy, zzach.zzz(i7), iZzy, iA);
                    }
                    break;
                case 39:
                    int iZzl = zzaet.zzl((List) unsafe.getObject(obj, j));
                    if (iZzl > 0) {
                        iA = k5c.y(iZzl, zzach.zzz(i7), iZzl, iA);
                    }
                    break;
                case 40:
                    int iZzi2 = zzaet.zzi((List) unsafe.getObject(obj, j));
                    if (iZzi2 > 0) {
                        iA = k5c.y(iZzi2, zzach.zzz(i7), iZzi2, iA);
                    }
                    break;
                case 41:
                    int iZzg2 = zzaet.zzg((List) unsafe.getObject(obj, j));
                    if (iZzg2 > 0) {
                        iA = k5c.y(iZzg2, zzach.zzz(i7), iZzg2, iA);
                    }
                    break;
                case 42:
                    int iZzb = zzaet.zzb((List) unsafe.getObject(obj, j));
                    if (iZzb > 0) {
                        iA = k5c.y(iZzb, zzach.zzz(i7), iZzb, iA);
                    }
                    break;
                case 43:
                    int iZzw = zzaet.zzw((List) unsafe.getObject(obj, j));
                    if (iZzw > 0) {
                        iA = k5c.y(iZzw, zzach.zzz(i7), iZzw, iA);
                    }
                    break;
                case 44:
                    int iZze = zzaet.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iA = k5c.y(iZze, zzach.zzz(i7), iZze, iA);
                    }
                    break;
                case 45:
                    int iZzg3 = zzaet.zzg((List) unsafe.getObject(obj, j));
                    if (iZzg3 > 0) {
                        iA = k5c.y(iZzg3, zzach.zzz(i7), iZzg3, iA);
                    }
                    break;
                case 46:
                    int iZzi3 = zzaet.zzi((List) unsafe.getObject(obj, j));
                    if (iZzi3 > 0) {
                        iA = k5c.y(iZzi3, zzach.zzz(i7), iZzi3, iA);
                    }
                    break;
                case 47:
                    int iZzr = zzaet.zzr((List) unsafe.getObject(obj, j));
                    if (iZzr > 0) {
                        iA = k5c.y(iZzr, zzach.zzz(i7), iZzr, iA);
                    }
                    break;
                case 48:
                    int iZzt = zzaet.zzt((List) unsafe.getObject(obj, j));
                    if (iZzt > 0) {
                        iA = k5c.y(iZzt, zzach.zzz(i7), iZzt, iA);
                    }
                    break;
                case 49:
                    iZzu2 = zzaet.zzj(i7, (List) unsafe.getObject(obj, j), zzF(i5));
                    iA += iZzu2;
                    break;
                case 50:
                    zzaea.zza(i7, unsafe.getObject(obj, j), zzH(i5));
                    break;
                case 51:
                    if (zzV(obj, i7, i5)) {
                        iA = k5c.A(i7 << 3, 8, iA);
                    }
                    break;
                case 52:
                    if (zzV(obj, i7, i5)) {
                        iA = k5c.A(i7 << 3, 4, iA);
                    }
                    break;
                case 53:
                    if (zzV(obj, i7, i5)) {
                        long jZzD = zzD(obj, j);
                        iZzA3 = zzach.zzA(i7 << 3);
                        iZzB2 = zzach.zzB(jZzD);
                        iZzu3 = iZzB2 + iZzA3;
                        iA += iZzu3;
                    }
                    break;
                case 54:
                    if (zzV(obj, i7, i5)) {
                        long jZzD2 = zzD(obj, j);
                        iZzA3 = zzach.zzA(i7 << 3);
                        iZzB2 = zzach.zzB(jZzD2);
                        iZzu3 = iZzB2 + iZzA3;
                        iA += iZzu3;
                    }
                    break;
                case 55:
                    if (zzV(obj, i7, i5)) {
                        int iZzs = zzs(obj, j);
                        iZzA4 = zzach.zzA(i7 << 3);
                        iZzv2 = zzach.zzv(iZzs);
                        iZzu3 = iZzv2 + iZzA4;
                        iA += iZzu3;
                    }
                    break;
                case 56:
                    if (zzV(obj, i7, i5)) {
                        iA = k5c.A(i7 << 3, 8, iA);
                    }
                    break;
                case 57:
                    if (zzV(obj, i7, i5)) {
                        iA = k5c.A(i7 << 3, 4, iA);
                    }
                    break;
                case 58:
                    if (zzV(obj, i7, i5)) {
                        iA = k5c.A(i7 << 3, 1, iA);
                    }
                    break;
                case 59:
                    if (zzV(obj, i7, i5)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzaby) {
                            int iZzA7 = zzach.zzA(i7 << 3);
                            int iZzd4 = ((zzaby) object2).zzd();
                            iA = k5c.y(iZzd4, iZzd4, iZzA7, iA);
                        } else {
                            iZzA4 = zzach.zzA(i7 << 3);
                            iZzv2 = zzach.zzy((String) object2);
                            iZzu3 = iZzv2 + iZzA4;
                            iA += iZzu3;
                        }
                    }
                    break;
                case 60:
                    if (zzV(obj, i7, i5)) {
                        iZzu2 = zzaet.zzo(i7, unsafe.getObject(obj, j), zzF(i5));
                        iA += iZzu2;
                    }
                    break;
                case 61:
                    if (zzV(obj, i7, i5)) {
                        zzaby zzabyVar2 = (zzaby) unsafe.getObject(obj, j);
                        int iZzA8 = zzach.zzA(i7 << 3);
                        int iZzd5 = zzabyVar2.zzd();
                        iA = k5c.y(iZzd5, iZzd5, iZzA8, iA);
                    }
                    break;
                case 62:
                    if (zzV(obj, i7, i5)) {
                        iA = k5c.A(zzs(obj, j), zzach.zzA(i7 << 3), iA);
                    }
                    break;
                case 63:
                    if (zzV(obj, i7, i5)) {
                        int iZzs2 = zzs(obj, j);
                        iZzA4 = zzach.zzA(i7 << 3);
                        iZzv2 = zzach.zzv(iZzs2);
                        iZzu3 = iZzv2 + iZzA4;
                        iA += iZzu3;
                    }
                    break;
                case 64:
                    if (zzV(obj, i7, i5)) {
                        iA = k5c.A(i7 << 3, 4, iA);
                    }
                    break;
                case 65:
                    if (zzV(obj, i7, i5)) {
                        iA = k5c.A(i7 << 3, 8, iA);
                    }
                    break;
                case 66:
                    if (zzV(obj, i7, i5)) {
                        int iZzs3 = zzs(obj, j);
                        iA = k5c.A((iZzs3 >> 31) ^ (iZzs3 + iZzs3), zzach.zzA(i7 << 3), iA);
                    }
                    break;
                case 67:
                    if (zzV(obj, i7, i5)) {
                        long jZzD3 = zzD(obj, j);
                        iZzA3 = zzach.zzA(i7 << 3);
                        iZzB2 = zzach.zzB((jZzD3 >> 63) ^ (jZzD3 + jZzD3));
                        iZzu3 = iZzB2 + iZzA3;
                        iA += iZzu3;
                    }
                    break;
                case 68:
                    if (zzV(obj, i7, i5)) {
                        iZzu3 = zzach.zzu(i7, (zzaef) unsafe.getObject(obj, j), zzF(i5));
                        iA += iZzu3;
                    }
                    break;
                default:
                    break;
            }
            i5 += 3;
            i3 = 1048575;
        }
        zzafi zzafiVar = this.zzo;
        int iZza = iA + zzafiVar.zza(zzafiVar.zzd(obj));
        if (!this.zzh) {
            return iZza;
        }
        this.zzp.zza(obj);
        throw null;
    }

    private final int zzr(Object obj) {
        int iZzA;
        int iZzB;
        int iZzA2;
        int iZzv;
        int iZzo;
        int iZzu;
        Unsafe unsafe = zzb;
        int iA = 0;
        for (int i2 = 0; i2 < this.zzc.length; i2 += 3) {
            int iZzC = zzC(i2);
            int iZzB2 = zzB(iZzC);
            int i3 = this.zzc[i2];
            long j = iZzC & 1048575;
            if (iZzB2 >= zzacs.zzJ.zza() && iZzB2 <= zzacs.zzW.zza()) {
                int i4 = this.zzc[i2 + 2];
            }
            switch (iZzB2) {
                case 0:
                    if (zzS(obj, i2)) {
                        iA = k5c.A(i3 << 3, 8, iA);
                    }
                    break;
                case 1:
                    if (zzS(obj, i2)) {
                        iA = k5c.A(i3 << 3, 4, iA);
                    }
                    break;
                case 2:
                    if (zzS(obj, i2)) {
                        long jZzd = zzafs.zzd(obj, j);
                        iZzA = zzach.zzA(i3 << 3);
                        iZzB = zzach.zzB(jZzd);
                        iZzu = iZzB + iZzA;
                        iA += iZzu;
                    }
                    break;
                case 3:
                    if (zzS(obj, i2)) {
                        long jZzd2 = zzafs.zzd(obj, j);
                        iZzA = zzach.zzA(i3 << 3);
                        iZzB = zzach.zzB(jZzd2);
                        iZzu = iZzB + iZzA;
                        iA += iZzu;
                    }
                    break;
                case 4:
                    if (zzS(obj, i2)) {
                        int iZzc = zzafs.zzc(obj, j);
                        iZzA2 = zzach.zzA(i3 << 3);
                        iZzv = zzach.zzv(iZzc);
                        iZzu = iZzv + iZzA2;
                        iA += iZzu;
                    }
                    break;
                case 5:
                    if (zzS(obj, i2)) {
                        iA = k5c.A(i3 << 3, 8, iA);
                    }
                    break;
                case 6:
                    if (zzS(obj, i2)) {
                        iA = k5c.A(i3 << 3, 4, iA);
                    }
                    break;
                case 7:
                    if (zzS(obj, i2)) {
                        iA = k5c.A(i3 << 3, 1, iA);
                    }
                    break;
                case 8:
                    if (zzS(obj, i2)) {
                        Object objZzf = zzafs.zzf(obj, j);
                        if (objZzf instanceof zzaby) {
                            int iZzA3 = zzach.zzA(i3 << 3);
                            int iZzd = ((zzaby) objZzf).zzd();
                            iA = k5c.y(iZzd, iZzd, iZzA3, iA);
                        } else {
                            iZzA2 = zzach.zzA(i3 << 3);
                            iZzv = zzach.zzy((String) objZzf);
                            iZzu = iZzv + iZzA2;
                            iA += iZzu;
                        }
                    }
                    break;
                case 9:
                    if (zzS(obj, i2)) {
                        iZzo = zzaet.zzo(i3, zzafs.zzf(obj, j), zzF(i2));
                        iA += iZzo;
                    }
                    break;
                case 10:
                    if (zzS(obj, i2)) {
                        zzaby zzabyVar = (zzaby) zzafs.zzf(obj, j);
                        int iZzA4 = zzach.zzA(i3 << 3);
                        int iZzd2 = zzabyVar.zzd();
                        iA = k5c.y(iZzd2, iZzd2, iZzA4, iA);
                    }
                    break;
                case 11:
                    if (zzS(obj, i2)) {
                        iA = k5c.A(zzafs.zzc(obj, j), zzach.zzA(i3 << 3), iA);
                    }
                    break;
                case 12:
                    if (zzS(obj, i2)) {
                        int iZzc2 = zzafs.zzc(obj, j);
                        iZzA2 = zzach.zzA(i3 << 3);
                        iZzv = zzach.zzv(iZzc2);
                        iZzu = iZzv + iZzA2;
                        iA += iZzu;
                    }
                    break;
                case 13:
                    if (zzS(obj, i2)) {
                        iA = k5c.A(i3 << 3, 4, iA);
                    }
                    break;
                case 14:
                    if (zzS(obj, i2)) {
                        iA = k5c.A(i3 << 3, 8, iA);
                    }
                    break;
                case 15:
                    if (zzS(obj, i2)) {
                        int iZzc3 = zzafs.zzc(obj, j);
                        iA = k5c.A((iZzc3 >> 31) ^ (iZzc3 + iZzc3), zzach.zzA(i3 << 3), iA);
                    }
                    break;
                case 16:
                    if (zzS(obj, i2)) {
                        long jZzd3 = zzafs.zzd(obj, j);
                        iZzA = zzach.zzA(i3 << 3);
                        iZzB = zzach.zzB((jZzd3 >> 63) ^ (jZzd3 + jZzd3));
                        iZzu = iZzB + iZzA;
                        iA += iZzu;
                    }
                    break;
                case 17:
                    if (zzS(obj, i2)) {
                        iZzu = zzach.zzu(i3, (zzaef) zzafs.zzf(obj, j), zzF(i2));
                        iA += iZzu;
                    }
                    break;
                case 18:
                    iZzo = zzaet.zzh(i3, (List) zzafs.zzf(obj, j), false);
                    iA += iZzo;
                    break;
                case 19:
                    iZzo = zzaet.zzf(i3, (List) zzafs.zzf(obj, j), false);
                    iA += iZzo;
                    break;
                case 20:
                    iZzo = zzaet.zzm(i3, (List) zzafs.zzf(obj, j), false);
                    iA += iZzo;
                    break;
                case 21:
                    iZzo = zzaet.zzx(i3, (List) zzafs.zzf(obj, j), false);
                    iA += iZzo;
                    break;
                case 22:
                    iZzo = zzaet.zzk(i3, (List) zzafs.zzf(obj, j), false);
                    iA += iZzo;
                    break;
                case 23:
                    iZzo = zzaet.zzh(i3, (List) zzafs.zzf(obj, j), false);
                    iA += iZzo;
                    break;
                case 24:
                    iZzo = zzaet.zzf(i3, (List) zzafs.zzf(obj, j), false);
                    iA += iZzo;
                    break;
                case 25:
                    iZzo = zzaet.zza(i3, (List) zzafs.zzf(obj, j), false);
                    iA += iZzo;
                    break;
                case 26:
                    iZzo = zzaet.zzu(i3, (List) zzafs.zzf(obj, j));
                    iA += iZzo;
                    break;
                case 27:
                    iZzo = zzaet.zzp(i3, (List) zzafs.zzf(obj, j), zzF(i2));
                    iA += iZzo;
                    break;
                case 28:
                    iZzo = zzaet.zzc(i3, (List) zzafs.zzf(obj, j));
                    iA += iZzo;
                    break;
                case 29:
                    iZzo = zzaet.zzv(i3, (List) zzafs.zzf(obj, j), false);
                    iA += iZzo;
                    break;
                case 30:
                    iZzo = zzaet.zzd(i3, (List) zzafs.zzf(obj, j), false);
                    iA += iZzo;
                    break;
                case 31:
                    iZzo = zzaet.zzf(i3, (List) zzafs.zzf(obj, j), false);
                    iA += iZzo;
                    break;
                case 32:
                    iZzo = zzaet.zzh(i3, (List) zzafs.zzf(obj, j), false);
                    iA += iZzo;
                    break;
                case 33:
                    iZzo = zzaet.zzq(i3, (List) zzafs.zzf(obj, j), false);
                    iA += iZzo;
                    break;
                case 34:
                    iZzo = zzaet.zzs(i3, (List) zzafs.zzf(obj, j), false);
                    iA += iZzo;
                    break;
                case 35:
                    int iZzi = zzaet.zzi((List) unsafe.getObject(obj, j));
                    if (iZzi > 0) {
                        iA = k5c.y(iZzi, zzach.zzz(i3), iZzi, iA);
                    }
                    break;
                case 36:
                    int iZzg = zzaet.zzg((List) unsafe.getObject(obj, j));
                    if (iZzg > 0) {
                        iA = k5c.y(iZzg, zzach.zzz(i3), iZzg, iA);
                    }
                    break;
                case 37:
                    int iZzn = zzaet.zzn((List) unsafe.getObject(obj, j));
                    if (iZzn > 0) {
                        iA = k5c.y(iZzn, zzach.zzz(i3), iZzn, iA);
                    }
                    break;
                case 38:
                    int iZzy = zzaet.zzy((List) unsafe.getObject(obj, j));
                    if (iZzy > 0) {
                        iA = k5c.y(iZzy, zzach.zzz(i3), iZzy, iA);
                    }
                    break;
                case 39:
                    int iZzl = zzaet.zzl((List) unsafe.getObject(obj, j));
                    if (iZzl > 0) {
                        iA = k5c.y(iZzl, zzach.zzz(i3), iZzl, iA);
                    }
                    break;
                case 40:
                    int iZzi2 = zzaet.zzi((List) unsafe.getObject(obj, j));
                    if (iZzi2 > 0) {
                        iA = k5c.y(iZzi2, zzach.zzz(i3), iZzi2, iA);
                    }
                    break;
                case 41:
                    int iZzg2 = zzaet.zzg((List) unsafe.getObject(obj, j));
                    if (iZzg2 > 0) {
                        iA = k5c.y(iZzg2, zzach.zzz(i3), iZzg2, iA);
                    }
                    break;
                case 42:
                    int iZzb = zzaet.zzb((List) unsafe.getObject(obj, j));
                    if (iZzb > 0) {
                        iA = k5c.y(iZzb, zzach.zzz(i3), iZzb, iA);
                    }
                    break;
                case 43:
                    int iZzw = zzaet.zzw((List) unsafe.getObject(obj, j));
                    if (iZzw > 0) {
                        iA = k5c.y(iZzw, zzach.zzz(i3), iZzw, iA);
                    }
                    break;
                case 44:
                    int iZze = zzaet.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iA = k5c.y(iZze, zzach.zzz(i3), iZze, iA);
                    }
                    break;
                case 45:
                    int iZzg3 = zzaet.zzg((List) unsafe.getObject(obj, j));
                    if (iZzg3 > 0) {
                        iA = k5c.y(iZzg3, zzach.zzz(i3), iZzg3, iA);
                    }
                    break;
                case 46:
                    int iZzi3 = zzaet.zzi((List) unsafe.getObject(obj, j));
                    if (iZzi3 > 0) {
                        iA = k5c.y(iZzi3, zzach.zzz(i3), iZzi3, iA);
                    }
                    break;
                case 47:
                    int iZzr = zzaet.zzr((List) unsafe.getObject(obj, j));
                    if (iZzr > 0) {
                        iA = k5c.y(iZzr, zzach.zzz(i3), iZzr, iA);
                    }
                    break;
                case 48:
                    int iZzt = zzaet.zzt((List) unsafe.getObject(obj, j));
                    if (iZzt > 0) {
                        iA = k5c.y(iZzt, zzach.zzz(i3), iZzt, iA);
                    }
                    break;
                case 49:
                    iZzo = zzaet.zzj(i3, (List) zzafs.zzf(obj, j), zzF(i2));
                    iA += iZzo;
                    break;
                case 50:
                    zzaea.zza(i3, zzafs.zzf(obj, j), zzH(i2));
                    break;
                case 51:
                    if (zzV(obj, i3, i2)) {
                        iA = k5c.A(i3 << 3, 8, iA);
                    }
                    break;
                case 52:
                    if (zzV(obj, i3, i2)) {
                        iA = k5c.A(i3 << 3, 4, iA);
                    }
                    break;
                case 53:
                    if (zzV(obj, i3, i2)) {
                        long jZzD = zzD(obj, j);
                        iZzA = zzach.zzA(i3 << 3);
                        iZzB = zzach.zzB(jZzD);
                        iZzu = iZzB + iZzA;
                        iA += iZzu;
                    }
                    break;
                case 54:
                    if (zzV(obj, i3, i2)) {
                        long jZzD2 = zzD(obj, j);
                        iZzA = zzach.zzA(i3 << 3);
                        iZzB = zzach.zzB(jZzD2);
                        iZzu = iZzB + iZzA;
                        iA += iZzu;
                    }
                    break;
                case 55:
                    if (zzV(obj, i3, i2)) {
                        int iZzs = zzs(obj, j);
                        iZzA2 = zzach.zzA(i3 << 3);
                        iZzv = zzach.zzv(iZzs);
                        iZzu = iZzv + iZzA2;
                        iA += iZzu;
                    }
                    break;
                case 56:
                    if (zzV(obj, i3, i2)) {
                        iA = k5c.A(i3 << 3, 8, iA);
                    }
                    break;
                case 57:
                    if (zzV(obj, i3, i2)) {
                        iA = k5c.A(i3 << 3, 4, iA);
                    }
                    break;
                case 58:
                    if (zzV(obj, i3, i2)) {
                        iA = k5c.A(i3 << 3, 1, iA);
                    }
                    break;
                case 59:
                    if (zzV(obj, i3, i2)) {
                        Object objZzf2 = zzafs.zzf(obj, j);
                        if (objZzf2 instanceof zzaby) {
                            int iZzA5 = zzach.zzA(i3 << 3);
                            int iZzd3 = ((zzaby) objZzf2).zzd();
                            iA = k5c.y(iZzd3, iZzd3, iZzA5, iA);
                        } else {
                            iZzA2 = zzach.zzA(i3 << 3);
                            iZzv = zzach.zzy((String) objZzf2);
                            iZzu = iZzv + iZzA2;
                            iA += iZzu;
                        }
                    }
                    break;
                case 60:
                    if (zzV(obj, i3, i2)) {
                        iZzo = zzaet.zzo(i3, zzafs.zzf(obj, j), zzF(i2));
                        iA += iZzo;
                    }
                    break;
                case 61:
                    if (zzV(obj, i3, i2)) {
                        zzaby zzabyVar2 = (zzaby) zzafs.zzf(obj, j);
                        int iZzA6 = zzach.zzA(i3 << 3);
                        int iZzd4 = zzabyVar2.zzd();
                        iA = k5c.y(iZzd4, iZzd4, iZzA6, iA);
                    }
                    break;
                case 62:
                    if (zzV(obj, i3, i2)) {
                        iA = k5c.A(zzs(obj, j), zzach.zzA(i3 << 3), iA);
                    }
                    break;
                case 63:
                    if (zzV(obj, i3, i2)) {
                        int iZzs2 = zzs(obj, j);
                        iZzA2 = zzach.zzA(i3 << 3);
                        iZzv = zzach.zzv(iZzs2);
                        iZzu = iZzv + iZzA2;
                        iA += iZzu;
                    }
                    break;
                case 64:
                    if (zzV(obj, i3, i2)) {
                        iA = k5c.A(i3 << 3, 4, iA);
                    }
                    break;
                case 65:
                    if (zzV(obj, i3, i2)) {
                        iA = k5c.A(i3 << 3, 8, iA);
                    }
                    break;
                case 66:
                    if (zzV(obj, i3, i2)) {
                        int iZzs3 = zzs(obj, j);
                        iA = k5c.A((iZzs3 >> 31) ^ (iZzs3 + iZzs3), zzach.zzA(i3 << 3), iA);
                    }
                    break;
                case 67:
                    if (zzV(obj, i3, i2)) {
                        long jZzD3 = zzD(obj, j);
                        iZzA = zzach.zzA(i3 << 3);
                        iZzB = zzach.zzB((jZzD3 >> 63) ^ (jZzD3 + jZzD3));
                        iZzu = iZzB + iZzA;
                        iA += iZzu;
                    }
                    break;
                case 68:
                    if (zzV(obj, i3, i2)) {
                        iZzu = zzach.zzu(i3, (zzaef) zzafs.zzf(obj, j), zzF(i2));
                        iA += iZzu;
                    }
                    break;
            }
        }
        zzafi zzafiVar = this.zzo;
        return iA + zzafiVar.zza(zzafiVar.zzd(obj));
    }

    private static int zzs(Object obj, long j) {
        return ((Integer) zzafs.zzf(obj, j)).intValue();
    }

    private final int zzt(Object obj, byte[] bArr, int i2, int i3, int i4, long j, zzabl zzablVar) throws IOException {
        Unsafe unsafe = zzb;
        Object objZzH = zzH(i4);
        Object object = unsafe.getObject(obj, j);
        if (zzaea.zzb(object)) {
            zzadz zzadzVarZzb = zzadz.zza().zzb();
            zzaea.zzc(zzadzVarZzb, object);
            unsafe.putObject(obj, j, zzadzVarZzb);
        }
        throw null;
    }

    private final int zzu(Object obj, byte[] bArr, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, int i9, zzabl zzablVar) throws IOException {
        Object object;
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i9 + 2] & 1048575;
        switch (i8) {
            case 51:
                if (i6 != 1) {
                    return i2;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(zzabm.zzn(bArr, i2))));
                unsafe.putInt(obj, j2, i5);
                return i2 + 8;
            case 52:
                if (i6 != 5) {
                    return i2;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(zzabm.zzb(bArr, i2))));
                unsafe.putInt(obj, j2, i5);
                return i2 + 4;
            case 53:
            case 54:
                if (i6 != 0) {
                    return i2;
                }
                int iZzm = zzabm.zzm(bArr, i2, zzablVar);
                unsafe.putObject(obj, j, Long.valueOf(zzablVar.zzb));
                unsafe.putInt(obj, j2, i5);
                return iZzm;
            case 55:
            case 62:
                if (i6 != 0) {
                    return i2;
                }
                int iZzj = zzabm.zzj(bArr, i2, zzablVar);
                unsafe.putObject(obj, j, Integer.valueOf(zzablVar.zza));
                unsafe.putInt(obj, j2, i5);
                return iZzj;
            case 56:
            case 65:
                if (i6 != 1) {
                    return i2;
                }
                unsafe.putObject(obj, j, Long.valueOf(zzabm.zzn(bArr, i2)));
                unsafe.putInt(obj, j2, i5);
                return i2 + 8;
            case 57:
            case 64:
                if (i6 != 5) {
                    return i2;
                }
                unsafe.putObject(obj, j, Integer.valueOf(zzabm.zzb(bArr, i2)));
                unsafe.putInt(obj, j2, i5);
                return i2 + 4;
            case 58:
                if (i6 != 0) {
                    return i2;
                }
                int iZzm2 = zzabm.zzm(bArr, i2, zzablVar);
                unsafe.putObject(obj, j, Boolean.valueOf(zzablVar.zzb != 0));
                unsafe.putInt(obj, j2, i5);
                return iZzm2;
            case 59:
                if (i6 != 2) {
                    return i2;
                }
                int iZzj2 = zzabm.zzj(bArr, i2, zzablVar);
                int i10 = zzablVar.zza;
                if (i10 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i7 & 536870912) != 0 && !zzafx.zzf(bArr, iZzj2, iZzj2 + i10)) {
                        throw zzadi.zzd();
                    }
                    unsafe.putObject(obj, j, new String(bArr, iZzj2, i10, zzadg.zzb));
                    iZzj2 += i10;
                }
                unsafe.putInt(obj, j2, i5);
                return iZzj2;
            case 60:
                if (i6 != 2) {
                    return i2;
                }
                int iZzd = zzabm.zzd(zzF(i9), bArr, i2, i3, zzablVar);
                object = unsafe.getInt(obj, j2) == i5 ? unsafe.getObject(obj, j) : null;
                if (object == null) {
                    unsafe.putObject(obj, j, zzablVar.zzc);
                } else {
                    unsafe.putObject(obj, j, zzadg.zzg(object, zzablVar.zzc));
                }
                unsafe.putInt(obj, j2, i5);
                return iZzd;
            case 61:
                if (i6 != 2) {
                    return i2;
                }
                int iZza = zzabm.zza(bArr, i2, zzablVar);
                unsafe.putObject(obj, j, zzablVar.zzc);
                unsafe.putInt(obj, j2, i5);
                return iZza;
            case 63:
                if (i6 != 0) {
                    return i2;
                }
                int iZzj3 = zzabm.zzj(bArr, i2, zzablVar);
                int i11 = zzablVar.zza;
                zzadd zzaddVarZzE = zzE(i9);
                if (zzaddVarZzE != null && !zzaddVarZzE.zza(i11)) {
                    zzd(obj).zzh(i4, Long.valueOf(i11));
                    return iZzj3;
                }
                unsafe.putObject(obj, j, Integer.valueOf(i11));
                unsafe.putInt(obj, j2, i5);
                return iZzj3;
            case 66:
                if (i6 != 0) {
                    return i2;
                }
                int iZzj4 = zzabm.zzj(bArr, i2, zzablVar);
                unsafe.putObject(obj, j, Integer.valueOf(zzacc.zzs(zzablVar.zza)));
                unsafe.putInt(obj, j2, i5);
                return iZzj4;
            case 67:
                if (i6 != 0) {
                    return i2;
                }
                int iZzm3 = zzabm.zzm(bArr, i2, zzablVar);
                unsafe.putObject(obj, j, Long.valueOf(zzacc.zzt(zzablVar.zzb)));
                unsafe.putInt(obj, j2, i5);
                return iZzm3;
            case 68:
                if (i6 == 3) {
                    int iZzc = zzabm.zzc(zzF(i9), bArr, i2, i3, (i4 & (-8)) | 4, zzablVar);
                    object = unsafe.getInt(obj, j2) == i5 ? unsafe.getObject(obj, j) : null;
                    if (object == null) {
                        unsafe.putObject(obj, j, zzablVar.zzc);
                    } else {
                        unsafe.putObject(obj, j, zzadg.zzg(object, zzablVar.zzc));
                    }
                    unsafe.putInt(obj, j2, i5);
                    return iZzc;
                }
                break;
        }
        return i2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:24:0x0080. Please report as an issue. */
    private final int zzv(Object obj, byte[] bArr, int i2, int i3, zzabl zzablVar) throws IOException {
        Unsafe unsafe;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        this = this;
        Object obj2 = obj;
        byte[] bArr2 = bArr;
        int i14 = i3;
        zzablVar = zzablVar;
        Unsafe unsafe2 = zzb;
        int i15 = -1;
        int iZzm = i2;
        int i16 = -1;
        int i17 = 0;
        int i18 = 0;
        int i19 = 1048575;
        while (iZzm < i14) {
            int iZzk = iZzm + 1;
            int i20 = bArr2[iZzm];
            if (i20 < 0) {
                iZzk = zzabm.zzk(i20, bArr2, iZzk, zzablVar);
                i20 = zzablVar.zza;
            }
            int i21 = iZzk;
            int i22 = i20 >>> 3;
            int i23 = i20 & 7;
            int iZzy = i22 > i16 ? this.zzy(i22, i17 / 3) : this.zzx(i22);
            if (iZzy == i15) {
                unsafe = unsafe2;
                i4 = i20;
                i5 = i15;
                i6 = i22;
                i7 = 0;
                obj = obj2;
            } else {
                int[] iArr = this.zzc;
                int i24 = iArr[iZzy + 1];
                int iZzB = zzB(i24);
                int i25 = i20;
                int i26 = iZzy;
                long j = i24 & 1048575;
                if (iZzB <= 17) {
                    int i27 = iArr[i26 + 2];
                    int i28 = 1 << (i27 >>> 20);
                    int i29 = i27 & 1048575;
                    if (i29 != i19) {
                        int i30 = 1048575;
                        if (i19 != 1048575) {
                            unsafe2.putInt(obj2, i19, i18);
                            i30 = 1048575;
                        }
                        if (i29 != i30) {
                            i18 = unsafe2.getInt(obj2, i29);
                        }
                        i19 = i29;
                    }
                    switch (iZzB) {
                        case 0:
                            i13 = i26;
                            if (i23 != 1) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i6 = i22;
                                i7 = i13;
                                i5 = -1;
                                i4 = i25 == true ? 1 : 0;
                            } else {
                                zzafs.zzo(obj2, j, Double.longBitsToDouble(zzabm.zzn(bArr2, i21)));
                                iZzm = i21 + 8;
                                i18 |= i28;
                                i14 = i3;
                                i16 = i22;
                                i17 = i13;
                                i15 = -1;
                            }
                            break;
                        case 1:
                            i13 = i26;
                            if (i23 != 5) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i6 = i22;
                                i7 = i13;
                                i5 = -1;
                                i4 = i25 == true ? 1 : 0;
                            } else {
                                zzafs.zzp(obj2, j, Float.intBitsToFloat(zzabm.zzb(bArr2, i21)));
                                iZzm = i21 + 4;
                                i18 |= i28;
                                i14 = i3;
                                i16 = i22;
                                i17 = i13;
                                i15 = -1;
                            }
                            break;
                        case 2:
                        case 3:
                            i13 = i26;
                            if (i23 != 0) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i6 = i22;
                                i7 = i13;
                                i5 = -1;
                                i4 = i25 == true ? 1 : 0;
                            } else {
                                int iZzm2 = zzabm.zzm(bArr2, i21, zzablVar);
                                Unsafe unsafe3 = unsafe2;
                                Object obj3 = obj2;
                                unsafe3.putLong(obj3, j, zzablVar.zzb);
                                unsafe2 = unsafe3;
                                obj2 = obj3;
                                i18 |= i28;
                                iZzm = iZzm2;
                                i16 = i22;
                                i17 = i13;
                                i15 = -1;
                                i14 = i3;
                            }
                            break;
                        case 4:
                        case 11:
                            i13 = i26;
                            if (i23 != 0) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i6 = i22;
                                i7 = i13;
                                i5 = -1;
                                i4 = i25 == true ? 1 : 0;
                            } else {
                                int iZzj = zzabm.zzj(bArr2, i21, zzablVar);
                                unsafe2.putInt(obj2, j, zzablVar.zza);
                                i18 |= i28;
                                i14 = i3;
                                iZzm = iZzj;
                                i16 = i22;
                                i17 = i13;
                                i15 = -1;
                            }
                            break;
                        case 5:
                        case 14:
                            i13 = i26;
                            if (i23 != 1) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i6 = i22;
                                i7 = i13;
                                i5 = -1;
                                i4 = i25 == true ? 1 : 0;
                            } else {
                                Unsafe unsafe4 = unsafe2;
                                Object obj4 = obj2;
                                unsafe4.putLong(obj4, j, zzabm.zzn(bArr2, i21));
                                unsafe2 = unsafe4;
                                obj2 = obj4;
                                iZzm = i21 + 8;
                                i18 |= i28;
                                i14 = i3;
                                i16 = i22;
                                i17 = i13;
                                i15 = -1;
                            }
                            break;
                        case 6:
                        case 13:
                            i13 = i26;
                            if (i23 != 5) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i6 = i22;
                                i7 = i13;
                                i5 = -1;
                                i4 = i25 == true ? 1 : 0;
                            } else {
                                unsafe2.putInt(obj2, j, zzabm.zzb(bArr2, i21));
                                iZzm = i21 + 4;
                                i18 |= i28;
                                i14 = i3;
                                i16 = i22;
                                i17 = i13;
                                i15 = -1;
                            }
                            break;
                        case 7:
                            i13 = i26;
                            if (i23 != 0) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i6 = i22;
                                i7 = i13;
                                i5 = -1;
                                i4 = i25 == true ? 1 : 0;
                            } else {
                                iZzm = zzabm.zzm(bArr2, i21, zzablVar);
                                zzafs.zzm(obj2, j, zzablVar.zzb != 0);
                                i18 |= i28;
                                i14 = i3;
                                i16 = i22;
                                i17 = i13;
                                i15 = -1;
                            }
                            break;
                        case 8:
                            i13 = i26;
                            if (i23 != 2) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i6 = i22;
                                i7 = i13;
                                i5 = -1;
                                i4 = i25 == true ? 1 : 0;
                            } else {
                                iZzm = (536870912 & i24) == 0 ? zzabm.zzg(bArr2, i21, zzablVar) : zzabm.zzh(bArr2, i21, zzablVar);
                                unsafe2.putObject(obj2, j, zzablVar.zzc);
                                i18 |= i28;
                                i16 = i22;
                                i17 = i13;
                                i15 = -1;
                            }
                            break;
                        case 9:
                            i13 = i26;
                            if (i23 != 2) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i6 = i22;
                                i7 = i13;
                                i5 = -1;
                                i4 = i25 == true ? 1 : 0;
                            } else {
                                iZzm = zzabm.zzd(this.zzF(i13), bArr2, i21, i14, zzablVar);
                                Object object = unsafe2.getObject(obj2, j);
                                if (object == null) {
                                    unsafe2.putObject(obj2, j, zzablVar.zzc);
                                } else {
                                    unsafe2.putObject(obj2, j, zzadg.zzg(object, zzablVar.zzc));
                                }
                                i18 |= i28;
                                i16 = i22;
                                i17 = i13;
                                i15 = -1;
                            }
                            break;
                        case 10:
                            i13 = i26;
                            if (i23 != 2) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i6 = i22;
                                i7 = i13;
                                i5 = -1;
                                i4 = i25 == true ? 1 : 0;
                            } else {
                                iZzm = zzabm.zza(bArr2, i21, zzablVar);
                                unsafe2.putObject(obj2, j, zzablVar.zzc);
                                i18 |= i28;
                                i16 = i22;
                                i17 = i13;
                                i15 = -1;
                            }
                            break;
                        case 12:
                            i13 = i26;
                            if (i23 != 0) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i6 = i22;
                                i7 = i13;
                                i5 = -1;
                                i4 = i25 == true ? 1 : 0;
                            } else {
                                iZzm = zzabm.zzj(bArr2, i21, zzablVar);
                                unsafe2.putInt(obj2, j, zzablVar.zza);
                                i18 |= i28;
                                i16 = i22;
                                i17 = i13;
                                i15 = -1;
                            }
                            break;
                        case 15:
                            i13 = i26;
                            if (i23 != 0) {
                                obj = obj2;
                                unsafe = unsafe2;
                                i6 = i22;
                                i7 = i13;
                                i5 = -1;
                                i4 = i25 == true ? 1 : 0;
                            } else {
                                iZzm = zzabm.zzj(bArr2, i21, zzablVar);
                                unsafe2.putInt(obj2, j, zzacc.zzs(zzablVar.zza));
                                i18 |= i28;
                                i16 = i22;
                                i17 = i13;
                                i15 = -1;
                            }
                            break;
                        case 16:
                            if (i23 != 0) {
                                i13 = i26;
                                obj = obj2;
                                unsafe = unsafe2;
                                i6 = i22;
                                i7 = i13;
                                i5 = -1;
                                i4 = i25 == true ? 1 : 0;
                            } else {
                                int iZzm3 = zzabm.zzm(bArr2, i21, zzablVar);
                                Unsafe unsafe5 = unsafe2;
                                Object obj5 = obj2;
                                i13 = i26;
                                unsafe5.putLong(obj5, j, zzacc.zzt(zzablVar.zzb));
                                unsafe2 = unsafe5;
                                obj2 = obj5;
                                i18 |= i28;
                                iZzm = iZzm3;
                                i16 = i22;
                                i17 = i13;
                                i15 = -1;
                            }
                            break;
                        default:
                            i13 = i26;
                            obj = obj2;
                            unsafe = unsafe2;
                            i6 = i22;
                            i7 = i13;
                            i5 = -1;
                            i4 = i25 == true ? 1 : 0;
                            break;
                    }
                } else {
                    i7 = i26;
                    if (iZzB != 27) {
                        i8 = i21;
                        Unsafe unsafe6 = unsafe2;
                        if (iZzB <= 49) {
                            i9 = i18;
                            unsafe = unsafe6;
                            i5 = -1;
                            i11 = i19;
                            int iZzw = this.zzw(obj, bArr, i8, i3, i25 == true ? 1 : 0, i22, i23, i7, i24, iZzB, j, zzablVar);
                            i10 = i25 == true ? 1 : 0;
                            i12 = i22;
                            if (iZzw != i8) {
                                obj2 = obj;
                                iZzm = iZzw;
                                i17 = i7;
                                i16 = i12;
                                i19 = i11;
                                i15 = i5;
                                i18 = i9;
                                unsafe2 = unsafe;
                                bArr2 = bArr;
                                i14 = i3;
                            } else {
                                i21 = iZzw;
                                i6 = i12;
                                i4 = i10;
                            }
                        } else {
                            i9 = i18;
                            unsafe = unsafe6;
                            i5 = -1;
                            i10 = i25 == true ? 1 : 0;
                            i11 = i19;
                            i12 = i22;
                            if (iZzB == 50) {
                                if (i23 == 2) {
                                    int iZzt = zzt(obj, bArr, i8, i3, i7, j, zzablVar);
                                    if (iZzt != i8) {
                                        i7 = i7;
                                        this = this;
                                        obj2 = obj;
                                        bArr2 = bArr;
                                        zzablVar = zzablVar;
                                        iZzm = iZzt;
                                        i17 = i7;
                                        i16 = i12;
                                        i19 = i11;
                                        i15 = -1;
                                        i18 = i9;
                                        unsafe2 = unsafe;
                                        i14 = i3;
                                    } else {
                                        i7 = i7;
                                        i21 = iZzt;
                                    }
                                } else {
                                    i7 = i7;
                                    i21 = i8;
                                }
                                i6 = i12;
                                i4 = i10;
                            } else {
                                i6 = i12;
                                int iZzu = zzu(obj, bArr, i8, i3, i10 == true ? 1 : 0, i6, i23, i24, iZzB, j, i7, zzablVar);
                                obj = obj;
                                i4 = i10 == true ? 1 : 0;
                                if (iZzu != i8) {
                                    i7 = i7;
                                    i16 = i6;
                                    iZzm = iZzu;
                                    i17 = i7;
                                    obj2 = obj;
                                    i19 = i11;
                                    i15 = i5;
                                    i18 = i9;
                                    unsafe2 = unsafe;
                                    bArr2 = bArr;
                                    i14 = i3;
                                } else {
                                    i7 = i7;
                                    i21 = iZzu;
                                }
                            }
                        }
                    } else if (i23 == 2) {
                        zzadf zzadfVarZzd = (zzadf) unsafe2.getObject(obj2, j);
                        if (!zzadfVarZzd.zzc()) {
                            int size = zzadfVarZzd.size();
                            zzadfVarZzd = zzadfVarZzd.zzd(size == 0 ? 10 : size + size);
                            unsafe2.putObject(obj2, j, zzadfVarZzd);
                        }
                        int iZze = zzabm.zze(this.zzF(i7), i25 == true ? 1 : 0, bArr2, i21, i3, zzadfVarZzd, zzablVar);
                        bArr2 = bArr;
                        zzablVar = zzablVar;
                        iZzm = iZze;
                        i17 = i7;
                        unsafe2 = unsafe2;
                        i16 = i22;
                        i15 = -1;
                        obj2 = obj;
                        i14 = i3;
                    } else {
                        i8 = i21;
                        i11 = i19;
                        i9 = i18;
                        unsafe = unsafe2;
                        i12 = i22;
                        i5 = -1;
                        i10 = i25 == true ? 1 : 0;
                        i21 = i8;
                        i6 = i12;
                        i4 = i10;
                    }
                    i19 = i11;
                    i18 = i9;
                }
            }
            int iZzi = zzabm.zzi(i4 == true ? 1 : 0, bArr, i21, i3, zzd(obj), zzablVar);
            bArr2 = bArr;
            zzablVar = zzablVar;
            i16 = i6;
            i17 = i7;
            obj2 = obj;
            i15 = i5;
            unsafe2 = unsafe;
            i14 = i3;
            iZzm = iZzi;
            this = this;
        }
        Object obj6 = obj2;
        Unsafe unsafe7 = unsafe2;
        int i31 = i14;
        int i32 = i19;
        int i33 = i18;
        if (i32 != 1048575) {
            unsafe7.putInt(obj6, i32, i33);
        }
        if (iZzm == i31) {
            return iZzm;
        }
        throw zzadi.zzg();
    }

    private final int zzw(Object obj, byte[] bArr, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, long j2, zzabl zzablVar) throws IOException {
        int iZzl;
        Unsafe unsafe = zzb;
        zzadf zzadfVarZzd = (zzadf) unsafe.getObject(obj, j2);
        if (!zzadfVarZzd.zzc()) {
            int size = zzadfVarZzd.size();
            zzadfVarZzd = zzadfVarZzd.zzd(size == 0 ? 10 : size + size);
            unsafe.putObject(obj, j2, zzadfVarZzd);
        }
        zzadf zzadfVar = zzadfVarZzd;
        switch (i8) {
            case 18:
            case 35:
                if (i6 == 2) {
                    zzacj zzacjVar = (zzacj) zzadfVar;
                    int iZzj = zzabm.zzj(bArr, i2, zzablVar);
                    int i9 = zzablVar.zza + iZzj;
                    while (iZzj < i9) {
                        zzacjVar.zze(Double.longBitsToDouble(zzabm.zzn(bArr, iZzj)));
                        iZzj += 8;
                    }
                    if (iZzj == i9) {
                        return iZzj;
                    }
                    throw zzadi.zzi();
                }
                if (i6 == 1) {
                    zzacj zzacjVar2 = (zzacj) zzadfVar;
                    zzacjVar2.zze(Double.longBitsToDouble(zzabm.zzn(bArr, i2)));
                    int i10 = i2 + 8;
                    while (i10 < i3) {
                        int iZzj2 = zzabm.zzj(bArr, i10, zzablVar);
                        if (i4 != zzablVar.zza) {
                            break;
                        }
                        zzacjVar2.zze(Double.longBitsToDouble(zzabm.zzn(bArr, iZzj2)));
                        i10 = iZzj2 + 8;
                    }
                    return i10;
                }
                return i2;
            case 19:
            case 36:
                if (i6 == 2) {
                    zzact zzactVar = (zzact) zzadfVar;
                    int iZzj3 = zzabm.zzj(bArr, i2, zzablVar);
                    int i11 = zzablVar.zza + iZzj3;
                    while (iZzj3 < i11) {
                        zzactVar.zze(Float.intBitsToFloat(zzabm.zzb(bArr, iZzj3)));
                        iZzj3 += 4;
                    }
                    if (iZzj3 == i11) {
                        return iZzj3;
                    }
                    throw zzadi.zzi();
                }
                if (i6 == 5) {
                    zzact zzactVar2 = (zzact) zzadfVar;
                    zzactVar2.zze(Float.intBitsToFloat(zzabm.zzb(bArr, i2)));
                    int i12 = i2 + 4;
                    while (i12 < i3) {
                        int iZzj4 = zzabm.zzj(bArr, i12, zzablVar);
                        if (i4 != zzablVar.zza) {
                            break;
                        }
                        zzactVar2.zze(Float.intBitsToFloat(zzabm.zzb(bArr, iZzj4)));
                        i12 = iZzj4 + 4;
                    }
                    return i12;
                }
                return i2;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i6 == 2) {
                    zzadu zzaduVar = (zzadu) zzadfVar;
                    int iZzj5 = zzabm.zzj(bArr, i2, zzablVar);
                    int i13 = zzablVar.zza + iZzj5;
                    while (iZzj5 < i13) {
                        iZzj5 = zzabm.zzm(bArr, iZzj5, zzablVar);
                        zzaduVar.zzf(zzablVar.zzb);
                    }
                    if (iZzj5 == i13) {
                        return iZzj5;
                    }
                    throw zzadi.zzi();
                }
                if (i6 == 0) {
                    zzadu zzaduVar2 = (zzadu) zzadfVar;
                    int iZzm = zzabm.zzm(bArr, i2, zzablVar);
                    zzaduVar2.zzf(zzablVar.zzb);
                    while (iZzm < i3) {
                        int iZzj6 = zzabm.zzj(bArr, iZzm, zzablVar);
                        if (i4 != zzablVar.zza) {
                            break;
                        }
                        iZzm = zzabm.zzm(bArr, iZzj6, zzablVar);
                        zzaduVar2.zzf(zzablVar.zzb);
                    }
                    return iZzm;
                }
                return i2;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i6 == 2) {
                    return zzabm.zzf(bArr, i2, zzadfVar, zzablVar);
                }
                if (i6 == 0) {
                    return zzabm.zzl(i4, bArr, i2, i3, zzadfVar, zzablVar);
                }
                return i2;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i6 == 2) {
                    zzadu zzaduVar3 = (zzadu) zzadfVar;
                    int iZzj7 = zzabm.zzj(bArr, i2, zzablVar);
                    int i14 = zzablVar.zza + iZzj7;
                    while (iZzj7 < i14) {
                        zzaduVar3.zzf(zzabm.zzn(bArr, iZzj7));
                        iZzj7 += 8;
                    }
                    if (iZzj7 == i14) {
                        return iZzj7;
                    }
                    throw zzadi.zzi();
                }
                if (i6 == 1) {
                    zzadu zzaduVar4 = (zzadu) zzadfVar;
                    zzaduVar4.zzf(zzabm.zzn(bArr, i2));
                    int i15 = i2 + 8;
                    while (i15 < i3) {
                        int iZzj8 = zzabm.zzj(bArr, i15, zzablVar);
                        if (i4 != zzablVar.zza) {
                            break;
                        }
                        zzaduVar4.zzf(zzabm.zzn(bArr, iZzj8));
                        i15 = iZzj8 + 8;
                    }
                    return i15;
                }
                return i2;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i6 == 2) {
                    zzada zzadaVar = (zzada) zzadfVar;
                    int iZzj9 = zzabm.zzj(bArr, i2, zzablVar);
                    int i16 = zzablVar.zza + iZzj9;
                    while (iZzj9 < i16) {
                        zzadaVar.zzg(zzabm.zzb(bArr, iZzj9));
                        iZzj9 += 4;
                    }
                    if (iZzj9 == i16) {
                        return iZzj9;
                    }
                    throw zzadi.zzi();
                }
                if (i6 == 5) {
                    zzada zzadaVar2 = (zzada) zzadfVar;
                    zzadaVar2.zzg(zzabm.zzb(bArr, i2));
                    int i17 = i2 + 4;
                    while (i17 < i3) {
                        int iZzj10 = zzabm.zzj(bArr, i17, zzablVar);
                        if (i4 != zzablVar.zza) {
                            break;
                        }
                        zzadaVar2.zzg(zzabm.zzb(bArr, iZzj10));
                        i17 = iZzj10 + 4;
                    }
                    return i17;
                }
                return i2;
            case 25:
            case 42:
                if (i6 == 2) {
                    zzabn zzabnVar = (zzabn) zzadfVar;
                    int iZzj11 = zzabm.zzj(bArr, i2, zzablVar);
                    int i18 = zzablVar.zza + iZzj11;
                    while (iZzj11 < i18) {
                        iZzj11 = zzabm.zzm(bArr, iZzj11, zzablVar);
                        zzabnVar.zze(zzablVar.zzb != 0);
                    }
                    if (iZzj11 == i18) {
                        return iZzj11;
                    }
                    throw zzadi.zzi();
                }
                if (i6 == 0) {
                    zzabn zzabnVar2 = (zzabn) zzadfVar;
                    int iZzm2 = zzabm.zzm(bArr, i2, zzablVar);
                    zzabnVar2.zze(zzablVar.zzb != 0);
                    while (iZzm2 < i3) {
                        int iZzj12 = zzabm.zzj(bArr, iZzm2, zzablVar);
                        if (i4 != zzablVar.zza) {
                            break;
                        }
                        iZzm2 = zzabm.zzm(bArr, iZzj12, zzablVar);
                        zzabnVar2.zze(zzablVar.zzb != 0);
                    }
                    return iZzm2;
                }
                return i2;
            case 26:
                if (i6 == 2) {
                    if ((j & 536870912) == 0) {
                        int iZzj13 = zzabm.zzj(bArr, i2, zzablVar);
                        int i19 = zzablVar.zza;
                        if (i19 < 0) {
                            throw zzadi.zzf();
                        }
                        if (i19 == 0) {
                            zzadfVar.add("");
                        } else {
                            zzadfVar.add(new String(bArr, iZzj13, i19, zzadg.zzb));
                            iZzj13 += i19;
                        }
                        while (true) {
                            if (iZzj13 >= i3) {
                                break;
                            }
                            int iZzj14 = zzabm.zzj(bArr, iZzj13, zzablVar);
                            if (i4 != zzablVar.zza) {
                                break;
                            }
                            iZzj13 = zzabm.zzj(bArr, iZzj14, zzablVar);
                            int i20 = zzablVar.zza;
                            if (i20 < 0) {
                                throw zzadi.zzf();
                            }
                            if (i20 == 0) {
                                zzadfVar.add("");
                            } else {
                                zzadfVar.add(new String(bArr, iZzj13, i20, zzadg.zzb));
                                iZzj13 += i20;
                            }
                        }
                        return iZzj13;
                    }
                    int iZzj15 = zzabm.zzj(bArr, i2, zzablVar);
                    int i21 = zzablVar.zza;
                    if (i21 < 0) {
                        throw zzadi.zzf();
                    }
                    if (i21 == 0) {
                        zzadfVar.add("");
                    } else {
                        int i22 = iZzj15 + i21;
                        if (!zzafx.zzf(bArr, iZzj15, i22)) {
                            throw zzadi.zzd();
                        }
                        zzadfVar.add(new String(bArr, iZzj15, i21, zzadg.zzb));
                        iZzj15 = i22;
                    }
                    while (true) {
                        if (iZzj15 >= i3) {
                            break;
                        }
                        int iZzj16 = zzabm.zzj(bArr, iZzj15, zzablVar);
                        if (i4 != zzablVar.zza) {
                            break;
                        }
                        iZzj15 = zzabm.zzj(bArr, iZzj16, zzablVar);
                        int i23 = zzablVar.zza;
                        if (i23 < 0) {
                            throw zzadi.zzf();
                        }
                        if (i23 == 0) {
                            zzadfVar.add("");
                        } else {
                            int i24 = iZzj15 + i23;
                            if (!zzafx.zzf(bArr, iZzj15, i24)) {
                                throw zzadi.zzd();
                            }
                            zzadfVar.add(new String(bArr, iZzj15, i23, zzadg.zzb));
                            iZzj15 = i24;
                        }
                    }
                    return iZzj15;
                }
                return i2;
            case 27:
                if (i6 == 2) {
                    return zzabm.zze(zzF(i7), i4, bArr, i2, i3, zzadfVar, zzablVar);
                }
                return i2;
            case 28:
                if (i6 == 2) {
                    int iZzj17 = zzabm.zzj(bArr, i2, zzablVar);
                    int i25 = zzablVar.zza;
                    if (i25 < 0) {
                        throw zzadi.zzf();
                    }
                    if (i25 > bArr.length - iZzj17) {
                        throw zzadi.zzi();
                    }
                    if (i25 == 0) {
                        zzadfVar.add(zzaby.zzb);
                    } else {
                        zzadfVar.add(zzaby.zzo(bArr, iZzj17, i25));
                        iZzj17 += i25;
                    }
                    while (true) {
                        if (iZzj17 >= i3) {
                            break;
                        }
                        int iZzj18 = zzabm.zzj(bArr, iZzj17, zzablVar);
                        if (i4 != zzablVar.zza) {
                            break;
                        }
                        iZzj17 = zzabm.zzj(bArr, iZzj18, zzablVar);
                        int i26 = zzablVar.zza;
                        if (i26 < 0) {
                            throw zzadi.zzf();
                        }
                        if (i26 > bArr.length - iZzj17) {
                            throw zzadi.zzi();
                        }
                        if (i26 == 0) {
                            zzadfVar.add(zzaby.zzb);
                        } else {
                            zzadfVar.add(zzaby.zzo(bArr, iZzj17, i26));
                            iZzj17 += i26;
                        }
                    }
                    return iZzj17;
                }
                return i2;
            case 30:
            case 44:
                if (i6 != 2) {
                    if (i6 == 0) {
                        iZzl = zzabm.zzl(i4, bArr, i2, i3, zzadfVar, zzablVar);
                    }
                    return i2;
                }
                iZzl = zzabm.zzf(bArr, i2, zzadfVar, zzablVar);
                zzacz zzaczVar = (zzacz) obj;
                zzafj zzafjVar = zzaczVar.zzc;
                if (zzafjVar == zzafj.zzc()) {
                    zzafjVar = null;
                }
                Object objZzC = zzaet.zzC(i5, zzadfVar, zzE(i7), zzafjVar, this.zzo);
                if (objZzC == null) {
                    return iZzl;
                }
                zzaczVar.zzc = (zzafj) objZzC;
                return iZzl;
            case 33:
            case 47:
                if (i6 == 2) {
                    zzada zzadaVar3 = (zzada) zzadfVar;
                    int iZzj19 = zzabm.zzj(bArr, i2, zzablVar);
                    int i27 = zzablVar.zza + iZzj19;
                    while (iZzj19 < i27) {
                        iZzj19 = zzabm.zzj(bArr, iZzj19, zzablVar);
                        zzadaVar3.zzg(zzacc.zzs(zzablVar.zza));
                    }
                    if (iZzj19 == i27) {
                        return iZzj19;
                    }
                    throw zzadi.zzi();
                }
                if (i6 == 0) {
                    zzada zzadaVar4 = (zzada) zzadfVar;
                    int iZzj20 = zzabm.zzj(bArr, i2, zzablVar);
                    zzadaVar4.zzg(zzacc.zzs(zzablVar.zza));
                    while (iZzj20 < i3) {
                        int iZzj21 = zzabm.zzj(bArr, iZzj20, zzablVar);
                        if (i4 != zzablVar.zza) {
                            break;
                        }
                        iZzj20 = zzabm.zzj(bArr, iZzj21, zzablVar);
                        zzadaVar4.zzg(zzacc.zzs(zzablVar.zza));
                    }
                    return iZzj20;
                }
                return i2;
            case 34:
            case 48:
                if (i6 == 2) {
                    zzadu zzaduVar5 = (zzadu) zzadfVar;
                    int iZzj22 = zzabm.zzj(bArr, i2, zzablVar);
                    int i28 = zzablVar.zza + iZzj22;
                    while (iZzj22 < i28) {
                        iZzj22 = zzabm.zzm(bArr, iZzj22, zzablVar);
                        zzaduVar5.zzf(zzacc.zzt(zzablVar.zzb));
                    }
                    if (iZzj22 == i28) {
                        return iZzj22;
                    }
                    throw zzadi.zzi();
                }
                if (i6 == 0) {
                    zzadu zzaduVar6 = (zzadu) zzadfVar;
                    int iZzm3 = zzabm.zzm(bArr, i2, zzablVar);
                    zzaduVar6.zzf(zzacc.zzt(zzablVar.zzb));
                    while (iZzm3 < i3) {
                        int iZzj23 = zzabm.zzj(bArr, iZzm3, zzablVar);
                        if (i4 != zzablVar.zza) {
                            break;
                        }
                        iZzm3 = zzabm.zzm(bArr, iZzj23, zzablVar);
                        zzaduVar6.zzf(zzacc.zzt(zzablVar.zzb));
                    }
                    return iZzm3;
                }
                return i2;
            default:
                if (i6 == 3) {
                    zzaer zzaerVarZzF = zzF(i7);
                    int i29 = (i4 & (-8)) | 4;
                    int iZzc = zzabm.zzc(zzaerVarZzF, bArr, i2, i3, i29, zzablVar);
                    int i30 = i29;
                    zzabl zzablVar2 = zzablVar;
                    zzadfVar.add(zzablVar2.zzc);
                    while (iZzc < i3) {
                        int iZzj24 = zzabm.zzj(bArr, iZzc, zzablVar2);
                        if (i4 != zzablVar2.zza) {
                            break;
                        }
                        int i31 = i30;
                        zzabl zzablVar3 = zzablVar2;
                        iZzc = zzabm.zzc(zzaerVarZzF, bArr, iZzj24, i3, i31, zzablVar3);
                        zzadfVar.add(zzablVar3.zzc);
                        i30 = i31;
                        zzablVar2 = zzablVar3;
                    }
                    return iZzc;
                }
                return i2;
        }
    }

    private final int zzx(int i2) {
        if (i2 < this.zze || i2 > this.zzf) {
            return -1;
        }
        return zzA(i2, 0);
    }

    private final int zzy(int i2, int i3) {
        if (i2 < this.zze || i2 > this.zzf) {
            return -1;
        }
        return zzA(i2, i3);
    }

    private final int zzz(int i2) {
        return this.zzc[i2 + 2];
    }

    @Override // com.google.android.gms.internal.pal.zzaer
    public final int zza(Object obj) {
        return this.zzj ? zzr(obj) : zzq(obj);
    }

    @Override // com.google.android.gms.internal.pal.zzaer
    public final int zzb(Object obj) {
        int i2;
        int iZzc;
        int i3;
        int iZzc2;
        int length = this.zzc.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5 += 3) {
            int iZzC = zzC(i5);
            int i6 = this.zzc[i5];
            long j = 1048575 & iZzC;
            int iHashCode = 37;
            switch (zzB(iZzC)) {
                case 0:
                    i2 = i4 * 53;
                    iZzc = zzadg.zzc(Double.doubleToLongBits(zzafs.zza(obj, j)));
                    i4 = iZzc + i2;
                    break;
                case 1:
                    i2 = i4 * 53;
                    iZzc = Float.floatToIntBits(zzafs.zzb(obj, j));
                    i4 = iZzc + i2;
                    break;
                case 2:
                    i2 = i4 * 53;
                    iZzc = zzadg.zzc(zzafs.zzd(obj, j));
                    i4 = iZzc + i2;
                    break;
                case 3:
                    i2 = i4 * 53;
                    iZzc = zzadg.zzc(zzafs.zzd(obj, j));
                    i4 = iZzc + i2;
                    break;
                case 4:
                    i3 = i4 * 53;
                    iZzc2 = zzafs.zzc(obj, j);
                    i4 = i3 + iZzc2;
                    break;
                case 5:
                    i2 = i4 * 53;
                    iZzc = zzadg.zzc(zzafs.zzd(obj, j));
                    i4 = iZzc + i2;
                    break;
                case 6:
                    i3 = i4 * 53;
                    iZzc2 = zzafs.zzc(obj, j);
                    i4 = i3 + iZzc2;
                    break;
                case 7:
                    i2 = i4 * 53;
                    iZzc = zzadg.zza(zzafs.zzw(obj, j));
                    i4 = iZzc + i2;
                    break;
                case 8:
                    i2 = i4 * 53;
                    iZzc = ((String) zzafs.zzf(obj, j)).hashCode();
                    i4 = iZzc + i2;
                    break;
                case 9:
                    Object objZzf = zzafs.zzf(obj, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
                    break;
                case 10:
                    i2 = i4 * 53;
                    iZzc = zzafs.zzf(obj, j).hashCode();
                    i4 = iZzc + i2;
                    break;
                case 11:
                    i3 = i4 * 53;
                    iZzc2 = zzafs.zzc(obj, j);
                    i4 = i3 + iZzc2;
                    break;
                case 12:
                    i3 = i4 * 53;
                    iZzc2 = zzafs.zzc(obj, j);
                    i4 = i3 + iZzc2;
                    break;
                case 13:
                    i3 = i4 * 53;
                    iZzc2 = zzafs.zzc(obj, j);
                    i4 = i3 + iZzc2;
                    break;
                case 14:
                    i2 = i4 * 53;
                    iZzc = zzadg.zzc(zzafs.zzd(obj, j));
                    i4 = iZzc + i2;
                    break;
                case 15:
                    i3 = i4 * 53;
                    iZzc2 = zzafs.zzc(obj, j);
                    i4 = i3 + iZzc2;
                    break;
                case 16:
                    i2 = i4 * 53;
                    iZzc = zzadg.zzc(zzafs.zzd(obj, j));
                    i4 = iZzc + i2;
                    break;
                case 17:
                    Object objZzf2 = zzafs.zzf(obj, j);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i2 = i4 * 53;
                    iZzc = zzafs.zzf(obj, j).hashCode();
                    i4 = iZzc + i2;
                    break;
                case 50:
                    i2 = i4 * 53;
                    iZzc = zzafs.zzf(obj, j).hashCode();
                    i4 = iZzc + i2;
                    break;
                case 51:
                    if (zzV(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iZzc = zzadg.zzc(Double.doubleToLongBits(zzo(obj, j)));
                        i4 = iZzc + i2;
                    }
                    break;
                case 52:
                    if (zzV(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iZzc = Float.floatToIntBits(zzp(obj, j));
                        i4 = iZzc + i2;
                    }
                    break;
                case 53:
                    if (zzV(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iZzc = zzadg.zzc(zzD(obj, j));
                        i4 = iZzc + i2;
                    }
                    break;
                case 54:
                    if (zzV(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iZzc = zzadg.zzc(zzD(obj, j));
                        i4 = iZzc + i2;
                    }
                    break;
                case 55:
                    if (zzV(obj, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc2 = zzs(obj, j);
                        i4 = i3 + iZzc2;
                    }
                    break;
                case 56:
                    if (zzV(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iZzc = zzadg.zzc(zzD(obj, j));
                        i4 = iZzc + i2;
                    }
                    break;
                case 57:
                    if (zzV(obj, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc2 = zzs(obj, j);
                        i4 = i3 + iZzc2;
                    }
                    break;
                case 58:
                    if (zzV(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iZzc = zzadg.zza(zzW(obj, j));
                        i4 = iZzc + i2;
                    }
                    break;
                case 59:
                    if (zzV(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iZzc = ((String) zzafs.zzf(obj, j)).hashCode();
                        i4 = iZzc + i2;
                    }
                    break;
                case 60:
                    if (zzV(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iZzc = zzafs.zzf(obj, j).hashCode();
                        i4 = iZzc + i2;
                    }
                    break;
                case 61:
                    if (zzV(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iZzc = zzafs.zzf(obj, j).hashCode();
                        i4 = iZzc + i2;
                    }
                    break;
                case 62:
                    if (zzV(obj, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc2 = zzs(obj, j);
                        i4 = i3 + iZzc2;
                    }
                    break;
                case 63:
                    if (zzV(obj, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc2 = zzs(obj, j);
                        i4 = i3 + iZzc2;
                    }
                    break;
                case 64:
                    if (zzV(obj, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc2 = zzs(obj, j);
                        i4 = i3 + iZzc2;
                    }
                    break;
                case 65:
                    if (zzV(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iZzc = zzadg.zzc(zzD(obj, j));
                        i4 = iZzc + i2;
                    }
                    break;
                case 66:
                    if (zzV(obj, i6, i5)) {
                        i3 = i4 * 53;
                        iZzc2 = zzs(obj, j);
                        i4 = i3 + iZzc2;
                    }
                    break;
                case 67:
                    if (zzV(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iZzc = zzadg.zzc(zzD(obj, j));
                        i4 = iZzc + i2;
                    }
                    break;
                case 68:
                    if (zzV(obj, i6, i5)) {
                        i2 = i4 * 53;
                        iZzc = zzafs.zzf(obj, j).hashCode();
                        i4 = iZzc + i2;
                    }
                    break;
            }
        }
        int iHashCode2 = this.zzo.zzd(obj).hashCode() + (i4 * 53);
        if (!this.zzh) {
            return iHashCode2;
        }
        this.zzp.zza(obj);
        throw null;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 12821. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int zzc(java.lang.Object r28, byte[] r29, int r30, int r31, int r32, com.google.android.gms.internal.pal.zzabl r33) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.pal.zzaei.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.pal.zzabl):int");
    }

    @Override // com.google.android.gms.internal.pal.zzaer
    public final Object zze() {
        return ((zzacz) this.zzg).zzb(4, null, null);
    }

    @Override // com.google.android.gms.internal.pal.zzaer
    public final void zzf(Object obj) {
        int i2;
        int[] iArr;
        int i3 = this.zzl;
        while (true) {
            i2 = this.zzm;
            iArr = this.zzk;
            if (i3 >= i2) {
                break;
            }
            long jZzC = zzC(iArr[i3]) & 1048575;
            Object objZzf = zzafs.zzf(obj, jZzC);
            if (objZzf != null) {
                ((zzadz) objZzf).zzc();
                zzafs.zzs(obj, jZzC, objZzf);
            }
            i3++;
        }
        int length = iArr.length;
        while (i2 < length) {
            this.zzn.zzb(obj, this.zzk[i2]);
            i2++;
        }
        this.zzo.zzm(obj);
        if (this.zzh) {
            this.zzp.zze(obj);
        }
    }

    @Override // com.google.android.gms.internal.pal.zzaer
    public final void zzg(Object obj, Object obj2) {
        obj2.getClass();
        for (int i2 = 0; i2 < this.zzc.length; i2 += 3) {
            int iZzC = zzC(i2);
            long j = 1048575 & iZzC;
            int i3 = this.zzc[i2];
            switch (zzB(iZzC)) {
                case 0:
                    if (zzS(obj2, i2)) {
                        zzafs.zzo(obj, j, zzafs.zza(obj2, j));
                        zzM(obj, i2);
                    }
                    break;
                case 1:
                    if (zzS(obj2, i2)) {
                        zzafs.zzp(obj, j, zzafs.zzb(obj2, j));
                        zzM(obj, i2);
                    }
                    break;
                case 2:
                    if (zzS(obj2, i2)) {
                        zzafs.zzr(obj, j, zzafs.zzd(obj2, j));
                        zzM(obj, i2);
                    }
                    break;
                case 3:
                    if (zzS(obj2, i2)) {
                        zzafs.zzr(obj, j, zzafs.zzd(obj2, j));
                        zzM(obj, i2);
                    }
                    break;
                case 4:
                    if (zzS(obj2, i2)) {
                        zzafs.zzq(obj, j, zzafs.zzc(obj2, j));
                        zzM(obj, i2);
                    }
                    break;
                case 5:
                    if (zzS(obj2, i2)) {
                        zzafs.zzr(obj, j, zzafs.zzd(obj2, j));
                        zzM(obj, i2);
                    }
                    break;
                case 6:
                    if (zzS(obj2, i2)) {
                        zzafs.zzq(obj, j, zzafs.zzc(obj2, j));
                        zzM(obj, i2);
                    }
                    break;
                case 7:
                    if (zzS(obj2, i2)) {
                        zzafs.zzm(obj, j, zzafs.zzw(obj2, j));
                        zzM(obj, i2);
                    }
                    break;
                case 8:
                    if (zzS(obj2, i2)) {
                        zzafs.zzs(obj, j, zzafs.zzf(obj2, j));
                        zzM(obj, i2);
                    }
                    break;
                case 9:
                    zzJ(obj, obj2, i2);
                    break;
                case 10:
                    if (zzS(obj2, i2)) {
                        zzafs.zzs(obj, j, zzafs.zzf(obj2, j));
                        zzM(obj, i2);
                    }
                    break;
                case 11:
                    if (zzS(obj2, i2)) {
                        zzafs.zzq(obj, j, zzafs.zzc(obj2, j));
                        zzM(obj, i2);
                    }
                    break;
                case 12:
                    if (zzS(obj2, i2)) {
                        zzafs.zzq(obj, j, zzafs.zzc(obj2, j));
                        zzM(obj, i2);
                    }
                    break;
                case 13:
                    if (zzS(obj2, i2)) {
                        zzafs.zzq(obj, j, zzafs.zzc(obj2, j));
                        zzM(obj, i2);
                    }
                    break;
                case 14:
                    if (zzS(obj2, i2)) {
                        zzafs.zzr(obj, j, zzafs.zzd(obj2, j));
                        zzM(obj, i2);
                    }
                    break;
                case 15:
                    if (zzS(obj2, i2)) {
                        zzafs.zzq(obj, j, zzafs.zzc(obj2, j));
                        zzM(obj, i2);
                    }
                    break;
                case 16:
                    if (zzS(obj2, i2)) {
                        zzafs.zzr(obj, j, zzafs.zzd(obj2, j));
                        zzM(obj, i2);
                    }
                    break;
                case 17:
                    zzJ(obj, obj2, i2);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzn.zzc(obj, obj2, j);
                    break;
                case 50:
                    zzaet.zzaa(this.zzr, obj, obj2, j);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzV(obj2, i3, i2)) {
                        zzafs.zzs(obj, j, zzafs.zzf(obj2, j));
                        zzN(obj, i3, i2);
                    }
                    break;
                case 60:
                    zzK(obj, obj2, i2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzV(obj2, i3, i2)) {
                        zzafs.zzs(obj, j, zzafs.zzf(obj2, j));
                        zzN(obj, i3, i2);
                    }
                    break;
                case 68:
                    zzK(obj, obj2, i2);
                    break;
            }
        }
        zzaet.zzF(this.zzo, obj, obj2);
        if (this.zzh) {
            zzaet.zzE(this.zzp, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.pal.zzaer
    public final void zzh(Object obj, zzaeq zzaeqVar, zzacm zzacmVar) throws IOException {
        zzacmVar.getClass();
        zzafi zzafiVar = this.zzo;
        zzacn zzacnVar = this.zzp;
        zzacr zzacrVarZzb = null;
        Object objZzG = null;
        while (true) {
            try {
                int iZzc = zzaeqVar.zzc();
                int iZzx = zzx(iZzc);
                if (iZzx >= 0) {
                    int iZzC = zzC(iZzx);
                    try {
                        switch (zzB(iZzC)) {
                            case 0:
                                zzafs.zzo(obj, iZzC & 1048575, zzaeqVar.zza());
                                zzM(obj, iZzx);
                                break;
                            case 1:
                                zzafs.zzp(obj, iZzC & 1048575, zzaeqVar.zzb());
                                zzM(obj, iZzx);
                                break;
                            case 2:
                                zzafs.zzr(obj, iZzC & 1048575, zzaeqVar.zzl());
                                zzM(obj, iZzx);
                                break;
                            case 3:
                                zzafs.zzr(obj, iZzC & 1048575, zzaeqVar.zzo());
                                zzM(obj, iZzx);
                                break;
                            case 4:
                                zzafs.zzq(obj, iZzC & 1048575, zzaeqVar.zzg());
                                zzM(obj, iZzx);
                                break;
                            case 5:
                                zzafs.zzr(obj, iZzC & 1048575, zzaeqVar.zzk());
                                zzM(obj, iZzx);
                                break;
                            case 6:
                                zzafs.zzq(obj, iZzC & 1048575, zzaeqVar.zzf());
                                zzM(obj, iZzx);
                                break;
                            case 7:
                                zzafs.zzm(obj, iZzC & 1048575, zzaeqVar.zzN());
                                zzM(obj, iZzx);
                                break;
                            case 8:
                                zzL(obj, iZzC, zzaeqVar);
                                zzM(obj, iZzx);
                                break;
                            case 9:
                                if (zzS(obj, iZzx)) {
                                    long j = iZzC & 1048575;
                                    zzafs.zzs(obj, j, zzadg.zzg(zzafs.zzf(obj, j), zzaeqVar.zzs(zzF(iZzx), zzacmVar)));
                                } else {
                                    zzafs.zzs(obj, iZzC & 1048575, zzaeqVar.zzs(zzF(iZzx), zzacmVar));
                                    zzM(obj, iZzx);
                                }
                                break;
                            case 10:
                                zzafs.zzs(obj, iZzC & 1048575, zzaeqVar.zzp());
                                zzM(obj, iZzx);
                                break;
                            case 11:
                                zzafs.zzq(obj, iZzC & 1048575, zzaeqVar.zzj());
                                zzM(obj, iZzx);
                                break;
                            case 12:
                                int iZze = zzaeqVar.zze();
                                zzadd zzaddVarZzE = zzE(iZzx);
                                if (zzaddVarZzE == null || zzaddVarZzE.zza(iZze)) {
                                    zzafs.zzq(obj, iZzC & 1048575, iZze);
                                    zzM(obj, iZzx);
                                } else {
                                    objZzG = zzaet.zzD(iZzc, iZze, objZzG, zzafiVar);
                                }
                                break;
                            case 13:
                                zzafs.zzq(obj, iZzC & 1048575, zzaeqVar.zzh());
                                zzM(obj, iZzx);
                                break;
                            case 14:
                                zzafs.zzr(obj, iZzC & 1048575, zzaeqVar.zzm());
                                zzM(obj, iZzx);
                                break;
                            case 15:
                                zzafs.zzq(obj, iZzC & 1048575, zzaeqVar.zzi());
                                zzM(obj, iZzx);
                                break;
                            case 16:
                                zzafs.zzr(obj, iZzC & 1048575, zzaeqVar.zzn());
                                zzM(obj, iZzx);
                                break;
                            case 17:
                                if (zzS(obj, iZzx)) {
                                    long j2 = iZzC & 1048575;
                                    zzafs.zzs(obj, j2, zzadg.zzg(zzafs.zzf(obj, j2), zzaeqVar.zzr(zzF(iZzx), zzacmVar)));
                                } else {
                                    zzafs.zzs(obj, iZzC & 1048575, zzaeqVar.zzr(zzF(iZzx), zzacmVar));
                                    zzM(obj, iZzx);
                                }
                                break;
                            case 18:
                                zzaeqVar.zzx(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 19:
                                zzaeqVar.zzB(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 20:
                                zzaeqVar.zzE(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 21:
                                zzaeqVar.zzM(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 22:
                                zzaeqVar.zzD(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 23:
                                zzaeqVar.zzA(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 24:
                                zzaeqVar.zzz(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 25:
                                zzaeqVar.zzv(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 26:
                                boolean zZzR = zzR(iZzC);
                                zzadt zzadtVar = this.zzn;
                                if (zZzR) {
                                    ((zzacd) zzaeqVar).zzK(zzadtVar.zza(obj, iZzC & 1048575), true);
                                } else {
                                    ((zzacd) zzaeqVar).zzK(zzadtVar.zza(obj, iZzC & 1048575), false);
                                }
                                break;
                            case 27:
                                zzaeqVar.zzF(this.zzn.zza(obj, iZzC & 1048575), zzF(iZzx), zzacmVar);
                                break;
                            case 28:
                                zzaeqVar.zzw(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 29:
                                zzaeqVar.zzL(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 30:
                                List listZza = this.zzn.zza(obj, iZzC & 1048575);
                                zzaeqVar.zzy(listZza);
                                objZzG = zzaet.zzC(iZzc, listZza, zzE(iZzx), objZzG, zzafiVar);
                                break;
                            case 31:
                                zzaeqVar.zzG(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 32:
                                zzaeqVar.zzH(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 33:
                                zzaeqVar.zzI(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 34:
                                zzaeqVar.zzJ(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 35:
                                zzaeqVar.zzx(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 36:
                                zzaeqVar.zzB(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 37:
                                zzaeqVar.zzE(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 38:
                                zzaeqVar.zzM(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 39:
                                zzaeqVar.zzD(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 40:
                                zzaeqVar.zzA(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 41:
                                zzaeqVar.zzz(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 42:
                                zzaeqVar.zzv(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 43:
                                zzaeqVar.zzL(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 44:
                                List listZza2 = this.zzn.zza(obj, iZzC & 1048575);
                                zzaeqVar.zzy(listZza2);
                                objZzG = zzaet.zzC(iZzc, listZza2, zzE(iZzx), objZzG, zzafiVar);
                                break;
                            case 45:
                                zzaeqVar.zzG(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 46:
                                zzaeqVar.zzH(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 47:
                                zzaeqVar.zzI(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 48:
                                zzaeqVar.zzJ(this.zzn.zza(obj, iZzC & 1048575));
                                break;
                            case 49:
                                zzaeqVar.zzC(this.zzn.zza(obj, iZzC & 1048575), zzF(iZzx), zzacmVar);
                                break;
                            case 50:
                                Object objZzH = zzH(iZzx);
                                long jZzC = zzC(iZzx) & 1048575;
                                Object objZzf = zzafs.zzf(obj, jZzC);
                                if (objZzf == null) {
                                    objZzf = zzadz.zza().zzb();
                                    zzafs.zzs(obj, jZzC, objZzf);
                                } else if (zzaea.zzb(objZzf)) {
                                    Object objZzb = zzadz.zza().zzb();
                                    zzaea.zzc(objZzb, objZzf);
                                    zzafs.zzs(obj, jZzC, objZzb);
                                    objZzf = objZzb;
                                }
                                throw null;
                            case 51:
                                zzafs.zzs(obj, iZzC & 1048575, Double.valueOf(zzaeqVar.zza()));
                                zzN(obj, iZzc, iZzx);
                                break;
                            case 52:
                                zzafs.zzs(obj, iZzC & 1048575, Float.valueOf(zzaeqVar.zzb()));
                                zzN(obj, iZzc, iZzx);
                                break;
                            case 53:
                                zzafs.zzs(obj, iZzC & 1048575, Long.valueOf(zzaeqVar.zzl()));
                                zzN(obj, iZzc, iZzx);
                                break;
                            case 54:
                                zzafs.zzs(obj, iZzC & 1048575, Long.valueOf(zzaeqVar.zzo()));
                                zzN(obj, iZzc, iZzx);
                                break;
                            case 55:
                                zzafs.zzs(obj, iZzC & 1048575, Integer.valueOf(zzaeqVar.zzg()));
                                zzN(obj, iZzc, iZzx);
                                break;
                            case 56:
                                zzafs.zzs(obj, iZzC & 1048575, Long.valueOf(zzaeqVar.zzk()));
                                zzN(obj, iZzc, iZzx);
                                break;
                            case 57:
                                zzafs.zzs(obj, iZzC & 1048575, Integer.valueOf(zzaeqVar.zzf()));
                                zzN(obj, iZzc, iZzx);
                                break;
                            case 58:
                                zzafs.zzs(obj, iZzC & 1048575, Boolean.valueOf(zzaeqVar.zzN()));
                                zzN(obj, iZzc, iZzx);
                                break;
                            case 59:
                                zzL(obj, iZzC, zzaeqVar);
                                zzN(obj, iZzc, iZzx);
                                break;
                            case 60:
                                if (zzV(obj, iZzc, iZzx)) {
                                    long j3 = iZzC & 1048575;
                                    zzafs.zzs(obj, j3, zzadg.zzg(zzafs.zzf(obj, j3), zzaeqVar.zzs(zzF(iZzx), zzacmVar)));
                                } else {
                                    zzafs.zzs(obj, iZzC & 1048575, zzaeqVar.zzs(zzF(iZzx), zzacmVar));
                                    zzM(obj, iZzx);
                                }
                                zzN(obj, iZzc, iZzx);
                                break;
                            case 61:
                                zzafs.zzs(obj, iZzC & 1048575, zzaeqVar.zzp());
                                zzN(obj, iZzc, iZzx);
                                break;
                            case 62:
                                zzafs.zzs(obj, iZzC & 1048575, Integer.valueOf(zzaeqVar.zzj()));
                                zzN(obj, iZzc, iZzx);
                                break;
                            case 63:
                                int iZze2 = zzaeqVar.zze();
                                zzadd zzaddVarZzE2 = zzE(iZzx);
                                if (zzaddVarZzE2 == null || zzaddVarZzE2.zza(iZze2)) {
                                    zzafs.zzs(obj, iZzC & 1048575, Integer.valueOf(iZze2));
                                    zzN(obj, iZzc, iZzx);
                                } else {
                                    objZzG = zzaet.zzD(iZzc, iZze2, objZzG, zzafiVar);
                                }
                                break;
                            case 64:
                                zzafs.zzs(obj, iZzC & 1048575, Integer.valueOf(zzaeqVar.zzh()));
                                zzN(obj, iZzc, iZzx);
                                break;
                            case 65:
                                zzafs.zzs(obj, iZzC & 1048575, Long.valueOf(zzaeqVar.zzm()));
                                zzN(obj, iZzc, iZzx);
                                break;
                            case 66:
                                zzafs.zzs(obj, iZzC & 1048575, Integer.valueOf(zzaeqVar.zzi()));
                                zzN(obj, iZzc, iZzx);
                                break;
                            case 67:
                                zzafs.zzs(obj, iZzC & 1048575, Long.valueOf(zzaeqVar.zzn()));
                                zzN(obj, iZzc, iZzx);
                                break;
                            case 68:
                                zzafs.zzs(obj, iZzC & 1048575, zzaeqVar.zzr(zzF(iZzx), zzacmVar));
                                zzN(obj, iZzc, iZzx);
                                break;
                            default:
                                if (objZzG == null) {
                                    objZzG = zzafiVar.zzf();
                                }
                                if (!zzafiVar.zzq(objZzG, zzaeqVar)) {
                                    for (int i2 = this.zzl; i2 < this.zzm; i2++) {
                                        objZzG = zzG(obj, this.zzk[i2], objZzG, zzafiVar);
                                    }
                                    if (objZzG != null) {
                                        zzafiVar.zzn(obj, objZzG);
                                        return;
                                    }
                                    return;
                                }
                                break;
                                break;
                        }
                    } catch (zzadh unused) {
                        zzafiVar.zzr(zzaeqVar);
                        if (objZzG == null) {
                            objZzG = zzafiVar.zzc(obj);
                        }
                        if (!zzafiVar.zzq(objZzG, zzaeqVar)) {
                            for (int i3 = this.zzl; i3 < this.zzm; i3++) {
                                objZzG = zzG(obj, this.zzk[i3], objZzG, zzafiVar);
                            }
                            if (objZzG != null) {
                                zzafiVar.zzn(obj, objZzG);
                                return;
                            }
                            return;
                        }
                    }
                } else {
                    if (iZzc == Integer.MAX_VALUE) {
                        for (int i4 = this.zzl; i4 < this.zzm; i4++) {
                            objZzG = zzG(obj, this.zzk[i4], objZzG, zzafiVar);
                        }
                        if (objZzG != null) {
                            zzafiVar.zzn(obj, objZzG);
                            return;
                        }
                        return;
                    }
                    Object objZzc = !this.zzh ? null : zzacnVar.zzc(zzacmVar, this.zzg, iZzc);
                    if (objZzc != null) {
                        if (zzacrVarZzb == null) {
                            zzacrVarZzb = zzacnVar.zzb(obj);
                        }
                        zzacm zzacmVar2 = zzacmVar;
                        zzacr zzacrVar = zzacrVarZzb;
                        zzaeq zzaeqVar2 = zzaeqVar;
                        objZzG = zzacnVar.zzd(zzaeqVar2, objZzc, zzacmVar2, zzacrVar, objZzG, zzafiVar);
                        zzaeqVar = zzaeqVar2;
                        zzacmVar = zzacmVar2;
                        zzacrVarZzb = zzacrVar;
                    } else {
                        zzafiVar.zzr(zzaeqVar);
                        if (objZzG == null) {
                            objZzG = zzafiVar.zzc(obj);
                        }
                        if (!zzafiVar.zzq(objZzG, zzaeqVar)) {
                            for (int i5 = this.zzl; i5 < this.zzm; i5++) {
                                objZzG = zzG(obj, this.zzk[i5], objZzG, zzafiVar);
                            }
                            if (objZzG != null) {
                                zzafiVar.zzn(obj, objZzG);
                                return;
                            }
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                for (int i6 = this.zzl; i6 < this.zzm; i6++) {
                    objZzG = zzG(obj, this.zzk[i6], objZzG, zzafiVar);
                }
                if (objZzG == null) {
                    throw th;
                }
                zzafiVar.zzn(obj, objZzG);
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.pal.zzaer
    public final void zzi(Object obj, byte[] bArr, int i2, int i3, zzabl zzablVar) throws IOException {
        if (this.zzj) {
            zzv(obj, bArr, i2, i3, zzablVar);
        } else {
            zzc(obj, bArr, i2, i3, 0, zzablVar);
        }
    }

    @Override // com.google.android.gms.internal.pal.zzaer
    public final void zzj(Object obj, zzaga zzagaVar) throws IOException {
        if (!this.zzj) {
            zzO(obj, zzagaVar);
            return;
        }
        if (this.zzh) {
            this.zzp.zza(obj);
            throw null;
        }
        int length = this.zzc.length;
        for (int i2 = 0; i2 < length; i2 += 3) {
            int iZzC = zzC(i2);
            int i3 = this.zzc[i2];
            switch (zzB(iZzC)) {
                case 0:
                    if (zzS(obj, i2)) {
                        zzagaVar.zzf(i3, zzafs.zza(obj, iZzC & 1048575));
                    }
                    break;
                case 1:
                    if (zzS(obj, i2)) {
                        zzagaVar.zzo(i3, zzafs.zzb(obj, iZzC & 1048575));
                    }
                    break;
                case 2:
                    if (zzS(obj, i2)) {
                        zzagaVar.zzt(i3, zzafs.zzd(obj, iZzC & 1048575));
                    }
                    break;
                case 3:
                    if (zzS(obj, i2)) {
                        zzagaVar.zzJ(i3, zzafs.zzd(obj, iZzC & 1048575));
                    }
                    break;
                case 4:
                    if (zzS(obj, i2)) {
                        zzagaVar.zzr(i3, zzafs.zzc(obj, iZzC & 1048575));
                    }
                    break;
                case 5:
                    if (zzS(obj, i2)) {
                        zzagaVar.zzm(i3, zzafs.zzd(obj, iZzC & 1048575));
                    }
                    break;
                case 6:
                    if (zzS(obj, i2)) {
                        zzagaVar.zzk(i3, zzafs.zzc(obj, iZzC & 1048575));
                    }
                    break;
                case 7:
                    if (zzS(obj, i2)) {
                        zzagaVar.zzb(i3, zzafs.zzw(obj, iZzC & 1048575));
                    }
                    break;
                case 8:
                    if (zzS(obj, i2)) {
                        zzX(i3, zzafs.zzf(obj, iZzC & 1048575), zzagaVar);
                    }
                    break;
                case 9:
                    if (zzS(obj, i2)) {
                        zzagaVar.zzv(i3, zzafs.zzf(obj, iZzC & 1048575), zzF(i2));
                    }
                    break;
                case 10:
                    if (zzS(obj, i2)) {
                        zzagaVar.zzd(i3, (zzaby) zzafs.zzf(obj, iZzC & 1048575));
                    }
                    break;
                case 11:
                    if (zzS(obj, i2)) {
                        zzagaVar.zzH(i3, zzafs.zzc(obj, iZzC & 1048575));
                    }
                    break;
                case 12:
                    if (zzS(obj, i2)) {
                        zzagaVar.zzi(i3, zzafs.zzc(obj, iZzC & 1048575));
                    }
                    break;
                case 13:
                    if (zzS(obj, i2)) {
                        zzagaVar.zzw(i3, zzafs.zzc(obj, iZzC & 1048575));
                    }
                    break;
                case 14:
                    if (zzS(obj, i2)) {
                        zzagaVar.zzy(i3, zzafs.zzd(obj, iZzC & 1048575));
                    }
                    break;
                case 15:
                    if (zzS(obj, i2)) {
                        zzagaVar.zzA(i3, zzafs.zzc(obj, iZzC & 1048575));
                    }
                    break;
                case 16:
                    if (zzS(obj, i2)) {
                        zzagaVar.zzC(i3, zzafs.zzd(obj, iZzC & 1048575));
                    }
                    break;
                case 17:
                    if (zzS(obj, i2)) {
                        zzagaVar.zzq(i3, zzafs.zzf(obj, iZzC & 1048575), zzF(i2));
                    }
                    break;
                case 18:
                    zzaet.zzJ(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, false);
                    break;
                case 19:
                    zzaet.zzN(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, false);
                    break;
                case 20:
                    zzaet.zzQ(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, false);
                    break;
                case 21:
                    zzaet.zzY(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, false);
                    break;
                case 22:
                    zzaet.zzP(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, false);
                    break;
                case 23:
                    zzaet.zzM(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, false);
                    break;
                case 24:
                    zzaet.zzL(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, false);
                    break;
                case 25:
                    zzaet.zzH(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, false);
                    break;
                case 26:
                    zzaet.zzW(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar);
                    break;
                case 27:
                    zzaet.zzR(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, zzF(i2));
                    break;
                case 28:
                    zzaet.zzI(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar);
                    break;
                case 29:
                    zzaet.zzX(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, false);
                    break;
                case 30:
                    zzaet.zzK(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, false);
                    break;
                case 31:
                    zzaet.zzS(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, false);
                    break;
                case 32:
                    zzaet.zzT(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, false);
                    break;
                case 33:
                    zzaet.zzU(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, false);
                    break;
                case 34:
                    zzaet.zzV(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, false);
                    break;
                case 35:
                    zzaet.zzJ(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, true);
                    break;
                case 36:
                    zzaet.zzN(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, true);
                    break;
                case 37:
                    zzaet.zzQ(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, true);
                    break;
                case 38:
                    zzaet.zzY(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, true);
                    break;
                case 39:
                    zzaet.zzP(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, true);
                    break;
                case 40:
                    zzaet.zzM(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, true);
                    break;
                case 41:
                    zzaet.zzL(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, true);
                    break;
                case 42:
                    zzaet.zzH(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, true);
                    break;
                case 43:
                    zzaet.zzX(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, true);
                    break;
                case 44:
                    zzaet.zzK(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, true);
                    break;
                case 45:
                    zzaet.zzS(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, true);
                    break;
                case 46:
                    zzaet.zzT(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, true);
                    break;
                case 47:
                    zzaet.zzU(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, true);
                    break;
                case 48:
                    zzaet.zzV(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, true);
                    break;
                case 49:
                    zzaet.zzO(i3, (List) zzafs.zzf(obj, iZzC & 1048575), zzagaVar, zzF(i2));
                    break;
                case 50:
                    zzP(zzagaVar, i3, zzafs.zzf(obj, iZzC & 1048575), i2);
                    break;
                case 51:
                    if (zzV(obj, i3, i2)) {
                        zzagaVar.zzf(i3, zzo(obj, iZzC & 1048575));
                    }
                    break;
                case 52:
                    if (zzV(obj, i3, i2)) {
                        zzagaVar.zzo(i3, zzp(obj, iZzC & 1048575));
                    }
                    break;
                case 53:
                    if (zzV(obj, i3, i2)) {
                        zzagaVar.zzt(i3, zzD(obj, iZzC & 1048575));
                    }
                    break;
                case 54:
                    if (zzV(obj, i3, i2)) {
                        zzagaVar.zzJ(i3, zzD(obj, iZzC & 1048575));
                    }
                    break;
                case 55:
                    if (zzV(obj, i3, i2)) {
                        zzagaVar.zzr(i3, zzs(obj, iZzC & 1048575));
                    }
                    break;
                case 56:
                    if (zzV(obj, i3, i2)) {
                        zzagaVar.zzm(i3, zzD(obj, iZzC & 1048575));
                    }
                    break;
                case 57:
                    if (zzV(obj, i3, i2)) {
                        zzagaVar.zzk(i3, zzs(obj, iZzC & 1048575));
                    }
                    break;
                case 58:
                    if (zzV(obj, i3, i2)) {
                        zzagaVar.zzb(i3, zzW(obj, iZzC & 1048575));
                    }
                    break;
                case 59:
                    if (zzV(obj, i3, i2)) {
                        zzX(i3, zzafs.zzf(obj, iZzC & 1048575), zzagaVar);
                    }
                    break;
                case 60:
                    if (zzV(obj, i3, i2)) {
                        zzagaVar.zzv(i3, zzafs.zzf(obj, iZzC & 1048575), zzF(i2));
                    }
                    break;
                case 61:
                    if (zzV(obj, i3, i2)) {
                        zzagaVar.zzd(i3, (zzaby) zzafs.zzf(obj, iZzC & 1048575));
                    }
                    break;
                case 62:
                    if (zzV(obj, i3, i2)) {
                        zzagaVar.zzH(i3, zzs(obj, iZzC & 1048575));
                    }
                    break;
                case 63:
                    if (zzV(obj, i3, i2)) {
                        zzagaVar.zzi(i3, zzs(obj, iZzC & 1048575));
                    }
                    break;
                case 64:
                    if (zzV(obj, i3, i2)) {
                        zzagaVar.zzw(i3, zzs(obj, iZzC & 1048575));
                    }
                    break;
                case 65:
                    if (zzV(obj, i3, i2)) {
                        zzagaVar.zzy(i3, zzD(obj, iZzC & 1048575));
                    }
                    break;
                case 66:
                    if (zzV(obj, i3, i2)) {
                        zzagaVar.zzA(i3, zzs(obj, iZzC & 1048575));
                    }
                    break;
                case 67:
                    if (zzV(obj, i3, i2)) {
                        zzagaVar.zzC(i3, zzD(obj, iZzC & 1048575));
                    }
                    break;
                case 68:
                    if (zzV(obj, i3, i2)) {
                        zzagaVar.zzq(i3, zzafs.zzf(obj, iZzC & 1048575), zzF(i2));
                    }
                    break;
            }
        }
        zzafi zzafiVar = this.zzo;
        zzafiVar.zzp(zzafiVar.zzd(obj), zzagaVar);
    }

    @Override // com.google.android.gms.internal.pal.zzaer
    public final boolean zzk(Object obj, Object obj2) {
        boolean zZzZ;
        int length = this.zzc.length;
        for (int i2 = 0; i2 < length; i2 += 3) {
            int iZzC = zzC(i2);
            long j = iZzC & 1048575;
            switch (zzB(iZzC)) {
                case 0:
                    if (!zzQ(obj, obj2, i2) || Double.doubleToLongBits(zzafs.zza(obj, j)) != Double.doubleToLongBits(zzafs.zza(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzQ(obj, obj2, i2) || Float.floatToIntBits(zzafs.zzb(obj, j)) != Float.floatToIntBits(zzafs.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzQ(obj, obj2, i2) || zzafs.zzd(obj, j) != zzafs.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzQ(obj, obj2, i2) || zzafs.zzd(obj, j) != zzafs.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzQ(obj, obj2, i2) || zzafs.zzc(obj, j) != zzafs.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzQ(obj, obj2, i2) || zzafs.zzd(obj, j) != zzafs.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzQ(obj, obj2, i2) || zzafs.zzc(obj, j) != zzafs.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzQ(obj, obj2, i2) || zzafs.zzw(obj, j) != zzafs.zzw(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzQ(obj, obj2, i2) || !zzaet.zzZ(zzafs.zzf(obj, j), zzafs.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzQ(obj, obj2, i2) || !zzaet.zzZ(zzafs.zzf(obj, j), zzafs.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzQ(obj, obj2, i2) || !zzaet.zzZ(zzafs.zzf(obj, j), zzafs.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzQ(obj, obj2, i2) || zzafs.zzc(obj, j) != zzafs.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzQ(obj, obj2, i2) || zzafs.zzc(obj, j) != zzafs.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzQ(obj, obj2, i2) || zzafs.zzc(obj, j) != zzafs.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzQ(obj, obj2, i2) || zzafs.zzd(obj, j) != zzafs.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzQ(obj, obj2, i2) || zzafs.zzc(obj, j) != zzafs.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzQ(obj, obj2, i2) || zzafs.zzd(obj, j) != zzafs.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzQ(obj, obj2, i2) || !zzaet.zzZ(zzafs.zzf(obj, j), zzafs.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zZzZ = zzaet.zzZ(zzafs.zzf(obj, j), zzafs.zzf(obj2, j));
                    break;
                case 50:
                    zZzZ = zzaet.zzZ(zzafs.zzf(obj, j), zzafs.zzf(obj2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jZzz = zzz(i2) & 1048575;
                    if (zzafs.zzc(obj, jZzz) != zzafs.zzc(obj2, jZzz) || !zzaet.zzZ(zzafs.zzf(obj, j), zzafs.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzZ) {
                return false;
            }
        }
        if (!this.zzo.zzd(obj).equals(this.zzo.zzd(obj2))) {
            return false;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzp.zza(obj);
        this.zzp.zza(obj2);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b8 A[LOOP:1: B:45:0x00a7->B:50:0x00b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00cc A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.pal.zzaer
    public final boolean zzl(Object obj) {
        int i2;
        int i3;
        List list;
        zzaer zzaerVarZzF;
        int i4;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i7 < this.zzl) {
            int i8 = this.zzk[i7];
            int i9 = this.zzc[i8];
            int iZzC = zzC(i8);
            int i10 = this.zzc[i8 + 2];
            int i11 = i10 & 1048575;
            int i12 = 1 << (i10 >>> 20);
            if (i11 != i5) {
                if (i11 != 1048575) {
                    i6 = zzb.getInt(obj, i11);
                }
                i3 = i6;
                i2 = i11;
            } else {
                int i13 = i6;
                i2 = i5;
                i3 = i13;
            }
            if ((268435456 & iZzC) != 0 && !zzT(obj, i8, i2, i3, i12)) {
                return false;
            }
            int iZzB = zzB(iZzC);
            if (iZzB == 9 || iZzB == 17) {
                if (zzT(obj, i8, i2, i3, i12) && !zzU(obj, iZzC, zzF(i8))) {
                    return false;
                }
            } else if (iZzB == 27) {
                list = (List) zzafs.zzf(obj, iZzC & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzaerVarZzF = zzF(i8);
                    for (i4 = 0; i4 < list.size(); i4++) {
                        if (!zzaerVarZzF.zzl(list.get(i4))) {
                            return false;
                        }
                    }
                }
            } else if (iZzB == 60 || iZzB == 68) {
                if (zzV(obj, i9, i8) && !zzU(obj, iZzC, zzF(i8))) {
                    return false;
                }
            } else if (iZzB == 49) {
                list = (List) zzafs.zzf(obj, iZzC & 1048575);
                if (list.isEmpty()) {
                    zzaerVarZzF = zzF(i8);
                    while (i4 < list.size()) {
                        if (!zzaerVarZzF.zzl(list.get(i4))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzB == 50 && !((zzadz) zzafs.zzf(obj, iZzC & 1048575)).isEmpty()) {
                throw null;
            }
            i7++;
            i5 = i2;
            i6 = i3;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzp.zza(obj);
        throw null;
    }
}
