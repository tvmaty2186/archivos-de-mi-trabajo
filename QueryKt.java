package io.ktor.http;

import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class QueryKt {
    public static final void a(ParametersBuilderImpl parametersBuilderImpl, String str, int i2, int i3, int i4) {
        if (i3 == -1) {
            int iD = d(i2, i4, str);
            int iC = c(iD, i4, str);
            if (iC > iD) {
                parametersBuilderImpl.c(EmptyList.INSTANCE, str.substring(iD, iC));
                return;
            }
            return;
        }
        int iD2 = d(i2, i3, str);
        int iC2 = c(iD2, i3, str);
        if (iC2 > iD2) {
            String strSubstring = str.substring(iD2, iC2);
            int iD3 = d(i3 + 1, i4, str);
            parametersBuilderImpl.d(strSubstring, str.substring(iD3, c(iD3, i4, str)));
        }
    }

    public static Parameters b(String str) {
        int i2;
        str.getClass();
        if (str.length() - 1 < 0) {
            Parameters.b.getClass();
            return Parameters.Companion.b;
        }
        Parameters.Companion companion = Parameters.b;
        ParametersBuilderImpl parametersBuilderImplA = ParametersKt.a();
        int length = str.length() - 1;
        int i3 = 0;
        int i4 = -1;
        if (length >= 0) {
            int i5 = 0;
            i2 = 0;
            int i6 = -1;
            while (true) {
                if (i3 != 1000) {
                    char cCharAt = str.charAt(i5);
                    if (cCharAt == '&') {
                        a(parametersBuilderImplA, str, i2, i6, i5);
                        i2 = i5 + 1;
                        i3++;
                        i6 = -1;
                    } else if (cCharAt == '=' && i6 == -1) {
                        i6 = i5;
                    }
                    if (i5 == length) {
                        i4 = i6;
                        break;
                    }
                    i5++;
                }
                return parametersBuilderImplA.k();
            }
        }
        i2 = 0;
        if (i3 != 1000) {
            a(parametersBuilderImplA, str, i2, i4, str.length());
        }
        return parametersBuilderImplA.k();
    }

    public static final int c(int i2, int i3, String str) {
        while (i3 > i2 && CharsKt.b(str.charAt(i3 - 1))) {
            i3--;
        }
        return i3;
    }

    public static final int d(int i2, int i3, String str) {
        while (i2 < i3 && CharsKt.b(str.charAt(i2))) {
            i2++;
        }
        return i2;
    }
}
