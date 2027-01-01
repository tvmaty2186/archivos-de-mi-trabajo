package androidx.compose.foundation.text.selection;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.bp8;
import defpackage.vc7;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010j\u0002\b\u0012j\u0002\b\u0013\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionMode;", "", "<init>", "(Ljava/lang/String;I)V", "Lvc7;", RequestParameters.POSITION, "Lbp8;", "bounds", "", "compare-3MmeM6k$foundation_release", "(JLbp8;)I", "compare", "start", TtmlNode.END, "", "isSelected-2x9bVx0$foundation_release", "(Lbp8;JJ)Z", "isSelected", "Vertical", "Horizontal", "foundation_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public enum SelectionMode {
    Vertical { // from class: androidx.compose.foundation.text.selection.SelectionMode.Vertical
        @Override // androidx.compose.foundation.text.selection.SelectionMode
        /* JADX INFO: renamed from: compare-3MmeM6k$foundation_release */
        public int mo47compare3MmeM6k$foundation_release(long position, @NotNull bp8 bounds) {
            bounds.getClass();
            if (bounds.a(position)) {
                return 0;
            }
            if (vc7.c(position) < bounds.b) {
                return -1;
            }
            return (vc7.b(position) >= bounds.a || vc7.c(position) >= bounds.d) ? 1 : -1;
        }
    },
    Horizontal { // from class: androidx.compose.foundation.text.selection.SelectionMode.Horizontal
        @Override // androidx.compose.foundation.text.selection.SelectionMode
        /* JADX INFO: renamed from: compare-3MmeM6k$foundation_release */
        public int mo47compare3MmeM6k$foundation_release(long position, @NotNull bp8 bounds) {
            bounds.getClass();
            if (bounds.a(position)) {
                return 0;
            }
            if (vc7.b(position) < bounds.a) {
                return -1;
            }
            return (vc7.c(position) >= bounds.b || vc7.b(position) >= bounds.c) ? 1 : -1;
        }
    };

    /* synthetic */ SelectionMode(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: compare-3MmeM6k$foundation_release, reason: not valid java name */
    public abstract int mo47compare3MmeM6k$foundation_release(long position, @NotNull bp8 bounds);

    /* JADX INFO: renamed from: isSelected-2x9bVx0$foundation_release, reason: not valid java name */
    public final boolean m48isSelected2x9bVx0$foundation_release(@NotNull bp8 bounds, long start, long end) {
        bounds.getClass();
        if (bounds.a(start) || bounds.a(end)) {
            return true;
        }
        return (mo47compare3MmeM6k$foundation_release(start, bounds) > 0) ^ (mo47compare3MmeM6k$foundation_release(end, bounds) > 0);
    }
}
