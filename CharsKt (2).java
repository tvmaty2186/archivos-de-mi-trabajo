package io.ktor.http.cio.internals;

import defpackage.dd1;
import defpackage.e05;
import defpackage.j2b;
import defpackage.m55;
import defpackage.xo;
import defpackage.yo0;
import defpackage.zg0;
import io.ktor.http.HttpMethod;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http-cio"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CharsKt {
    public static final AsciiCharTree a;
    public static final long[] b;
    public static final byte[] c;

    static {
        long j;
        long j2;
        long j3;
        AsciiCharTree.Companion companion = AsciiCharTree.b;
        HttpMethod.b.getClass();
        List list = HttpMethod.g;
        yo0 yo0Var = new yo0(13);
        xo xoVar = new xo(10);
        companion.getClass();
        a = AsciiCharTree.Companion.a(list, yo0Var, xoVar);
        int i2 = 0;
        IntRange intRange = new IntRange(0, 255, 1);
        ArrayList arrayList = new ArrayList(dd1.o(intRange, 10));
        e05 it = intRange.iterator();
        while (it.c) {
            int iNextInt = it.nextInt();
            if (48 > iNextInt || iNextInt >= 58) {
                j = iNextInt;
                if (j < 97 || j > 102) {
                    if (j < 65 || j > 70) {
                        j2 = -1;
                    } else {
                        j3 = 55;
                    }
                    arrayList.add(Long.valueOf(j2));
                } else {
                    j3 = 87;
                }
            } else {
                j = iNextInt;
                j3 = 48;
            }
            j2 = j - j3;
            arrayList.add(Long.valueOf(j2));
        }
        long[] jArr = new long[arrayList.size()];
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            jArr[i3] = ((Number) obj).longValue();
            i3++;
        }
        b = jArr;
        IntRange intRange2 = new IntRange(0, 15, 1);
        ArrayList arrayList2 = new ArrayList(dd1.o(intRange2, 10));
        e05 it2 = intRange2.iterator();
        while (it2.c) {
            int iNextInt2 = it2.nextInt();
            arrayList2.add(Byte.valueOf((byte) (iNextInt2 < 10 ? iNextInt2 + 48 : (char) (((char) (iNextInt2 + 97)) - '\n'))));
        }
        byte[] bArr = new byte[arrayList2.size()];
        int size2 = arrayList2.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList2.get(i5);
            i5++;
            bArr[i2] = ((Number) obj2).byteValue();
            i2++;
        }
        c = bArr;
    }

    public static final int a(CharSequence charSequence, int i2, int i3) {
        charSequence.getClass();
        int i4 = 0;
        while (i2 < i3) {
            int iCharAt = charSequence.charAt(i2);
            if (65 <= iCharAt && iCharAt < 91) {
                iCharAt += 32;
            }
            i4 = (i4 * 31) + iCharAt;
            i2++;
        }
        return i4;
    }

    public static final void b(CharSequence charSequence, int i2) {
        throw new NumberFormatException("Invalid number: " + ((Object) charSequence) + ", wrong digit: " + ((CharArrayBuilder.SubSequenceImpl) charSequence).charAt(i2) + " at position " + i2);
    }

    public static final long c(StringBuilder sb) {
        int length = sb.length();
        long j = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int iCharAt = sb.charAt(i2) & 65535;
            long j2 = iCharAt < 255 ? b[iCharAt] : -1L;
            if (j2 == -1) {
                StringBuilder sb2 = new StringBuilder("Invalid HEX number: ");
                sb2.append((Object) sb);
                char cCharAt = sb.charAt(i2);
                sb2.append(", wrong digit: ");
                sb2.append(cCharAt);
                throw new NumberFormatException(sb2.toString());
            }
            j = (j << 4) | j2;
        }
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(ByteWriteChannel byteWriteChannel, int i2, ContinuationImpl continuationImpl) {
        CharsKt$writeIntHex$1 charsKt$writeIntHex$1;
        int i3;
        byte[] bArr;
        if (continuationImpl instanceof CharsKt$writeIntHex$1) {
            charsKt$writeIntHex$1 = (CharsKt$writeIntHex$1) continuationImpl;
            int i4 = charsKt$writeIntHex$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                charsKt$writeIntHex$1.label = i4 - Integer.MIN_VALUE;
            } else {
                charsKt$writeIntHex$1 = new CharsKt$writeIntHex$1(continuationImpl);
            }
        } else {
            charsKt$writeIntHex$1 = new CharsKt$writeIntHex$1(continuationImpl);
        }
        Object obj = charsKt$writeIntHex$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i5 = charsKt$writeIntHex$1.label;
        if (i5 != 0) {
            if (i5 != 1 && i5 != 2) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i6 = charsKt$writeIntHex$1.I$1;
            i2 = charsKt$writeIntHex$1.I$0;
            byte[] bArr2 = (byte[]) charsKt$writeIntHex$1.L$1;
            ByteWriteChannel byteWriteChannel2 = (ByteWriteChannel) charsKt$writeIntHex$1.L$0;
            b.b(obj);
            i3 = i6;
            byteWriteChannel = byteWriteChannel2;
            bArr = bArr2;
            break;
        }
        b.b(obj);
        if (i2 <= 0) {
            zg0.p("Does only work for positive numbers");
            return null;
        }
        int i7 = 0;
        while (true) {
            i3 = i7 + 1;
            bArr = c;
            if (i7 < 8) {
                int i8 = i2 >>> 28;
                i2 <<= 4;
                if (i8 != 0) {
                    byte b2 = bArr[i8];
                    charsKt$writeIntHex$1.L$0 = byteWriteChannel;
                    charsKt$writeIntHex$1.L$1 = bArr;
                    charsKt$writeIntHex$1.I$0 = i2;
                    charsKt$writeIntHex$1.I$1 = i3;
                    charsKt$writeIntHex$1.label = 1;
                    if (ByteWriteChannelOperationsKt.c(byteWriteChannel, b2, charsKt$writeIntHex$1) != coroutine_suspended) {
                        break;
                    }
                } else {
                    i7 = i3;
                }
            }
            return coroutine_suspended;
        }
        while (true) {
            int i9 = i3 + 1;
            if (i3 >= 8) {
                return Unit.a;
            }
            int i10 = i2 >>> 28;
            i2 <<= 4;
            byte b3 = bArr[i10];
            charsKt$writeIntHex$1.L$0 = byteWriteChannel;
            charsKt$writeIntHex$1.L$1 = bArr;
            charsKt$writeIntHex$1.I$0 = i2;
            charsKt$writeIntHex$1.I$1 = i9;
            charsKt$writeIntHex$1.label = 2;
            if (ByteWriteChannelOperationsKt.c(byteWriteChannel, b3, charsKt$writeIntHex$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i3 = i9;
        }
    }
}
