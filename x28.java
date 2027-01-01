package defpackage;

import android.util.SparseIntArray;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class x28 {
    public final y28 a;
    public final v57 b;
    public final y28 c;
    public final u57 d;
    public final y28 e;
    public final v57 f;
    public final y28 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v57 f4542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4543i;
    public final int j;

    public x28(gc1 gc1Var) {
        w34.y();
        this.a = p62.a();
        this.b = v57.n();
        int i2 = c82.a;
        int i3 = i2 * 4194304;
        SparseIntArray sparseIntArray = new SparseIntArray();
        for (int i4 = 131072; i4 <= 4194304; i4 *= 2) {
            sparseIntArray.put(i4, i2);
        }
        this.c = new y28(4194304, i3, sparseIntArray, c82.a);
        this.d = u57.i();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        sparseIntArray2.put(1024, 5);
        sparseIntArray2.put(VttCssStyle.STYLE_HAS_SHADOW_WIDTH, 5);
        sparseIntArray2.put(4096, 5);
        sparseIntArray2.put(8192, 5);
        sparseIntArray2.put(16384, 5);
        sparseIntArray2.put(32768, 5);
        sparseIntArray2.put(65536, 5);
        sparseIntArray2.put(131072, 5);
        sparseIntArray2.put(262144, 2);
        sparseIntArray2.put(524288, 2);
        sparseIntArray2.put(ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES, 2);
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        int i5 = iMin < 16777216 ? 3145728 : iMin < 33554432 ? 6291456 : 12582912;
        int iMin2 = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        this.e = new y28(i5, iMin2 < 16777216 ? iMin2 / 2 : (iMin2 / 4) * 3, sparseIntArray2, -1);
        this.f = v57.n();
        SparseIntArray sparseIntArray3 = new SparseIntArray();
        sparseIntArray3.put(16384, 5);
        this.g = new y28(81920, ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES, sparseIntArray3, -1);
        this.f4542h = v57.n();
        this.f4543i = "legacy";
        this.j = 4194304;
        w34.y();
    }
}
