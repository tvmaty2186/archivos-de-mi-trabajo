package defpackage;

import androidx.appcompat.widget.AppCompatEditText;
import androidx.fragment.app.a;
import androidx.fragment.app.w;
import com.alibaba.netspeed.network.Log;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.crazymaple.eventtracking.apm.EventEnvelope;
import com.explorestack.protobuf.GeneratedMessageV3;
import com.explorestack.protobuf.n;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.mbridge.msdk.foundation.tools.q0;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.b;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class y02 {
    public static /* synthetic */ boolean A(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, uc3 uc3Var, Object obj, fy5 fy5Var) {
        while (!atomicReferenceFieldUpdater.compareAndSet(uc3Var, obj, fy5Var)) {
            if (atomicReferenceFieldUpdater.get(uc3Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean B(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, uc3 uc3Var, Runnable runnable) {
        while (!atomicReferenceFieldUpdater.compareAndSet(uc3Var, null, runnable)) {
            if (atomicReferenceFieldUpdater.get(uc3Var) != null) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean C(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, kw2 kw2Var, Object obj) {
        while (!atomicReferenceFieldUpdater.compareAndSet(kw2Var, obj, null)) {
            if (atomicReferenceFieldUpdater.get(kw2Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean D(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, kw2 kw2Var, Throwable th) {
        ra2 ra2Var = xz8.c;
        while (!atomicReferenceFieldUpdater.compareAndSet(kw2Var, ra2Var, th)) {
            if (atomicReferenceFieldUpdater.get(kw2Var) != ra2Var) {
                return false;
            }
        }
        return true;
    }

    public static float a(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static int b(int i2, int i3, int i4, int i5, int i6) {
        return (((i2 + i3) * i4) + i5) * i6;
    }

    public static int c(int i2, int i3, long j) {
        return (Long.hashCode(j) + i2) * i3;
    }

    public static int d(int i2, int i3, String str) {
        return (str.hashCode() + i2) * i3;
    }

    public static int e(iq5 iq5Var, int i2, int i3) {
        return GeneratedMessageV3.computeStringSizeNoTag(iq5Var.getRaw(i2)) + i3;
    }

    public static int f(iq5 iq5Var, int i2, n nVar, int i3, int i4, int i5) throws IOException {
        GeneratedMessageV3.writeString(nVar, i3, iq5Var.getRaw(i2));
        return i4 + i5;
    }

    public static a g(w wVar, w wVar2) {
        wVar.getClass();
        return new a(wVar2);
    }

    public static Object h(Throwable th) {
        return Result.m806constructorimpl(new Result.Failure(th));
    }

    public static String i(long j, String str) {
        return str + j;
    }

    public static String j(AppCompatEditText appCompatEditText) {
        return StringsKt.x0(appCompatEditText.getEditableText().toString()).toString();
    }

    public static String k(EventEnvelope eventEnvelope, ByteString byteString) {
        eventEnvelope.getClass();
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        return byteString.toStringUtf8();
    }

    public static String l(File file, String str) {
        return str + file;
    }

    public static String m(Object obj, String str) {
        return str + obj;
    }

    public static /* synthetic */ String n(CharSequence[] charSequenceArr) {
        String str = File.pathSeparator;
        if (str == null) {
            j2b.o(RequestParameters.DELIMITER);
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (charSequenceArr.length > 0) {
            sb.append(charSequenceArr[0]);
            for (int i2 = 1; i2 < charSequenceArr.length; i2++) {
                sb.append((CharSequence) str);
                sb.append(charSequenceArr[i2]);
            }
        }
        return sb.toString();
    }

    public static Ref$ObjectRef o(Object obj) {
        b.b(obj);
        return new Ref$ObjectRef();
    }

    public static void p(int i2, String str, String str2, String str3, StringBuilder sb) {
        sb.append(i2);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static void q(sf3 sf3Var, long j, boolean z) {
        int i2 = sf3Var.i();
        sf3Var.Y();
        sf3Var.F(i2, j, z);
    }

    public static void r(String str, String str2, String str3) {
        q0.b(str3, str + str2);
    }

    public static void s(StringBuilder sb, Throwable th, String str) {
        sb.append(th.getMessage());
        Log.b(str, sb.toString());
    }

    public static /* synthetic */ void t(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, uc3 uc3Var, tc3 tc3Var) {
        while (!atomicReferenceFieldUpdater.compareAndSet(uc3Var, null, tc3Var) && atomicReferenceFieldUpdater.get(uc3Var) == null) {
        }
    }

    public static /* synthetic */ void u(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, uc3 uc3Var, Object obj, fy5 fy5Var) {
        while (!atomicReferenceFieldUpdater.compareAndSet(uc3Var, obj, fy5Var) && atomicReferenceFieldUpdater.get(uc3Var) == obj) {
        }
    }

    public static /* synthetic */ boolean v(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, kw2 kw2Var, zz0 zz0Var) {
        ra2 ra2Var = xz8.c;
        while (!atomicReferenceFieldUpdater.compareAndSet(kw2Var, ra2Var, zz0Var)) {
            if (atomicReferenceFieldUpdater.get(kw2Var) != ra2Var) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean w(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, kw2 kw2Var, Object obj) {
        ra2 ra2Var = xz8.c;
        while (!atomicReferenceFieldUpdater.compareAndSet(kw2Var, obj, ra2Var)) {
            if (atomicReferenceFieldUpdater.get(kw2Var) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean x(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, kw2 kw2Var, Throwable th) {
        while (!atomicReferenceFieldUpdater.compareAndSet(kw2Var, th, null)) {
            if (atomicReferenceFieldUpdater.get(kw2Var) != th) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean y(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, uc3 uc3Var) {
        ra2 ra2Var = l8c.d;
        while (!atomicReferenceFieldUpdater.compareAndSet(uc3Var, null, ra2Var)) {
            if (atomicReferenceFieldUpdater.get(uc3Var) != null) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean z(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, uc3 uc3Var, Object obj) {
        while (!atomicReferenceFieldUpdater.compareAndSet(uc3Var, obj, null)) {
            if (atomicReferenceFieldUpdater.get(uc3Var) != obj) {
                return false;
            }
        }
        return true;
    }
}
