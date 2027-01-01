package com.applovin.shadow.okio;

import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.cd1;
import defpackage.gd1;
import defpackage.i1;
import defpackage.j2b;
import defpackage.kd4;
import defpackage.oz;
import defpackage.zg0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004:\u0001\u0018B!\b\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/applovin/shadow/okio/Options;", "Li1;", "Lcom/applovin/shadow/okio/ByteString;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "byteStrings", "", "trie", "<init>", "([Lokio/ByteString;[I)V", "", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "get", "(I)Lcom/applovin/shadow/okio/ByteString;", "[Lcom/applovin/shadow/okio/ByteString;", "getByteStrings$okio", "()[Lokio/ByteString;", "[I", "getTrie$okio", "()[I", "getSize", "()I", TJAdUnitConstants.String.SIZE, "Companion", "com.applovin.shadow.okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Options extends i1 implements RandomAccess {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final ByteString[] byteStrings;

    @NotNull
    private final int[] trie;

    private Options(ByteString[] byteStringArr, int[] iArr) {
        this.byteStrings = byteStringArr;
        this.trie = iArr;
    }

    @NotNull
    public static final Options of(@NotNull ByteString... byteStringArr) {
        return INSTANCE.of(byteStringArr);
    }

    @Override // defpackage.j0, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ByteString) {
            return contains((ByteString) obj);
        }
        return false;
    }

    @NotNull
    /* JADX INFO: renamed from: getByteStrings$okio, reason: from getter */
    public final ByteString[] getByteStrings() {
        return this.byteStrings;
    }

    @Override // defpackage.j0
    public int getSize() {
        return this.byteStrings.length;
    }

    @NotNull
    /* JADX INFO: renamed from: getTrie$okio, reason: from getter */
    public final int[] getTrie() {
        return this.trie;
    }

    @Override // defpackage.i1, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ByteString) {
            return indexOf((ByteString) obj);
        }
        return -1;
    }

    @Override // defpackage.i1, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ByteString) {
            return lastIndexOf((ByteString) obj);
        }
        return -1;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J[\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\u00142\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u0013\"\u00020\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u00020\u0004*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/applovin/shadow/okio/Options$Companion;", "", "<init>", "()V", "", "nodeOffset", "Lcom/applovin/shadow/okio/Buffer;", "node", "", "byteStringOffset", "", "Lcom/applovin/shadow/okio/ByteString;", "byteStrings", "fromIndex", "toIndex", "indexes", "", "buildTrieRecursive", "(JLcom/applovin/shadow/okio/Buffer;ILjava/util/List;IILjava/util/List;)V", "", "Lcom/applovin/shadow/okio/Options;", "of", "([Lokio/ByteString;)Ljh7;", "getIntCount", "(Lbt0;)J", "intCount", "com.applovin.shadow.okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void buildTrieRecursive(long nodeOffset, Buffer node, int byteStringOffset, List<? extends ByteString> byteStrings, int fromIndex, int toIndex, List<Integer> indexes) throws IOException {
            int i2;
            int i3;
            long j;
            int i4;
            long j2;
            int i5 = byteStringOffset;
            if (fromIndex >= toIndex) {
                zg0.p("Failed requirement.");
                return;
            }
            for (int i6 = fromIndex; i6 < toIndex; i6++) {
                if (byteStrings.get(i6).size() < i5) {
                    zg0.p("Failed requirement.");
                    return;
                }
            }
            ByteString byteString = byteStrings.get(fromIndex);
            ByteString byteString2 = byteStrings.get(toIndex - 1);
            byte b = -1;
            if (i5 == byteString.size()) {
                int iIntValue = indexes.get(fromIndex).intValue();
                int i7 = fromIndex + 1;
                ByteString byteString3 = byteStrings.get(i7);
                i2 = i7;
                i3 = iIntValue;
                byteString = byteString3;
            } else {
                i2 = fromIndex;
                i3 = -1;
            }
            long j3 = 2;
            if (byteString.getByte(i5) == byteString2.getByte(i5)) {
                int iMin = Math.min(byteString.size(), byteString2.size());
                int i8 = 0;
                int i9 = i5;
                while (true) {
                    byte b2 = b;
                    if (i9 >= iMin) {
                        j = j3;
                        break;
                    }
                    j = j3;
                    if (byteString.getByte(i9) != byteString2.getByte(i9)) {
                        break;
                    }
                    i8++;
                    i9++;
                    b = b2;
                    j3 = j;
                }
                long intCount = nodeOffset + getIntCount(node) + j + ((long) i8) + 1;
                node.writeInt(-i8);
                node.writeInt(i3);
                int i10 = i5 + i8;
                while (i5 < i10) {
                    node.writeInt(byteString.getByte(i5) & 255);
                    i5++;
                }
                if (i2 + 1 == toIndex) {
                    if (i10 == byteStrings.get(i2).size()) {
                        node.writeInt(indexes.get(i2).intValue());
                        return;
                    } else {
                        j2b.h("Check failed.");
                        return;
                    }
                }
                Buffer buffer = new Buffer();
                node.writeInt(((int) (getIntCount(buffer) + intCount)) * (-1));
                buildTrieRecursive(intCount, buffer, i10, byteStrings, i2, toIndex, indexes);
                node.writeAll(buffer);
                return;
            }
            int i11 = 1;
            for (int i12 = i2 + 1; i12 < toIndex; i12++) {
                if (byteStrings.get(i12 - 1).getByte(i5) != byteStrings.get(i12).getByte(i5)) {
                    i11++;
                }
            }
            long intCount2 = nodeOffset + getIntCount(node) + 2 + ((long) (i11 * 2));
            node.writeInt(i11);
            node.writeInt(i3);
            for (int i13 = i2; i13 < toIndex; i13++) {
                byte b3 = byteStrings.get(i13).getByte(i5);
                if (i13 == i2 || b3 != byteStrings.get(i13 - 1).getByte(i5)) {
                    node.writeInt(b3 & 255);
                }
            }
            Buffer buffer2 = new Buffer();
            while (i2 < toIndex) {
                byte b4 = byteStrings.get(i2).getByte(i5);
                int i14 = i2 + 1;
                int i15 = i14;
                while (true) {
                    if (i15 >= toIndex) {
                        i4 = toIndex;
                        break;
                    } else {
                        if (b4 != byteStrings.get(i15).getByte(i5)) {
                            i4 = i15;
                            break;
                        }
                        i15++;
                    }
                }
                if (i14 == i4 && i5 + 1 == byteStrings.get(i2).size()) {
                    node.writeInt(indexes.get(i2).intValue());
                    j2 = intCount2;
                } else {
                    node.writeInt(((int) (getIntCount(buffer2) + intCount2)) * (-1));
                    j2 = intCount2;
                    buildTrieRecursive(j2, buffer2, i5 + 1, byteStrings, i2, i4, indexes);
                }
                intCount2 = j2;
                i2 = i4;
            }
            node.writeAll(buffer2);
        }

        public static /* synthetic */ void buildTrieRecursive$default(Companion companion, long j, Buffer buffer, int i2, List list, int i3, int i4, List list2, int i5, Object obj) throws IOException {
            if ((i5 & 1) != 0) {
                j = 0;
            }
            companion.buildTrieRecursive(j, buffer, (i5 & 4) != 0 ? 0 : i2, list, (i5 & 16) != 0 ? 0 : i3, (i5 & 32) != 0 ? list.size() : i4, list2);
        }

        private final long getIntCount(Buffer buffer) {
            return buffer.size() / 4;
        }

        @NotNull
        public final Options of(@NotNull ByteString... byteStringArr) throws IOException {
            byteStringArr.getClass();
            DefaultConstructorMarker defaultConstructorMarker = null;
            int i2 = 0;
            if (byteStringArr.length == 0) {
                return new Options(new ByteString[0], new int[]{0, -1}, defaultConstructorMarker);
            }
            ArrayList arrayListO = oz.O(byteStringArr);
            gd1.q(arrayListO);
            ArrayList arrayList = new ArrayList(byteStringArr.length);
            for (ByteString byteString : byteStringArr) {
                arrayList.add(-1);
            }
            Integer[] numArr = (Integer[]) arrayList.toArray(new Integer[0]);
            ArrayList arrayListK = cd1.k(Arrays.copyOf(numArr, numArr.length));
            int length = byteStringArr.length;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                arrayListK.set(cd1.f(arrayListO, byteStringArr[i3]), Integer.valueOf(i4));
                i3++;
                i4++;
            }
            if (((ByteString) arrayListO.get(0)).size() <= 0) {
                zg0.p("the empty byte string is not a supported option");
                return null;
            }
            int i5 = 0;
            while (i5 < arrayListO.size()) {
                ByteString byteString2 = (ByteString) arrayListO.get(i5);
                int i6 = i5 + 1;
                int i7 = i6;
                while (i7 < arrayListO.size()) {
                    ByteString byteString3 = (ByteString) arrayListO.get(i7);
                    if (!byteString3.startsWith(byteString2)) {
                        break;
                    }
                    if (byteString3.size() == byteString2.size()) {
                        kd4.g(byteString3, "duplicate option: ");
                        return null;
                    }
                    if (((Number) arrayListK.get(i7)).intValue() > ((Number) arrayListK.get(i5)).intValue()) {
                        arrayListO.remove(i7);
                        arrayListK.remove(i7);
                    } else {
                        i7++;
                    }
                }
                i5 = i6;
            }
            Buffer buffer = new Buffer();
            buildTrieRecursive$default(this, 0L, buffer, 0, arrayListO, 0, 0, arrayListK, 53, null);
            int[] iArr = new int[(int) getIntCount(buffer)];
            while (!buffer.exhausted()) {
                iArr[i2] = buffer.readInt();
                i2++;
            }
            return new Options((ByteString[]) Arrays.copyOf(byteStringArr, byteStringArr.length), iArr, defaultConstructorMarker);
        }

        private Companion() {
        }
    }

    @Override // java.util.List
    @NotNull
    public ByteString get(int index) {
        return this.byteStrings[index];
    }

    public /* synthetic */ Options(ByteString[] byteStringArr, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteStringArr, iArr);
    }

    public /* bridge */ boolean contains(ByteString byteString) {
        return super.contains((Object) byteString);
    }

    public /* bridge */ int indexOf(ByteString byteString) {
        return super.indexOf((Object) byteString);
    }

    public /* bridge */ int lastIndexOf(ByteString byteString) {
        return super.lastIndexOf((Object) byteString);
    }
}
