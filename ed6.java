package defpackage;

import android.net.Uri;
import android.os.Bundle;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.f1;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ed6 implements ju0, q44, aja, nr4, or4, hi3 {
    public final /* synthetic */ int a;

    public /* synthetic */ ed6(int i2) {
        this.a = i2;
    }

    public static /* bridge */ /* synthetic */ Class c() {
        return BasicFileAttributes.class;
    }

    public static /* synthetic */ void e(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void f(Object obj, String str, int i2, Object obj2) {
        throw new IllegalStateException(str + i2 + obj + obj2);
    }

    public static /* synthetic */ void g(String str, Object obj, Object obj2) throws IOException {
        throw new IOException(str + obj + obj2);
    }

    public static /* synthetic */ void h(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException((str + obj + obj2 + obj3 + obj4).toString());
    }

    @Override // defpackage.q44
    public Object apply(Object obj) {
        switch (this.a) {
            case 4:
                return Long.valueOf(((gx1) obj).b);
            case 5:
                return Long.valueOf(((gx1) obj).c);
            case 6:
                return ImmutableList.copyOf((Collection) f1.c(((je6) obj).getTrackGroups().b, new gx8(28)));
            case 7:
            case 9:
            case 10:
            default:
                return (pga) obj;
            case 8:
                pj6 pj6Var = (pj6) obj;
                pj6Var.getClass();
                rl7 rl7Var = ab8.a;
                rl7Var.getClass();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    rl7Var.W(pj6Var, byteArrayOutputStream);
                    break;
                } catch (IOException unused) {
                }
                return byteArrayOutputStream.toByteArray();
            case 11:
                return (oga) obj;
        }
    }

    @Override // defpackage.ju0
    public ku0 b(Bundle bundle) {
        Bundle bundle2;
        Bundle bundle3;
        int i2 = 18;
        boolean z = true;
        switch (this.a) {
            case 0:
                fd6 fd6Var = new fd6();
                long j = bundle.getLong(Integer.toString(0, 36), 0L);
                jna.d(j >= 0);
                fd6Var.a = j;
                long j2 = bundle.getLong(Integer.toString(1, 36), Long.MIN_VALUE);
                if (j2 != Long.MIN_VALUE && j2 < 0) {
                    z = false;
                }
                jna.d(z);
                fd6Var.b = j2;
                fd6Var.c = bundle.getBoolean(Integer.toString(2, 36), false);
                fd6Var.d = bundle.getBoolean(Integer.toString(3, 36), false);
                fd6Var.e = bundle.getBoolean(Integer.toString(4, 36), false);
                return new jd6(fd6Var);
            case 1:
                return new md6(bundle.getLong(Integer.toString(0, 36), C.TIME_UNSET), bundle.getLong(Integer.toString(1, 36), C.TIME_UNSET), bundle.getLong(Integer.toString(2, 36), C.TIME_UNSET), bundle.getFloat(Integer.toString(3, 36), -3.4028235E38f), bundle.getFloat(Integer.toString(4, 36), -3.4028235E38f));
            case 2:
                i93 i93Var = new i93(i2);
                i93Var.b = (Uri) bundle.getParcelable(Integer.toString(0, 36));
                i93Var.c = bundle.getString(Integer.toString(1, 36));
                i93Var.d = bundle.getBundle(Integer.toString(2, 36));
                return new qd6(i93Var);
            default:
                l57 l57Var = ju1.c;
                ae6 ae6Var = new ae6();
                ae6Var.a = bundle.getCharSequence(Integer.toString(0, 36));
                ae6Var.b = bundle.getCharSequence(Integer.toString(1, 36));
                ae6Var.c = bundle.getCharSequence(Integer.toString(2, 36));
                ae6Var.d = bundle.getCharSequence(Integer.toString(3, 36));
                ae6Var.e = bundle.getCharSequence(Integer.toString(4, 36));
                ae6Var.f = bundle.getCharSequence(Integer.toString(5, 36));
                ae6Var.g = bundle.getCharSequence(Integer.toString(6, 36));
                byte[] byteArray = bundle.getByteArray(Integer.toString(10, 36));
                Integer numValueOf = bundle.containsKey(Integer.toString(29, 36)) ? Integer.valueOf(bundle.getInt(Integer.toString(29, 36))) : null;
                ae6Var.j = byteArray != null ? (byte[]) byteArray.clone() : null;
                ae6Var.k = numValueOf;
                ae6Var.l = (Uri) bundle.getParcelable(Integer.toString(11, 36));
                ae6Var.w = bundle.getCharSequence(Integer.toString(22, 36));
                ae6Var.x = bundle.getCharSequence(Integer.toString(23, 36));
                ae6Var.y = bundle.getCharSequence(Integer.toString(24, 36));
                ae6Var.B = bundle.getCharSequence(Integer.toString(27, 36));
                ae6Var.C = bundle.getCharSequence(Integer.toString(28, 36));
                ae6Var.D = bundle.getCharSequence(Integer.toString(30, 36));
                ae6Var.E = bundle.getBundle(Integer.toString(1000, 36));
                if (bundle.containsKey(Integer.toString(8, 36)) && (bundle3 = bundle.getBundle(Integer.toString(8, 36))) != null) {
                    ae6Var.f56h = (ju1) l57Var.b(bundle3);
                }
                if (bundle.containsKey(Integer.toString(9, 36)) && (bundle2 = bundle.getBundle(Integer.toString(9, 36))) != null) {
                    ae6Var.f57i = (ju1) l57Var.b(bundle2);
                }
                if (bundle.containsKey(Integer.toString(12, 36))) {
                    ae6Var.m = Integer.valueOf(bundle.getInt(Integer.toString(12, 36)));
                }
                if (bundle.containsKey(Integer.toString(13, 36))) {
                    ae6Var.n = Integer.valueOf(bundle.getInt(Integer.toString(13, 36)));
                }
                if (bundle.containsKey(Integer.toString(14, 36))) {
                    ae6Var.o = Integer.valueOf(bundle.getInt(Integer.toString(14, 36)));
                }
                if (bundle.containsKey(Integer.toString(15, 36))) {
                    ae6Var.p = Boolean.valueOf(bundle.getBoolean(Integer.toString(15, 36)));
                }
                if (bundle.containsKey(Integer.toString(16, 36))) {
                    ae6Var.q = Integer.valueOf(bundle.getInt(Integer.toString(16, 36)));
                }
                if (bundle.containsKey(Integer.toString(17, 36))) {
                    ae6Var.r = Integer.valueOf(bundle.getInt(Integer.toString(17, 36)));
                }
                if (bundle.containsKey(Integer.toString(18, 36))) {
                    ae6Var.s = Integer.valueOf(bundle.getInt(Integer.toString(18, 36)));
                }
                if (bundle.containsKey(Integer.toString(19, 36))) {
                    ae6Var.t = Integer.valueOf(bundle.getInt(Integer.toString(19, 36)));
                }
                if (bundle.containsKey(Integer.toString(20, 36))) {
                    ae6Var.u = Integer.valueOf(bundle.getInt(Integer.toString(20, 36)));
                }
                if (bundle.containsKey(Integer.toString(21, 36))) {
                    ae6Var.v = Integer.valueOf(bundle.getInt(Integer.toString(21, 36)));
                }
                if (bundle.containsKey(Integer.toString(25, 36))) {
                    ae6Var.z = Integer.valueOf(bundle.getInt(Integer.toString(25, 36)));
                }
                if (bundle.containsKey(Integer.toString(26, 36))) {
                    ae6Var.A = Integer.valueOf(bundle.getInt(Integer.toString(26, 36)));
                }
                return new be6(ae6Var);
        }
    }

    @Override // defpackage.hi3
    public bi3[] createExtractors() {
        return new bi3[]{new mo6(x1a.n9, 16)};
    }

    @Override // defpackage.nr4, defpackage.or4
    public boolean evaluate(int i2, int i3, int i4, int i5, int i6) {
        switch (this.a) {
            case 9:
                return (i3 == 67 && i4 == 79 && i5 == 77 && (i6 == 77 || i2 == 2)) || (i3 == 77 && i4 == 76 && i5 == 76 && (i6 == 84 || i2 == 2));
            default:
                return (i3 == 67 && i4 == 79 && i5 == 77 && (i6 == 77 || i2 == 2)) || (i3 == 77 && i4 == 76 && i5 == 76 && (i6 == 84 || i2 == 2));
        }
    }
}
