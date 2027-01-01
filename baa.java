package defpackage;

import com.google.common.collect.ImmutableList;
import com.google.common.primitives.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class baa extends rr4 {
    public final String b;
    public final ImmutableList c;

    /* JADX WARN: Multi-variable type inference failed */
    public baa(String str, String str2, ImmutableList immutableList) {
        super(str);
        bxb.h(!immutableList.isEmpty());
        this.b = str2;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) immutableList);
        this.c = immutableListCopyOf;
    }

    public static ArrayList b(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.tj6
    public final void a(zd6 zd6Var) {
        byte b;
        switch (this.a) {
            case "TAL":
                b = 0;
                break;
            case "TCM":
                b = 1;
                break;
            case "TDA":
                b = 2;
                break;
            case "TP1":
                b = 3;
                break;
            case "TP2":
                b = 4;
                break;
            case "TP3":
                b = 5;
                break;
            case "TRK":
                b = 6;
                break;
            case "TT2":
                b = 7;
                break;
            case "TXT":
                b = 8;
                break;
            case "TYE":
                b = 9;
                break;
            case "TALB":
                b = 10;
                break;
            case "TCOM":
                b = 11;
                break;
            case "TCON":
                b = 12;
                break;
            case "TDAT":
                b = 13;
                break;
            case "TDRC":
                b = 14;
                break;
            case "TDRL":
                b = 15;
                break;
            case "TEXT":
                b = 16;
                break;
            case "TIT2":
                b = 17;
                break;
            case "TPE1":
                b = 18;
                break;
            case "TPE2":
                b = 19;
                break;
            case "TPE3":
                b = 20;
                break;
            case "TRCK":
                b = 21;
                break;
            case "TYER":
                b = 22;
                break;
            default:
                b = -1;
                break;
        }
        ImmutableList immutableList = this.c;
        try {
            switch (b) {
                case 0:
                case 10:
                    zd6Var.c = (CharSequence) immutableList.get(0);
                    break;
                case 1:
                case 11:
                    zd6Var.s = (CharSequence) immutableList.get(0);
                    break;
                case 2:
                case 13:
                    String str = (String) immutableList.get(0);
                    int i2 = Integer.parseInt(str.substring(2, 4));
                    int i3 = Integer.parseInt(str.substring(0, 2));
                    zd6Var.m = Integer.valueOf(i2);
                    zd6Var.n = Integer.valueOf(i3);
                    break;
                case 3:
                case 18:
                    zd6Var.b = (CharSequence) immutableList.get(0);
                    break;
                case 4:
                case 19:
                    zd6Var.d = (CharSequence) immutableList.get(0);
                    break;
                case 5:
                case 20:
                    zd6Var.t = (CharSequence) immutableList.get(0);
                    break;
                case 6:
                case 21:
                    String str2 = (String) immutableList.get(0);
                    int i4 = jya.a;
                    String[] strArrSplit = str2.split("/", -1);
                    int i5 = Integer.parseInt(strArrSplit[0]);
                    Integer numValueOf = strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null;
                    zd6Var.f4720h = Integer.valueOf(i5);
                    zd6Var.f4721i = numValueOf;
                    break;
                case 7:
                case 17:
                    zd6Var.a = (CharSequence) immutableList.get(0);
                    break;
                case 8:
                case 16:
                    zd6Var.r = (CharSequence) immutableList.get(0);
                    break;
                case 9:
                case 22:
                    zd6Var.l = Integer.valueOf(Integer.parseInt((String) immutableList.get(0)));
                    break;
                case 12:
                    Integer numG = a.g((String) immutableList.get(0));
                    if (numG != null) {
                        String strA = sr4.a(numG.intValue());
                        if (strA != null) {
                            zd6Var.w = strA;
                        }
                    } else {
                        zd6Var.w = (CharSequence) immutableList.get(0);
                    }
                    break;
                case 14:
                    ArrayList arrayListB = b((String) immutableList.get(0));
                    int size = arrayListB.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                zd6Var.n = (Integer) arrayListB.get(2);
                            }
                        }
                        zd6Var.m = (Integer) arrayListB.get(1);
                    }
                    zd6Var.l = (Integer) arrayListB.get(0);
                    break;
                case 15:
                    ArrayList arrayListB2 = b((String) immutableList.get(0));
                    int size2 = arrayListB2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                zd6Var.q = (Integer) arrayListB2.get(2);
                            }
                        }
                        zd6Var.p = (Integer) arrayListB2.get(1);
                    }
                    zd6Var.o = (Integer) arrayListB2.get(0);
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || baa.class != obj.getClass()) {
            return false;
        }
        baa baaVar = (baa) obj;
        return this.a.equals(baaVar.a) && Objects.equals(this.b, baaVar.b) && this.c.equals(baaVar.c);
    }

    public final int hashCode() {
        int iD = y02.d(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((iD + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // defpackage.rr4
    public final String toString() {
        return this.a + ": description=" + this.b + ": values=" + this.c;
    }
}
