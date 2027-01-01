package com.facebook.soloader;

import android.os.Build;
import android.util.Log;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ClosedByInterruptException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class q {
    public static SoLoaderULError a(String str, UnsatisfiedLinkError unsatisfiedLinkError) {
        SoLoaderULError soLoaderULError;
        if (unsatisfiedLinkError.getMessage() == null || !unsatisfiedLinkError.getMessage().contains("ELF")) {
            Matcher matcher = Pattern.compile("\\P{ASCII}+").matcher(str);
            if (matcher.find()) {
                matcher.group();
                e(3, "SoLoader");
                soLoaderULError = new SoLoaderCorruptedLibNameError(str, "corrupted lib name: " + unsatisfiedLinkError.toString());
            } else {
                soLoaderULError = new SoLoaderULError(str, unsatisfiedLinkError.toString());
            }
        } else {
            e(3, "SoLoader");
            soLoaderULError = new SoLoaderCorruptedLibFileError(str, unsatisfiedLinkError.toString());
        }
        soLoaderULError.initCause(unsatisfiedLinkError);
        return soLoaderULError;
    }

    public static String[] b(g gVar) throws ClosedByInterruptException {
        if (!(gVar instanceof h)) {
            return c(gVar);
        }
        h hVar = (h) gVar;
        int i2 = 0;
        while (true) {
            try {
                return c(hVar);
            } catch (ClosedByInterruptException e) {
                i2++;
                if (i2 > 4) {
                    throw e;
                }
                Thread.interrupted();
                Log.e("MinElf", "retrying extract_DT_NEEDED due to ClosedByInterruptException", e);
                FileInputStream fileInputStream = new FileInputStream(hVar.a);
                hVar.b = fileInputStream;
                hVar.c = fileInputStream.getChannel();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01be  */
    /* JADX WARN: Code duplicated, block: B:104:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:110:0x01de  */
    /* JADX WARN: Code duplicated, block: B:114:0x01fd A[LOOP:4: B:112:0x01ee->B:114:0x01fd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x020f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0218  */
    /* JADX WARN: Code duplicated, block: B:122:0x021e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0221  */
    /* JADX WARN: Code duplicated, block: B:127:0x022b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:128:0x022c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0232  */
    /* JADX WARN: Code duplicated, block: B:132:0x023a  */
    /* JADX WARN: Code duplicated, block: B:134:0x0242 A[LOOP:1: B:50:0x00f4->B:134:0x0242, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:141:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x01b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x0212 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x0229 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:? A[LOOP:3: B:103:0x01c3->B:147:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x0204 A[EDGE_INSN: B:148:0x0204->B:115:0x0204 BREAK  A[LOOP:4: B:112:0x01ee->B:114:0x01fd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0135  */
    /* JADX WARN: Code duplicated, block: B:69:0x0138  */
    /* JADX WARN: Code duplicated, block: B:74:0x0144  */
    /* JADX WARN: Code duplicated, block: B:77:0x0150 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0152  */
    /* JADX WARN: Code duplicated, block: B:79:0x0157  */
    /* JADX WARN: Code duplicated, block: B:82:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0161  */
    /* JADX WARN: Code duplicated, block: B:84:0x0168  */
    /* JADX WARN: Code duplicated, block: B:86:0x0173  */
    /* JADX WARN: Code duplicated, block: B:87:0x017e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0194  */
    /* JADX WARN: Code duplicated, block: B:94:0x019b  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ac  */
    public static String[] c(g gVar) {
        long jD;
        int i2;
        long jD2;
        long jD3;
        long jD4;
        long j;
        long j2;
        int i3;
        int i4;
        long j3;
        int i5;
        String[] strArr;
        int i6;
        long jD5;
        long j4;
        long jD6;
        long j5;
        StringBuilder sb;
        long j6;
        short s;
        long jD7;
        long jD8;
        long jD9;
        long jD10;
        long jD11;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        long jD12 = d(gVar, byteBufferAllocate, 0L);
        if (jD12 != 1179403647) {
            throw new MinElf$ElfError("file is not ELF: magic is 0x" + Long.toHexString(jD12) + ", it should be " + Long.toHexString(1179403647L));
        }
        f(gVar, byteBufferAllocate, 1, 4L);
        boolean z = ((short) (byteBufferAllocate.get() & 255)) == 1;
        f(gVar, byteBufferAllocate, 1, 5L);
        if (((short) (byteBufferAllocate.get() & 255)) == 2) {
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        }
        if (z) {
            jD = d(gVar, byteBufferAllocate, 28L);
        } else {
            f(gVar, byteBufferAllocate, 8, 32L);
            jD = byteBufferAllocate.getLong();
        }
        if (z) {
            f(gVar, byteBufferAllocate, 2, 44L);
            i2 = byteBufferAllocate.getShort() & 65535;
        } else {
            f(gVar, byteBufferAllocate, 2, 56L);
            i2 = byteBufferAllocate.getShort() & 65535;
        }
        long jD13 = i2;
        f(gVar, byteBufferAllocate, 2, z ? 42L : 54L);
        int i7 = byteBufferAllocate.getShort() & 65535;
        long j7 = 40;
        if (jD13 == 65535) {
            if (z) {
                jD11 = d(gVar, byteBufferAllocate, 32L);
            } else {
                f(gVar, byteBufferAllocate, 8, 40L);
                jD11 = byteBufferAllocate.getLong();
            }
            jD13 = z ? d(gVar, byteBufferAllocate, jD11 + 28) : d(gVar, byteBufferAllocate, jD11 + 44);
        }
        long j8 = 0;
        long j9 = jD;
        while (true) {
            if (j8 >= jD13) {
                jD2 = 0;
                break;
            }
            if ((z ? d(gVar, byteBufferAllocate, j9) : d(gVar, byteBufferAllocate, j9)) == 2) {
                if (!z) {
                    f(gVar, byteBufferAllocate, 8, j9 + 8);
                    jD2 = byteBufferAllocate.getLong();
                    break;
                }
                jD2 = d(gVar, byteBufferAllocate, j9 + 4);
                break;
            }
            j9 += (long) i7;
            j8++;
            z = z;
        }
        boolean z2 = z;
        if (jD2 == 0) {
            throw new MinElf$ElfError("ELF file does not contain dynamic linking information");
        }
        long j10 = jD2;
        long j11 = 0;
        int i8 = 0;
        while (true) {
            if (z2) {
                jD3 = d(gVar, byteBufferAllocate, j10);
            } else {
                f(gVar, byteBufferAllocate, 8, j10);
                jD3 = byteBufferAllocate.getLong();
            }
            long j12 = j7;
            if (jD3 != 1) {
                if (jD3 == 5) {
                    if (z2) {
                        jD4 = d(gVar, byteBufferAllocate, j10 + 4);
                    } else {
                        f(gVar, byteBufferAllocate, 8, j10 + 8);
                        jD4 = byteBufferAllocate.getLong();
                    }
                    j11 = jD4;
                }
                if (z2) {
                    j = 8;
                } else {
                    j = 16;
                }
                j10 += j;
                if (jD3 == 0) {
                    j7 = j12;
                } else {
                    if (j11 != 0) {
                        throw new MinElf$ElfError("Dynamic section string-table not found");
                    }
                    j2 = jD;
                    i3 = 0;
                    while (true) {
                        i4 = i7;
                        if (i3 < jD13) {
                            i8 = i8;
                            j3 = 0;
                            break;
                        }
                        if (z2) {
                            jD7 = d(gVar, byteBufferAllocate, j2);
                        } else {
                            jD7 = d(gVar, byteBufferAllocate, j2);
                        }
                        if (jD7 == 1) {
                            if (z2) {
                                jD8 = d(gVar, byteBufferAllocate, j2 + 8);
                            } else {
                                f(gVar, byteBufferAllocate, 8, j2 + 16);
                                jD8 = byteBufferAllocate.getLong();
                            }
                            if (z2) {
                                jD9 = d(gVar, byteBufferAllocate, j2 + 20);
                            } else {
                                f(gVar, byteBufferAllocate, 8, j2 + j12);
                                jD9 = byteBufferAllocate.getLong();
                            }
                            if (jD8 <= j11 && j11 < jD9 + jD8) {
                                if (z2) {
                                    jD10 = d(gVar, byteBufferAllocate, j2 + 4);
                                } else {
                                    f(gVar, byteBufferAllocate, 8, j2 + 8);
                                    jD10 = byteBufferAllocate.getLong();
                                }
                                j3 = (j11 - jD8) + jD10;
                                break;
                            }
                        } else {
                            i8 = i8;
                        }
                        i7 = i4;
                        j2 += (long) i7;
                        i3++;
                        i8 = i8;
                    }
                    if (j3 != 0) {
                        throw new MinElf$ElfError("did not find file offset of DT_STRTAB table");
                    }
                    i5 = i8;
                    strArr = new String[i5];
                    i6 = 0;
                    while (true) {
                        if (z2) {
                            jD5 = d(gVar, byteBufferAllocate, jD2);
                        } else {
                            f(gVar, byteBufferAllocate, 8, jD2);
                            jD5 = byteBufferAllocate.getLong();
                        }
                        if (jD5 != 1) {
                            if (z2) {
                                jD6 = d(gVar, byteBufferAllocate, jD2 + 4);
                            } else {
                                f(gVar, byteBufferAllocate, 8, jD2 + 8);
                                jD6 = byteBufferAllocate.getLong();
                            }
                            j5 = j3 + jD6;
                            sb = new StringBuilder();
                            while (true) {
                                j6 = j5 + 1;
                                f(gVar, byteBufferAllocate, 1, j5);
                                s = (short) (byteBufferAllocate.get() & 255);
                                if (s != 0) {
                                    break;
                                }
                                sb.append((char) s);
                                j5 = j6;
                            }
                            strArr[i6] = sb.toString();
                            if (i6 != Integer.MAX_VALUE) {
                                throw new MinElf$ElfError("malformed DT_NEEDED section");
                            }
                            i6++;
                        }
                        if (z2) {
                            j4 = 8;
                        } else {
                            j4 = 16;
                        }
                        jD2 += j4;
                        if (jD5 == 0) {
                            if (i6 == i5) {
                                return strArr;
                            }
                            throw new MinElf$ElfError("malformed DT_NEEDED section");
                        }
                    }
                }
            } else {
                if (i8 == Integer.MAX_VALUE) {
                    throw new MinElf$ElfError("malformed DT_NEEDED section");
                }
                i8++;
            }
            if (z2) {
                j = 8;
            } else {
                j = 16;
            }
            j10 += j;
            if (jD3 == 0) {
                j7 = j12;
            } else {
                if (j11 != 0) {
                    throw new MinElf$ElfError("Dynamic section string-table not found");
                }
                j2 = jD;
                i3 = 0;
                while (true) {
                    i4 = i7;
                    if (i3 < jD13) {
                        i8 = i8;
                        j3 = 0;
                        break;
                    }
                    if (z2) {
                        jD7 = d(gVar, byteBufferAllocate, j2);
                    } else {
                        jD7 = d(gVar, byteBufferAllocate, j2);
                    }
                    if (jD7 == 1) {
                        if (z2) {
                            jD8 = d(gVar, byteBufferAllocate, j2 + 8);
                        } else {
                            f(gVar, byteBufferAllocate, 8, j2 + 16);
                            jD8 = byteBufferAllocate.getLong();
                        }
                        if (z2) {
                            jD9 = d(gVar, byteBufferAllocate, j2 + 20);
                        } else {
                            f(gVar, byteBufferAllocate, 8, j2 + j12);
                            jD9 = byteBufferAllocate.getLong();
                        }
                        if (jD8 <= j11) {
                            if (z2) {
                                jD10 = d(gVar, byteBufferAllocate, j2 + 4);
                            } else {
                                f(gVar, byteBufferAllocate, 8, j2 + 8);
                                jD10 = byteBufferAllocate.getLong();
                            }
                            j3 = (j11 - jD8) + jD10;
                            break;
                        }
                    } else {
                        i8 = i8;
                    }
                    i7 = i4;
                    j2 += (long) i7;
                    i3++;
                    i8 = i8;
                }
                if (j3 != 0) {
                    throw new MinElf$ElfError("did not find file offset of DT_STRTAB table");
                }
                i5 = i8;
                strArr = new String[i5];
                i6 = 0;
                while (true) {
                    if (z2) {
                        jD5 = d(gVar, byteBufferAllocate, jD2);
                    } else {
                        f(gVar, byteBufferAllocate, 8, jD2);
                        jD5 = byteBufferAllocate.getLong();
                    }
                    if (jD5 != 1) {
                        if (z2) {
                            jD6 = d(gVar, byteBufferAllocate, jD2 + 4);
                        } else {
                            f(gVar, byteBufferAllocate, 8, jD2 + 8);
                            jD6 = byteBufferAllocate.getLong();
                        }
                        j5 = j3 + jD6;
                        sb = new StringBuilder();
                        while (true) {
                            j6 = j5 + 1;
                            f(gVar, byteBufferAllocate, 1, j5);
                            s = (short) (byteBufferAllocate.get() & 255);
                            if (s != 0) {
                                break;
                                break;
                            }
                            sb.append((char) s);
                            j5 = j6;
                        }
                        strArr[i6] = sb.toString();
                        if (i6 != Integer.MAX_VALUE) {
                            throw new MinElf$ElfError("malformed DT_NEEDED section");
                        }
                        i6++;
                    }
                    if (z2) {
                        j4 = 8;
                    } else {
                        j4 = 16;
                    }
                    jD2 += j4;
                    if (jD5 == 0) {
                        if (i6 == i5) {
                            return strArr;
                        }
                        throw new MinElf$ElfError("malformed DT_NEEDED section");
                    }
                }
            }
        }
    }

    public static long d(g gVar, ByteBuffer byteBuffer, long j) {
        f(gVar, byteBuffer, 4, j);
        return ((long) byteBuffer.getInt()) & 4294967295L;
    }

    public static boolean e(int i2, String str) {
        return (Build.VERSION.SDK_INT > 25 || str.length() <= 23) ? Log.isLoggable(str, i2) : Log.isLoggable(str.substring(0, 23), i2);
    }

    public static void f(g gVar, ByteBuffer byteBuffer, int i2, long j) {
        int iL;
        byteBuffer.position(0);
        byteBuffer.limit(i2);
        while (byteBuffer.remaining() > 0 && (iL = gVar.l(byteBuffer, j)) != -1) {
            j += (long) iL;
        }
        if (byteBuffer.remaining() > 0) {
            throw new MinElf$ElfError("ELF file truncated");
        }
        byteBuffer.position(0);
    }
}
