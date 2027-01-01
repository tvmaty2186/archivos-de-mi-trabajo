package defpackage;

import android.text.Layout;
import androidx.compose.ui.text.android.b;
import androidx.compose.ui.text.platform.a;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class raa {
    public final maa a;
    public final eq6 b;
    public final long c;
    public final float d;
    public final float e;
    public final ArrayList f;

    public raa(maa maaVar, eq6 eq6Var, long j) {
        this.a = maaVar;
        this.b = eq6Var;
        this.c = j;
        ArrayList arrayList = eq6Var.f2710h;
        float fA = 0.0f;
        this.d = arrayList.isEmpty() ? 0.0f : ((qk7) arrayList.get(0)).a.d.a(0);
        if (!arrayList.isEmpty()) {
            qk7 qk7Var = (qk7) CollectionsKt.V(arrayList);
            a aVar = qk7Var.a;
            int i2 = aVar.b;
            b bVar = aVar.d;
            int i3 = bVar.c;
            fA = (i2 < i3 ? bVar.a(i2 - 1) : bVar.a(i3 - 1)) + qk7Var.f;
        }
        this.e = fA;
        this.f = eq6Var.g;
    }

    public static int a(raa raaVar, int i2) {
        eq6 eq6Var = raaVar.b;
        eq6Var.c(i2);
        ArrayList arrayList = eq6Var.f2710h;
        qk7 qk7Var = (qk7) arrayList.get(ju1.t(i2, arrayList));
        a aVar = qk7Var.a;
        int i3 = i2 - qk7Var.d;
        Layout layout = aVar.d.b;
        return (layout.getEllipsisStart(i3) == 0 ? layout.getLineEnd(i3) : layout.getText().length()) + qk7Var.b;
    }

    public final int b(int i2) {
        eq6 eq6Var = this.b;
        eq6Var.b(i2);
        int length = eq6Var.a.a.a.length();
        ArrayList arrayList = eq6Var.f2710h;
        qk7 qk7Var = (qk7) arrayList.get(i2 == length ? cd1.h(arrayList) : ju1.s(i2, arrayList));
        a aVar = qk7Var.a;
        int i3 = qk7Var.b;
        return aVar.d.b.getLineForOffset(jg8.d(i2, i3, qk7Var.c) - i3) + qk7Var.d;
    }

    public final int c(float f) {
        int iH;
        eq6 eq6Var = this.b;
        ArrayList arrayList = eq6Var.f2710h;
        if (f <= 0.0f) {
            iH = 0;
        } else {
            iH = f >= eq6Var.e ? cd1.h(arrayList) : ju1.u(arrayList, f);
        }
        qk7 qk7Var = (qk7) arrayList.get(iH);
        int i2 = qk7Var.c;
        int i3 = qk7Var.b;
        if (i2 - i3 == 0) {
            return Math.max(0, i3 - 1);
        }
        a aVar = qk7Var.a;
        float f2 = f - qk7Var.f;
        b bVar = aVar.d;
        return bVar.b.getLineForVertical(bVar.d + ((int) f2)) + qk7Var.d;
    }

    public final int d(int i2) {
        eq6 eq6Var = this.b;
        eq6Var.c(i2);
        ArrayList arrayList = eq6Var.f2710h;
        qk7 qk7Var = (qk7) arrayList.get(ju1.t(i2, arrayList));
        a aVar = qk7Var.a;
        return aVar.d.b.getLineStart(i2 - qk7Var.d) + qk7Var.b;
    }

    public final float e(int i2) {
        eq6 eq6Var = this.b;
        eq6Var.c(i2);
        ArrayList arrayList = eq6Var.f2710h;
        qk7 qk7Var = (qk7) arrayList.get(ju1.t(i2, arrayList));
        a aVar = qk7Var.a;
        return aVar.d.c(i2 - qk7Var.d) + qk7Var.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof raa) {
            raa raaVar = (raa) obj;
            if (this.a.equals(raaVar.a) && this.b == raaVar.b && j05.a(this.c, raaVar.c) && this.d == raaVar.d && this.e == raaVar.e && Intrinsics.b(this.f, raaVar.f)) {
                return true;
            }
        }
        return false;
    }

    public final ResolvedTextDirection f(int i2) {
        eq6 eq6Var = this.b;
        eq6Var.b(i2);
        int length = eq6Var.a.a.a.length();
        ArrayList arrayList = eq6Var.f2710h;
        qk7 qk7Var = (qk7) arrayList.get(i2 == length ? cd1.h(arrayList) : ju1.s(i2, arrayList));
        a aVar = qk7Var.a;
        int i3 = qk7Var.b;
        int iD = jg8.d(i2, i3, qk7Var.c) - i3;
        b bVar = aVar.d;
        return bVar.b.getParagraphDirection(bVar.b.getLineForOffset(iD)) == 1 ? ResolvedTextDirection.Ltr : ResolvedTextDirection.Rtl;
    }

    public final int hashCode() {
        return this.f.hashCode() + js1.a(this.e, js1.a(this.d, y02.c((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31), 31);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.a + ", multiParagraph=" + this.b + ", size=" + ((Object) j05.b(this.c)) + ", firstBaseline=" + this.d + ", lastBaseline=" + this.e + ", placeholderRects=" + this.f + ')';
    }
}
