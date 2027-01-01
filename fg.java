package defpackage;

import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class fg extends eza {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f2768h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final wv6 f2769i;
    public final int[] j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg(ReadableMap readableMap, wv6 wv6Var, int i2) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        super(null);
        this.f2768h = i2;
        int i3 = 0;
        readableMap.getClass();
        switch (i2) {
            case 1:
                super(null);
                this.f2769i = wv6Var;
                ReadableArray array = readableMap.getArray("input");
                if (array == null) {
                    iArr = new int[0];
                } else {
                    int size = array.size();
                    int[] iArr5 = new int[size];
                    while (i3 < size) {
                        iArr5[i3] = array.getInt(i3);
                        i3++;
                    }
                    iArr = iArr5;
                }
                this.j = iArr;
                break;
            case 2:
                super(null);
                this.f2769i = wv6Var;
                ReadableArray array2 = readableMap.getArray("input");
                if (array2 == null) {
                    iArr2 = new int[0];
                } else {
                    int size2 = array2.size();
                    int[] iArr6 = new int[size2];
                    while (i3 < size2) {
                        iArr6[i3] = array2.getInt(i3);
                        i3++;
                    }
                    iArr2 = iArr6;
                }
                this.j = iArr2;
                break;
            case 3:
                super(null);
                this.f2769i = wv6Var;
                ReadableArray array3 = readableMap.getArray("input");
                if (array3 == null) {
                    iArr3 = new int[0];
                } else {
                    int size3 = array3.size();
                    int[] iArr7 = new int[size3];
                    while (i3 < size3) {
                        iArr7[i3] = array3.getInt(i3);
                        i3++;
                    }
                    iArr3 = iArr7;
                }
                this.j = iArr3;
                break;
            default:
                this.f2769i = wv6Var;
                ReadableArray array4 = readableMap.getArray("input");
                if (array4 == null) {
                    iArr4 = new int[0];
                } else {
                    int size4 = array4.size();
                    int[] iArr8 = new int[size4];
                    while (i3 < size4) {
                        iArr8[i3] = array4.getInt(i3);
                        i3++;
                    }
                    iArr4 = iArr8;
                }
                this.j = iArr4;
                break;
        }
    }

    @Override // defpackage.eza, defpackage.hn
    public final String c() {
        int i2 = this.f2768h;
        int[] iArr = this.j;
        switch (i2) {
            case 0:
                int i3 = this.d;
                iArr.getClass();
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) "");
                int i4 = 0;
                for (int i5 : iArr) {
                    i4++;
                    if (i4 > 1) {
                        sb.append((CharSequence) ", ");
                    }
                    sb.append((CharSequence) String.valueOf(i5));
                }
                sb.append((CharSequence) "");
                String string = sb.toString();
                String strC = super.c();
                StringBuilder sbN = dv9.n(i3, "AdditionAnimatedNode[", "]: input nodes: ", string, " - super: ");
                sbN.append(strC);
                return sbN.toString();
            case 1:
                return "DivisionAnimatedNode[" + this.d + "]: input nodes: " + iArr + " - super: " + super.c();
            case 2:
                return "MultiplicationAnimatedNode[" + this.d + "]: input nodes: " + iArr + " - super: " + super.c();
            default:
                return "SubtractionAnimatedNode[" + this.d + "]: input nodes: " + iArr + " - super: " + super.c();
        }
    }

    @Override // defpackage.hn
    public final void d() {
        int i2 = this.f2768h;
        wv6 wv6Var = this.f2769i;
        int[] iArr = this.j;
        int i3 = 0;
        switch (i2) {
            case 0:
                this.e = 0.0d;
                int length = iArr.length;
                double dF = 0.0d;
                while (true) {
                    if (i3 >= length) {
                        this.e = 0.0d + dF;
                        return;
                    }
                    hn hnVarI = wv6Var.i(iArr[i3]);
                    if (!(hnVarI instanceof eza)) {
                        throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.Add node");
                    }
                    dF += ((eza) hnVarI).f();
                    i3++;
                }
                break;
            case 1:
                int length2 = iArr.length;
                int i4 = 0;
                while (true) {
                    if (i3 >= length2) {
                        return;
                    }
                    int i5 = i4 + 1;
                    hn hnVarI2 = wv6Var.i(iArr[i3]);
                    if (hnVarI2 == null || !(hnVarI2 instanceof eza)) {
                        break;
                    }
                    double d = ((eza) hnVarI2).e;
                    if (i4 == 0) {
                        this.e = d;
                    } else {
                        if (d == 0.0d) {
                            throw new JSApplicationCausedNativeException(dv9.h("Detected a division by zero in Animated.divide node with Animated ID ", this.d));
                        }
                        this.e /= d;
                    }
                    i3++;
                    i4 = i5;
                }
                throw new JSApplicationCausedNativeException(dv9.h("Illegal node ID set as an input for Animated.divide node with Animated ID ", this.d));
            case 2:
                this.e = 1.0d;
                int length3 = iArr.length;
                while (true) {
                    if (i3 >= length3) {
                        return;
                    }
                    hn hnVarI3 = wv6Var.i(iArr[i3]);
                    if (hnVarI3 == null || !(hnVarI3 instanceof eza)) {
                        throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.multiply node");
                    }
                    this.e *= ((eza) hnVarI3).f();
                    i3++;
                }
                break;
            default:
                int length4 = iArr.length;
                while (true) {
                    if (i3 >= length4) {
                        return;
                    }
                    hn hnVarI4 = wv6Var.i(iArr[i3]);
                    if (hnVarI4 == null || !(hnVarI4 instanceof eza)) {
                        throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.subtract node");
                    }
                    double dF2 = ((eza) hnVarI4).f();
                    if (i3 == 0) {
                        this.e = dF2;
                    } else {
                        this.e -= dF2;
                    }
                    i3++;
                }
                break;
        }
    }
}
