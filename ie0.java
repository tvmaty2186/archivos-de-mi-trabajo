package defpackage;

import android.view.View;
import com.aliyun.player.IPlayer;
import com.aliyun.subtitle.SubTitleBase;
import com.cicada.player.utils.webVtt.VttSubtitleView;
import com.newleaf.app.android.victor.player.realPlayer.ReelScaleMode;
import com.newleaf.app.android.victor.view.BookCoverView;
import java.io.Serializable;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ie0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ie0(Object obj, Serializable serializable, Object obj2, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = serializable;
        this.d = obj2;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int i10 = this.a;
        Object obj = this.d;
        Serializable serializable = this.c;
        Object obj2 = this.b;
        z = false;
        boolean z = false;
        switch (i10) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                je0 je0Var = (je0) obj2;
                wi wiVar = je0Var.e;
                SubTitleBase.VideoDimensions videoDimensionsWhenRenderChanged = SubTitleBase.getVideoDimensionsWhenRenderChanged(((Ref$IntRef) serializable).element, ((Ref$IntRef) obj).element, wiVar != null ? wiVar.a().getMeasuredWidth() : 0, wiVar != null ? wiVar.a().getMeasuredHeight() : 0, (wiVar != null ? wiVar.f3751i : null) == ReelScaleMode.SCALE_ASPECT_FILL ? IPlayer.ScaleMode.SCALE_ASPECT_FILL : IPlayer.ScaleMode.SCALE_ASPECT_FIT);
                videoDimensionsWhenRenderChanged.getClass();
                VttSubtitleView vttSubtitleView = je0Var.f;
                if (vttSubtitleView != null) {
                    vttSubtitleView.setVideoRenderSize(videoDimensionsWhenRenderChanged.videoDisplayWidth, videoDimensionsWhenRenderChanged.videoDisplayHeight);
                }
                break;
            case 1:
                view.removeOnLayoutChangeListener(this);
                BookCoverView bookCoverView = (BookCoverView) obj2;
                String str = (String) serializable;
                jn4 jn4Var = (jn4) obj;
                if (jn4Var != null && jn4Var.loadCoverWithArgb8888()) {
                    z = true;
                }
                LinkedHashMap linkedHashMap = BookCoverView.I;
                bookCoverView.A(str, z);
                break;
            default:
                view.removeOnLayoutChangeListener(this);
                lo8 lo8Var = (lo8) obj2;
                wi wiVar2 = lo8Var.f;
                SubTitleBase.VideoDimensions videoDimensionsWhenRenderChanged2 = SubTitleBase.getVideoDimensionsWhenRenderChanged(((Ref$IntRef) serializable).element, ((Ref$IntRef) obj).element, wiVar2 != null ? wiVar2.a().getMeasuredWidth() : 0, wiVar2 != null ? wiVar2.a().getMeasuredHeight() : 0, (wiVar2 != null ? wiVar2.f3751i : null) == ReelScaleMode.SCALE_ASPECT_FILL ? IPlayer.ScaleMode.SCALE_ASPECT_FILL : IPlayer.ScaleMode.SCALE_ASPECT_FIT);
                videoDimensionsWhenRenderChanged2.getClass();
                VttSubtitleView vttSubtitleView2 = lo8Var.f3582h;
                if (vttSubtitleView2 != null) {
                    vttSubtitleView2.setVideoRenderSize(videoDimensionsWhenRenderChanged2.videoDisplayWidth, videoDimensionsWhenRenderChanged2.videoDisplayHeight);
                }
                break;
        }
    }
}
