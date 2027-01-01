package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzadm {
    public static void zza(ByteBuffer byteBuffer) {
        zzc(byteBuffer, true);
    }

    public static void zzb(ByteBuffer byteBuffer) {
        zzc(byteBuffer, false);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:85:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0049 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0079 A[SYNTHETIC] */
    private static void zzc(ByteBuffer byteBuffer, boolean z) {
        int iZzd;
        int i2;
        int i3;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        if (iLimit - iPosition >= 4) {
            while (iPosition < iLimit) {
                int iZzd2 = zzd(byteBuffer, iPosition, iLimit);
                if (iZzd2 == iLimit || (iZzd = iZzd2 + 3) >= iLimit || (i2 = (byteBuffer.get(iZzd) & 126) >> 1) <= 31) {
                    return;
                }
                if (i2 == 39) {
                    int i4 = iZzd2 + 5;
                    iZzd = zzd(byteBuffer, i4, iLimit);
                    int i5 = 0;
                    while (i4 < iZzd) {
                        int i6 = 0;
                        while (true) {
                            if (i4 >= iZzd) {
                                i5 = i5;
                                i3 = -1;
                                break;
                            }
                            int i7 = i4 + 1;
                            int i8 = byteBuffer.get(i4) & 255;
                            if (i8 != 3) {
                                if (i8 == 0) {
                                    i5++;
                                } else {
                                    i5 = 0;
                                }
                                i6 += i8;
                                if (i8 != 255) {
                                    if (i6 == 4) {
                                        i3 = i4;
                                    } else {
                                        i3 = -1;
                                    }
                                    i4 = i7;
                                    break;
                                }
                            } else if (i5 >= 2) {
                                i5 = 0;
                            } else {
                                i8 = 3;
                                if (i8 == 0) {
                                    i5++;
                                } else {
                                    i5 = 0;
                                }
                                i6 += i8;
                                if (i8 != 255) {
                                    if (i6 == 4) {
                                        i3 = i4;
                                    } else {
                                        i3 = -1;
                                    }
                                    i4 = i7;
                                    break;
                                }
                            }
                            i4 = i7;
                        }
                        if (i4 >= iZzd) {
                            if (i3 == -1) {
                                break;
                            }
                            byteBuffer.put(i3, (byte) -2);
                            break;
                        }
                        int i9 = 0;
                        while (i4 < iZzd) {
                            int i10 = i4 + 1;
                            int i11 = byteBuffer.get(i4) & 255;
                            if (i11 != 3) {
                                if (i11 == 0) {
                                    i5++;
                                } else {
                                    i5 = 0;
                                }
                                i9 += i11;
                                if (i11 != 255) {
                                    i4 = i10;
                                    break;
                                }
                            } else if (i5 >= 2) {
                                i5 = 0;
                            } else {
                                i11 = 3;
                                if (i11 == 0) {
                                    i5++;
                                } else {
                                    i5 = 0;
                                }
                                i9 += i11;
                                if (i11 != 255) {
                                    i4 = i10;
                                    break;
                                }
                            }
                            i4 = i10;
                        }
                        if (i3 != -1 && (!z || !zzdr.zzi(byteBuffer, i4, Math.min(i4 + i9, iZzd)))) {
                            byteBuffer.put(i3, (byte) -2);
                        }
                        i5 = i5;
                        int i12 = 0;
                        while (i12 < i9 && i4 < iZzd) {
                            int i13 = i4 + 1;
                            int i14 = byteBuffer.get(i4) & 255;
                            if (i14 != 3) {
                                if (i14 == 0) {
                                    i5++;
                                }
                                i12++;
                                i4 = i13;
                            } else if (i5 >= 2) {
                                i12--;
                            }
                            i5 = 0;
                            i12++;
                            i4 = i13;
                        }
                    }
                }
                iPosition = iZzd;
            }
        }
    }

    private static int zzd(ByteBuffer byteBuffer, int i2, int i3) {
        int i4 = 0;
        while (i2 < i3) {
            int i5 = byteBuffer.get(i2) & 255;
            if (i4 >= 2 && i5 == 1) {
                return i2 - 2;
            }
            i4 = i5 == 0 ? i4 + 1 : 0;
            i2++;
        }
        return i3;
    }
}
