package defpackage;

import com.google.firebase.encoders.EncodingException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.tapjoy.TJKeyValueStorageKt;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class lb8 implements rb7 {
    public static final Charset f = Charset.forName(C.UTF8_NAME);
    public static final vk3 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final vk3 f3550h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final lj5 f3551i;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final qb7 d;
    public final mb8 e = new mb8(this);

    static {
        m10 m10VarJ = m10.j();
        m10VarJ.b = 1;
        g = new vk3(TJKeyValueStorageKt.KEY, v10.o(v10.m(gb8.class, m10VarJ.h())));
        m10 m10VarJ2 = m10.j();
        m10VarJ2.b = 2;
        f3550h = new vk3("value", v10.o(v10.m(gb8.class, m10VarJ2.h())));
        f3551i = new lj5(1);
    }

    public lb8(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2, qb7 qb7Var) {
        this.a = byteArrayOutputStream;
        this.b = map;
        this.c = map2;
        this.d = qb7Var;
    }

    public static int k(vk3 vk3Var) {
        gb8 gb8Var = (gb8) ((Annotation) vk3Var.b.get(gb8.class));
        if (gb8Var != null) {
            return gb8Var.tag();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    public final void a(vk3 vk3Var, double d, boolean z) throws IOException {
        if (z && d == 0.0d) {
            return;
        }
        l((k(vk3Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void b(vk3 vk3Var, int i2, boolean z) {
        if (z && i2 == 0) {
            return;
        }
        gb8 gb8Var = (gb8) ((Annotation) vk3Var.b.get(gb8.class));
        if (gb8Var == null) {
            throw new EncodingException("Field has no @Protobuf config");
        }
        int i3 = kb8.a[gb8Var.intEncoding().ordinal()];
        if (i3 == 1) {
            l(gb8Var.tag() << 3);
            l(i2);
        } else if (i3 == 2) {
            l(gb8Var.tag() << 3);
            l((i2 << 1) ^ (i2 >> 31));
        } else {
            if (i3 != 3) {
                return;
            }
            l((gb8Var.tag() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i2).array());
        }
    }

    @Override // defpackage.rb7
    public final rb7 c(vk3 vk3Var, boolean z) {
        b(vk3Var, z ? 1 : 0, true);
        return this;
    }

    @Override // defpackage.rb7
    public final rb7 d(vk3 vk3Var, int i2) {
        b(vk3Var, i2, true);
        return this;
    }

    @Override // defpackage.rb7
    public final rb7 e(vk3 vk3Var, double d) throws IOException {
        a(vk3Var, d, true);
        return this;
    }

    @Override // defpackage.rb7
    public final rb7 f(vk3 vk3Var, long j) throws IOException {
        h(vk3Var, j, true);
        return this;
    }

    @Override // defpackage.rb7
    public final rb7 g(vk3 vk3Var, Object obj) {
        i(vk3Var, obj, true);
        return this;
    }

    public final void h(vk3 vk3Var, long j, boolean z) throws IOException {
        if (z && j == 0) {
            return;
        }
        gb8 gb8Var = (gb8) ((Annotation) vk3Var.b.get(gb8.class));
        if (gb8Var == null) {
            throw new EncodingException("Field has no @Protobuf config");
        }
        int i2 = kb8.a[gb8Var.intEncoding().ordinal()];
        if (i2 == 1) {
            l(gb8Var.tag() << 3);
            m(j);
        } else if (i2 == 2) {
            l(gb8Var.tag() << 3);
            m((j >> 63) ^ (j << 1));
        } else {
            if (i2 != 3) {
                return;
            }
            l((gb8Var.tag() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void i(vk3 vk3Var, Object obj, boolean z) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return;
            }
            l((k(vk3Var) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f);
            l(bytes.length);
            this.a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                i(vk3Var, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                j(f3551i, vk3Var, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            a(vk3Var, ((Double) obj).doubleValue(), z);
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z && fFloatValue == 0.0f) {
                return;
            }
            l((k(vk3Var) << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            h(vk3Var, ((Number) obj).longValue(), z);
            return;
        }
        if (obj instanceof Boolean) {
            b(vk3Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z && bArr.length == 0) {
                return;
            }
            l((k(vk3Var) << 3) | 2);
            l(bArr.length);
            this.a.write(bArr);
            return;
        }
        qb7 qb7Var = (qb7) this.b.get(obj.getClass());
        if (qb7Var != null) {
            j(qb7Var, vk3Var, obj, z);
            return;
        }
        jza jzaVar = (jza) this.c.get(obj.getClass());
        if (jzaVar != null) {
            mb8 mb8Var = this.e;
            mb8Var.a = false;
            mb8Var.c = vk3Var;
            mb8Var.b = z;
            jzaVar.a(obj, mb8Var);
            return;
        }
        if (obj instanceof cb8) {
            b(vk3Var, ((cb8) obj).getNumber(), true);
        } else if (obj instanceof Enum) {
            b(vk3Var, ((Enum) obj).ordinal(), true);
        } else {
            j(this.d, vk3Var, obj, z);
        }
    }

    public final void j(qb7 qb7Var, vk3 vk3Var, Object obj, boolean z) throws IOException {
        mv0 mv0Var = new mv0(1);
        mv0Var.b = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = mv0Var;
            try {
                qb7Var.a(obj, this);
                this.a = outputStream;
                long j = mv0Var.b;
                mv0Var.close();
                if (z && j == 0) {
                    return;
                }
                l((k(vk3Var) << 3) | 2);
                m(j);
                qb7Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                mv0Var.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void l(int i2) throws IOException {
        while (true) {
            long j = i2 & (-128);
            OutputStream outputStream = this.a;
            if (j == 0) {
                outputStream.write(i2 & 127);
                return;
            } else {
                outputStream.write((i2 & 127) | 128);
                i2 >>>= 7;
            }
        }
    }

    public final void m(long j) throws IOException {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(((int) j) & 127);
                return;
            } else {
                outputStream.write((((int) j) & 127) | 128);
                j >>>= 7;
            }
        }
    }
}
