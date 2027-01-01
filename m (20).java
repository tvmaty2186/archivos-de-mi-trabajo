package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import defpackage.b03;
import defpackage.bm6;
import defpackage.c05;
import defpackage.dz4;
import defpackage.j05;
import defpackage.j2b;
import defpackage.m96;
import defpackage.mk3;
import defpackage.r34;
import defpackage.sj0;
import defpackage.tj0;
import defpackage.uj0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class m {
    public static final f a;
    public static final f b;

    static {
        Direction direction = Direction.Horizontal;
        final float f = 1.0f;
        a = new f(direction, new Function1<dz4, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$createFillWidthModifier$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                if (obj == null) {
                    invoke((dz4) null);
                    return Unit.a;
                }
                j2b.c();
                return null;
            }

            public final void invoke(@NotNull dz4 dz4Var) {
                throw null;
            }
        });
        Direction direction2 = Direction.Vertical;
        new Function1<dz4, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$createFillHeightModifier$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                if (obj == null) {
                    invoke((dz4) null);
                    return Unit.a;
                }
                j2b.c();
                return null;
            }

            public final void invoke(@NotNull dz4 dz4Var) {
                throw null;
            }
        };
        direction2.getClass();
        Direction direction3 = Direction.Both;
        b = new f(direction3, new Function1<dz4, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$createFillSizeModifier$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                if (obj == null) {
                    invoke((dz4) null);
                    return Unit.a;
                }
                j2b.c();
                return null;
            }

            public final void invoke(@NotNull dz4 dz4Var) {
                throw null;
            }
        });
        final sj0 sj0Var = mk3.t;
        new Function2<j05, LayoutDirection, c05>() { // from class: androidx.compose.foundation.layout.SizeKt$createWrapContentWidthModifier$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return new c05(m42invoke5SAbXVA(((j05) obj).a, (LayoutDirection) obj2));
            }

            /* JADX INFO: renamed from: invoke-5SAbXVA, reason: not valid java name */
            public final long m42invoke5SAbXVA(long j, @NotNull LayoutDirection layoutDirection) {
                layoutDirection.getClass();
                return r34.d(((sj0) sj0Var).a((int) (j >> 32), layoutDirection), 0);
            }
        };
        final boolean z = false;
        new Function1<dz4, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$createWrapContentWidthModifier$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                if (obj == null) {
                    invoke((dz4) null);
                    return Unit.a;
                }
                j2b.c();
                return null;
            }

            public final void invoke(@NotNull dz4 dz4Var) {
                throw null;
            }
        };
        direction.getClass();
        final sj0 sj0Var2 = mk3.s;
        new Function2<j05, LayoutDirection, c05>() { // from class: androidx.compose.foundation.layout.SizeKt$createWrapContentWidthModifier$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return new c05(m42invoke5SAbXVA(((j05) obj).a, (LayoutDirection) obj2));
            }

            /* JADX INFO: renamed from: invoke-5SAbXVA, reason: not valid java name */
            public final long m42invoke5SAbXVA(long j, @NotNull LayoutDirection layoutDirection) {
                layoutDirection.getClass();
                return r34.d(((sj0) sj0Var2).a((int) (j >> 32), layoutDirection), 0);
            }
        };
        new Function1<dz4, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$createWrapContentWidthModifier$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                if (obj == null) {
                    invoke((dz4) null);
                    return Unit.a;
                }
                j2b.c();
                return null;
            }

            public final void invoke(@NotNull dz4 dz4Var) {
                throw null;
            }
        };
        direction.getClass();
        final tj0 tj0Var = mk3.r;
        new Function2<j05, LayoutDirection, c05>() { // from class: androidx.compose.foundation.layout.SizeKt$createWrapContentHeightModifier$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return new c05(m40invoke5SAbXVA(((j05) obj).a, (LayoutDirection) obj2));
            }

            /* JADX INFO: renamed from: invoke-5SAbXVA, reason: not valid java name */
            public final long m40invoke5SAbXVA(long j, @NotNull LayoutDirection layoutDirection) {
                layoutDirection.getClass();
                return r34.d(0, m96.c((1.0f + ((tj0) tj0Var).a) * (((int) (j & 4294967295L)) / 2.0f)));
            }
        };
        new Function1<dz4, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$createWrapContentHeightModifier$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                if (obj == null) {
                    invoke((dz4) null);
                    return Unit.a;
                }
                j2b.c();
                return null;
            }

            public final void invoke(@NotNull dz4 dz4Var) {
                throw null;
            }
        };
        final tj0 tj0Var2 = mk3.q;
        new Function2<j05, LayoutDirection, c05>() { // from class: androidx.compose.foundation.layout.SizeKt$createWrapContentHeightModifier$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return new c05(m40invoke5SAbXVA(((j05) obj).a, (LayoutDirection) obj2));
            }

            /* JADX INFO: renamed from: invoke-5SAbXVA, reason: not valid java name */
            public final long m40invoke5SAbXVA(long j, @NotNull LayoutDirection layoutDirection) {
                layoutDirection.getClass();
                return r34.d(0, m96.c((1.0f + ((tj0) tj0Var2).a) * (((int) (j & 4294967295L)) / 2.0f)));
            }
        };
        new Function1<dz4, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$createWrapContentHeightModifier$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                if (obj == null) {
                    invoke((dz4) null);
                    return Unit.a;
                }
                j2b.c();
                return null;
            }

            public final void invoke(@NotNull dz4 dz4Var) {
                throw null;
            }
        };
        final uj0 uj0Var = mk3.l;
        new Function2<j05, LayoutDirection, c05>() { // from class: androidx.compose.foundation.layout.SizeKt$createWrapContentSizeModifier$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return new c05(m41invoke5SAbXVA(((j05) obj).a, (LayoutDirection) obj2));
            }

            /* JADX INFO: renamed from: invoke-5SAbXVA, reason: not valid java name */
            public final long m41invoke5SAbXVA(long j, @NotNull LayoutDirection layoutDirection) {
                layoutDirection.getClass();
                return ((uj0) uj0Var).a(0L, j, layoutDirection);
            }
        };
        new Function1<dz4, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$createWrapContentSizeModifier$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                if (obj == null) {
                    invoke((dz4) null);
                    return Unit.a;
                }
                j2b.c();
                return null;
            }

            public final void invoke(@NotNull dz4 dz4Var) {
                throw null;
            }
        };
        direction3.getClass();
        final uj0 uj0Var2 = mk3.f3646h;
        new Function2<j05, LayoutDirection, c05>() { // from class: androidx.compose.foundation.layout.SizeKt$createWrapContentSizeModifier$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ Object invoke(Object obj, Object obj2) {
                return new c05(m41invoke5SAbXVA(((j05) obj).a, (LayoutDirection) obj2));
            }

            /* JADX INFO: renamed from: invoke-5SAbXVA, reason: not valid java name */
            public final long m41invoke5SAbXVA(long j, @NotNull LayoutDirection layoutDirection) {
                layoutDirection.getClass();
                return ((uj0) uj0Var2).a(0L, j, layoutDirection);
            }
        };
        new Function1<dz4, Unit>() { // from class: androidx.compose.foundation.layout.SizeKt$createWrapContentSizeModifier$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* synthetic */ Object invoke(Object obj) {
                if (obj == null) {
                    invoke((dz4) null);
                    return Unit.a;
                }
                j2b.c();
                return null;
            }

            public final void invoke(@NotNull dz4 dz4Var) {
                throw null;
            }
        };
        direction3.getClass();
    }

    public static bm6 a(bm6 bm6Var) {
        bm6Var.getClass();
        return bm6Var.w(b);
    }

    public static final bm6 b(bm6 bm6Var, float f) {
        bm6Var.getClass();
        return bm6Var.w(new n(0.0f, f, 0.0f, f, androidx.compose.ui.platform.i.a, 5));
    }

    public static final bm6 c(bm6 bm6Var, float f) {
        bm6Var.getClass();
        return bm6Var.w(new n(f, f, f, f, true, androidx.compose.ui.platform.i.a));
    }

    public static final bm6 d(bm6 bm6Var, long j) {
        bm6Var.getClass();
        float fB = b03.b(j);
        float fA = b03.a(j);
        return bm6Var.w(new n(fB, fA, fB, fA, true, androidx.compose.ui.platform.i.a));
    }

    public static final bm6 e() {
        return new n(4.0f, 0.0f, 4.0f, 0.0f, androidx.compose.ui.platform.i.a, 10);
    }

    public static bm6 f(bm6 bm6Var, float f) {
        bm6Var.getClass();
        return bm6Var.w(new n(Float.NaN, 0.0f, f, 0.0f, androidx.compose.ui.platform.i.a, 10));
    }
}
