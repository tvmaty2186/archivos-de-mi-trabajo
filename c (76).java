package androidx.compose.animation;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import defpackage.ah6;
import defpackage.bp8;
import defpackage.c05;
import defpackage.ck6;
import defpackage.d12;
import defpackage.j05;
import defpackage.jo;
import defpackage.pib;
import defpackage.r34;
import defpackage.sia;
import defpackage.w34;
import defpackage.zs9;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public static final ah6 a = androidx.compose.animation.core.f.a(new Function1<sia, jo>() { // from class: androidx.compose.animation.EnterExitTransitionKt$TransformOriginVectorConverter$1
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return m11invoke__ExYCQ(((sia) obj).a);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke-__ExYCQ, reason: not valid java name */
        public final jo m11invoke__ExYCQ(long j) {
            return new jo(sia.a(j), sia.b(j));
        }
    }, new Function1<jo, sia>() { // from class: androidx.compose.animation.EnterExitTransitionKt$TransformOriginVectorConverter$2
        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Object invoke(Object obj) {
            return new sia(m12invokeLIALnN8((jo) obj));
        }

        /* JADX INFO: renamed from: invoke-LIALnN8, reason: not valid java name */
        public final long m12invokeLIALnN8(@NotNull jo joVar) {
            joVar.getClass();
            float f = joVar.a;
            long jFloatToIntBits = (((long) Float.floatToIntBits(joVar.b)) & 4294967295L) | (Float.floatToIntBits(f) << 32);
            int i2 = sia.c;
            return jFloatToIntBits;
        }
    });
    public static final ParcelableSnapshotMutableState b = androidx.compose.runtime.e.f(Float.valueOf(1.0f), ck6.e);
    public static final zs9 c = d12.R(5, null);
    public static final zs9 d;
    public static final zs9 e;

    static {
        int i2 = c05.c;
        bp8 bp8Var = pib.a;
        d = d12.R(1, new c05(r34.d(1, 1)));
        e = d12.R(1, new j05(w34.a(1, 1)));
    }
}
