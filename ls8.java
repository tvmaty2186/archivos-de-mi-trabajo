package defpackage;

import android.view.RenderNode;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ls8 {
    public static final ls8 a = new ls8();

    public final int a(@NotNull RenderNode renderNode) {
        renderNode.getClass();
        return renderNode.getAmbientShadowColor();
    }

    public final int b(@NotNull RenderNode renderNode) {
        renderNode.getClass();
        return renderNode.getSpotShadowColor();
    }

    public final void c(@NotNull RenderNode renderNode, int i2) {
        renderNode.getClass();
        renderNode.setAmbientShadowColor(i2);
    }

    public final void d(@NotNull RenderNode renderNode, int i2) {
        renderNode.getClass();
        renderNode.setSpotShadowColor(i2);
    }
}
