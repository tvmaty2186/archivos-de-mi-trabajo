package com.facebook.react.views.text;

import android.content.Context;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.LogicalEdge;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import defpackage.ch8;
import defpackage.dk8;
import defpackage.ek8;
import defpackage.lu0;
import defpackage.qhc;
import defpackage.sq0;
import defpackage.vq5;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b,\b'\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\bH\u0001¢\u0006\u0004\b\u0019\u0010\fJ\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001bH\u0001¢\u0006\u0004\b!\u0010\u001eJ!\u0010%\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\u0013H\u0001¢\u0006\u0004\b$\u0010\u0016J\u001f\u0010(\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\bH\u0001¢\u0006\u0004\b'\u0010\fJ!\u0010,\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010\u000eH\u0001¢\u0006\u0004\b*\u0010+J!\u0010/\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010-\u001a\u0004\u0018\u00010\u0013H\u0001¢\u0006\u0004\b.\u0010\u0016J'\u00104\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u001bH\u0001¢\u0006\u0004\b2\u00103J!\u00107\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\b\u00105\u001a\u0004\u0018\u00010\u0013H\u0001¢\u0006\u0004\b6\u0010\u0016J'\u0010:\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\u001bH\u0001¢\u0006\u0004\b9\u00103J)\u0010=\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010\u000eH\u0001¢\u0006\u0004\b;\u0010<J\u001f\u0010@\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\bH\u0001¢\u0006\u0004\b?\u0010\fJ\u001f\u0010C\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010A\u001a\u00020\bH\u0001¢\u0006\u0004\bB\u0010\fJ!\u0010F\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010D\u001a\u0004\u0018\u00010\u0013H\u0001¢\u0006\u0004\bE\u0010\u0016¨\u0006G"}, d2 = {"Lcom/facebook/react/views/text/ReactTextAnchorViewManager;", "Lch8;", "C", "Lcom/facebook/react/uimanager/BaseViewManager;", "Lcom/facebook/react/views/text/ReactTextView;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "accessible", "", "setAccessible$ReactAndroid_release", "(Lcom/facebook/react/views/text/ReactTextView;Z)V", "setAccessible", "", "numberOfLines", "setNumberOfLines$ReactAndroid_release", "(Lcom/facebook/react/views/text/ReactTextView;I)V", "setNumberOfLines", "", "ellipsizeMode", "setEllipsizeMode$ReactAndroid_release", "(Lcom/facebook/react/views/text/ReactTextView;Ljava/lang/String;)V", "setEllipsizeMode", "adjustsFontSizeToFit", "setAdjustFontSizeToFit$ReactAndroid_release", "setAdjustFontSizeToFit", "", TtmlNode.ATTR_TTS_FONT_SIZE, "setFontSize$ReactAndroid_release", "(Lcom/facebook/react/views/text/ReactTextView;F)V", "setFontSize", "letterSpacing", "setLetterSpacing$ReactAndroid_release", "setLetterSpacing", "textAlignVertical", "setTextAlignVertical$ReactAndroid_release", "setTextAlignVertical", "isSelectable", "setSelectable$ReactAndroid_release", "setSelectable", TtmlNode.ATTR_TTS_COLOR, "setSelectionColor$ReactAndroid_release", "(Lcom/facebook/react/views/text/ReactTextView;Ljava/lang/Integer;)V", "setSelectionColor", "frequency", "setAndroidHyphenationFrequency$ReactAndroid_release", "setAndroidHyphenationFrequency", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "borderRadius", "setBorderRadius$ReactAndroid_release", "(Lcom/facebook/react/views/text/ReactTextView;IF)V", "setBorderRadius", "borderStyle", "setBorderStyle$ReactAndroid_release", "setBorderStyle", TJAdUnitConstants.String.WIDTH, "setBorderWidth$ReactAndroid_release", "setBorderWidth", "setBorderColor$ReactAndroid_release", "(Lcom/facebook/react/views/text/ReactTextView;ILjava/lang/Integer;)V", "setBorderColor", "includepad", "setIncludeFontPadding$ReactAndroid_release", "setIncludeFontPadding", "disabled", "setDisabled$ReactAndroid_release", "setDisabled", "type", "setDataDetectorType$ReactAndroid_release", "setDataDetectorType", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ReactTextAnchorViewManager<C extends ch8> extends BaseViewManager<ReactTextView, C> {
    @dk8(name = "accessible")
    public final void setAccessible$ReactAndroid_release(@NotNull ReactTextView view, boolean accessible) {
        view.getClass();
        view.setFocusable(accessible);
    }

    @dk8(name = "adjustsFontSizeToFit")
    public final void setAdjustFontSizeToFit$ReactAndroid_release(@NotNull ReactTextView view, boolean adjustsFontSizeToFit) {
        view.getClass();
        view.setAdjustFontSizeToFit(adjustsFontSizeToFit);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        if (r4.equals("none") == false) goto L21;
     */
    @defpackage.dk8(name = "android_hyphenationFrequency")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setAndroidHyphenationFrequency$ReactAndroid_release(@org.jetbrains.annotations.NotNull com.facebook.react.views.text.ReactTextView r3, @org.jetbrains.annotations.Nullable java.lang.String r4) {
        /*
            r2 = this;
            r3.getClass()
            r2 = 0
            if (r4 == 0) goto L4d
            int r0 = r4.hashCode()
            r1 = -1039745817(0xffffffffc206bce7, float:-33.684475)
            if (r0 == r1) goto L31
            r1 = 3154575(0x30228f, float:4.420501E-39)
            if (r0 == r1) goto L23
            r1 = 3387192(0x33af38, float:4.746467E-39)
            if (r0 == r1) goto L1a
            goto L39
        L1a:
            java.lang.String r0 = "none"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L4d
            goto L39
        L23:
            java.lang.String r0 = "full"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L2c
            goto L39
        L2c:
            r2 = 2
            r3.setHyphenationFrequency(r2)
            return
        L31:
            java.lang.String r0 = "normal"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L48
        L39:
            java.lang.String r0 = "Invalid android_hyphenationFrequency: "
            java.lang.String r4 = r0.concat(r4)
            java.lang.String r0 = "ReactNative"
            defpackage.xi3.o(r0, r4)
            r3.setHyphenationFrequency(r2)
            return
        L48:
            r2 = 1
            r3.setHyphenationFrequency(r2)
            return
        L4d:
            r3.setHyphenationFrequency(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.ReactTextAnchorViewManager.setAndroidHyphenationFrequency$ReactAndroid_release(com.facebook.react.views.text.ReactTextView, java.lang.String):void");
    }

    @ek8(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor"})
    public final void setBorderColor$ReactAndroid_release(@NotNull ReactTextView view, int index, @Nullable Integer color) {
        view.getClass();
        lu0.o0(view, LogicalEdge.values()[index], color);
    }

    @ek8(defaultFloat = Float.NaN, names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius"})
    public final void setBorderRadius$ReactAndroid_release(@NotNull ReactTextView view, int index, float borderRadius) {
        view.getClass();
        lu0.p0(view, BorderRadiusProp.values()[index], Float.isNaN(borderRadius) ? null : new vq5(borderRadius, LengthPercentageType.POINT));
    }

    @dk8(name = "borderStyle")
    public final void setBorderStyle$ReactAndroid_release(@NotNull ReactTextView view, @Nullable String borderStyle) {
        BorderStyle borderStyleA;
        view.getClass();
        if (borderStyle == null) {
            borderStyleA = null;
        } else {
            BorderStyle.Companion.getClass();
            borderStyleA = sq0.a(borderStyle);
        }
        lu0.q0(view, borderStyleA);
    }

    @ek8(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth", "borderStartWidth", "borderEndWidth"})
    public final void setBorderWidth$ReactAndroid_release(@NotNull ReactTextView view, int index, float width) {
        view.getClass();
        lu0.r0(view, LogicalEdge.values()[index], Float.valueOf(width));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @dk8(name = "dataDetectorType")
    public final void setDataDetectorType$ReactAndroid_release(@NotNull ReactTextView view, @Nullable String type) {
        view.getClass();
        if (type != null) {
            switch (type.hashCode()) {
                case -1192969641:
                    if (type.equals("phoneNumber")) {
                        view.setLinkifyMask(4);
                        return;
                    }
                    break;
                case 96673:
                    if (type.equals("all")) {
                        view.setLinkifyMask(15);
                        return;
                    }
                    break;
                case 3321850:
                    if (type.equals("link")) {
                        view.setLinkifyMask(1);
                        return;
                    }
                    break;
                case 96619420:
                    if (type.equals("email")) {
                        view.setLinkifyMask(2);
                        return;
                    }
                    break;
            }
        }
        view.setLinkifyMask(0);
    }

    @dk8(defaultBoolean = false, name = "disabled")
    public final void setDisabled$ReactAndroid_release(@NotNull ReactTextView view, boolean disabled) {
        view.getClass();
        view.setEnabled(!disabled);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0013, code lost:
    
        if (r2.equals("tail") == false) goto L22;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @defpackage.dk8(name = "ellipsizeMode")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setEllipsizeMode$ReactAndroid_release(@org.jetbrains.annotations.NotNull com.facebook.react.views.text.ReactTextView r1, @org.jetbrains.annotations.Nullable java.lang.String r2) {
        /*
            r0 = this;
            r1.getClass()
            if (r2 == 0) goto L52
            int r0 = r2.hashCode()
            switch(r0) {
                case -1074341483: goto L33;
                case 3056464: goto L25;
                case 3198432: goto L16;
                case 3552336: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L3b
        Ld:
            java.lang.String r0 = "tail"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L52
            goto L3b
        L16:
            java.lang.String r0 = "head"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L1f
            goto L3b
        L1f:
            android.text.TextUtils$TruncateAt r0 = android.text.TextUtils.TruncateAt.START
            r1.setEllipsizeLocation(r0)
            return
        L25:
            java.lang.String r0 = "clip"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L2e
            goto L3b
        L2e:
            r0 = 0
            r1.setEllipsizeLocation(r0)
            return
        L33:
            java.lang.String r0 = "middle"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L4c
        L3b:
            java.lang.String r0 = "Invalid ellipsizeMode: "
            java.lang.String r0 = r0.concat(r2)
            java.lang.String r2 = "ReactNative"
            defpackage.xi3.o(r2, r0)
            android.text.TextUtils$TruncateAt r0 = android.text.TextUtils.TruncateAt.END
            r1.setEllipsizeLocation(r0)
            return
        L4c:
            android.text.TextUtils$TruncateAt r0 = android.text.TextUtils.TruncateAt.MIDDLE
            r1.setEllipsizeLocation(r0)
            return
        L52:
            android.text.TextUtils$TruncateAt r0 = android.text.TextUtils.TruncateAt.END
            r1.setEllipsizeLocation(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.ReactTextAnchorViewManager.setEllipsizeMode$ReactAndroid_release(com.facebook.react.views.text.ReactTextView, java.lang.String):void");
    }

    @dk8(name = TtmlNode.ATTR_TTS_FONT_SIZE)
    public final void setFontSize$ReactAndroid_release(@NotNull ReactTextView view, float fontSize) {
        view.getClass();
        view.setFontSize(fontSize);
    }

    @dk8(defaultBoolean = true, name = "includeFontPadding")
    public final void setIncludeFontPadding$ReactAndroid_release(@NotNull ReactTextView view, boolean includepad) {
        view.getClass();
        view.setIncludeFontPadding(includepad);
    }

    @dk8(defaultFloat = 0.0f, name = "letterSpacing")
    public final void setLetterSpacing$ReactAndroid_release(@NotNull ReactTextView view, float letterSpacing) {
        view.getClass();
        view.setLetterSpacing(letterSpacing);
    }

    @dk8(defaultInt = Integer.MAX_VALUE, name = "numberOfLines")
    public final void setNumberOfLines$ReactAndroid_release(@NotNull ReactTextView view, int numberOfLines) {
        view.getClass();
        view.setNumberOfLines(numberOfLines);
    }

    @dk8(name = "selectable")
    public final void setSelectable$ReactAndroid_release(@NotNull ReactTextView view, boolean isSelectable) {
        view.getClass();
        view.setTextIsSelectable(isSelectable);
    }

    @dk8(customType = "Color", name = "selectionColor")
    public final void setSelectionColor$ReactAndroid_release(@NotNull ReactTextView view, @Nullable Integer color) {
        int iB;
        view.getClass();
        if (color != null) {
            iB = color.intValue();
        } else {
            Context context = view.getContext();
            context.getClass();
            iB = qhc.B(context);
        }
        view.setHighlightColor(iB);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
    
        if (r3.equals(com.tiktok.util.TTConst.TRACK_TYPE_AUTO) == false) goto L22;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @defpackage.dk8(name = "textAlignVertical")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setTextAlignVertical$ReactAndroid_release(@org.jetbrains.annotations.NotNull com.facebook.react.views.text.ReactTextView r2, @org.jetbrains.annotations.Nullable java.lang.String r3) {
        /*
            r1 = this;
            r2.getClass()
            r1 = 0
            if (r3 == 0) goto L52
            int r0 = r3.hashCode()
            switch(r0) {
                case -1383228885: goto L35;
                case -1364013995: goto L26;
                case 115029: goto L17;
                case 3005871: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L3d
        Le:
            java.lang.String r0 = "auto"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L52
            goto L3d
        L17:
            java.lang.String r0 = "top"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L20
            goto L3d
        L20:
            r1 = 48
            r2.setGravityVertical(r1)
            return
        L26:
            java.lang.String r0 = "center"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L2f
            goto L3d
        L2f:
            r1 = 16
            r2.setGravityVertical(r1)
            return
        L35:
            java.lang.String r0 = "bottom"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4c
        L3d:
            java.lang.String r0 = "Invalid textAlignVertical: "
            java.lang.String r3 = r0.concat(r3)
            java.lang.String r0 = "ReactNative"
            defpackage.xi3.o(r0, r3)
            r2.setGravityVertical(r1)
            return
        L4c:
            r1 = 80
            r2.setGravityVertical(r1)
            return
        L52:
            r2.setGravityVertical(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.ReactTextAnchorViewManager.setTextAlignVertical$ReactAndroid_release(com.facebook.react.views.text.ReactTextView, java.lang.String):void");
    }
}
