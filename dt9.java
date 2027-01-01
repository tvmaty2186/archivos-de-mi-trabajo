package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class dt9 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;

    public /* synthetic */ dt9(int i2, int i3, int i4, int i5, int i6) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
        this.e = i6;
    }

    public static dt9 b(String str) {
        bxb.h(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        for (int i6 = 0; i6 < strArrSplit.length; i6++) {
            String strD0 = ofa.d0(strArrSplit[i6].trim());
            strD0.getClass();
            switch (strD0) {
                case "end":
                    i3 = i6;
                    break;
                case "text":
                    i5 = i6;
                    break;
                case "start":
                    i2 = i6;
                    break;
                case "style":
                    i4 = i6;
                    break;
            }
        }
        if (i2 == -1 || i3 == -1 || i5 == -1) {
            return null;
        }
        return new dt9(i2, i3, i4, i5, strArrSplit.length);
    }

    public static dt9 c(String str) {
        jna.d(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        for (int i6 = 0; i6 < strArrSplit.length; i6++) {
            String strD0 = ofa.d0(strArrSplit[i6].trim());
            strD0.getClass();
            switch (strD0) {
                case "end":
                    i3 = i6;
                    break;
                case "text":
                    i5 = i6;
                    break;
                case "start":
                    i2 = i6;
                    break;
                case "style":
                    i4 = i6;
                    break;
            }
        }
        if (i2 == -1 || i3 == -1 || i5 == -1) {
            return null;
        }
        return new dt9(i2, i3, i4, i5, strArrSplit.length);
    }

    public boolean a() {
        int i2;
        int i3;
        int i4;
        int i5 = this.a;
        int i6 = 2;
        if ((i5 & 7) != 0) {
            int i7 = this.d;
            int i8 = this.b;
            if (i7 > i8) {
                i4 = 1;
            } else {
                i4 = i7 == i8 ? 2 : 4;
            }
            if ((i4 & i5) == 0) {
                return false;
            }
        }
        if ((i5 & 112) != 0) {
            int i9 = this.d;
            int i10 = this.c;
            if (i9 > i10) {
                i3 = 1;
            } else {
                i3 = i9 == i10 ? 2 : 4;
            }
            if (((i3 << 4) & i5) == 0) {
                return false;
            }
        }
        if ((i5 & 1792) != 0) {
            int i11 = this.e;
            int i12 = this.b;
            if (i11 > i12) {
                i2 = 1;
            } else {
                i2 = i11 == i12 ? 2 : 4;
            }
            if (((i2 << 8) & i5) == 0) {
                return false;
            }
        }
        if ((i5 & 28672) != 0) {
            int i13 = this.e;
            int i14 = this.c;
            if (i13 > i14) {
                i6 = 1;
            } else if (i13 != i14) {
                i6 = 4;
            }
            if (((i6 << 12) & i5) == 0) {
                return false;
            }
        }
        return true;
    }
}
