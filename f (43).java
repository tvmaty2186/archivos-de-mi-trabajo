package androidx.compose.animation.core;

import defpackage.a03;
import defpackage.ah6;
import defpackage.bp8;
import defpackage.bxb;
import defpackage.c05;
import defpackage.io;
import defpackage.j05;
import defpackage.j2b;
import defpackage.jo;
import defpackage.ko;
import defpackage.lu0;
import defpackage.m96;
import defpackage.mm9;
import defpackage.r34;
import defpackage.vc7;
import defpackage.w34;
import defpackage.yk7;
import defpackage.yz2;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f {
    public static final ah6 a = a(new Function1<Float, io>() { // from class: androidx.compose.animation.core.VectorConvertersKt$FloatToVector$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).floatValue());
        }

        @NotNull
        public final io invoke(float f2) {
            return new io(f2);
        }
    }, new Function1<io, Float>() { // from class: androidx.compose.animation.core.VectorConvertersKt$FloatToVector$2
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final Float invoke(@NotNull io ioVar) {
            ioVar.getClass();
            return Float.valueOf(ioVar.a);
        }
    });
    public static final ah6 b = a(new Function1<Integer, io>() { // from class: androidx.compose.animation.core.VectorConvertersKt$IntToVector$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        @NotNull
        public final io invoke(int i2) {
            return new io(i2);
        }
    }, new Function1<io, Integer>() { // from class: androidx.compose.animation.core.VectorConvertersKt$IntToVector$2
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final Integer invoke(@NotNull io ioVar) {
            ioVar.getClass();
            return Integer.valueOf((int) ioVar.a);
        }
    });
    public static final ah6 c = a(new Function1<yz2, io>() { // from class: androidx.compose.animation.core.VectorConvertersKt$DpToVector$1
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return m22invoke0680j_4(((yz2) obj).a);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke-0680j_4, reason: not valid java name */
        public final io m22invoke0680j_4(float f2) {
            return new io(f2);
        }
    }, new Function1<io, yz2>() { // from class: androidx.compose.animation.core.VectorConvertersKt$DpToVector$2
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return new yz2(m23invokeu2uoSUM((io) obj));
        }

        /* JADX INFO: renamed from: invoke-u2uoSUM, reason: not valid java name */
        public final float m23invokeu2uoSUM(@NotNull io ioVar) {
            ioVar.getClass();
            return ioVar.a;
        }
    });
    public static final ah6 d = a(new Function1<a03, jo>() { // from class: androidx.compose.animation.core.VectorConvertersKt$DpOffsetToVector$1
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return m20invokejoFl9I(((a03) obj).a);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke-jo-Fl9I, reason: not valid java name */
        public final jo m20invokejoFl9I(long j) {
            long j2 = a03.b;
            if (j == j2) {
                j2b.h("DpOffset is unspecified");
                return null;
            }
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
            if (j != j2) {
                return new jo(fIntBitsToFloat, Float.intBitsToFloat((int) (j & 4294967295L)));
            }
            j2b.h("DpOffset is unspecified");
            return null;
        }
    }, new Function1<jo, a03>() { // from class: androidx.compose.animation.core.VectorConvertersKt$DpOffsetToVector$2
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return new a03(m21invokegVRvYmI((jo) obj));
        }

        /* JADX INFO: renamed from: invoke-gVRvYmI, reason: not valid java name */
        public final long m21invokegVRvYmI(@NotNull jo joVar) {
            joVar.getClass();
            return yk7.a(joVar.a, joVar.b);
        }
    });
    public static final ah6 e = a(new Function1<mm9, jo>() { // from class: androidx.compose.animation.core.VectorConvertersKt$SizeToVector$1
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return m30invokeuvyYCjk(((mm9) obj).a);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke-uvyYCjk, reason: not valid java name */
        public final jo m30invokeuvyYCjk(long j) {
            return new jo(mm9.d(j), mm9.b(j));
        }
    }, new Function1<jo, mm9>() { // from class: androidx.compose.animation.core.VectorConvertersKt$SizeToVector$2
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return new mm9(m31invoke7Ah8Wj8((jo) obj));
        }

        /* JADX INFO: renamed from: invoke-7Ah8Wj8, reason: not valid java name */
        public final long m31invoke7Ah8Wj8(@NotNull jo joVar) {
            joVar.getClass();
            return bxb.b(joVar.a, joVar.b);
        }
    });
    public static final ah6 f = a(new Function1<vc7, jo>() { // from class: androidx.compose.animation.core.VectorConvertersKt$OffsetToVector$1
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return m28invokek4lQ0M(((vc7) obj).a);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final jo m28invokek4lQ0M(long j) {
            return new jo(vc7.b(j), vc7.c(j));
        }
    }, new Function1<jo, vc7>() { // from class: androidx.compose.animation.core.VectorConvertersKt$OffsetToVector$2
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return new vc7(m29invoketuRUvjQ((jo) obj));
        }

        /* JADX INFO: renamed from: invoke-tuRUvjQ, reason: not valid java name */
        public final long m29invoketuRUvjQ(@NotNull jo joVar) {
            joVar.getClass();
            return lu0.c(joVar.a, joVar.b);
        }
    });
    public static final ah6 g = a(new Function1<c05, jo>() { // from class: androidx.compose.animation.core.VectorConvertersKt$IntOffsetToVector$1
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return m24invokegyyYBs(((c05) obj).a);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke--gyyYBs, reason: not valid java name */
        public final jo m24invokegyyYBs(long j) {
            int i2 = c05.c;
            return new jo((int) (j >> 32), (int) (j & 4294967295L));
        }
    }, new Function1<jo, c05>() { // from class: androidx.compose.animation.core.VectorConvertersKt$IntOffsetToVector$2
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return new c05(m25invokeBjo55l4((jo) obj));
        }

        /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
        public final long m25invokeBjo55l4(@NotNull jo joVar) {
            joVar.getClass();
            return r34.d(m96.c(joVar.a), m96.c(joVar.b));
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ah6 f111h = a(new Function1<j05, jo>() { // from class: androidx.compose.animation.core.VectorConvertersKt$IntSizeToVector$1
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return m26invokeozmzZPI(((j05) obj).a);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke-ozmzZPI, reason: not valid java name */
        public final jo m26invokeozmzZPI(long j) {
            return new jo((int) (j >> 32), (int) (j & 4294967295L));
        }
    }, new Function1<jo, j05>() { // from class: androidx.compose.animation.core.VectorConvertersKt$IntSizeToVector$2
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return new j05(m27invokeYEO4UFw((jo) obj));
        }

        /* JADX INFO: renamed from: invoke-YEO4UFw, reason: not valid java name */
        public final long m27invokeYEO4UFw(@NotNull jo joVar) {
            joVar.getClass();
            return w34.a(m96.c(joVar.a), m96.c(joVar.b));
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ah6 f112i = a(new Function1<bp8, ko>() { // from class: androidx.compose.animation.core.VectorConvertersKt$RectToVector$1
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final ko invoke(@NotNull bp8 bp8Var) {
            bp8Var.getClass();
            return new ko(bp8Var.a, bp8Var.b, bp8Var.c, bp8Var.d);
        }
    }, new Function1<ko, bp8>() { // from class: androidx.compose.animation.core.VectorConvertersKt$RectToVector$2
        @Override // kotlin.jvm.functions.Function1
        @NotNull
        public final bp8 invoke(@NotNull ko koVar) {
            koVar.getClass();
            return new bp8(koVar.a, koVar.b, koVar.c, koVar.d);
        }
    });

    public static final ah6 a(Function1 function1, Function1 function2) {
        function1.getClass();
        function2.getClass();
        return new ah6(function1, function2);
    }
}
