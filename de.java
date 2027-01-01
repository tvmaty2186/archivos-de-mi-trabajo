package defpackage;

import android.graphics.RectF;
import android.view.View;
import com.newleaf.app.android.victor.player.realPlayer.PreloadResult;
import io.adjoe.sdk.internal.AdjoeActivity;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class de implements kq5, ud7, hs1, hi3, x58 {
    public final /* synthetic */ int a;

    public /* synthetic */ de(int i2) {
        this.a = i2;
    }

    @Override // defpackage.hs1
    public float b(RectF rectF) {
        switch (this.a) {
            case 20:
                return AdjoeBottomSheet.a(rectF);
            default:
                return AdjoeBottomSheet.b(rectF);
        }
    }

    @Override // defpackage.x58
    public void c(PreloadResult preloadResult) {
        gj.a.offer(preloadResult);
    }

    @Override // defpackage.hi3
    public bi3[] createExtractors() {
        switch (this.a) {
            case 22:
                return new bi3[]{new ah(0)};
            default:
                return new bi3[]{new qj()};
        }
    }

    @Override // defpackage.kq5
    public Object get() {
        switch (this.a) {
            case 0:
                return "Request start";
            case 1:
                return "Can't create ViewabilityTrackerParams";
            case 2:
                return "PlaceholderSource don't found. Can't create Image";
            case 3:
                return "PlaceholderSource don't found. Set one of: name, color, gradient";
            case 4:
                return "ColorSource don't found. Can't parse context color";
            case 5:
                return "ColorSource don't found. Can't create context gradient";
            case 6:
                return "ColorSource don't found. Can't parse color";
            case 7:
                return "ColorSource don't found. Can't create Gradient";
            case 8:
                return "ColorSource don't found. Set one of: color, gradient, context_color, context_gradient";
            case 9:
                return "Failed to parse all colors. Check if colors are specified correctly.";
            case 10:
                return "BackgroundSource don't found. Can't create Color";
            case 11:
                return "Not all colors were parsed, check if the colors are specified correctly";
            case 12:
                return "BackgroundSource don't found. Can't create Image";
            case 13:
                return "BackgroundSource don't found. Set one of: color, gradient";
            case 14:
                return "ResourceSource don't found. Set one of: html, xml";
            case 15:
                return "ResourceSource don't found. Set one of: base64, url, payload";
            case 16:
                return "BrokenCreativeDetector algorithms is empty";
            case 17:
                return "Not all BrokenCreativeDetector algorithms were applied, check if the algorithms are specified correctly";
            default:
                return "PlaceholderSource don't found. Can't create Color";
        }
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        AdjoeActivity.a(view, ktbVar);
        return ktbVar;
    }
}
