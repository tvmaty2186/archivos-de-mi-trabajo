package defpackage;

import androidx.annotation.Nullable;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.common.annotations.internal.LegacyArchitectureLogLevel;
import com.facebook.yoga.YogaAlign;
import com.facebook.yoga.YogaDisplay;
import com.facebook.yoga.YogaEdge;
import com.facebook.yoga.YogaFlexDirection;
import com.facebook.yoga.YogaGutter;
import com.facebook.yoga.YogaJustify;
import com.facebook.yoga.YogaNative;
import com.facebook.yoga.YogaOverflow;
import com.facebook.yoga.YogaPositionType;
import com.facebook.yoga.YogaUnit;
import com.facebook.yoga.YogaWrap;
import com.facebook.yoga.e;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class mp5 extends zk8 {
    public final qe0 y = new qe0();

    static {
        LegacyArchitectureLogLevel.ERROR.getClass();
    }

    public final int H(int i2) {
        qba qbaVar = this.d;
        yzb.f(qbaVar);
        if (qbaVar.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean("RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true)) {
            if (i2 == 0) {
                return 4;
            }
            if (i2 == 2) {
                return 5;
            }
        }
        return i2;
    }

    @dk8(name = "alignContent")
    public void setAlignContent(@Nullable String str) {
        if (this instanceof s34) {
        }
        if (str == null) {
            u(YogaAlign.FLEX_START);
            return;
        }
        switch (str) {
            case "stretch":
                u(YogaAlign.STRETCH);
                break;
            case "baseline":
                u(YogaAlign.BASELINE);
                break;
            case "center":
                u(YogaAlign.CENTER);
                break;
            case "flex-start":
                u(YogaAlign.FLEX_START);
                break;
            case "auto":
                u(YogaAlign.AUTO);
                break;
            case "space-between":
                u(YogaAlign.SPACE_BETWEEN);
                break;
            case "flex-end":
                u(YogaAlign.FLEX_END);
                break;
            case "space-around":
                u(YogaAlign.SPACE_AROUND);
                break;
            case "space-evenly":
                u(YogaAlign.SPACE_EVENLY);
                break;
            default:
                xi3.o("ReactNative", "invalid value for alignContent: ".concat(str));
                u(YogaAlign.FLEX_START);
                break;
        }
    }

    @dk8(name = "alignItems")
    public void setAlignItems(@Nullable String str) {
        if (this instanceof s34) {
        }
        if (str == null) {
            v(YogaAlign.STRETCH);
            return;
        }
        switch (str) {
            case "stretch":
                v(YogaAlign.STRETCH);
                break;
            case "baseline":
                v(YogaAlign.BASELINE);
                break;
            case "center":
                v(YogaAlign.CENTER);
                break;
            case "flex-start":
                v(YogaAlign.FLEX_START);
                break;
            case "auto":
                v(YogaAlign.AUTO);
                break;
            case "space-between":
                v(YogaAlign.SPACE_BETWEEN);
                break;
            case "flex-end":
                v(YogaAlign.FLEX_END);
                break;
            case "space-around":
                v(YogaAlign.SPACE_AROUND);
                break;
            default:
                xi3.o("ReactNative", "invalid value for alignItems: ".concat(str));
                v(YogaAlign.STRETCH);
                break;
        }
    }

    @dk8(name = "alignSelf")
    public void setAlignSelf(@Nullable String str) {
        if (this instanceof s34) {
        }
        if (str == null) {
            w(YogaAlign.AUTO);
            return;
        }
        switch (str) {
            case "stretch":
                w(YogaAlign.STRETCH);
                break;
            case "baseline":
                w(YogaAlign.BASELINE);
                break;
            case "center":
                w(YogaAlign.CENTER);
                break;
            case "flex-start":
                w(YogaAlign.FLEX_START);
                break;
            case "auto":
                w(YogaAlign.AUTO);
                break;
            case "space-between":
                w(YogaAlign.SPACE_BETWEEN);
                break;
            case "flex-end":
                w(YogaAlign.FLEX_END);
                break;
            case "space-around":
                w(YogaAlign.SPACE_AROUND);
                break;
            default:
                xi3.o("ReactNative", "invalid value for alignSelf: ".concat(str));
                w(YogaAlign.AUTO);
                break;
        }
    }

    @dk8(defaultFloat = Float.NaN, name = "aspectRatio")
    public void setAspectRatio(float f) {
        YogaNative.jni_YGNodeStyleSetAspectRatioJNI(this.u.f, f);
    }

    @ek8(defaultFloat = Float.NaN, names = {"borderWidth", "borderStartWidth", "borderEndWidth", "borderTopWidth", "borderBottomWidth", "borderLeftWidth", "borderRightWidth"})
    public void setBorderWidths(int i2, float f) {
        if (this instanceof s34) {
            return;
        }
        int iH = H(kdb.a[i2]);
        YogaNative.jni_YGNodeStyleSetBorderJNI(this.u.f, YogaEdge.fromInt(iH).intValue(), jr0.U(f));
    }

    @dk8(name = "columnGap")
    public void setColumnGap(Dynamic dynamic) {
        if (this instanceof s34) {
            return;
        }
        qe0 qe0Var = this.y;
        qe0Var.c(dynamic);
        int i2 = lp5.a[((YogaUnit) qe0Var.b).ordinal()];
        e eVar = this.u;
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            YogaNative.jni_YGNodeStyleSetGapJNI(eVar.f, YogaGutter.COLUMN.intValue(), qe0Var.a);
        } else if (i2 == 4) {
            YogaNative.jni_YGNodeStyleSetGapPercentJNI(eVar.f, YogaGutter.COLUMN.intValue(), qe0Var.a);
        }
        dynamic.recycle();
    }

    @dk8(name = "display")
    public void setDisplay(@Nullable String str) {
        if (this instanceof s34) {
            return;
        }
        e eVar = this.u;
        if (str == null) {
            YogaNative.jni_YGNodeStyleSetDisplayJNI(eVar.f, YogaDisplay.FLEX.intValue());
            return;
        }
        if (str.equals("flex")) {
            YogaNative.jni_YGNodeStyleSetDisplayJNI(eVar.f, YogaDisplay.FLEX.intValue());
        } else if (str.equals("none")) {
            YogaNative.jni_YGNodeStyleSetDisplayJNI(eVar.f, YogaDisplay.NONE.intValue());
        } else {
            xi3.o("ReactNative", "invalid value for display: ".concat(str));
            YogaNative.jni_YGNodeStyleSetDisplayJNI(eVar.f, YogaDisplay.FLEX.intValue());
        }
    }

    @dk8(defaultFloat = 0.0f, name = "flex")
    public void setFlex(float f) {
        if (this instanceof s34) {
            return;
        }
        YogaNative.jni_YGNodeStyleSetFlexJNI(this.u.f, f);
    }

    @dk8(name = "flexBasis")
    public void setFlexBasis(Dynamic dynamic) {
        if (this instanceof s34) {
            return;
        }
        qe0 qe0Var = this.y;
        qe0Var.c(dynamic);
        int i2 = lp5.a[((YogaUnit) qe0Var.b).ordinal()];
        e eVar = this.u;
        if (i2 == 1 || i2 == 2) {
            YogaNative.jni_YGNodeStyleSetFlexBasisJNI(eVar.f, qe0Var.a);
        } else if (i2 == 3) {
            YogaNative.jni_YGNodeStyleSetFlexBasisAutoJNI(eVar.f);
        } else if (i2 == 4) {
            YogaNative.jni_YGNodeStyleSetFlexBasisPercentJNI(eVar.f, qe0Var.a);
        }
        dynamic.recycle();
    }

    @dk8(name = "flexDirection")
    public void setFlexDirection(@Nullable String str) {
        if (this instanceof s34) {
        }
        if (str == null) {
            x(YogaFlexDirection.COLUMN);
            return;
        }
        switch (str) {
            case "row-reverse":
                x(YogaFlexDirection.ROW_REVERSE);
                break;
            case "column":
                x(YogaFlexDirection.COLUMN);
                break;
            case "row":
                x(YogaFlexDirection.ROW);
                break;
            case "column-reverse":
                x(YogaFlexDirection.COLUMN_REVERSE);
                break;
            default:
                xi3.o("ReactNative", "invalid value for flexDirection: ".concat(str));
                x(YogaFlexDirection.COLUMN);
                break;
        }
    }

    @dk8(defaultFloat = 0.0f, name = "flexGrow")
    public void setFlexGrow(float f) {
        if (this instanceof s34) {
            return;
        }
        YogaNative.jni_YGNodeStyleSetFlexGrowJNI(this.u.f, f);
    }

    @dk8(defaultFloat = 0.0f, name = "flexShrink")
    public void setFlexShrink(float f) {
        if (this instanceof s34) {
            return;
        }
        YogaNative.jni_YGNodeStyleSetFlexShrinkJNI(this.u.f, f);
    }

    @dk8(name = "flexWrap")
    public void setFlexWrap(@Nullable String str) {
        if (this instanceof s34) {
        }
        if (str == null) {
            y(YogaWrap.NO_WRAP);
            return;
        }
        switch (str) {
            case "nowrap":
                y(YogaWrap.NO_WRAP);
                break;
            case "wrap-reverse":
                y(YogaWrap.WRAP_REVERSE);
                break;
            case "wrap":
                y(YogaWrap.WRAP);
                break;
            default:
                xi3.o("ReactNative", "invalid value for flexWrap: ".concat(str));
                y(YogaWrap.NO_WRAP);
                break;
        }
    }

    @dk8(name = "gap")
    public void setGap(Dynamic dynamic) {
        if (this instanceof s34) {
            return;
        }
        qe0 qe0Var = this.y;
        qe0Var.c(dynamic);
        int i2 = lp5.a[((YogaUnit) qe0Var.b).ordinal()];
        e eVar = this.u;
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            YogaNative.jni_YGNodeStyleSetGapJNI(eVar.f, YogaGutter.ALL.intValue(), qe0Var.a);
        } else if (i2 == 4) {
            YogaNative.jni_YGNodeStyleSetGapJNI(eVar.f, YogaGutter.ALL.intValue(), qe0Var.a);
        }
        dynamic.recycle();
    }

    @dk8(name = TJAdUnitConstants.String.HEIGHT)
    public void setHeight(Dynamic dynamic) {
        if (this instanceof s34) {
            return;
        }
        qe0 qe0Var = this.y;
        qe0Var.c(dynamic);
        int i2 = lp5.a[((YogaUnit) qe0Var.b).ordinal()];
        e eVar = this.u;
        if (i2 == 1 || i2 == 2) {
            YogaNative.jni_YGNodeStyleSetHeightJNI(eVar.f, qe0Var.a);
        } else if (i2 == 3) {
            YogaNative.jni_YGNodeStyleSetHeightAutoJNI(eVar.f);
        } else if (i2 == 4) {
            YogaNative.jni_YGNodeStyleSetHeightPercentJNI(eVar.f, qe0Var.a);
        }
        dynamic.recycle();
    }

    @dk8(name = "justifyContent")
    public void setJustifyContent(@Nullable String str) {
        if (this instanceof s34) {
        }
        if (str == null) {
            A(YogaJustify.FLEX_START);
            return;
        }
        switch (str) {
            case "center":
                A(YogaJustify.CENTER);
                break;
            case "flex-start":
                A(YogaJustify.FLEX_START);
                break;
            case "space-between":
                A(YogaJustify.SPACE_BETWEEN);
                break;
            case "flex-end":
                A(YogaJustify.FLEX_END);
                break;
            case "space-around":
                A(YogaJustify.SPACE_AROUND);
                break;
            case "space-evenly":
                A(YogaJustify.SPACE_EVENLY);
                break;
            default:
                xi3.o("ReactNative", "invalid value for justifyContent: ".concat(str));
                A(YogaJustify.FLEX_START);
                break;
        }
    }

    @ek8(names = {"margin", "marginVertical", "marginHorizontal", "marginStart", "marginEnd", "marginTop", "marginBottom", "marginLeft", "marginRight"})
    public void setMargins(int i2, Dynamic dynamic) {
        if (this instanceof s34) {
            return;
        }
        int iH = H(kdb.b[i2]);
        qe0 qe0Var = this.y;
        qe0Var.c(dynamic);
        int i3 = lp5.a[((YogaUnit) qe0Var.b).ordinal()];
        if (i3 == 1 || i3 == 2) {
            B(qe0Var.a, iH);
        } else {
            e eVar = this.u;
            if (i3 == 3) {
                YogaNative.jni_YGNodeStyleSetMarginAutoJNI(eVar.f, YogaEdge.fromInt(iH).intValue());
            } else if (i3 == 4) {
                YogaNative.jni_YGNodeStyleSetMarginPercentJNI(eVar.f, YogaEdge.fromInt(iH).intValue(), qe0Var.a);
            }
        }
        dynamic.recycle();
    }

    @dk8(name = "maxHeight")
    public void setMaxHeight(Dynamic dynamic) {
        if (this instanceof s34) {
            return;
        }
        qe0 qe0Var = this.y;
        qe0Var.c(dynamic);
        int i2 = lp5.a[((YogaUnit) qe0Var.b).ordinal()];
        e eVar = this.u;
        if (i2 == 1 || i2 == 2) {
            YogaNative.jni_YGNodeStyleSetMaxHeightJNI(eVar.f, qe0Var.a);
        } else if (i2 == 4) {
            YogaNative.jni_YGNodeStyleSetMaxHeightPercentJNI(eVar.f, qe0Var.a);
        }
        dynamic.recycle();
    }

    @dk8(name = "maxWidth")
    public void setMaxWidth(Dynamic dynamic) {
        if (this instanceof s34) {
            return;
        }
        qe0 qe0Var = this.y;
        qe0Var.c(dynamic);
        int i2 = lp5.a[((YogaUnit) qe0Var.b).ordinal()];
        e eVar = this.u;
        if (i2 == 1 || i2 == 2) {
            YogaNative.jni_YGNodeStyleSetMaxWidthJNI(eVar.f, qe0Var.a);
        } else if (i2 == 4) {
            YogaNative.jni_YGNodeStyleSetMaxWidthPercentJNI(eVar.f, qe0Var.a);
        }
        dynamic.recycle();
    }

    @dk8(name = "minHeight")
    public void setMinHeight(Dynamic dynamic) {
        if (this instanceof s34) {
            return;
        }
        qe0 qe0Var = this.y;
        qe0Var.c(dynamic);
        int i2 = lp5.a[((YogaUnit) qe0Var.b).ordinal()];
        e eVar = this.u;
        if (i2 == 1 || i2 == 2) {
            YogaNative.jni_YGNodeStyleSetMinHeightJNI(eVar.f, qe0Var.a);
        } else if (i2 == 4) {
            YogaNative.jni_YGNodeStyleSetMinHeightPercentJNI(eVar.f, qe0Var.a);
        }
        dynamic.recycle();
    }

    @dk8(name = "minWidth")
    public void setMinWidth(Dynamic dynamic) {
        if (this instanceof s34) {
            return;
        }
        qe0 qe0Var = this.y;
        qe0Var.c(dynamic);
        int i2 = lp5.a[((YogaUnit) qe0Var.b).ordinal()];
        e eVar = this.u;
        if (i2 == 1 || i2 == 2) {
            YogaNative.jni_YGNodeStyleSetMinWidthJNI(eVar.f, qe0Var.a);
        } else if (i2 == 4) {
            YogaNative.jni_YGNodeStyleSetMinWidthPercentJNI(eVar.f, qe0Var.a);
        }
        dynamic.recycle();
    }

    @dk8(name = "overflow")
    public void setOverflow(@Nullable String str) {
        if (this instanceof s34) {
        }
        if (str == null) {
            D(YogaOverflow.VISIBLE);
            return;
        }
        switch (str) {
            case "hidden":
                D(YogaOverflow.HIDDEN);
                break;
            case "scroll":
                D(YogaOverflow.SCROLL);
                break;
            case "visible":
                D(YogaOverflow.VISIBLE);
                break;
            default:
                xi3.o("ReactNative", "invalid value for overflow: ".concat(str));
                D(YogaOverflow.VISIBLE);
                break;
        }
    }

    @ek8(names = {"padding", "paddingVertical", "paddingHorizontal", "paddingStart", "paddingEnd", "paddingTop", "paddingBottom", "paddingLeft", "paddingRight"})
    public void setPaddings(int i2, Dynamic dynamic) {
        if (this instanceof s34) {
            return;
        }
        int iH = H(kdb.b[i2]);
        qe0 qe0Var = this.y;
        qe0Var.c(dynamic);
        int i3 = lp5.a[((YogaUnit) qe0Var.b).ordinal()];
        if (i3 == 1 || i3 == 2) {
            c(qe0Var.a, iH);
        } else if (i3 == 4) {
            float f = qe0Var.a;
            this.s[iH] = f;
            this.t[iH] = !c0.t(f);
            F();
        }
        dynamic.recycle();
    }

    @dk8(name = RequestParameters.POSITION)
    public void setPosition(@Nullable String str) {
        if (this instanceof s34) {
            return;
        }
        e eVar = this.u;
        if (str == null) {
            YogaNative.jni_YGNodeStyleSetPositionTypeJNI(eVar.f, YogaPositionType.RELATIVE.intValue());
            return;
        }
        if (str.equals("relative")) {
            YogaNative.jni_YGNodeStyleSetPositionTypeJNI(eVar.f, YogaPositionType.RELATIVE.intValue());
        } else if (str.equals("absolute")) {
            YogaNative.jni_YGNodeStyleSetPositionTypeJNI(eVar.f, YogaPositionType.ABSOLUTE.intValue());
        } else {
            xi3.o("ReactNative", "invalid value for position: ".concat(str));
            YogaNative.jni_YGNodeStyleSetPositionTypeJNI(eVar.f, YogaPositionType.RELATIVE.intValue());
        }
    }

    @ek8(names = {"start", TtmlNode.END, TtmlNode.LEFT, TtmlNode.RIGHT, "top", "bottom"})
    public void setPositionValues(int i2, Dynamic dynamic) {
        if (this instanceof s34) {
            return;
        }
        int iH = H(new int[]{4, 5, 0, 2, 1, 3}[i2]);
        qe0 qe0Var = this.y;
        qe0Var.c(dynamic);
        int i3 = lp5.a[((YogaUnit) qe0Var.b).ordinal()];
        e eVar = this.u;
        if (i3 == 1 || i3 == 2) {
            YogaNative.jni_YGNodeStyleSetPositionJNI(eVar.f, YogaEdge.fromInt(iH).intValue(), qe0Var.a);
        } else if (i3 == 4) {
            YogaNative.jni_YGNodeStyleSetPositionPercentJNI(eVar.f, YogaEdge.fromInt(iH).intValue(), qe0Var.a);
        }
        dynamic.recycle();
    }

    @dk8(name = "rowGap")
    public void setRowGap(Dynamic dynamic) {
        if (this instanceof s34) {
            return;
        }
        qe0 qe0Var = this.y;
        qe0Var.c(dynamic);
        int i2 = lp5.a[((YogaUnit) qe0Var.b).ordinal()];
        e eVar = this.u;
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            YogaNative.jni_YGNodeStyleSetGapJNI(eVar.f, YogaGutter.ROW.intValue(), qe0Var.a);
        } else if (i2 == 4) {
            YogaNative.jni_YGNodeStyleSetGapPercentJNI(eVar.f, YogaGutter.ROW.intValue(), qe0Var.a);
        }
        dynamic.recycle();
    }

    @dk8(name = "onLayout")
    public void setShouldNotifyOnLayout(boolean z) {
        this.e = z;
    }

    @dk8(name = TJAdUnitConstants.String.WIDTH)
    public void setWidth(Dynamic dynamic) {
        if (this instanceof s34) {
            return;
        }
        qe0 qe0Var = this.y;
        qe0Var.c(dynamic);
        int i2 = lp5.a[((YogaUnit) qe0Var.b).ordinal()];
        e eVar = this.u;
        if (i2 == 1 || i2 == 2) {
            YogaNative.jni_YGNodeStyleSetWidthJNI(eVar.f, qe0Var.a);
        } else if (i2 == 3) {
            YogaNative.jni_YGNodeStyleSetWidthAutoJNI(eVar.f);
        } else if (i2 == 4) {
            YogaNative.jni_YGNodeStyleSetWidthPercentJNI(eVar.f, qe0Var.a);
        }
        dynamic.recycle();
    }

    @dk8(name = "collapsable")
    public void setCollapsable(boolean z) {
    }

    @dk8(name = "collapsableChildren")
    public void setCollapsableChildren(boolean z) {
    }

    @dk8(name = "inset")
    public void setInset(Dynamic dynamic) {
    }

    @dk8(name = "onPointerEnter")
    public void setShouldNotifyPointerEnter(boolean z) {
    }

    @dk8(name = "onPointerLeave")
    public void setShouldNotifyPointerLeave(boolean z) {
    }

    @dk8(name = "onPointerMove")
    public void setShouldNotifyPointerMove(boolean z) {
    }

    @ek8(names = {"insetBlock", "insetBlockEnd", "insetBlockStart"})
    public void setInsetBlock(int i2, Dynamic dynamic) {
    }

    @ek8(names = {"insetInline", "insetInlineEnd", "insetInlineStart"})
    public void setInsetInline(int i2, Dynamic dynamic) {
    }

    @ek8(names = {"marginBlock", "marginBlockEnd", "marginBlockStart"})
    public void setMarginBlock(int i2, Dynamic dynamic) {
    }

    @ek8(names = {"marginInline", "marginInlineEnd", "marginInlineStart"})
    public void setMarginInline(int i2, Dynamic dynamic) {
    }

    @ek8(names = {"paddingBlock", "paddingBlockEnd", "paddingBlockStart"})
    public void setPaddingBlock(int i2, Dynamic dynamic) {
    }

    @ek8(names = {"paddingInline", "paddingInlineEnd", "paddingInlineStart"})
    public void setPaddingInline(int i2, Dynamic dynamic) {
    }
}
