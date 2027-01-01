package defpackage;

import android.graphics.Bitmap;
import android.os.Build;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class qm9 {
    public static final Bitmap.Config[] d;
    public static final Bitmap.Config[] e;
    public static final Bitmap.Config[] f;
    public static final Bitmap.Config[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Bitmap.Config[] f3978h;
    public final z26 a = new z26(1);
    public final j72 b = new j72(19);
    public final HashMap c = new HashMap();

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        d = configArr;
        e = configArr;
        f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f3978h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public static String c(int i2, Bitmap.Config config) {
        return "[" + i2 + "](" + config + ")";
    }

    public final void a(Integer num, Bitmap bitmap) {
        NavigableMap navigableMapD = d(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapD.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapD.remove(num);
                return;
            } else {
                navigableMapD.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        StringBuilder sb = new StringBuilder("Tried to decrement empty size, size: ");
        sb.append(num);
        String strC = c(hya.A(bitmap), bitmap.getConfig());
        sb.append(", removed: ");
        sb.append(strC);
        sb.append(", this: ");
        sb.append(this);
        throw new NullPointerException(sb.toString());
    }

    public final Bitmap b(int i2, int i3, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int iB = hya.B(config) * i2 * i3;
        z26 z26Var = this.a;
        a38 a38VarJ = (a38) ((ArrayDeque) z26Var.b).poll();
        if (a38VarJ == null) {
            a38VarJ = z26Var.J();
        }
        pm9 pm9Var = (pm9) a38VarJ;
        pm9Var.b = iB;
        pm9Var.c = config;
        if (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(config)) {
            int i4 = om9.a[config.ordinal()];
            if (i4 == 1) {
                configArr = d;
            } else if (i4 == 2) {
                configArr = f;
            } else if (i4 != 3) {
                configArr = i4 != 4 ? new Bitmap.Config[]{config} : f3978h;
            } else {
                configArr = g;
            }
        } else {
            configArr = e;
        }
        for (Bitmap.Config config2 : configArr) {
            Integer num = (Integer) d(config2).ceilingKey(Integer.valueOf(iB));
            if (num != null && num.intValue() <= iB * 8) {
                if (num.intValue() == iB && (config2 != null ? config2.equals(config) : config == null)) {
                    break;
                    break;
                }
                z26Var.v(pm9Var);
                int iIntValue = num.intValue();
                a38 a38VarJ2 = (a38) ((ArrayDeque) z26Var.b).poll();
                if (a38VarJ2 == null) {
                    a38VarJ2 = z26Var.J();
                }
                pm9Var = (pm9) a38VarJ2;
                pm9Var.b = iIntValue;
                pm9Var.c = config2;
                break;
            }
        }
        Bitmap bitmap = (Bitmap) this.b.n(pm9Var);
        if (bitmap != null) {
            a(Integer.valueOf(pm9Var.b), bitmap);
            bitmap.reconfigure(i2, i3, config);
        }
        return bitmap;
    }

    public final NavigableMap d(Bitmap.Config config) {
        HashMap map = this.c;
        NavigableMap navigableMap = (NavigableMap) map.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(config, treeMap);
        return treeMap;
    }

    public final void e(Bitmap bitmap) {
        int iA = hya.A(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        z26 z26Var = this.a;
        a38 a38VarJ = (a38) ((ArrayDeque) z26Var.b).poll();
        if (a38VarJ == null) {
            a38VarJ = z26Var.J();
        }
        pm9 pm9Var = (pm9) a38VarJ;
        pm9Var.b = iA;
        pm9Var.c = config;
        this.b.w(pm9Var, bitmap);
        NavigableMap navigableMapD = d(bitmap.getConfig());
        Integer num = (Integer) navigableMapD.get(Integer.valueOf(pm9Var.b));
        navigableMapD.put(Integer.valueOf(pm9Var.b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public final String toString() {
        StringBuilder sbN = js1.n("SizeConfigStrategy{groupedMap=");
        sbN.append(this.b);
        sbN.append(", sortedSizes=(");
        HashMap map = this.c;
        for (Map.Entry entry : map.entrySet()) {
            sbN.append(entry.getKey());
            sbN.append('[');
            sbN.append(entry.getValue());
            sbN.append("], ");
        }
        if (!map.isEmpty()) {
            sbN.replace(sbN.length() - 2, sbN.length(), "");
        }
        sbN.append(")}");
        return sbN.toString();
    }
}
