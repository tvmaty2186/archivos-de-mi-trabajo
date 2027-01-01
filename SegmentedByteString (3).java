package com.applovin.shadow.okio.internal;

import com.applovin.shadow.okio.Buffer;
import com.applovin.shadow.okio.ByteString;
import com.applovin.shadow.okio.C0490SegmentedByteString;
import com.applovin.shadow.okio.Segment;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.gha;
import defpackage.gx8;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import defpackage.lz;
import defpackage.u44;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.applovin.shadow.okio.internal.-SegmentedByteString, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n\u001a7\u0010\u000f\u001a\u00020\r*\u00020\u00072\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\u000bH\u0080\bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001aD\u0010\u000f\u001a\u00020\r*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\u000bH\u0082\b¢\u0006\u0004\b\u000f\u0010\u0013\u001a$\u0010\u0015\u001a\u00020\u0014*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001c\u0010\u0018\u001a\u00020\u0017*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0014\u0010\u001a\u001a\u00020\u0001*\u00020\u0007H\u0080\b¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0014\u0010\u001c\u001a\u00020\f*\u00020\u0007H\u0080\b¢\u0006\u0004\b\u001c\u0010\u001d\u001a,\u0010\"\u001a\u00020\r*\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\"\u0010#\u001a4\u0010'\u001a\u00020&*\u00020\u00072\u0006\u0010 \u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b'\u0010(\u001a4\u0010'\u001a\u00020&*\u00020\u00072\u0006\u0010 \u001a\u00020\u00012\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b'\u0010)\u001a4\u0010,\u001a\u00020\r*\u00020\u00072\u0006\u0010 \u001a\u00020\u00012\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b,\u0010-\u001a\u001e\u0010/\u001a\u00020&*\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010.H\u0080\b¢\u0006\u0004\b/\u00100\u001a\u0014\u00101\u001a\u00020\u0001*\u00020\u0007H\u0080\b¢\u0006\u0004\b1\u0010\u001b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00062"}, d2 = {"", "", "value", "fromIndex", "toIndex", "binarySearch", "([IIII)I", "Lcom/applovin/shadow/okio/SegmentedByteString;", "pos", "segment", "(Lcom/applovin/shadow/okio/SegmentedByteString;I)I", "Lkotlin/Function3;", "", "", HandleInvocationsFromAdViewer.KEY_ACTION, "forEachSegment", "(Lcom/applovin/shadow/okio/SegmentedByteString;Lu44;)V", "beginIndex", "endIndex", "(Lcom/applovin/shadow/okio/SegmentedByteString;IILu44;)V", "Lcom/applovin/shadow/okio/ByteString;", "commonSubstring", "(Lcom/applovin/shadow/okio/SegmentedByteString;II)Lcom/applovin/shadow/okio/ByteString;", "", "commonInternalGet", "(Lcom/applovin/shadow/okio/SegmentedByteString;I)B", "commonGetSize", "(Lcom/applovin/shadow/okio/SegmentedByteString;)I", "commonToByteArray", "(Lcom/applovin/shadow/okio/SegmentedByteString;)[B", "Lcom/applovin/shadow/okio/Buffer;", "buffer", "offset", "byteCount", "commonWrite", "(Lcom/applovin/shadow/okio/SegmentedByteString;Lcom/applovin/shadow/okio/Buffer;II)V", "other", "otherOffset", "", "commonRangeEquals", "(Lcom/applovin/shadow/okio/SegmentedByteString;ILcom/applovin/shadow/okio/ByteString;II)Z", "(Lcom/applovin/shadow/okio/SegmentedByteString;I[BII)Z", "target", "targetOffset", "commonCopyInto", "(Lcom/applovin/shadow/okio/SegmentedByteString;I[BII)V", "", "commonEquals", "(Lcom/applovin/shadow/okio/SegmentedByteString;Ljava/lang/Object;)Z", "commonHashCode", "com.applovin.shadow.okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class SegmentedByteString {
    public static final int binarySearch(@NotNull int[] iArr, int i2, int i3, int i4) {
        iArr.getClass();
        int i5 = i4 - 1;
        while (i3 <= i5) {
            int i6 = (i3 + i5) >>> 1;
            int i7 = iArr[i6];
            if (i7 < i2) {
                i3 = i6 + 1;
            } else {
                if (i7 <= i2) {
                    return i6;
                }
                i5 = i6 - 1;
            }
        }
        return (-i3) - 1;
    }

    public static final void commonCopyInto(@NotNull C0490SegmentedByteString c0490SegmentedByteString, int i2, @NotNull byte[] bArr, int i3, int i4) {
        c0490SegmentedByteString.getClass();
        bArr.getClass();
        long j = i4;
        com.applovin.shadow.okio.SegmentedByteString.checkOffsetAndCount(c0490SegmentedByteString.size(), i2, j);
        com.applovin.shadow.okio.SegmentedByteString.checkOffsetAndCount(bArr.length, i3, j);
        int i5 = i4 + i2;
        int iSegment = segment(c0490SegmentedByteString, i2);
        while (i2 < i5) {
            int i6 = iSegment == 0 ? 0 : c0490SegmentedByteString.getDirectory()[iSegment - 1];
            int i7 = c0490SegmentedByteString.getDirectory()[iSegment] - i6;
            int i8 = c0490SegmentedByteString.getDirectory()[c0490SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i5, i7 + i6) - i2;
            int i9 = (i2 - i6) + i8;
            lz.e(i3, i9, i9 + iMin, c0490SegmentedByteString.getSegments()[iSegment], bArr);
            i3 += iMin;
            i2 += iMin;
            iSegment++;
        }
    }

    public static final boolean commonEquals(@NotNull C0490SegmentedByteString c0490SegmentedByteString, @Nullable Object obj) {
        c0490SegmentedByteString.getClass();
        if (obj == c0490SegmentedByteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == c0490SegmentedByteString.size() && c0490SegmentedByteString.rangeEquals(0, byteString, 0, c0490SegmentedByteString.size())) {
                return true;
            }
        }
        return false;
    }

    public static final int commonGetSize(@NotNull C0490SegmentedByteString c0490SegmentedByteString) {
        c0490SegmentedByteString.getClass();
        return c0490SegmentedByteString.getDirectory()[c0490SegmentedByteString.getSegments().length - 1];
    }

    public static final int commonHashCode(@NotNull C0490SegmentedByteString c0490SegmentedByteString) {
        c0490SegmentedByteString.getClass();
        int hashCode = c0490SegmentedByteString.getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int length = c0490SegmentedByteString.getSegments().length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int i5 = c0490SegmentedByteString.getDirectory()[length + i2];
            int i6 = c0490SegmentedByteString.getDirectory()[i2];
            byte[] bArr = c0490SegmentedByteString.getSegments()[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        c0490SegmentedByteString.setHashCode$okio(i3);
        return i3;
    }

    public static final byte commonInternalGet(@NotNull C0490SegmentedByteString c0490SegmentedByteString, int i2) {
        c0490SegmentedByteString.getClass();
        com.applovin.shadow.okio.SegmentedByteString.checkOffsetAndCount(c0490SegmentedByteString.getDirectory()[c0490SegmentedByteString.getSegments().length - 1], i2, 1L);
        int iSegment = segment(c0490SegmentedByteString, i2);
        return c0490SegmentedByteString.getSegments()[iSegment][(i2 - (iSegment == 0 ? 0 : c0490SegmentedByteString.getDirectory()[iSegment - 1])) + c0490SegmentedByteString.getDirectory()[c0490SegmentedByteString.getSegments().length + iSegment]];
    }

    public static final boolean commonRangeEquals(@NotNull C0490SegmentedByteString c0490SegmentedByteString, int i2, @NotNull byte[] bArr, int i3, int i4) {
        c0490SegmentedByteString.getClass();
        bArr.getClass();
        if (i2 < 0 || i2 > c0490SegmentedByteString.size() - i4 || i3 < 0 || i3 > bArr.length - i4) {
            return false;
        }
        int i5 = i4 + i2;
        int iSegment = segment(c0490SegmentedByteString, i2);
        while (i2 < i5) {
            int i6 = iSegment == 0 ? 0 : c0490SegmentedByteString.getDirectory()[iSegment - 1];
            int i7 = c0490SegmentedByteString.getDirectory()[iSegment] - i6;
            int i8 = c0490SegmentedByteString.getDirectory()[c0490SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i5, i7 + i6) - i2;
            if (!com.applovin.shadow.okio.SegmentedByteString.arrayRangeEquals(c0490SegmentedByteString.getSegments()[iSegment], (i2 - i6) + i8, bArr, i3, iMin)) {
                return false;
            }
            i3 += iMin;
            i2 += iMin;
            iSegment++;
        }
        return true;
    }

    @NotNull
    public static final ByteString commonSubstring(@NotNull C0490SegmentedByteString c0490SegmentedByteString, int i2, int i3) {
        c0490SegmentedByteString.getClass();
        int iResolveDefaultParameter = com.applovin.shadow.okio.SegmentedByteString.resolveDefaultParameter(c0490SegmentedByteString, i3);
        if (i2 < 0) {
            gha.i(ij6.k(i2, "beginIndex=", " < 0"));
            return null;
        }
        if (iResolveDefaultParameter > c0490SegmentedByteString.size()) {
            gx8.k(js1.m(iResolveDefaultParameter, "endIndex=", " > length("), c0490SegmentedByteString.size(), 41);
            return null;
        }
        int i4 = iResolveDefaultParameter - i2;
        if (i4 < 0) {
            gha.i(jl5.e(iResolveDefaultParameter, i2, "endIndex=", " < beginIndex="));
            return null;
        }
        if (i2 == 0 && iResolveDefaultParameter == c0490SegmentedByteString.size()) {
            return c0490SegmentedByteString;
        }
        if (i2 == iResolveDefaultParameter) {
            return ByteString.EMPTY;
        }
        int iSegment = segment(c0490SegmentedByteString, i2);
        int iSegment2 = segment(c0490SegmentedByteString, iResolveDefaultParameter - 1);
        byte[][] bArr = (byte[][]) lz.l(c0490SegmentedByteString.getSegments(), iSegment, iSegment2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iSegment <= iSegment2) {
            int i5 = iSegment;
            int i6 = 0;
            while (true) {
                iArr[i6] = Math.min(c0490SegmentedByteString.getDirectory()[i5] - i2, i4);
                int i7 = i6 + 1;
                iArr[i6 + bArr.length] = c0490SegmentedByteString.getDirectory()[c0490SegmentedByteString.getSegments().length + i5];
                if (i5 == iSegment2) {
                    break;
                }
                i5++;
                i6 = i7;
            }
        }
        int i8 = iSegment != 0 ? c0490SegmentedByteString.getDirectory()[iSegment - 1] : 0;
        int length = bArr.length;
        iArr[length] = (i2 - i8) + iArr[length];
        return new C0490SegmentedByteString(bArr, iArr);
    }

    @NotNull
    public static final byte[] commonToByteArray(@NotNull C0490SegmentedByteString c0490SegmentedByteString) {
        c0490SegmentedByteString.getClass();
        byte[] bArr = new byte[c0490SegmentedByteString.size()];
        int length = c0490SegmentedByteString.getSegments().length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < length) {
            int i5 = c0490SegmentedByteString.getDirectory()[length + i2];
            int i6 = c0490SegmentedByteString.getDirectory()[i2];
            int i7 = i6 - i3;
            lz.e(i4, i5, i5 + i7, c0490SegmentedByteString.getSegments()[i2], bArr);
            i4 += i7;
            i2++;
            i3 = i6;
        }
        return bArr;
    }

    public static final void commonWrite(@NotNull C0490SegmentedByteString c0490SegmentedByteString, @NotNull Buffer buffer, int i2, int i3) {
        c0490SegmentedByteString.getClass();
        buffer.getClass();
        int i4 = i2 + i3;
        int iSegment = segment(c0490SegmentedByteString, i2);
        while (i2 < i4) {
            int i5 = iSegment == 0 ? 0 : c0490SegmentedByteString.getDirectory()[iSegment - 1];
            int i6 = c0490SegmentedByteString.getDirectory()[iSegment] - i5;
            int i7 = c0490SegmentedByteString.getDirectory()[c0490SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i4, i6 + i5) - i2;
            int i8 = (i2 - i5) + i7;
            Segment segment = new Segment(c0490SegmentedByteString.getSegments()[iSegment], i8, i8 + iMin, true, false);
            Segment segment2 = buffer.head;
            if (segment2 == null) {
                segment.prev = segment;
                segment.next = segment;
                buffer.head = segment;
            } else {
                segment2.getClass();
                Segment segment3 = segment2.prev;
                segment3.getClass();
                segment3.push(segment);
            }
            i2 += iMin;
            iSegment++;
        }
        buffer.setSize$okio(buffer.size() + ((long) i3));
    }

    private static final void forEachSegment(C0490SegmentedByteString c0490SegmentedByteString, int i2, int i3, u44 u44Var) {
        int iSegment = segment(c0490SegmentedByteString, i2);
        while (i2 < i3) {
            int i4 = iSegment == 0 ? 0 : c0490SegmentedByteString.getDirectory()[iSegment - 1];
            int i5 = c0490SegmentedByteString.getDirectory()[iSegment] - i4;
            int i6 = c0490SegmentedByteString.getDirectory()[c0490SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i3, i5 + i4) - i2;
            u44Var.invoke(c0490SegmentedByteString.getSegments()[iSegment], Integer.valueOf((i2 - i4) + i6), Integer.valueOf(iMin));
            i2 += iMin;
            iSegment++;
        }
    }

    public static final int segment(@NotNull C0490SegmentedByteString c0490SegmentedByteString, int i2) {
        c0490SegmentedByteString.getClass();
        int iBinarySearch = binarySearch(c0490SegmentedByteString.getDirectory(), i2 + 1, 0, c0490SegmentedByteString.getSegments().length);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    public static final void forEachSegment(@NotNull C0490SegmentedByteString c0490SegmentedByteString, @NotNull u44 u44Var) {
        c0490SegmentedByteString.getClass();
        u44Var.getClass();
        int length = c0490SegmentedByteString.getSegments().length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = c0490SegmentedByteString.getDirectory()[length + i2];
            int i5 = c0490SegmentedByteString.getDirectory()[i2];
            u44Var.invoke(c0490SegmentedByteString.getSegments()[i2], Integer.valueOf(i4), Integer.valueOf(i5 - i3));
            i2++;
            i3 = i5;
        }
    }

    public static final boolean commonRangeEquals(@NotNull C0490SegmentedByteString c0490SegmentedByteString, int i2, @NotNull ByteString byteString, int i3, int i4) {
        c0490SegmentedByteString.getClass();
        byteString.getClass();
        if (i2 < 0 || i2 > c0490SegmentedByteString.size() - i4) {
            return false;
        }
        int i5 = i4 + i2;
        int iSegment = segment(c0490SegmentedByteString, i2);
        while (i2 < i5) {
            int i6 = iSegment == 0 ? 0 : c0490SegmentedByteString.getDirectory()[iSegment - 1];
            int i7 = c0490SegmentedByteString.getDirectory()[iSegment] - i6;
            int i8 = c0490SegmentedByteString.getDirectory()[c0490SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i5, i7 + i6) - i2;
            if (!byteString.rangeEquals(i3, c0490SegmentedByteString.getSegments()[iSegment], (i2 - i6) + i8, iMin)) {
                return false;
            }
            i3 += iMin;
            i2 += iMin;
            iSegment++;
        }
        return true;
    }
}
