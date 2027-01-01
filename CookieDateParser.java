package io.ktor.http;

import defpackage.yo0;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import io.ktor.util.date.Month;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/CookieDateParser;", "", "<init>", "()V", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CookieDateParser {
    public static void a(Object obj, String str, String str2) {
        if (obj == null) {
            throw new InvalidCookieDateException(str, "Could not find ".concat(str2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0128 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x0180 A[EDGE_INSN: B:113:0x0180->B:67:0x0180 BREAK  A[LOOP:2: B:51:0x0119->B:56:0x0125], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:48:0x010d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0111  */
    /* JADX WARN: Code duplicated, block: B:53:0x011c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0125 A[LOOP:2: B:51:0x0119->B:56:0x0125, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x012a A[LOOP:3: B:57:0x0128->B:58:0x012a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x0146  */
    public static GMTDate b(String str) {
        StringLexer stringLexer;
        int i2;
        int i3;
        StringLexer stringLexer2;
        int i4;
        str.getClass();
        StringLexer stringLexer3 = new StringLexer(str);
        CookieDateBuilder cookieDateBuilder = new CookieDateBuilder();
        stringLexer3.b(new yo0(25));
        while (true) {
            if (stringLexer3.b >= str.length()) {
                break;
            }
            if (stringLexer3.b < str.length() && CookieUtilsKt.c(str.charAt(stringLexer3.b))) {
                int i5 = stringLexer3.b;
                stringLexer3.b(new yo0(26));
                String strSubstring = str.substring(i5, stringLexer3.b);
                if (cookieDateBuilder.c == null || cookieDateBuilder.b == null || cookieDateBuilder.a == null) {
                    StringLexer stringLexer4 = new StringLexer(strSubstring);
                    int i6 = stringLexer4.b;
                    if (stringLexer4.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseTime$hour$1$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                        }
                    })) {
                        stringLexer4.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseTime$hour$1$3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                            }
                        });
                        int i7 = Integer.parseInt(strSubstring.substring(i6, stringLexer4.b));
                        if (stringLexer4.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseTime$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(((Character) obj).charValue() == ':');
                            }
                        })) {
                            int i8 = stringLexer4.b;
                            if (stringLexer4.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseTime$minute$1$1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                }
                            })) {
                                stringLexer4.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseTime$minute$1$3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                    }
                                });
                                int i9 = Integer.parseInt(strSubstring.substring(i8, stringLexer4.b));
                                if (stringLexer4.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseTime$3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Boolean.valueOf(((Character) obj).charValue() == ':');
                                    }
                                })) {
                                    int i10 = stringLexer4.b;
                                    if (stringLexer4.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseTime$second$1$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                        }
                                    })) {
                                        stringLexer4.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseTime$second$1$3
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                            }
                                        });
                                        int i11 = Integer.parseInt(strSubstring.substring(i10, stringLexer4.b));
                                        if (stringLexer4.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseTime$5
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                            }
                                        })) {
                                            stringLexer4.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseTime$6
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    char cCharValue = ((Character) obj).charValue();
                                                    boolean z = false;
                                                    if (cCharValue >= 0 && cCharValue < 256) {
                                                        z = true;
                                                    }
                                                    return Boolean.valueOf(z);
                                                }
                                            });
                                        }
                                        cookieDateBuilder.c = Integer.valueOf(i7);
                                        cookieDateBuilder.b = Integer.valueOf(i9);
                                        cookieDateBuilder.a = Integer.valueOf(i11);
                                    } else if (cookieDateBuilder.d == null) {
                                        stringLexer2 = new StringLexer(strSubstring);
                                        i4 = stringLexer2.b;
                                        if (!stringLexer2.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$day$1$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                            }
                                        })) {
                                            stringLexer2.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$day$1$3
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                }
                                            });
                                            int i12 = Integer.parseInt(strSubstring.substring(i4, stringLexer2.b));
                                            if (stringLexer2.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$1
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                                }
                                            })) {
                                                stringLexer2.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$2
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        char cCharValue = ((Character) obj).charValue();
                                                        boolean z = false;
                                                        if (cCharValue >= 0 && cCharValue < 256) {
                                                            z = true;
                                                        }
                                                        return Boolean.valueOf(z);
                                                    }
                                                });
                                            }
                                            cookieDateBuilder.d = Integer.valueOf(i12);
                                        } else if (cookieDateBuilder.e == null) {
                                            if (cookieDateBuilder.f == null) {
                                                stringLexer = new StringLexer(strSubstring);
                                                i2 = stringLexer.b;
                                                i3 = 0;
                                                while (true) {
                                                    if (i3 < 2) {
                                                        while (i < 2) {
                                                            stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj) {
                                                                    return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                                }
                                                            });
                                                        }
                                                        int i13 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                                        if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj) {
                                                                return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                                            }
                                                        })) {
                                                            stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final Object invoke(Object obj) {
                                                                    char cCharValue = ((Character) obj).charValue();
                                                                    boolean z = false;
                                                                    if (cCharValue >= 0 && cCharValue < 256) {
                                                                        z = true;
                                                                    }
                                                                    return Boolean.valueOf(z);
                                                                }
                                                            });
                                                        }
                                                        cookieDateBuilder.f = Integer.valueOf(i13);
                                                        break;
                                                    }
                                                    if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                        }
                                                    })) {
                                                        break;
                                                        break;
                                                    }
                                                    i3++;
                                                }
                                            }
                                        } else if (cookieDateBuilder.f == null) {
                                            stringLexer = new StringLexer(strSubstring);
                                            i2 = stringLexer.b;
                                            i3 = 0;
                                            while (true) {
                                                if (i3 < 2) {
                                                    while (i < 2) {
                                                        stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj) {
                                                                return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                            }
                                                        });
                                                    }
                                                    int i14 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                                    if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                                        }
                                                    })) {
                                                        stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj) {
                                                                char cCharValue = ((Character) obj).charValue();
                                                                boolean z = false;
                                                                if (cCharValue >= 0 && cCharValue < 256) {
                                                                    z = true;
                                                                }
                                                                return Boolean.valueOf(z);
                                                            }
                                                        });
                                                    }
                                                    cookieDateBuilder.f = Integer.valueOf(i14);
                                                    break;
                                                }
                                                if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                    }
                                                })) {
                                                    break;
                                                    break;
                                                }
                                                i3++;
                                            }
                                        }
                                    } else if (cookieDateBuilder.e == null) {
                                        if (cookieDateBuilder.f == null) {
                                            stringLexer = new StringLexer(strSubstring);
                                            i2 = stringLexer.b;
                                            i3 = 0;
                                            while (true) {
                                                if (i3 < 2) {
                                                    while (i < 2) {
                                                        stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj) {
                                                                return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                            }
                                                        });
                                                    }
                                                    int i15 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                                    if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                                        }
                                                    })) {
                                                        stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj) {
                                                                char cCharValue = ((Character) obj).charValue();
                                                                boolean z = false;
                                                                if (cCharValue >= 0 && cCharValue < 256) {
                                                                    z = true;
                                                                }
                                                                return Boolean.valueOf(z);
                                                            }
                                                        });
                                                    }
                                                    cookieDateBuilder.f = Integer.valueOf(i15);
                                                    break;
                                                }
                                                if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                    }
                                                })) {
                                                    break;
                                                    break;
                                                }
                                                i3++;
                                            }
                                        }
                                    } else if (cookieDateBuilder.f == null) {
                                        stringLexer = new StringLexer(strSubstring);
                                        i2 = stringLexer.b;
                                        i3 = 0;
                                        while (true) {
                                            if (i3 < 2) {
                                                while (i < 2) {
                                                    stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                        }
                                                    });
                                                }
                                                int i16 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                                if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                                    }
                                                })) {
                                                    stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            char cCharValue = ((Character) obj).charValue();
                                                            boolean z = false;
                                                            if (cCharValue >= 0 && cCharValue < 256) {
                                                                z = true;
                                                            }
                                                            return Boolean.valueOf(z);
                                                        }
                                                    });
                                                }
                                                cookieDateBuilder.f = Integer.valueOf(i16);
                                                break;
                                            }
                                            if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                }
                                            })) {
                                                break;
                                                break;
                                            }
                                            i3++;
                                        }
                                    }
                                } else if (cookieDateBuilder.d == null) {
                                    stringLexer2 = new StringLexer(strSubstring);
                                    i4 = stringLexer2.b;
                                    if (!stringLexer2.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$day$1$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                        }
                                    })) {
                                        stringLexer2.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$day$1$3
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                            }
                                        });
                                        int i17 = Integer.parseInt(strSubstring.substring(i4, stringLexer2.b));
                                        if (stringLexer2.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                            }
                                        })) {
                                            stringLexer2.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$2
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    char cCharValue = ((Character) obj).charValue();
                                                    boolean z = false;
                                                    if (cCharValue >= 0 && cCharValue < 256) {
                                                        z = true;
                                                    }
                                                    return Boolean.valueOf(z);
                                                }
                                            });
                                        }
                                        cookieDateBuilder.d = Integer.valueOf(i17);
                                    } else if (cookieDateBuilder.e == null) {
                                        if (cookieDateBuilder.f == null) {
                                            stringLexer = new StringLexer(strSubstring);
                                            i2 = stringLexer.b;
                                            i3 = 0;
                                            while (true) {
                                                if (i3 < 2) {
                                                    while (i < 2) {
                                                        stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj) {
                                                                return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                            }
                                                        });
                                                    }
                                                    int i18 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                                    if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                                        }
                                                    })) {
                                                        stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj) {
                                                                char cCharValue = ((Character) obj).charValue();
                                                                boolean z = false;
                                                                if (cCharValue >= 0 && cCharValue < 256) {
                                                                    z = true;
                                                                }
                                                                return Boolean.valueOf(z);
                                                            }
                                                        });
                                                    }
                                                    cookieDateBuilder.f = Integer.valueOf(i18);
                                                    break;
                                                }
                                                if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                    }
                                                })) {
                                                    break;
                                                    break;
                                                }
                                                i3++;
                                            }
                                        }
                                    } else if (cookieDateBuilder.f == null) {
                                        stringLexer = new StringLexer(strSubstring);
                                        i2 = stringLexer.b;
                                        i3 = 0;
                                        while (true) {
                                            if (i3 < 2) {
                                                while (i < 2) {
                                                    stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                        }
                                                    });
                                                }
                                                int i19 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                                if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                                    }
                                                })) {
                                                    stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            char cCharValue = ((Character) obj).charValue();
                                                            boolean z = false;
                                                            if (cCharValue >= 0 && cCharValue < 256) {
                                                                z = true;
                                                            }
                                                            return Boolean.valueOf(z);
                                                        }
                                                    });
                                                }
                                                cookieDateBuilder.f = Integer.valueOf(i19);
                                                break;
                                            }
                                            if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                }
                                            })) {
                                                break;
                                                break;
                                            }
                                            i3++;
                                        }
                                    }
                                } else if (cookieDateBuilder.e == null) {
                                    if (cookieDateBuilder.f == null) {
                                        stringLexer = new StringLexer(strSubstring);
                                        i2 = stringLexer.b;
                                        i3 = 0;
                                        while (true) {
                                            if (i3 < 2) {
                                                while (i < 2) {
                                                    stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                        }
                                                    });
                                                }
                                                int i110 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                                if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                                    }
                                                })) {
                                                    stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            char cCharValue = ((Character) obj).charValue();
                                                            boolean z = false;
                                                            if (cCharValue >= 0 && cCharValue < 256) {
                                                                z = true;
                                                            }
                                                            return Boolean.valueOf(z);
                                                        }
                                                    });
                                                }
                                                cookieDateBuilder.f = Integer.valueOf(i110);
                                                break;
                                            }
                                            if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                }
                                            })) {
                                                break;
                                                break;
                                            }
                                            i3++;
                                        }
                                    }
                                } else if (cookieDateBuilder.f == null) {
                                    stringLexer = new StringLexer(strSubstring);
                                    i2 = stringLexer.b;
                                    i3 = 0;
                                    while (true) {
                                        if (i3 < 2) {
                                            while (i < 2) {
                                                stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                    }
                                                });
                                            }
                                            int i111 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                            if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                                }
                                            })) {
                                                stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        char cCharValue = ((Character) obj).charValue();
                                                        boolean z = false;
                                                        if (cCharValue >= 0 && cCharValue < 256) {
                                                            z = true;
                                                        }
                                                        return Boolean.valueOf(z);
                                                    }
                                                });
                                            }
                                            cookieDateBuilder.f = Integer.valueOf(i111);
                                            break;
                                        }
                                        if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                            }
                                        })) {
                                            break;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                            } else if (cookieDateBuilder.d == null) {
                                stringLexer2 = new StringLexer(strSubstring);
                                i4 = stringLexer2.b;
                                if (!stringLexer2.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$day$1$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                    }
                                })) {
                                    stringLexer2.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$day$1$3
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                        }
                                    });
                                    int i112 = Integer.parseInt(strSubstring.substring(i4, stringLexer2.b));
                                    if (stringLexer2.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                        }
                                    })) {
                                        stringLexer2.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$2
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                char cCharValue = ((Character) obj).charValue();
                                                boolean z = false;
                                                if (cCharValue >= 0 && cCharValue < 256) {
                                                    z = true;
                                                }
                                                return Boolean.valueOf(z);
                                            }
                                        });
                                    }
                                    cookieDateBuilder.d = Integer.valueOf(i112);
                                } else if (cookieDateBuilder.e == null) {
                                    if (cookieDateBuilder.f == null) {
                                        stringLexer = new StringLexer(strSubstring);
                                        i2 = stringLexer.b;
                                        i3 = 0;
                                        while (true) {
                                            if (i3 < 2) {
                                                while (i < 2) {
                                                    stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                        }
                                                    });
                                                }
                                                int i113 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                                if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                                    }
                                                })) {
                                                    stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            char cCharValue = ((Character) obj).charValue();
                                                            boolean z = false;
                                                            if (cCharValue >= 0 && cCharValue < 256) {
                                                                z = true;
                                                            }
                                                            return Boolean.valueOf(z);
                                                        }
                                                    });
                                                }
                                                cookieDateBuilder.f = Integer.valueOf(i113);
                                                break;
                                            }
                                            if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                }
                                            })) {
                                                break;
                                                break;
                                            }
                                            i3++;
                                        }
                                    }
                                } else if (cookieDateBuilder.f == null) {
                                    stringLexer = new StringLexer(strSubstring);
                                    i2 = stringLexer.b;
                                    i3 = 0;
                                    while (true) {
                                        if (i3 < 2) {
                                            while (i < 2) {
                                                stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                    }
                                                });
                                            }
                                            int i114 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                            if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                                }
                                            })) {
                                                stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        char cCharValue = ((Character) obj).charValue();
                                                        boolean z = false;
                                                        if (cCharValue >= 0 && cCharValue < 256) {
                                                            z = true;
                                                        }
                                                        return Boolean.valueOf(z);
                                                    }
                                                });
                                            }
                                            cookieDateBuilder.f = Integer.valueOf(i114);
                                            break;
                                        }
                                        if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                            }
                                        })) {
                                            break;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                            } else if (cookieDateBuilder.e == null) {
                                if (cookieDateBuilder.f == null) {
                                    stringLexer = new StringLexer(strSubstring);
                                    i2 = stringLexer.b;
                                    i3 = 0;
                                    while (true) {
                                        if (i3 < 2) {
                                            while (i < 2) {
                                                stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                    }
                                                });
                                            }
                                            int i115 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                            if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                                }
                                            })) {
                                                stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        char cCharValue = ((Character) obj).charValue();
                                                        boolean z = false;
                                                        if (cCharValue >= 0 && cCharValue < 256) {
                                                            z = true;
                                                        }
                                                        return Boolean.valueOf(z);
                                                    }
                                                });
                                            }
                                            cookieDateBuilder.f = Integer.valueOf(i115);
                                            break;
                                        }
                                        if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                            }
                                        })) {
                                            break;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                            } else if (cookieDateBuilder.f == null) {
                                stringLexer = new StringLexer(strSubstring);
                                i2 = stringLexer.b;
                                i3 = 0;
                                while (true) {
                                    if (i3 < 2) {
                                        while (i < 2) {
                                            stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                }
                                            });
                                        }
                                        int i116 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                        if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                            }
                                        })) {
                                            stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    char cCharValue = ((Character) obj).charValue();
                                                    boolean z = false;
                                                    if (cCharValue >= 0 && cCharValue < 256) {
                                                        z = true;
                                                    }
                                                    return Boolean.valueOf(z);
                                                }
                                            });
                                        }
                                        cookieDateBuilder.f = Integer.valueOf(i116);
                                        break;
                                    }
                                    if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                        }
                                    })) {
                                        break;
                                        break;
                                    }
                                    i3++;
                                }
                            }
                        } else if (cookieDateBuilder.d == null) {
                            stringLexer2 = new StringLexer(strSubstring);
                            i4 = stringLexer2.b;
                            if (!stringLexer2.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$day$1$1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                }
                            })) {
                                stringLexer2.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$day$1$3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                    }
                                });
                                int i117 = Integer.parseInt(strSubstring.substring(i4, stringLexer2.b));
                                if (stringLexer2.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                    }
                                })) {
                                    stringLexer2.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$2
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            char cCharValue = ((Character) obj).charValue();
                                            boolean z = false;
                                            if (cCharValue >= 0 && cCharValue < 256) {
                                                z = true;
                                            }
                                            return Boolean.valueOf(z);
                                        }
                                    });
                                }
                                cookieDateBuilder.d = Integer.valueOf(i117);
                            } else if (cookieDateBuilder.e == null) {
                                if (cookieDateBuilder.f == null) {
                                    stringLexer = new StringLexer(strSubstring);
                                    i2 = stringLexer.b;
                                    i3 = 0;
                                    while (true) {
                                        if (i3 < 2) {
                                            while (i < 2) {
                                                stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                    }
                                                });
                                            }
                                            int i118 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                            if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                                }
                                            })) {
                                                stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        char cCharValue = ((Character) obj).charValue();
                                                        boolean z = false;
                                                        if (cCharValue >= 0 && cCharValue < 256) {
                                                            z = true;
                                                        }
                                                        return Boolean.valueOf(z);
                                                    }
                                                });
                                            }
                                            cookieDateBuilder.f = Integer.valueOf(i118);
                                            break;
                                        }
                                        if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                            }
                                        })) {
                                            break;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                            } else if (cookieDateBuilder.f == null) {
                                stringLexer = new StringLexer(strSubstring);
                                i2 = stringLexer.b;
                                i3 = 0;
                                while (true) {
                                    if (i3 < 2) {
                                        while (i < 2) {
                                            stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                }
                                            });
                                        }
                                        int i119 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                        if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                            }
                                        })) {
                                            stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    char cCharValue = ((Character) obj).charValue();
                                                    boolean z = false;
                                                    if (cCharValue >= 0 && cCharValue < 256) {
                                                        z = true;
                                                    }
                                                    return Boolean.valueOf(z);
                                                }
                                            });
                                        }
                                        cookieDateBuilder.f = Integer.valueOf(i119);
                                        break;
                                    }
                                    if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                        }
                                    })) {
                                        break;
                                        break;
                                    }
                                    i3++;
                                }
                            }
                        } else if (cookieDateBuilder.e == null) {
                            if (cookieDateBuilder.f == null) {
                                stringLexer = new StringLexer(strSubstring);
                                i2 = stringLexer.b;
                                i3 = 0;
                                while (true) {
                                    if (i3 < 2) {
                                        while (i < 2) {
                                            stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                }
                                            });
                                        }
                                        int i1110 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                        if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                            }
                                        })) {
                                            stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    char cCharValue = ((Character) obj).charValue();
                                                    boolean z = false;
                                                    if (cCharValue >= 0 && cCharValue < 256) {
                                                        z = true;
                                                    }
                                                    return Boolean.valueOf(z);
                                                }
                                            });
                                        }
                                        cookieDateBuilder.f = Integer.valueOf(i1110);
                                        break;
                                    }
                                    if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                        }
                                    })) {
                                        break;
                                        break;
                                    }
                                    i3++;
                                }
                            }
                        } else if (cookieDateBuilder.f == null) {
                            stringLexer = new StringLexer(strSubstring);
                            i2 = stringLexer.b;
                            i3 = 0;
                            while (true) {
                                if (i3 < 2) {
                                    while (i < 2) {
                                        stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                            }
                                        });
                                    }
                                    int i1111 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                    if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                        }
                                    })) {
                                        stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                char cCharValue = ((Character) obj).charValue();
                                                boolean z = false;
                                                if (cCharValue >= 0 && cCharValue < 256) {
                                                    z = true;
                                                }
                                                return Boolean.valueOf(z);
                                            }
                                        });
                                    }
                                    cookieDateBuilder.f = Integer.valueOf(i1111);
                                    break;
                                }
                                if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                    }
                                })) {
                                    break;
                                    break;
                                }
                                i3++;
                            }
                        }
                    } else if (cookieDateBuilder.d == null) {
                        stringLexer2 = new StringLexer(strSubstring);
                        i4 = stringLexer2.b;
                        if (!stringLexer2.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$day$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                            }
                        })) {
                            stringLexer2.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$day$1$3
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                }
                            });
                            int i1112 = Integer.parseInt(strSubstring.substring(i4, stringLexer2.b));
                            if (stringLexer2.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                }
                            })) {
                                stringLexer2.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        char cCharValue = ((Character) obj).charValue();
                                        boolean z = false;
                                        if (cCharValue >= 0 && cCharValue < 256) {
                                            z = true;
                                        }
                                        return Boolean.valueOf(z);
                                    }
                                });
                            }
                            cookieDateBuilder.d = Integer.valueOf(i1112);
                        } else if (cookieDateBuilder.e == null && strSubstring.length() >= 3) {
                            Iterator it = Month.getEntries().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Month month = (Month) it.next();
                                    if (d.y(strSubstring, month.getValue(), true)) {
                                        cookieDateBuilder.e = month;
                                    }
                                } else if (cookieDateBuilder.f == null) {
                                    stringLexer = new StringLexer(strSubstring);
                                    i2 = stringLexer.b;
                                    i3 = 0;
                                    while (true) {
                                        if (i3 < 2) {
                                            while (i < 2) {
                                                stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                                    }
                                                });
                                            }
                                            int i1113 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                            if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                                }
                                            })) {
                                                stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        char cCharValue = ((Character) obj).charValue();
                                                        boolean z = false;
                                                        if (cCharValue >= 0 && cCharValue < 256) {
                                                            z = true;
                                                        }
                                                        return Boolean.valueOf(z);
                                                    }
                                                });
                                            }
                                            cookieDateBuilder.f = Integer.valueOf(i1113);
                                            break;
                                        }
                                        if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                            }
                                        })) {
                                            break;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                            }
                        } else if (cookieDateBuilder.f == null) {
                            stringLexer = new StringLexer(strSubstring);
                            i2 = stringLexer.b;
                            i3 = 0;
                            while (true) {
                                if (i3 < 2) {
                                    while (i < 2) {
                                        stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                            }
                                        });
                                    }
                                    int i1114 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                    if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                        }
                                    })) {
                                        stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                char cCharValue = ((Character) obj).charValue();
                                                boolean z = false;
                                                if (cCharValue >= 0 && cCharValue < 256) {
                                                    z = true;
                                                }
                                                return Boolean.valueOf(z);
                                            }
                                        });
                                    }
                                    cookieDateBuilder.f = Integer.valueOf(i1114);
                                    break;
                                }
                                if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                    }
                                })) {
                                    break;
                                }
                                i3++;
                            }
                        }
                    } else if (cookieDateBuilder.e == null) {
                        if (cookieDateBuilder.f == null) {
                            stringLexer = new StringLexer(strSubstring);
                            i2 = stringLexer.b;
                            i3 = 0;
                            while (true) {
                                if (i3 < 2) {
                                    while (i < 2) {
                                        stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                            }
                                        });
                                    }
                                    int i1115 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                    if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                        }
                                    })) {
                                        stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                char cCharValue = ((Character) obj).charValue();
                                                boolean z = false;
                                                if (cCharValue >= 0 && cCharValue < 256) {
                                                    z = true;
                                                }
                                                return Boolean.valueOf(z);
                                            }
                                        });
                                    }
                                    cookieDateBuilder.f = Integer.valueOf(i1115);
                                    break;
                                }
                                if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                    }
                                })) {
                                    break;
                                    break;
                                }
                                i3++;
                            }
                        }
                    } else if (cookieDateBuilder.f == null) {
                        stringLexer = new StringLexer(strSubstring);
                        i2 = stringLexer.b;
                        i3 = 0;
                        while (true) {
                            if (i3 < 2) {
                                while (i < 2) {
                                    stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                        }
                                    });
                                }
                                int i1116 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                    }
                                })) {
                                    stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            char cCharValue = ((Character) obj).charValue();
                                            boolean z = false;
                                            if (cCharValue >= 0 && cCharValue < 256) {
                                                z = true;
                                            }
                                            return Boolean.valueOf(z);
                                        }
                                    });
                                }
                                cookieDateBuilder.f = Integer.valueOf(i1116);
                                break;
                            }
                            if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                }
                            })) {
                                break;
                                break;
                            }
                            i3++;
                        }
                    }
                } else if (cookieDateBuilder.d == null) {
                    stringLexer2 = new StringLexer(strSubstring);
                    i4 = stringLexer2.b;
                    if (!stringLexer2.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$day$1$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                        }
                    })) {
                        stringLexer2.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$day$1$3
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                            }
                        });
                        int i1117 = Integer.parseInt(strSubstring.substring(i4, stringLexer2.b));
                        if (stringLexer2.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                            }
                        })) {
                            stringLexer2.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseDayOfMonth$2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    char cCharValue = ((Character) obj).charValue();
                                    boolean z = false;
                                    if (cCharValue >= 0 && cCharValue < 256) {
                                        z = true;
                                    }
                                    return Boolean.valueOf(z);
                                }
                            });
                        }
                        cookieDateBuilder.d = Integer.valueOf(i1117);
                    } else if (cookieDateBuilder.e == null) {
                        if (cookieDateBuilder.f == null) {
                            stringLexer = new StringLexer(strSubstring);
                            i2 = stringLexer.b;
                            i3 = 0;
                            while (true) {
                                if (i3 < 2) {
                                    while (i < 2) {
                                        stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                            }
                                        });
                                    }
                                    int i1118 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                    if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                        }
                                    })) {
                                        stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                char cCharValue = ((Character) obj).charValue();
                                                boolean z = false;
                                                if (cCharValue >= 0 && cCharValue < 256) {
                                                    z = true;
                                                }
                                                return Boolean.valueOf(z);
                                            }
                                        });
                                    }
                                    cookieDateBuilder.f = Integer.valueOf(i1118);
                                    break;
                                }
                                if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                    }
                                })) {
                                    break;
                                    break;
                                }
                                i3++;
                            }
                        }
                    } else if (cookieDateBuilder.f == null) {
                        stringLexer = new StringLexer(strSubstring);
                        i2 = stringLexer.b;
                        i3 = 0;
                        while (true) {
                            if (i3 < 2) {
                                while (i < 2) {
                                    stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                        }
                                    });
                                }
                                int i1119 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                    }
                                })) {
                                    stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            char cCharValue = ((Character) obj).charValue();
                                            boolean z = false;
                                            if (cCharValue >= 0 && cCharValue < 256) {
                                                z = true;
                                            }
                                            return Boolean.valueOf(z);
                                        }
                                    });
                                }
                                cookieDateBuilder.f = Integer.valueOf(i1119);
                                break;
                            }
                            if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                }
                            })) {
                                break;
                                break;
                            }
                            i3++;
                        }
                    }
                } else if (cookieDateBuilder.e == null) {
                    if (cookieDateBuilder.f == null) {
                        stringLexer = new StringLexer(strSubstring);
                        i2 = stringLexer.b;
                        i3 = 0;
                        while (true) {
                            if (i3 < 2) {
                                for (int i20 = 0; i20 < 2; i20++) {
                                    stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                        }
                                    });
                                }
                                int i11110 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                                if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                    }
                                })) {
                                    stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            char cCharValue = ((Character) obj).charValue();
                                            boolean z = false;
                                            if (cCharValue >= 0 && cCharValue < 256) {
                                                z = true;
                                            }
                                            return Boolean.valueOf(z);
                                        }
                                    });
                                }
                                cookieDateBuilder.f = Integer.valueOf(i11110);
                                break;
                            }
                            if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                }
                            })) {
                                break;
                                break;
                            }
                            i3++;
                        }
                    }
                } else if (cookieDateBuilder.f == null) {
                    stringLexer = new StringLexer(strSubstring);
                    i2 = stringLexer.b;
                    i3 = 0;
                    while (true) {
                        if (i3 < 2) {
                            while (i20 < 2) {
                                stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$2$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                                    }
                                });
                            }
                            int i11111 = Integer.parseInt(stringLexer.a.substring(i2, stringLexer.b));
                            if (stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Boolean.valueOf(CookieUtilsKt.d(((Character) obj).charValue()));
                                }
                            })) {
                                stringLexer.b(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        char cCharValue = ((Character) obj).charValue();
                                        boolean z = false;
                                        if (cCharValue >= 0 && cCharValue < 256) {
                                            z = true;
                                        }
                                        return Boolean.valueOf(z);
                                    }
                                });
                            }
                            cookieDateBuilder.f = Integer.valueOf(i11111);
                            break;
                        }
                        if (!stringLexer.a(new Function1<Character, Boolean>() { // from class: io.ktor.http.CookieUtilsKt$tryParseYear$year$1$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(CookieUtilsKt.b(((Character) obj).charValue()));
                            }
                        })) {
                            break;
                            break;
                        }
                        i3++;
                    }
                }
                stringLexer3.b(new yo0(27));
            }
        }
        Integer num = cookieDateBuilder.f;
        IntRange intRange = new IntRange(70, 99, 1);
        if (num == null || !intRange.h(num.intValue())) {
            IntRange intRange2 = new IntRange(0, 69, 1);
            if (num != null && intRange2.h(num.intValue())) {
                Integer num2 = cookieDateBuilder.f;
                num2.getClass();
                cookieDateBuilder.f = Integer.valueOf(num2.intValue() + 2000);
            }
        } else {
            Integer num3 = cookieDateBuilder.f;
            num3.getClass();
            cookieDateBuilder.f = Integer.valueOf(num3.intValue() + 1900);
        }
        a(cookieDateBuilder.d, str, "day-of-month");
        a(cookieDateBuilder.e, str, "month");
        a(cookieDateBuilder.f, str, "year");
        a(cookieDateBuilder.c, str, "time");
        a(cookieDateBuilder.b, str, "time");
        a(cookieDateBuilder.a, str, "time");
        IntRange intRange3 = new IntRange(1, 31, 1);
        Integer num4 = cookieDateBuilder.d;
        if (num4 == null || !intRange3.h(num4.intValue())) {
            throw new InvalidCookieDateException(str, "day-of-month not in [1,31]");
        }
        Integer num5 = cookieDateBuilder.f;
        num5.getClass();
        if (num5.intValue() < 1601) {
            throw new InvalidCookieDateException(str, "year >= 1601");
        }
        Integer num6 = cookieDateBuilder.c;
        num6.getClass();
        if (num6.intValue() > 23) {
            throw new InvalidCookieDateException(str, "hours > 23");
        }
        Integer num7 = cookieDateBuilder.b;
        num7.getClass();
        if (num7.intValue() > 59) {
            throw new InvalidCookieDateException(str, "minutes > 59");
        }
        Integer num8 = cookieDateBuilder.a;
        num8.getClass();
        if (num8.intValue() > 59) {
            throw new InvalidCookieDateException(str, "seconds > 59");
        }
        Integer num9 = cookieDateBuilder.a;
        num9.getClass();
        int iIntValue = num9.intValue();
        Integer num10 = cookieDateBuilder.b;
        num10.getClass();
        int iIntValue2 = num10.intValue();
        Integer num11 = cookieDateBuilder.c;
        num11.getClass();
        int iIntValue3 = num11.intValue();
        Integer num12 = cookieDateBuilder.d;
        num12.getClass();
        int iIntValue4 = num12.intValue();
        Month month2 = cookieDateBuilder.e;
        month2.getClass();
        Integer num13 = cookieDateBuilder.f;
        num13.getClass();
        return DateJvmKt.a(iIntValue, iIntValue2, iIntValue3, iIntValue4, month2, num13.intValue());
    }
}
