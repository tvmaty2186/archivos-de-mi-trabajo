package com.google.ads.interactivemedia.v3.impl.data.customui;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.api.customui.UiFallbackImage;
import com.google.ads.interactivemedia.v3.api.customui.UiImage;
import com.google.ads.interactivemedia.v3.api.customui.UiVastIcon;
import com.google.ads.interactivemedia.v3.internal.zzpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class UiVastIconImpl extends UiIconImpl implements UiVastIcon {
    private List<UiFallbackImage> fallbackImages;
    private String program;
    private zzpl<String> xPosition;
    private zzpl<String> yPosition;

    public UiVastIconImpl(@NonNull String str, boolean z, @NonNull UiImage uiImage, boolean z2, @NonNull String str2, @NonNull List<UiFallbackImage> list, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        super(str, z, uiImage, z2, str3);
        this.program = "";
        this.xPosition = zzpl.zzf();
        this.yPosition = zzpl.zzf();
        this.program = str2;
        this.fallbackImages = list;
        this.xPosition = zzpl.zzh(str4);
        this.yPosition = zzpl.zzh(str5);
    }

    @NonNull
    public static UiVastIconImpl createFromJavaScriptMessage(@NonNull JavaScriptUiVastIconData javaScriptUiVastIconData) {
        ArrayList arrayList = new ArrayList();
        Iterator<JavaScriptUiFallbackImageData> it = javaScriptUiVastIconData.fallbackImages().iterator();
        while (it.hasNext()) {
            arrayList.add(UiFallbackImageImpl.createFromJavaScriptMessage(it.next()));
        }
        return new UiVastIconImpl(javaScriptUiVastIconData.id(), javaScriptUiVastIconData.required(), UiImageImpl.createFromJavaScriptMessage(javaScriptUiVastIconData.image()), javaScriptUiVastIconData.clickable(), javaScriptUiVastIconData.program(), arrayList, javaScriptUiVastIconData.clickUrl(), javaScriptUiVastIconData.xPosition(), javaScriptUiVastIconData.yPosition());
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiVastIcon
    @NonNull
    public List<UiFallbackImage> getFallbackImages() {
        return this.fallbackImages;
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiVastIcon
    @NonNull
    public String getProgram() {
        return this.program;
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiVastIcon
    @Nullable
    public String getXPosition() {
        return (String) this.xPosition.zzd();
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiVastIcon
    @Nullable
    public String getYPosition() {
        return (String) this.yPosition.zzd();
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiVastIcon
    public void setFallbackImages(@NonNull List<UiFallbackImage> list) {
        this.fallbackImages = list;
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiVastIcon
    public void setProgram(@NonNull String str) {
        this.program = str;
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiVastIcon
    public void setXPosition(@NonNull String str) {
        this.xPosition = zzpl.zzh(str);
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiVastIcon
    public void setYPosition(@NonNull String str) {
        this.yPosition = zzpl.zzh(str);
    }
}
