package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import com.opensource.svgaplayer.entities.SVGAVideoShapeEntity$Type;
import com.opensource.svgaplayer.proto.ShapeEntity;
import java.util.HashMap;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g39 {
    public SVGAVideoShapeEntity$Type a;
    public HashMap b;
    public e39 c;
    public Matrix d;
    public Path e;

    public static float a(ShapeEntity.ShapeStyle.RGBAColor rGBAColor) {
        Float f = rGBAColor.r;
        if ((f != null ? f.floatValue() : 0.0f) <= 1.0f) {
            Float f2 = rGBAColor.g;
            if ((f2 != null ? f2.floatValue() : 0.0f) <= 1.0f) {
                Float f3 = rGBAColor.b;
                if ((f3 != null ? f3.floatValue() : 0.0f) <= 1.0f) {
                    return 255.0f;
                }
            }
        }
        return 1.0f;
    }

    public static float b(JSONArray jSONArray) {
        return (jSONArray.optDouble(0) > 1.0d || jSONArray.optDouble(1) > 1.0d || jSONArray.optDouble(2) > 1.0d) ? 1.0f : 255.0f;
    }
}
