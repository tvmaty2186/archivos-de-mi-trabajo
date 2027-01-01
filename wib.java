package defpackage;

import com.google.common.primitives.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class wib implements tj6 {
    public final String a;
    public final String b;

    public wib(String str, String str2) {
        this.a = ofa.e0(str);
        this.b = str2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.tj6
    public final void a(zd6 zd6Var) {
        String str = this.a;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1935137620:
                if (str.equals("TOTALTRACKS")) {
                    b = 0;
                }
                break;
            case -215998278:
                if (str.equals("TOTALDISCS")) {
                    b = 1;
                }
                break;
            case -113312716:
                if (str.equals("TRACKNUMBER")) {
                    b = 2;
                }
                break;
            case 62359119:
                if (str.equals("ALBUM")) {
                    b = 3;
                }
                break;
            case 67703139:
                if (str.equals("GENRE")) {
                    b = 4;
                }
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    b = 5;
                }
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    b = 6;
                }
                break;
            case 993300766:
                if (str.equals("DISCNUMBER")) {
                    b = 7;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    b = 8;
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    b = 9;
                }
                break;
        }
        String str2 = this.b;
        switch (b) {
            case 0:
                Integer numG = a.g(str2);
                if (numG != null) {
                    zd6Var.f4721i = numG;
                }
                break;
            case 1:
                Integer numG2 = a.g(str2);
                if (numG2 != null) {
                    zd6Var.v = numG2;
                }
                break;
            case 2:
                Integer numG3 = a.g(str2);
                if (numG3 != null) {
                    zd6Var.f4720h = numG3;
                }
                break;
            case 3:
                zd6Var.c = str2;
                break;
            case 4:
                zd6Var.w = str2;
                break;
            case 5:
                zd6Var.a = str2;
                break;
            case 6:
                zd6Var.e = str2;
                break;
            case 7:
                Integer numG4 = a.g(str2);
                if (numG4 != null) {
                    zd6Var.u = numG4;
                }
                break;
            case 8:
                zd6Var.d = str2;
                break;
            case 9:
                zd6Var.b = str2;
                break;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && wib.class == obj.getClass()) {
            wib wibVar = (wib) obj;
            if (this.a.equals(wibVar.a) && this.b.equals(wibVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + y02.d(527, 31, this.a);
    }

    public final String toString() {
        return "VC: " + this.a + "=" + this.b;
    }
}
