package com.cicada.player.utils.webVtt;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class WebVttHeader {
    VttCssStyle mDefaultStyle = new VttCssStyle();
    Map<String, VttCssStyle> mStyleMap = new HashMap();
    Map<String, VttRegion> mRegionMap = new HashMap();

    public Object getDefaultStyle() {
        return this.mDefaultStyle;
    }

    public VttRegion getRegion(String str) {
        return this.mRegionMap.get(str);
    }

    public Object getRegionMap() {
        return this.mRegionMap;
    }

    public VttCssStyle getStyle(String str) {
        return this.mStyleMap.get(str);
    }

    public Object getStyleMap() {
        return this.mStyleMap;
    }

    public void setDefaultStyle(Object obj) {
        this.mDefaultStyle = (VttCssStyle) obj;
    }

    public void setRegionMap(Object obj) {
        this.mRegionMap = (Map) obj;
    }

    public void setStyleMap(Object obj) {
        this.mStyleMap = (Map) obj;
    }
}
