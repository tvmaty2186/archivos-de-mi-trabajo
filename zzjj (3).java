package com.google.android.gms.internal.pal;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.zg0;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzjj extends zzjc {
    static final zzjc zza = new zzjj(null, new Object[0], 0);
    final transient Object[] zzb;
    private final transient Object zzc;
    private final transient int zzd;

    private zzjj(Object obj, Object[] objArr, int i2) {
        this.zzc = obj;
        this.zzb = objArr;
        this.zzd = i2;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ed  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object[]] */
    public static zzjj zzk(int i2, Object[] objArr, zzjb zzjbVar) {
        int iHighestOneBit;
        boolean z;
        int i3;
        char c;
        ?? r3;
        char c2;
        short[] sArr;
        boolean z2;
        int i4;
        ?? r16;
        boolean z3;
        ?? r4;
        Object[] objArr2;
        zzja zzjaVar;
        boolean z4;
        int i5 = i2;
        Object[] objArrCopyOf = objArr;
        if (i5 == 0) {
            return (zzjj) zza;
        }
        zzja zzjaVar2 = null;
        ?? r5 = 0;
        zzja zzjaVar3 = null;
        zzja zzjaVar4 = null;
        boolean z5 = false;
        int i6 = 1;
        if (i5 == 1) {
            Object obj = objArrCopyOf[0];
            obj.getClass();
            Object obj2 = objArrCopyOf[1];
            obj2.getClass();
            zziu.zza(obj, obj2);
            return new zzjj(null, objArrCopyOf, 1);
        }
        zzip.zzb(i5, objArrCopyOf.length >> 1, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
        char c3 = 2;
        int iMax = Math.max(i5, 2);
        if (iMax < 751619276) {
            iHighestOneBit = Integer.highestOneBit(iMax - 1);
            do {
                iHighestOneBit += iHighestOneBit;
            } while (((double) iHighestOneBit) * 0.7d < iMax);
        } else {
            iHighestOneBit = 1073741824;
            if (iMax >= 1073741824) {
                zg0.p("collection too large");
                return null;
            }
        }
        if (i5 != 1) {
            int i7 = iHighestOneBit - 1;
            if (iHighestOneBit <= 128) {
                byte[] bArr = new byte[iHighestOneBit];
                Arrays.fill(bArr, (byte) -1);
                int i8 = 0;
                int i9 = 0;
                while (i8 < i5) {
                    int i10 = i8 + i8;
                    int i11 = i9 + i9;
                    Object obj3 = objArrCopyOf[i10];
                    obj3.getClass();
                    Object obj4 = objArrCopyOf[i10 ^ i6];
                    obj4.getClass();
                    zziu.zza(obj3, obj4);
                    int iZza = zziv.zza(obj3.hashCode());
                    while (true) {
                        int i12 = iZza & i7;
                        z2 = z5;
                        i4 = i6;
                        int i13 = bArr[i12] & 255;
                        if (i13 == 255) {
                            bArr[i12] = (byte) i11;
                            if (i9 < i8) {
                                objArrCopyOf[i11] = obj3;
                                objArrCopyOf[i11 ^ 1] = obj4;
                            }
                            i9++;
                            break;
                        }
                        if (obj3.equals(objArrCopyOf[i13 == true ? 1 : 0])) {
                            int i14 = ~i13;
                            Object obj5 = objArrCopyOf[i14 == true ? 1 : 0];
                            obj5.getClass();
                            zzja zzjaVar5 = new zzja(obj3, obj4, obj5);
                            objArrCopyOf[i14 == true ? 1 : 0] = obj4;
                            zzjaVar3 = zzjaVar5;
                            break;
                        }
                        iZza = i12 + 1;
                        z5 = z2;
                        i6 = i4;
                    }
                    i8++;
                    z5 = z2;
                    i6 = i4;
                }
                z = z5;
                i3 = i6;
                if (i9 == i5) {
                    c = 2;
                    r3 = bArr;
                    r16 = z;
                } else {
                    sArr = new Object[3];
                    sArr[z ? 1 : 0] = bArr;
                    sArr[i3] = Integer.valueOf(i9);
                    sArr[2] = zzjaVar3;
                    r5 = sArr;
                    z4 = z;
                }
            } else {
                z = false;
                i3 = 1;
                if (iHighestOneBit <= 32768) {
                    sArr = new short[iHighestOneBit];
                    Arrays.fill(sArr, (short) -1);
                    int i15 = 0;
                    for (int i16 = 0; i16 < i5; i16++) {
                        int i17 = i16 + i16;
                        int i18 = i15 + i15;
                        Object obj6 = objArrCopyOf[i17];
                        obj6.getClass();
                        Object obj7 = objArrCopyOf[i17 ^ 1];
                        obj7.getClass();
                        zziu.zza(obj6, obj7);
                        int iZza2 = zziv.zza(obj6.hashCode());
                        while (true) {
                            int i19 = iZza2 & i7;
                            char c4 = (char) sArr[i19];
                            if (c4 == 65535) {
                                sArr[i19] = (short) i18;
                                if (i15 < i16) {
                                    objArrCopyOf[i18] = obj6;
                                    objArrCopyOf[i18 ^ 1] = obj7;
                                }
                                i15++;
                                break;
                            }
                            if (obj6.equals(objArrCopyOf[c4])) {
                                int i20 = c4 ^ 1;
                                Object obj8 = objArrCopyOf[i20 == true ? 1 : 0];
                                obj8.getClass();
                                zzja zzjaVar6 = new zzja(obj6, obj7, obj8);
                                objArrCopyOf[i20 == true ? 1 : 0] = obj7;
                                zzjaVar4 = zzjaVar6;
                                break;
                            }
                            iZza2 = i19 + 1;
                        }
                    }
                    if (i15 == i5) {
                        r5 = sArr;
                        z4 = z;
                    } else {
                        r5 = new Object[]{sArr, Integer.valueOf(i15), zzjaVar4};
                        z4 = z;
                    }
                } else {
                    int[] iArr = new int[iHighestOneBit];
                    Arrays.fill(iArr, -1);
                    int i21 = 0;
                    int i22 = 0;
                    while (i21 < i5) {
                        int i23 = i21 + i21;
                        int i24 = i22 + i22;
                        Object obj9 = objArrCopyOf[i23];
                        obj9.getClass();
                        Object obj10 = objArrCopyOf[i23 ^ 1];
                        obj10.getClass();
                        zziu.zza(obj9, obj10);
                        int iZza3 = zziv.zza(obj9.hashCode());
                        while (true) {
                            int i25 = iZza3 & i7;
                            int i26 = iArr[i25];
                            if (i26 == -1) {
                                iArr[i25] = i24;
                                if (i22 < i21) {
                                    objArrCopyOf[i24] = obj9;
                                    objArrCopyOf[i24 ^ 1] = obj10;
                                }
                                i22++;
                                c2 = c3;
                                break;
                            }
                            c2 = c3;
                            if (obj9.equals(objArrCopyOf[i26])) {
                                int i27 = i26 ^ 1;
                                Object obj11 = objArrCopyOf[i27];
                                obj11.getClass();
                                zzja zzjaVar7 = new zzja(obj9, obj10, obj11);
                                objArrCopyOf[i27] = obj10;
                                zzjaVar2 = zzjaVar7;
                                break;
                            }
                            iZza3 = i25 + 1;
                            c3 = c2;
                        }
                        i21++;
                        c3 = c2;
                    }
                    c = c3;
                    if (i22 == i5) {
                        r3 = iArr;
                        r16 = z;
                    } else {
                        Object[] objArr3 = new Object[3];
                        objArr3[0] = iArr;
                        objArr3[1] = Integer.valueOf(i22);
                        objArr3[c] = zzjaVar2;
                        r3 = objArr3;
                        r16 = z;
                    }
                }
            }
            z3 = r3 instanceof Object[];
            r4 = r3;
            if (z3) {
                objArr2 = (Object[]) r3;
                zzjaVar = (zzja) objArr2[c];
                if (zzjbVar != null) {
                    throw zzjaVar.zza();
                }
                zzjbVar.zzc = zzjaVar;
                Object obj12 = objArr2[r16];
                int iIntValue = ((Integer) objArr2[i3]).intValue();
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue + iIntValue);
                r4 = obj12;
                i5 = iIntValue;
            }
            return new zzjj(r4, objArrCopyOf, i5);
        }
        Object obj13 = objArrCopyOf[0];
        obj13.getClass();
        Object obj14 = objArrCopyOf[1];
        obj14.getClass();
        zziu.zza(obj13, obj14);
        z4 = false;
        i3 = 1;
        c = 2;
        r3 = r5;
        r16 = z4;
        z3 = r3 instanceof Object[];
        r4 = r3;
        if (z3) {
            objArr2 = (Object[]) r3;
            zzjaVar = (zzja) objArr2[c];
            if (zzjbVar != null) {
                throw zzjaVar.zza();
            }
            zzjbVar.zzc = zzjaVar;
            Object obj15 = objArr2[r16];
            int iIntValue2 = ((Integer) objArr2[i3]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue2 + iIntValue2);
            r4 = obj15;
            i5 = iIntValue2;
        }
        return new zzjj(r4, objArrCopyOf, i5);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0009 A[EDGE_INSN: B:43:0x0009->B:4:0x0009 BREAK  A[LOOP:0: B:15:0x0038->B:21:0x004e], EDGE_INSN: B:45:0x0009->B:4:0x0009 BREAK  A[LOOP:1: B:25:0x0063->B:31:0x007a], EDGE_INSN: B:47:0x0009->B:4:0x0009 BREAK  A[LOOP:2: B:33:0x0089->B:42:0x00a0]] */
    @Override // com.google.android.gms.internal.pal.zzjc, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        Object obj3 = this.zzc;
        Object[] objArr = this.zzb;
        int i2 = this.zzd;
        if (obj == null) {
            obj2 = null;
        } else if (i2 == 1) {
            Object obj4 = objArr[0];
            obj4.getClass();
            if (obj4.equals(obj)) {
                obj2 = objArr[1];
                obj2.getClass();
            } else {
                obj2 = null;
            }
        } else if (obj3 == null) {
            obj2 = null;
        } else if (obj3 instanceof byte[]) {
            byte[] bArr = (byte[]) obj3;
            int length = bArr.length - 1;
            int iZza = zziv.zza(obj.hashCode());
            while (true) {
                int i3 = iZza & length;
                int i4 = bArr[i3] & 255;
                if (i4 == 255) {
                    break;
                }
                if (obj.equals(objArr[i4])) {
                    obj2 = objArr[i4 ^ 1];
                } else {
                    iZza = i3 + 1;
                }
            }
            obj2 = null;
        } else if (obj3 instanceof short[]) {
            short[] sArr = (short[]) obj3;
            int length2 = sArr.length - 1;
            int iZza2 = zziv.zza(obj.hashCode());
            while (true) {
                int i5 = iZza2 & length2;
                char c = (char) sArr[i5];
                if (c == 65535) {
                    break;
                }
                if (obj.equals(objArr[c])) {
                    obj2 = objArr[c ^ 1];
                } else {
                    iZza2 = i5 + 1;
                }
            }
            obj2 = null;
        } else {
            int[] iArr = (int[]) obj3;
            int length3 = iArr.length - 1;
            int iZza3 = zziv.zza(obj.hashCode());
            while (true) {
                int i6 = iZza3 & length3;
                int i7 = iArr[i6];
                if (i7 == -1) {
                    break;
                }
                if (obj.equals(objArr[i7])) {
                    obj2 = objArr[i7 ^ 1];
                } else {
                    iZza3 = i6 + 1;
                }
            }
            obj2 = null;
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.pal.zzjc
    public final zziw zza() {
        return new zzji(this.zzb, 1, this.zzd);
    }

    @Override // com.google.android.gms.internal.pal.zzjc
    public final zzjd zzg() {
        return new zzjg(this, this.zzb, 0, this.zzd);
    }

    @Override // com.google.android.gms.internal.pal.zzjc
    public final zzjd zzh() {
        return new zzjh(this, new zzji(this.zzb, 0, this.zzd));
    }
}
