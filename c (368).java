package com.mbridge.msdk.config.dynamic;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.sdk.AppLovinMediationProvider;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.mbridge.msdk.dycreator.utils.e;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ij6;
import java.lang.ref.SoftReference;
import java.lang.reflect.Field;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static volatile c d;
    private SoftReference<HashMap<String, com.mbridge.msdk.config.dynamic.utils.c>> a;
    private Context b = com.mbridge.msdk.foundation.controller.c.n().d();
    private HashMap<String, com.mbridge.msdk.config.dynamic.utils.c> c;

    private c() {
        d();
    }

    private void d() {
        HashMap<String, com.mbridge.msdk.config.dynamic.utils.c> map = new HashMap<>();
        this.c = map;
        map.put("id", com.mbridge.msdk.config.dynamic.utils.c.id);
        this.c.put("background", com.mbridge.msdk.config.dynamic.utils.c.background);
        this.c.put("visibility", com.mbridge.msdk.config.dynamic.utils.c.visibility);
        this.c.put("contentDescription", com.mbridge.msdk.config.dynamic.utils.c.contentDescription);
        this.c.put("padding", com.mbridge.msdk.config.dynamic.utils.c.padding);
        this.c.put("paddingTop", com.mbridge.msdk.config.dynamic.utils.c.paddingTop);
        this.c.put("paddingBottom", com.mbridge.msdk.config.dynamic.utils.c.paddingBottom);
        this.c.put("paddingLeft", com.mbridge.msdk.config.dynamic.utils.c.paddingLeft);
        this.c.put("paddingRight", com.mbridge.msdk.config.dynamic.utils.c.paddingRight);
        this.c.put("paddingStart", com.mbridge.msdk.config.dynamic.utils.c.paddingStart);
        this.c.put("paddingEnd", com.mbridge.msdk.config.dynamic.utils.c.paddingEnd);
        this.c.put("layout_margin", com.mbridge.msdk.config.dynamic.utils.c.layout_margin);
        this.c.put("layout_marginTop", com.mbridge.msdk.config.dynamic.utils.c.layout_marginTop);
        this.c.put("layout_marginBottom", com.mbridge.msdk.config.dynamic.utils.c.layout_marginBottom);
        this.c.put("layout_marginLeft", com.mbridge.msdk.config.dynamic.utils.c.layout_marginLeft);
        this.c.put("layout_marginRight", com.mbridge.msdk.config.dynamic.utils.c.layout_marginRight);
        this.c.put("layout_marginStart", com.mbridge.msdk.config.dynamic.utils.c.layout_marginStart);
        this.c.put("layout_marginEnd", com.mbridge.msdk.config.dynamic.utils.c.layout_marginEnd);
        this.c.put("alpha", com.mbridge.msdk.config.dynamic.utils.c.alpha);
        this.c.put(TJAdUnitConstants.String.ROTATION, com.mbridge.msdk.config.dynamic.utils.c.rotation);
        this.c.put("scaleX", com.mbridge.msdk.config.dynamic.utils.c.scaleX);
        this.c.put("scaleY", com.mbridge.msdk.config.dynamic.utils.c.scaleY);
        this.c.put("translationX", com.mbridge.msdk.config.dynamic.utils.c.translationX);
        this.c.put("translationY", com.mbridge.msdk.config.dynamic.utils.c.translationY);
        this.c.put("tag", com.mbridge.msdk.config.dynamic.utils.c.tag);
        this.c.put("text", com.mbridge.msdk.config.dynamic.utils.c.text);
        this.c.put("textColor", com.mbridge.msdk.config.dynamic.utils.c.textColor);
        this.c.put("textSize", com.mbridge.msdk.config.dynamic.utils.c.textSize);
        this.c.put("textStyle", com.mbridge.msdk.config.dynamic.utils.c.textStyle);
        this.c.put("maxLines", com.mbridge.msdk.config.dynamic.utils.c.maxLines);
        this.c.put("minLines", com.mbridge.msdk.config.dynamic.utils.c.minLines);
        this.c.put("lines", com.mbridge.msdk.config.dynamic.utils.c.lines);
        this.c.put("ellipsize", com.mbridge.msdk.config.dynamic.utils.c.ellipsize);
        this.c.put("gravity", com.mbridge.msdk.config.dynamic.utils.c.gravity);
        this.c.put("drawablePadding", com.mbridge.msdk.config.dynamic.utils.c.drawablePadding);
        this.c.put("drawableStart", com.mbridge.msdk.config.dynamic.utils.c.drawableStart);
        this.c.put("drawableEnd", com.mbridge.msdk.config.dynamic.utils.c.drawableEnd);
        this.c.put("drawableTop", com.mbridge.msdk.config.dynamic.utils.c.drawableTop);
        this.c.put("drawableBottom", com.mbridge.msdk.config.dynamic.utils.c.drawableBottom);
        this.c.put("singleLine", com.mbridge.msdk.config.dynamic.utils.c.singleLine);
        this.c.put("marqueeRepeatLimit", com.mbridge.msdk.config.dynamic.utils.c.marqueeRepeatLimit);
        this.c.put("includeFontPadding", com.mbridge.msdk.config.dynamic.utils.c.includeFontPadding);
        this.c.put("lineSpacingExtra", com.mbridge.msdk.config.dynamic.utils.c.lineSpacingExtra);
        this.c.put("lineSpacingMultiplier", com.mbridge.msdk.config.dynamic.utils.c.lineSpacingMultiplier);
        this.c.put("hint", com.mbridge.msdk.config.dynamic.utils.c.hint);
        this.c.put("inputType", com.mbridge.msdk.config.dynamic.utils.c.inputType);
        this.c.put("maxLength", com.mbridge.msdk.config.dynamic.utils.c.maxLength);
        this.c.put("textIsSelectable", com.mbridge.msdk.config.dynamic.utils.c.textIsSelectable);
        this.c.put("cursorVisible", com.mbridge.msdk.config.dynamic.utils.c.cursorVisible);
        this.c.put("backgroundTint", com.mbridge.msdk.config.dynamic.utils.c.backgroundTint);
        this.c.put("allCaps", com.mbridge.msdk.config.dynamic.utils.c.allCaps);
        this.c.put("src", com.mbridge.msdk.config.dynamic.utils.c.src);
        this.c.put("scaleType", com.mbridge.msdk.config.dynamic.utils.c.scaleType);
        this.c.put("adjustViewBounds", com.mbridge.msdk.config.dynamic.utils.c.adjustViewBounds);
        this.c.put("maxWidth", com.mbridge.msdk.config.dynamic.utils.c.maxWidth);
        this.c.put("maxHeight", com.mbridge.msdk.config.dynamic.utils.c.maxHeight);
        this.c.put("tint", com.mbridge.msdk.config.dynamic.utils.c.tint);
        this.c.put("divider", com.mbridge.msdk.config.dynamic.utils.c.divider);
        this.c.put("dividerHeight", com.mbridge.msdk.config.dynamic.utils.c.dividerHeight);
        this.c.put("scrollbars", com.mbridge.msdk.config.dynamic.utils.c.scrollbars);
        this.c.put("listSelector", com.mbridge.msdk.config.dynamic.utils.c.listSelector);
        this.c.put("stackFromBottom", com.mbridge.msdk.config.dynamic.utils.c.stackFromBottom);
        this.c.put("transcriptMode", com.mbridge.msdk.config.dynamic.utils.c.transcriptMode);
        this.c.put("numColumns", com.mbridge.msdk.config.dynamic.utils.c.numColumns);
        this.c.put("verticalSpacing", com.mbridge.msdk.config.dynamic.utils.c.verticalSpacing);
        this.c.put("horizontalSpacing", com.mbridge.msdk.config.dynamic.utils.c.horizontalSpacing);
        this.c.put("stretchMode", com.mbridge.msdk.config.dynamic.utils.c.stretchMode);
        this.c.put("columnWidth", com.mbridge.msdk.config.dynamic.utils.c.columnWidth);
        this.c.put("fillViewport", com.mbridge.msdk.config.dynamic.utils.c.fillViewport);
        this.c.put("scrollbarStyle", com.mbridge.msdk.config.dynamic.utils.c.scrollbarStyle);
        this.c.put(TJAdUnitConstants.String.ORIENTATION, com.mbridge.msdk.config.dynamic.utils.c.orientation);
        this.c.put("weightSum", com.mbridge.msdk.config.dynamic.utils.c.weightSum);
        this.c.put("baselineAligned", com.mbridge.msdk.config.dynamic.utils.c.baselineAligned);
        this.c.put("measureWithLargestChild", com.mbridge.msdk.config.dynamic.utils.c.measureWithLargestChild);
        this.c.put("ignoreGravity", com.mbridge.msdk.config.dynamic.utils.c.ignoreGravity);
        this.c.put("foreground", com.mbridge.msdk.config.dynamic.utils.c.foreground);
        this.c.put("foregroundGravity", com.mbridge.msdk.config.dynamic.utils.c.foregroundGravity);
        this.c.put("measureAllChildren", com.mbridge.msdk.config.dynamic.utils.c.measureAllChildren);
        this.c.put("style", com.mbridge.msdk.config.dynamic.utils.c.style);
        this.c.put("progress", com.mbridge.msdk.config.dynamic.utils.c.progress);
        this.c.put(AppLovinMediationProvider.MAX, com.mbridge.msdk.config.dynamic.utils.c.max);
        this.c.put("progressDrawable", com.mbridge.msdk.config.dynamic.utils.c.progressDrawable);
    }

    public int a(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            int iIndexOf = str.indexOf(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);
            int iIndexOf2 = str.indexOf("s");
            if (iIndexOf == -1) {
                iIndexOf = iIndexOf2;
            }
            int i2 = Integer.parseInt(str.substring(0, iIndexOf));
            if (str.contains(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D)) {
                return e.a(this.b, i2);
            }
            str.contains("s");
            return i2;
        }
    }

    public HashMap b() {
        SoftReference<HashMap<String, com.mbridge.msdk.config.dynamic.utils.c>> softReference = this.a;
        if (softReference == null || softReference.get() == null) {
            HashMap map = new HashMap(45);
            map.put("layout_width", com.mbridge.msdk.config.dynamic.utils.c.layout_width);
            map.put("layout_height", com.mbridge.msdk.config.dynamic.utils.c.layout_height);
            map.put(TJAdUnitConstants.String.ORIENTATION, com.mbridge.msdk.config.dynamic.utils.c.orientation);
            map.put("layout_centerHorizontal", com.mbridge.msdk.config.dynamic.utils.c.layout_centerHorizontal);
            map.put("layout_centerVertical", com.mbridge.msdk.config.dynamic.utils.c.layout_centerVertical);
            map.put("layout_marginLeft", com.mbridge.msdk.config.dynamic.utils.c.layout_marginLeft);
            map.put("layout_marginRight", com.mbridge.msdk.config.dynamic.utils.c.layout_marginRight);
            map.put("layout_margin", com.mbridge.msdk.config.dynamic.utils.c.layout_margin);
            map.put("layout_gravity", com.mbridge.msdk.config.dynamic.utils.c.layout_gravity);
            map.put("layout_alignParentRight", com.mbridge.msdk.config.dynamic.utils.c.layout_alignParentRight);
            map.put("layout_weight", com.mbridge.msdk.config.dynamic.utils.c.layout_weight);
            map.put("contentDescription", com.mbridge.msdk.config.dynamic.utils.c.contentDescription);
            map.put("gravity", com.mbridge.msdk.config.dynamic.utils.c.gravity);
            map.put("id", com.mbridge.msdk.config.dynamic.utils.c.id);
            map.put("layout_below", com.mbridge.msdk.config.dynamic.utils.c.layout_below);
            map.put("layout_above", com.mbridge.msdk.config.dynamic.utils.c.layout_above);
            map.put("layout_toLeftOf", com.mbridge.msdk.config.dynamic.utils.c.layout_toLeftOf);
            map.put("layout_toRightOf", com.mbridge.msdk.config.dynamic.utils.c.layout_toRightOf);
            map.put("layout_toEndOf", com.mbridge.msdk.config.dynamic.utils.c.layout_toEndOf);
            map.put("background", com.mbridge.msdk.config.dynamic.utils.c.background);
            map.put("layout_marginTop", com.mbridge.msdk.config.dynamic.utils.c.layout_marginTop);
            map.put("layout_marginBottom", com.mbridge.msdk.config.dynamic.utils.c.layout_marginBottom);
            map.put("layout_marginStart", com.mbridge.msdk.config.dynamic.utils.c.layout_marginStart);
            map.put("layout_marginEnd", com.mbridge.msdk.config.dynamic.utils.c.layout_marginEnd);
            map.put("layout_alignParentBottom", com.mbridge.msdk.config.dynamic.utils.c.layout_alignParentBottom);
            map.put("layout_alignParentTop", com.mbridge.msdk.config.dynamic.utils.c.layout_alignParentTop);
            map.put("layout_alignParentLeft", com.mbridge.msdk.config.dynamic.utils.c.layout_alignParentLeft);
            map.put("layout_alignWithParentIfMissing", com.mbridge.msdk.config.dynamic.utils.c.layout_alignWithParentIfMissing);
            map.put("layout_alignTop", com.mbridge.msdk.config.dynamic.utils.c.layout_alignTop);
            map.put("layout_alignBottom", com.mbridge.msdk.config.dynamic.utils.c.layout_alignBottom);
            map.put("layout_alignLeft", com.mbridge.msdk.config.dynamic.utils.c.layout_alignLeft);
            map.put("layout_alignRight", com.mbridge.msdk.config.dynamic.utils.c.layout_alignRight);
            map.put("layout_centerInParent", com.mbridge.msdk.config.dynamic.utils.c.layout_centerInParent);
            map.put("layout_alignParentEnd", com.mbridge.msdk.config.dynamic.utils.c.layout_alignParentEnd);
            this.a = new SoftReference<>(map);
        }
        return this.a.get();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public int c(String str) {
        int i2;
        try {
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            int i3 = 0;
            for (String str2 : str.split("\\|")) {
                String lowerCase = str2.toLowerCase();
                switch (lowerCase.hashCode()) {
                    case -1633016142:
                        if (lowerCase.equals("fill_vertical")) {
                            i2 = 112;
                            break;
                        }
                        break;
                    case -1383228885:
                        if (lowerCase.equals("bottom")) {
                            i2 = 80;
                            break;
                        }
                        break;
                    case -1364013995:
                        if (lowerCase.equals(TtmlNode.CENTER)) {
                            i2 = 17;
                            break;
                        }
                        break;
                    case -483365792:
                        if (lowerCase.equals("fill_horizontal")) {
                            i2 = 7;
                            break;
                        }
                        break;
                    case -348726240:
                        if (lowerCase.equals("center_vertical")) {
                            i2 = 16;
                            break;
                        }
                        break;
                    case 100571:
                        if (lowerCase.equals(TtmlNode.END)) {
                            i2 = 8388613;
                            break;
                        }
                        break;
                    case 115029:
                        if (lowerCase.equals("top")) {
                            i2 = 48;
                            break;
                        }
                        break;
                    case 3143043:
                        if (lowerCase.equals("fill")) {
                            i2 = Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
                            break;
                        }
                        break;
                    case 3317767:
                        if (lowerCase.equals(TtmlNode.LEFT)) {
                            i2 = 3;
                            break;
                        }
                        break;
                    case 108511772:
                        if (lowerCase.equals(TtmlNode.RIGHT)) {
                            i2 = 5;
                            break;
                        }
                        break;
                    case 109757538:
                        if (lowerCase.equals("start")) {
                            i2 = 8388611;
                            break;
                        }
                        break;
                    case 1063616078:
                        if (lowerCase.equals("center_horizontal")) {
                            i2 = 1;
                            break;
                        }
                        break;
                    default:
                        continue;
                        break;
                }
                i3 |= i2;
            }
            return i3;
        } catch (Exception e) {
            q0.b("ComponentResource", e.getMessage());
            return 0;
        }
    }

    public int e(String str) {
        try {
            if (!TextUtils.isEmpty(str) && str.startsWith(SubSlotAdStatusManager.SPLIT_S)) {
                return Color.parseColor(str);
            }
            return 0;
        } catch (Exception e) {
            q0.b("ComponentResource", e.getMessage());
            return 0;
        }
    }

    public static c a() {
        if (d == null) {
            synchronized (c.class) {
                try {
                    if (d == null) {
                        d = new c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public int a(String str, String str2) {
        if (this.b == null) {
            return 0;
        }
        try {
            Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
            String strI = com.mbridge.msdk.foundation.controller.c.n().i();
            if (TextUtils.isEmpty(strI)) {
                strI = this.b.getPackageName();
            }
            return contextD.getResources().getIdentifier(str2, str, strI);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public View a(String str, ViewGroup viewGroup, com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar) {
        if (this.b != null) {
            try {
                return new b(this.b, aVar).a(str, viewGroup);
            } catch (Exception e) {
                q0.b("ComponentResource", e.getMessage());
            }
        }
        return null;
    }

    public HashMap<String, com.mbridge.msdk.config.dynamic.utils.c> c() {
        return this.c;
    }

    public int b(String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith("@color/")) {
            return 0;
        }
        return this.b.getResources().getColor(a(TtmlNode.ATTR_TTS_COLOR, str.substring(7)));
    }

    public int d(String str) {
        if (this.b == null) {
            return 0;
        }
        String strI = com.mbridge.msdk.foundation.controller.c.n().i();
        if (TextUtils.isEmpty(strI)) {
            strI = this.b.getPackageName();
        }
        StringBuilder sbS = ij6.s(strI, ".R$");
        String[] strArrSplit = str.split("\\.");
        sbS.append(strArrSplit[1]);
        try {
            Class<?> cls = Class.forName(sbS.toString());
            Object objNewInstance = cls.newInstance();
            Field declaredField = cls.getDeclaredField(strArrSplit[2]);
            declaredField.setAccessible(true);
            return ((Integer) declaredField.get(objNewInstance)).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}
