package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zcb {
    public static final int[] e;
    public static final Matrix f;
    public static final RectF g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final RectF f4717h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Rect f4718i;
    public final Rect a = new Rect();
    public final Rect b = new Rect();
    public final Rect c = new Rect();
    public final Rect d = new Rect();

    static {
        Pattern.compile(SubSlotAdStatusManager.SPLIT_S);
        e = new int[2];
        f = new Matrix();
        g = new RectF();
        f4717h = new RectF();
        f4718i = new Rect();
    }
}
