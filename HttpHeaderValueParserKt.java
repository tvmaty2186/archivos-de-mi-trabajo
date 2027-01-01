package io.ktor.http;

import defpackage.qy3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.a;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpHeaderValueParserKt {
    public static final List a(String str) {
        int i2;
        Pair pair;
        Pair pair2;
        if (str == null) {
            return EmptyList.INSTANCE;
        }
        Lazy lazyA = a.a(LazyThreadSafetyMode.NONE, new qy3(26));
        for (int i3 = 0; i3 <= str.length() - 1; i3 = i2) {
            Lazy lazyA2 = a.a(LazyThreadSafetyMode.NONE, new qy3(27));
            Integer numValueOf = null;
            i2 = i3;
            while (true) {
                if (i2 > str.length() - 1) {
                    ((ArrayList) lazyA.getValue()).add(new HeaderValue(StringsKt.x0(str.substring(i3, numValueOf != null ? numValueOf.intValue() : i2)).toString(), lazyA2.isInitialized() ? (List) lazyA2.getValue() : EmptyList.INSTANCE));
                    break;
                }
                char cCharAt = str.charAt(i2);
                if (cCharAt == ',') {
                    ((ArrayList) lazyA.getValue()).add(new HeaderValue(StringsKt.x0(str.substring(i3, numValueOf != null ? numValueOf.intValue() : i2)).toString(), lazyA2.isInitialized() ? (List) lazyA2.getValue() : EmptyList.INSTANCE));
                    i2++;
                    break;
                }
                if (cCharAt == ';') {
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i2);
                    }
                    int i4 = i2 + 1;
                    int i5 = i4;
                    while (true) {
                        if (i5 <= StringsKt.R(str)) {
                            char cCharAt2 = str.charAt(i5);
                            if (cCharAt2 == ',' || cCharAt2 == ';') {
                                b(lazyA2, str, i4, i5, "");
                            } else {
                                if (cCharAt2 == '=') {
                                    int i6 = i5 + 1;
                                    if (str.length() == i6) {
                                        pair2 = new Pair(Integer.valueOf(i6), "");
                                    } else {
                                        char c = '\"';
                                        if (str.charAt(i6) != '\"') {
                                            int i7 = i6;
                                            while (true) {
                                                if (i7 > str.length() - 1) {
                                                    pair = new Pair(Integer.valueOf(i7), StringsKt.x0(str.substring(i6, i7)).toString());
                                                    break;
                                                }
                                                char cCharAt3 = str.charAt(i7);
                                                if (cCharAt3 == ',' || cCharAt3 == ';') {
                                                    pair = new Pair(Integer.valueOf(i7), StringsKt.x0(str.substring(i6, i7)).toString());
                                                    break;
                                                }
                                                i7++;
                                            }
                                        } else {
                                            int i8 = i5 + 2;
                                            StringBuilder sb = new StringBuilder();
                                            while (true) {
                                                if (i8 > str.length() - 1) {
                                                    pair = new Pair(Integer.valueOf(i8), "\"".concat(sb.toString()));
                                                    break;
                                                }
                                                char cCharAt4 = str.charAt(i8);
                                                if (cCharAt4 == c) {
                                                    int i9 = i8 + 1;
                                                    int i10 = i9;
                                                    while (i10 < str.length() && str.charAt(i10) == ' ') {
                                                        i10++;
                                                    }
                                                    if (i10 == str.length() || str.charAt(i10) == ';' || str.charAt(i10) == ',') {
                                                        pair = new Pair(Integer.valueOf(i9), sb.toString());
                                                        break;
                                                    }
                                                }
                                                if (cCharAt4 != '\\' || i8 >= str.length() - 3) {
                                                    sb.append(cCharAt4);
                                                    i8++;
                                                } else {
                                                    sb.append(str.charAt(i8 + 1));
                                                    i8 += 2;
                                                }
                                                c = '\"';
                                            }
                                        }
                                        pair2 = pair;
                                    }
                                    int iIntValue = ((Number) pair2.component1()).intValue();
                                    b(lazyA2, str, i4, i5, (String) pair2.component2());
                                    i2 = iIntValue;
                                    break;
                                }
                                i5++;
                            }
                        } else {
                            b(lazyA2, str, i4, i5, "");
                        }
                        i2 = i5;
                        break;
                    }
                }
                i2++;
            }
        }
        return lazyA.isInitialized() ? (List) lazyA.getValue() : EmptyList.INSTANCE;
    }

    public static final void b(Lazy lazy, String str, int i2, int i3, String str2) {
        String string = StringsKt.x0(str.substring(i2, i3)).toString();
        if (string.length() == 0) {
            return;
        }
        ((ArrayList) lazy.getValue()).add(new HeaderValueParam(string, str2));
    }
}
