package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9X, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public final class C9X<K, V> extends AbstractC1376Vq<K, V> {
    public static String[] A03 = {"0JCoK4PZ0IyrSLrhpLXDGtW7CYJKFavd", "vVp4yGiG2pwrs9hfFSq954qopQZNS2M3", "8rm8KVIKfejszq0ftKxTGSKW9n8zRxxE", "puOB3grMAVT2N8OXlFYYxiuBKlP5LhF3", "0LpmPtXY5Q", "SzRgaK4USjqb7fE", "4VC6aP0VXaxjT", "XOemoKi8sXB6M"};
    public static final AbstractC1376Vq<Object, Object> A04 = new C9X(null, new Object[0], 0);
    public static final long serialVersionUID = 0;
    public final transient Object[] A00;
    public final transient int A01;

    @CheckForNull
    public final transient Object A02;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static <K, V> C9X<K, V> A00(int n, Object[] alternatingKeysAndValues, C1377Vr<K, V> builder) {
        Object obj;
        if (n == 0) {
            return (C9X) A04;
        }
        if (n == 1) {
            W7.A03(Objects.requireNonNull(alternatingKeysAndValues[0]), Objects.requireNonNull(alternatingKeysAndValues[1]));
            return new C9X<>(null, alternatingKeysAndValues, 1);
        }
        AbstractC1404Wu.A01(n, alternatingKeysAndValues.length >> 1);
        Object objA02 = A02(alternatingKeysAndValues, n, AbstractC08229k.A03(n), 0);
        if (objA02 instanceof Object[]) {
            Object[] objArr = (Object[]) objA02;
            C1378Vs c1378Vs = (C1378Vs) objArr[2];
            if (builder == null) {
                throw c1378Vs.A02();
            }
            builder.A01 = c1378Vs;
            obj = objArr[0];
            n = ((Integer) objArr[1]).intValue();
            alternatingKeysAndValues = Arrays.copyOf(alternatingKeysAndValues, n * 2);
        } else {
            obj = objA02;
        }
        return new C9X<>(obj, alternatingKeysAndValues, n);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9X != com.google.common.collect.RegularImmutableMap<K, V> */
    public C9X(@CheckForNull Object hashTable, Object[] alternatingKeysAndValues, int size) {
        this.A02 = hashTable;
        this.A00 = alternatingKeysAndValues;
        this.A01 = size;
    }

    @CheckForNull
    public static Object A01(@CheckForNull Object hashTableObject, @CheckForNull Object[] alternatingKeysAndValues, int size, int keyOffset, Object key) {
        if (key == null) {
            return null;
        }
        if (size == 1) {
            if (!Objects.requireNonNull(alternatingKeysAndValues[keyOffset]).equals(key)) {
                return null;
            }
            Object obj = alternatingKeysAndValues[keyOffset ^ 1];
            if (A03[0].charAt(0) == 't') {
                throw new RuntimeException();
            }
            String[] strArr = A03;
            strArr[7] = "m74HwlRwKK5qs";
            strArr[6] = "QzZAHk8R722Mu";
            return Objects.requireNonNull(obj);
        }
        if (hashTableObject == null) {
            return null;
        }
        if (hashTableObject instanceof byte[]) {
            byte[] bArr = (byte[]) hashTableObject;
            int mask = bArr.length - 1;
            int iA00 = AbstractC1381Vv.A00(key.hashCode());
            while (true) {
                int i2 = iA00 & mask;
                int h2 = bArr[i2] & 255;
                if (h2 == 255) {
                    return null;
                }
                if (key.equals(alternatingKeysAndValues[h2])) {
                    return alternatingKeysAndValues[h2 ^ 1];
                }
                iA00 = i2 + 1;
            }
        } else if (hashTableObject instanceof short[]) {
            short[] sArr = (short[]) hashTableObject;
            int mask2 = sArr.length - 1;
            int iA01 = AbstractC1381Vv.A00(key.hashCode());
            while (true) {
                int i3 = iA01 & mask2;
                int h3 = sArr[i3] & 65535;
                if (h3 == 65535) {
                    return null;
                }
                if (key.equals(alternatingKeysAndValues[h3])) {
                    return alternatingKeysAndValues[h3 ^ 1];
                }
                iA01 = i3 + 1;
            }
        } else {
            int[] iArr = (int[]) hashTableObject;
            int mask3 = iArr.length - 1;
            int iA02 = AbstractC1381Vv.A00(key.hashCode());
            while (true) {
                int i4 = iA02 & mask3;
                int h4 = iArr[i4];
                if (h4 == -1) {
                    return null;
                }
                if (key.equals(alternatingKeysAndValues[h4])) {
                    return alternatingKeysAndValues[h4 ^ 1];
                }
                iA02 = i4 + 1;
            }
        }
    }

    @CheckForNull
    public static Object A02(Object[] alternatingKeysAndValues, int n, int tableSize, int keyOffset) {
        Object objRequireNonNull;
        int iA00;
        if (n == 1) {
            W7.A03(Objects.requireNonNull(alternatingKeysAndValues[keyOffset]), Objects.requireNonNull(alternatingKeysAndValues[keyOffset ^ 1]));
            return null;
        }
        int h2 = tableSize - 1;
        C1378Vs c1378Vs = null;
        int i2 = -1;
        if (tableSize > 128) {
            if (tableSize <= 32768) {
                short[] hashTable = new short[tableSize];
                Arrays.fill(hashTable, (short) -1);
                int i3 = 0;
                for (int i4 = 0; i4 < n; i4++) {
                    int i5 = (i4 * 2) + keyOffset;
                    int outI = (i3 * 2) + keyOffset;
                    Object objRequireNonNull2 = Objects.requireNonNull(alternatingKeysAndValues[i5]);
                    Object objRequireNonNull3 = Objects.requireNonNull(alternatingKeysAndValues[i5 ^ 1]);
                    W7.A03(objRequireNonNull2, objRequireNonNull3);
                    int iA01 = AbstractC1381Vv.A00(objRequireNonNull2.hashCode());
                    while (true) {
                        int i6 = iA01 & h2;
                        int h3 = hashTable[i6] & 65535;
                        if (h3 == 65535) {
                            short s = (short) outI;
                            String[] strArr = A03;
                            if (strArr[7].length() == strArr[6].length()) {
                                String[] strArr2 = A03;
                                strArr2[3] = "RYUuWOHldm0v9FSj6rxkYBJp8GLKyfZS";
                                strArr2[1] = "WhyHqWlMlW7EEzIF7xPF9ZB4dwDOPtto";
                                hashTable[i6] = s;
                                if (i3 < i4) {
                                    alternatingKeysAndValues[outI] = objRequireNonNull2;
                                    alternatingKeysAndValues[outI ^ 1] = objRequireNonNull3;
                                }
                                i3++;
                                break;
                            }
                            throw new RuntimeException();
                        }
                        Object obj = alternatingKeysAndValues[h3];
                        if (A03[4].length() == 7) {
                            throw new RuntimeException();
                        }
                        A03[2] = "132H5NZsZrg6Xqi7jtE1e9rwUTzIYkqc";
                        if (objRequireNonNull2.equals(obj)) {
                            c1378Vs = new C1378Vs(objRequireNonNull2, objRequireNonNull3, Objects.requireNonNull(alternatingKeysAndValues[h3 ^ 1]));
                            alternatingKeysAndValues[h3 ^ 1] = objRequireNonNull3;
                            break;
                        }
                        iA01 = i6 + 1;
                    }
                }
                return i3 == n ? hashTable : new Object[]{hashTable, Integer.valueOf(i3), c1378Vs};
            }
            int[] iArr = new int[tableSize];
            Arrays.fill(iArr, -1);
            int i7 = 0;
            int mask = 0;
            while (mask < n) {
                int i8 = (mask * 2) + keyOffset;
                int i9 = (i7 * 2) + keyOffset;
                Object objRequireNonNull4 = Objects.requireNonNull(alternatingKeysAndValues[i8]);
                Object key = alternatingKeysAndValues[i8 ^ 1];
                if (A03[4].length() != 7) {
                    String[] strArr3 = A03;
                    strArr3[3] = "znNdX2XpfWsTkrLTozQqyBdhAAOJURRo";
                    strArr3[1] = "JfodrNQWZAXgkCQeLodduPbNZlM3VrbX";
                    objRequireNonNull = Objects.requireNonNull(key);
                    W7.A03(objRequireNonNull4, objRequireNonNull);
                    iA00 = AbstractC1381Vv.A00(objRequireNonNull4.hashCode());
                } else {
                    objRequireNonNull = Objects.requireNonNull(key);
                    W7.A03(objRequireNonNull4, objRequireNonNull);
                    iA00 = AbstractC1381Vv.A00(objRequireNonNull4.hashCode());
                }
                while (true) {
                    int i10 = iA00 & h2;
                    int outKeyIndex = iArr[i10];
                    if (outKeyIndex == i2) {
                        iArr[i10] = i9;
                        if (i7 < mask) {
                            alternatingKeysAndValues[i9] = objRequireNonNull4;
                            alternatingKeysAndValues[i9 ^ 1] = objRequireNonNull;
                        }
                        i7++;
                        break;
                    }
                    if (objRequireNonNull4.equals(alternatingKeysAndValues[outKeyIndex])) {
                        c1378Vs = new C1378Vs(objRequireNonNull4, objRequireNonNull, Objects.requireNonNull(alternatingKeysAndValues[outKeyIndex ^ 1]));
                        alternatingKeysAndValues[outKeyIndex ^ 1] = objRequireNonNull;
                        break;
                    }
                    iA00 = i10 + 1;
                    i2 = -1;
                }
                mask++;
                i2 = -1;
            }
            return i7 == n ? iArr : new Object[]{iArr, Integer.valueOf(i7), c1378Vs};
        }
        byte[] bArr = new byte[tableSize];
        Arrays.fill(bArr, (byte) -1);
        int mask2 = 0;
        for (int i11 = 0; i11 < n; i11++) {
            int i12 = (i11 * 2) + keyOffset;
            int i13 = (mask2 * 2) + keyOffset;
            Object objRequireNonNull5 = Objects.requireNonNull(alternatingKeysAndValues[i12]);
            Object objRequireNonNull6 = Objects.requireNonNull(alternatingKeysAndValues[i12 ^ 1]);
            W7.A03(objRequireNonNull5, objRequireNonNull6);
            int keyIndex = AbstractC1381Vv.A00(objRequireNonNull5.hashCode());
            while (true) {
                int keyIndex2 = keyIndex & h2;
                int i14 = bArr[keyIndex2] & 255;
                if (i14 == 255) {
                    bArr[keyIndex2] = (byte) i13;
                    if (mask2 < i11) {
                        alternatingKeysAndValues[i13] = objRequireNonNull5;
                        alternatingKeysAndValues[i13 ^ 1] = objRequireNonNull6;
                    }
                    mask2++;
                    break;
                }
                if (objRequireNonNull5.equals(alternatingKeysAndValues[i14])) {
                    c1378Vs = new C1378Vs(objRequireNonNull5, objRequireNonNull6, Objects.requireNonNull(alternatingKeysAndValues[i14 ^ 1]));
                    alternatingKeysAndValues[i14 ^ 1] = objRequireNonNull6;
                    break;
                }
                keyIndex = keyIndex2 + 1;
            }
        }
        return mask2 == n ? bArr : new Object[]{bArr, Integer.valueOf(mask2), c1378Vs};
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9X != com.google.common.collect.RegularImmutableMap<K, V> */
    @Override // com.facebook.ads.redexgen.X.AbstractC1376Vq
    public final AbstractC1379Vt<V> A0A() {
        return new C4U(this.A00, 1, this.A01);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9X != com.google.common.collect.RegularImmutableMap<K, V> */
    @Override // com.facebook.ads.redexgen.X.AbstractC1376Vq
    public final AbstractC08229k<Map.Entry<K, V>> A0D() {
        return new C4W(this, this.A00, 0, this.A01);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9X != com.google.common.collect.RegularImmutableMap<K, V> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9l != com.google.common.collect.ImmutableList<K> */
    @Override // com.facebook.ads.redexgen.X.AbstractC1376Vq
    public final AbstractC08229k<K> A0E() {
        final C4U c4u = new C4U(this.A00, 0, this.A01);
        return new AbstractC08229k<K>(this, c4u) { // from class: com.facebook.ads.redexgen.X.4V
            public final transient AbstractC08239l<K> A00;
            public final transient AbstractC1376Vq<K, ?> A01;

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4V != com.google.common.collect.RegularImmutableMap$KeySet<K> */
            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9l != com.google.common.collect.ImmutableList<K> */
            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vq != com.google.common.collect.ImmutableMap<K, ?> */
            {
                this.A01 = this;
                this.A00 = c4u;
            }

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4V != com.google.common.collect.RegularImmutableMap$KeySet<K> */
            @Override // com.facebook.ads.redexgen.X.AbstractC1379Vt
            public final int A0I(Object[] dst, int offset) {
                return A0J().A0I(dst, offset);
            }

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4V != com.google.common.collect.RegularImmutableMap$KeySet<K> */
            @Override // com.facebook.ads.redexgen.X.AbstractC08229k, com.facebook.ads.redexgen.X.AbstractC1379Vt
            public final AbstractC08239l<K> A0J() {
                return this.A00;
            }

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4V != com.google.common.collect.RegularImmutableMap$KeySet<K> */
            @Override // com.facebook.ads.redexgen.X.AbstractC1379Vt
            public final boolean A0K() {
                return true;
            }

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4V != com.google.common.collect.RegularImmutableMap$KeySet<K> */
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            /* JADX INFO: renamed from: A0N */
            public final VV<K> iterator() {
                return A0J().iterator();
            }

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4V != com.google.common.collect.RegularImmutableMap$KeySet<K> */
            @Override // com.facebook.ads.redexgen.X.AbstractC1379Vt, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final boolean contains(@CheckForNull Object object) {
                return this.A01.get(object) != null;
            }

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.4V != com.google.common.collect.RegularImmutableMap$KeySet<K> */
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public final int size() {
                return this.A01.size();
            }
        };
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9X != com.google.common.collect.RegularImmutableMap<K, V> */
    @Override // com.facebook.ads.redexgen.X.AbstractC1376Vq
    public final boolean A0F() {
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9X != com.google.common.collect.RegularImmutableMap<K, V> */
    @Override // com.facebook.ads.redexgen.X.AbstractC1376Vq, java.util.Map
    @CheckForNull
    public final V get(@CheckForNull Object obj) {
        V v = (V) A01(this.A02, this.A00, this.A01, 0, obj);
        if (v == null) {
            return null;
        }
        return v;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9X != com.google.common.collect.RegularImmutableMap<K, V> */
    @Override // java.util.Map
    public final int size() {
        return this.A01;
    }
}
