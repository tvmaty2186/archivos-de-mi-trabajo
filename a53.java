package defpackage;

import com.newleaf.app.android.victor.player.realPlayer.f;
import java.io.IOException;
import java.io.PrintStream;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class a53 implements u1a {
    public static final a53 c = new a53(0);
    public static final String[] d = {"standard", "accelerate", "decelerate", "linear"};
    public final /* synthetic */ int a;
    public String b;

    public a53(String str, int i2) {
        this.a = i2;
        switch (i2) {
            case 3:
                this.b = str;
                break;
            default:
                str.getClass();
                this.b = str;
                break;
        }
    }

    public static a53 f(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new z43(str);
        }
        if (str.startsWith("spline")) {
            ow9 ow9Var = new ow9(0);
            ow9Var.b = str;
            double[] dArr = new double[str.length() / 2];
            int iIndexOf = str.indexOf(40) + 1;
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            int i2 = 0;
            while (iIndexOf2 != -1) {
                dArr[i2] = Double.parseDouble(str.substring(iIndexOf, iIndexOf2).trim());
                iIndexOf = iIndexOf2 + 1;
                iIndexOf2 = str.indexOf(44, iIndexOf);
                i2++;
            }
            dArr[i2] = Double.parseDouble(str.substring(iIndexOf, str.indexOf(41, iIndexOf)).trim());
            double[] dArrCopyOf = Arrays.copyOf(dArr, i2 + 1);
            int length = (dArrCopyOf.length * 3) - 2;
            int length2 = dArrCopyOf.length - 1;
            double d2 = 1.0d / ((double) length2);
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, 1);
            double[] dArr3 = new double[length];
            for (int i3 = 0; i3 < dArrCopyOf.length; i3++) {
                double d3 = dArrCopyOf[i3];
                int i4 = i3 + length2;
                dArr2[i4][0] = d3;
                double d4 = ((double) i3) * d2;
                dArr3[i4] = d4;
                if (i3 > 0) {
                    int i5 = (length2 * 2) + i3;
                    dArr2[i5][0] = d3 + 1.0d;
                    dArr3[i5] = d4 + 1.0d;
                    int i6 = i3 - 1;
                    dArr2[i6][0] = (d3 - 1.0d) - d2;
                    dArr3[i6] = (d4 - 1.0d) - d2;
                }
            }
            zm6 zm6Var = new zm6(dArr3, dArr2);
            PrintStream printStream = System.out;
            zm6Var.r(0.0d);
            printStream.getClass();
            PrintStream printStream2 = System.out;
            zm6Var.r(1.0d);
            printStream2.getClass();
            ow9Var.e = zm6Var;
            return ow9Var;
        }
        if (str.startsWith("Schlick")) {
            t69 t69Var = new t69(0);
            t69Var.b = str;
            int iIndexOf3 = str.indexOf(40);
            int iIndexOf4 = str.indexOf(44, iIndexOf3);
            t69Var.e = Double.parseDouble(str.substring(iIndexOf3 + 1, iIndexOf4).trim());
            int i7 = iIndexOf4 + 1;
            t69Var.f = Double.parseDouble(str.substring(i7, str.indexOf(44, i7)).trim());
            return t69Var;
        }
        switch (str) {
            case "accelerate":
                return new z43("cubic(0.4, 0.05, 0.8, 0.7)");
            case "decelerate":
                return new z43("cubic(0.0, 0.0, 0.2, 0.95)");
            case "anticipate":
                return new z43("cubic(0.36, 0, 0.66, -0.56)");
            case "linear":
                return new z43("cubic(1, 1, 0, 0)");
            case "overshoot":
                return new z43("cubic(0.34, 1.56, 0.64, 1)");
            case "standard":
                return new z43("cubic(0.4, 0.0, 0.2, 1)");
            default:
                PrintStream printStream3 = System.err;
                Arrays.toString(d);
                printStream3.getClass();
                return c;
        }
    }

    @Override // defpackage.u1a
    public void a(String str, String str2) {
        str2.getClass();
        f fVar = f.a;
        f.a(this.b);
    }

    @Override // defpackage.u1a
    public void b(String str, String str2) {
        str.getClass();
        f fVar = f.a;
        yz0.q("字体下载失败: ", str, ", 错误: ", str2, "SubtitleManager");
    }

    public void c(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                sb.append(h(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.b);
                    sb.append(h(it.next()));
                }
            }
        } catch (IOException e) {
            zg0.o(e);
        }
    }

    public double e(double d2) {
        return 1.0d;
    }

    public String g(Iterable iterable) {
        Iterator it = iterable.iterator();
        StringBuilder sb = new StringBuilder();
        c(sb, it);
        return sb.toString();
    }

    public CharSequence h(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return this.b;
            default:
                return super.toString();
        }
    }

    public a53(int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                break;
            default:
                this.b = "identity";
                break;
        }
    }

    public a53(a53 a53Var) {
        this.a = 2;
        this.b = a53Var.b;
    }

    public double d(double d2) {
        return d2;
    }
}
