package defpackage;

import java.text.BreakIterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class y3 extends x3 {
    public static y3 e;
    public static y3 f;
    public final /* synthetic */ int c;
    public BreakIterator d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y3(int i2) {
        super(0, false);
        this.c = i2;
    }

    public final void A(String str) {
        int i2 = this.c;
        str.getClass();
        switch (i2) {
            case 0:
                this.a = str;
                BreakIterator breakIterator = this.d;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    Intrinsics.h("impl");
                    throw null;
                }
            default:
                this.a = str;
                BreakIterator breakIterator2 = this.d;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    Intrinsics.h("impl");
                    throw null;
                }
        }
    }

    public boolean B(int i2) {
        if (i2 <= 0 || !C(i2 - 1)) {
            return false;
        }
        return i2 == q().length() || !C(i2);
    }

    public boolean C(int i2) {
        if (i2 < 0 || i2 >= q().length()) {
            return false;
        }
        return Character.isLetterOrDigit(q().codePointAt(i2));
    }

    @Override // defpackage.x3
    public final int[] f(int i2) {
        switch (this.c) {
            case 0:
                int length = q().length();
                if (length <= 0 || i2 >= length) {
                    return null;
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                while (true) {
                    BreakIterator breakIterator = this.d;
                    if (breakIterator == null) {
                        Intrinsics.h("impl");
                        throw null;
                    }
                    boolean zIsBoundary = breakIterator.isBoundary(i2);
                    BreakIterator breakIterator2 = this.d;
                    if (zIsBoundary) {
                        if (breakIterator2 == null) {
                            Intrinsics.h("impl");
                            throw null;
                        }
                        int iFollowing = breakIterator2.following(i2);
                        if (iFollowing == -1) {
                            return null;
                        }
                        return l(i2, iFollowing);
                    }
                    if (breakIterator2 == null) {
                        Intrinsics.h("impl");
                        throw null;
                    }
                    i2 = breakIterator2.following(i2);
                    if (i2 == -1) {
                        return null;
                    }
                }
                break;
            default:
                if (q().length() <= 0 || i2 >= q().length()) {
                    return null;
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                while (true) {
                    if (C(i2) || (C(i2) && (i2 == 0 || !C(i2 - 1)))) {
                        break;
                    }
                    BreakIterator breakIterator3 = this.d;
                    if (breakIterator3 == null) {
                        Intrinsics.h("impl");
                        throw null;
                    }
                    i2 = breakIterator3.following(i2);
                    if (i2 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = this.d;
                if (breakIterator4 == null) {
                    Intrinsics.h("impl");
                    throw null;
                }
                int iFollowing2 = breakIterator4.following(i2);
                if (iFollowing2 == -1 || !B(iFollowing2)) {
                    return null;
                }
                return l(i2, iFollowing2);
        }
    }

    @Override // defpackage.x3
    public final int[] u(int i2) {
        switch (this.c) {
            case 0:
                int length = q().length();
                if (length <= 0 || i2 <= 0) {
                    return null;
                }
                if (i2 > length) {
                    i2 = length;
                }
                while (true) {
                    BreakIterator breakIterator = this.d;
                    if (breakIterator == null) {
                        Intrinsics.h("impl");
                        throw null;
                    }
                    boolean zIsBoundary = breakIterator.isBoundary(i2);
                    BreakIterator breakIterator2 = this.d;
                    if (zIsBoundary) {
                        if (breakIterator2 == null) {
                            Intrinsics.h("impl");
                            throw null;
                        }
                        int iPreceding = breakIterator2.preceding(i2);
                        if (iPreceding == -1) {
                            return null;
                        }
                        return l(iPreceding, i2);
                    }
                    if (breakIterator2 == null) {
                        Intrinsics.h("impl");
                        throw null;
                    }
                    i2 = breakIterator2.preceding(i2);
                    if (i2 == -1) {
                        return null;
                    }
                }
                break;
            default:
                int length2 = q().length();
                if (length2 <= 0 || i2 <= 0) {
                    return null;
                }
                if (i2 > length2) {
                    i2 = length2;
                }
                while (true) {
                    if (i2 <= 0 || C(i2 - 1) || B(i2)) {
                        BreakIterator breakIterator3 = this.d;
                        if (breakIterator3 == null) {
                            Intrinsics.h("impl");
                            throw null;
                        }
                        int iPreceding2 = breakIterator3.preceding(i2);
                        if (iPreceding2 == -1 || !C(iPreceding2)) {
                            return null;
                        }
                        if (iPreceding2 == 0 || !C(iPreceding2 - 1)) {
                            return l(iPreceding2, i2);
                        }
                        return null;
                    }
                    BreakIterator breakIterator4 = this.d;
                    if (breakIterator4 == null) {
                        Intrinsics.h("impl");
                        throw null;
                    }
                    i2 = breakIterator4.preceding(i2);
                    if (i2 == -1) {
                        return null;
                    }
                }
                break;
        }
    }
}
