package com.google.ads.interactivemedia.v3.internal;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzagd {
    private int zza = 0;

    public final zzagd zza(Object obj, Object obj2, Comparator comparator) {
        if (this.zza == 0 && obj != obj2) {
            int i2 = -1;
            if (obj != null) {
                if (obj2 == null) {
                    i2 = 1;
                } else if (zzagc.zza(obj)) {
                    int i3 = 0;
                    if (obj instanceof long[]) {
                        long[] jArr = (long[]) obj;
                        long[] jArr2 = (long[]) obj2;
                        if (this.zza == 0 && jArr != jArr2) {
                            int length = jArr.length;
                            int length2 = jArr2.length;
                            if (length != length2) {
                                this.zza = length >= length2 ? 1 : -1;
                                return this;
                            }
                            while (i3 < jArr.length && this.zza == 0) {
                                this.zza = Long.compare(jArr[i3], jArr2[i3]);
                                i3++;
                            }
                        }
                    } else if (obj instanceof int[]) {
                        int[] iArr = (int[]) obj;
                        int[] iArr2 = (int[]) obj2;
                        if (this.zza == 0 && iArr != iArr2) {
                            int length3 = iArr.length;
                            int length4 = iArr2.length;
                            if (length3 != length4) {
                                this.zza = length3 >= length4 ? 1 : -1;
                                return this;
                            }
                            while (i3 < iArr.length && this.zza == 0) {
                                this.zza = Integer.compare(iArr[i3], iArr2[i3]);
                                i3++;
                            }
                        }
                    } else if (obj instanceof short[]) {
                        short[] sArr = (short[]) obj;
                        short[] sArr2 = (short[]) obj2;
                        if (this.zza == 0 && sArr != sArr2) {
                            int length5 = sArr.length;
                            int length6 = sArr2.length;
                            if (length5 != length6) {
                                this.zza = length5 >= length6 ? 1 : -1;
                                return this;
                            }
                            while (i3 < sArr.length && this.zza == 0) {
                                this.zza = Short.compare(sArr[i3], sArr2[i3]);
                                i3++;
                            }
                        }
                    } else if (obj instanceof char[]) {
                        char[] cArr = (char[]) obj;
                        char[] cArr2 = (char[]) obj2;
                        if (this.zza == 0 && cArr != cArr2) {
                            int length7 = cArr.length;
                            int length8 = cArr2.length;
                            if (length7 != length8) {
                                this.zza = length7 >= length8 ? 1 : -1;
                                return this;
                            }
                            while (i3 < cArr.length && this.zza == 0) {
                                this.zza = Character.compare(cArr[i3], cArr2[i3]);
                                i3++;
                            }
                        }
                    } else if (obj instanceof byte[]) {
                        byte[] bArr = (byte[]) obj;
                        byte[] bArr2 = (byte[]) obj2;
                        if (this.zza == 0 && bArr != bArr2) {
                            int length9 = bArr.length;
                            int length10 = bArr2.length;
                            if (length9 != length10) {
                                this.zza = length9 >= length10 ? 1 : -1;
                                return this;
                            }
                            while (i3 < bArr.length && this.zza == 0) {
                                this.zza = Byte.compare(bArr[i3], bArr2[i3]);
                                i3++;
                            }
                        }
                    } else if (obj instanceof double[]) {
                        double[] dArr = (double[]) obj;
                        double[] dArr2 = (double[]) obj2;
                        if (this.zza == 0 && dArr != dArr2) {
                            int length11 = dArr.length;
                            int length12 = dArr2.length;
                            if (length11 != length12) {
                                this.zza = length11 >= length12 ? 1 : -1;
                                return this;
                            }
                            while (i3 < dArr.length && this.zza == 0) {
                                this.zza = Double.compare(dArr[i3], dArr2[i3]);
                                i3++;
                            }
                        }
                    } else if (obj instanceof float[]) {
                        float[] fArr = (float[]) obj;
                        float[] fArr2 = (float[]) obj2;
                        if (this.zza == 0 && fArr != fArr2) {
                            int length13 = fArr.length;
                            int length14 = fArr2.length;
                            if (length13 != length14) {
                                this.zza = length13 >= length14 ? 1 : -1;
                                return this;
                            }
                            while (i3 < fArr.length && this.zza == 0) {
                                this.zza = Float.compare(fArr[i3], fArr2[i3]);
                                i3++;
                            }
                        }
                    } else if (obj instanceof boolean[]) {
                        boolean[] zArr = (boolean[]) obj;
                        boolean[] zArr2 = (boolean[]) obj2;
                        if (this.zza == 0 && zArr != zArr2) {
                            int length15 = zArr.length;
                            int length16 = zArr2.length;
                            if (length15 != length16) {
                                this.zza = length15 >= length16 ? 1 : -1;
                                return this;
                            }
                            while (i3 < zArr.length && this.zza == 0) {
                                boolean z = zArr[i3];
                                if (z != zArr2[i3]) {
                                    if (z) {
                                        this.zza = 1;
                                    } else {
                                        this.zza = -1;
                                    }
                                }
                                i3++;
                            }
                        }
                    } else {
                        Object[] objArr = (Object[]) obj;
                        Object[] objArr2 = (Object[]) obj2;
                        if (this.zza == 0 && objArr != objArr2) {
                            int length17 = objArr.length;
                            int length18 = objArr2.length;
                            if (length17 != length18) {
                                this.zza = length17 >= length18 ? 1 : -1;
                                return this;
                            }
                            while (i3 < objArr.length && this.zza == 0) {
                                zza(objArr[i3], objArr2[i3], null);
                                i3++;
                            }
                        }
                    }
                } else {
                    this.zza = ((Comparable) obj).compareTo(obj2);
                }
            }
            this.zza = i2;
            return this;
        }
        return this;
    }

    public final int zzb() {
        return this.zza;
    }
}
