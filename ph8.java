package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.TypedValue;
import com.facebook.react.bridge.ReadableMap;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ph8 {
    public static final TypedValue a = new TypedValue();

    public static final Drawable a(Context context, ReadableMap readableMap) {
        int color;
        int identifier;
        context.getClass();
        String string = readableMap.getString("type");
        boolean zEquals = "ThemeAttrAndroid".equals(string);
        TypedValue typedValue = a;
        if (!zEquals) {
            if (!"RippleAndroid".equals(string)) {
                l57.y(jl5.h("Invalid type for android drawable: ", string));
                return null;
            }
            if (readableMap.hasKey(TtmlNode.ATTR_TTS_COLOR) && !readableMap.isNull(TtmlNode.ATTR_TTS_COLOR)) {
                color = readableMap.getInt(TtmlNode.ATTR_TTS_COLOR);
            } else {
                if (!context.getTheme().resolveAttribute(R.attr.colorControlHighlight, typedValue, true)) {
                    l57.y("Attribute colorControlHighlight couldn't be resolved into a drawable");
                    return null;
                }
                color = context.getResources().getColor(typedValue.resourceId, context.getTheme());
            }
            RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{color}), null, (readableMap.hasKey("borderless") && !readableMap.isNull("borderless") && readableMap.getBoolean("borderless")) ? null : new ColorDrawable(-1));
            if (readableMap.hasKey("rippleRadius")) {
                rippleDrawable.setRadius((int) jr0.U((float) readableMap.getDouble("rippleRadius")));
            }
            return rippleDrawable;
        }
        String string2 = readableMap.getString("attribute");
        if (string2 == null) {
            l57.y("JS description missing 'attribute' field");
            return null;
        }
        if ("selectableItemBackground".equals(string2)) {
            identifier = R.attr.selectableItemBackground;
        } else {
            identifier = "selectableItemBackgroundBorderless".equals(string2) ? R.attr.selectableItemBackgroundBorderless : context.getResources().getIdentifier(string2, "attr", "android");
        }
        if (!context.getTheme().resolveAttribute(identifier, typedValue, true)) {
            l57.y(k5c.h(identifier, "Attribute ", string2, " with id ", " couldn't be resolved into a drawable"));
            return null;
        }
        Drawable drawable = context.getResources().getDrawable(typedValue.resourceId, context.getTheme());
        if (readableMap.hasKey("rippleRadius") && (drawable instanceof RippleDrawable)) {
            ((RippleDrawable) drawable).setRadius((int) jr0.U((float) readableMap.getDouble("rippleRadius")));
        }
        return drawable;
    }
}
