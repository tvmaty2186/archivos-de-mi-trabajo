package com.newleaf.app.android.victor.notification;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.v10;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jm\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006*"}, d2 = {"Lcom/newleaf/app/android/victor/notification/ForegroundServiceItem;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "id", "", "type", "", "trigger_type", "style", "image_type", CampaignEx.JSON_KEY_IMAGE_URL, "title", "content", "button_text", "<init>", "(Ljava/lang/String;IIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getType", "()I", "getTrigger_type", "getStyle", "getImage_type", "getImage_url", "getTitle", "getContent", "getButton_text", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ForegroundServiceItem extends BaseBean {

    @Nullable
    private final String button_text;

    @Nullable
    private final String content;

    @Nullable
    private final String id;
    private final int image_type;

    @Nullable
    private final String image_url;
    private final int style;

    @Nullable
    private final String title;
    private final int trigger_type;
    private final int type;

    public ForegroundServiceItem(@Nullable String str, int i2, int i3, int i4, int i5, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.id = str;
        this.type = i2;
        this.trigger_type = i3;
        this.style = i4;
        this.image_type = i5;
        this.image_url = str2;
        this.title = str3;
        this.content = str4;
        this.button_text = str5;
    }

    public static /* synthetic */ ForegroundServiceItem copy$default(ForegroundServiceItem foregroundServiceItem, String str, int i2, int i3, int i4, int i5, String str2, String str3, String str4, String str5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = foregroundServiceItem.id;
        }
        if ((i6 & 2) != 0) {
            i2 = foregroundServiceItem.type;
        }
        if ((i6 & 4) != 0) {
            i3 = foregroundServiceItem.trigger_type;
        }
        if ((i6 & 8) != 0) {
            i4 = foregroundServiceItem.style;
        }
        if ((i6 & 16) != 0) {
            i5 = foregroundServiceItem.image_type;
        }
        if ((i6 & 32) != 0) {
            str2 = foregroundServiceItem.image_url;
        }
        if ((i6 & 64) != 0) {
            str3 = foregroundServiceItem.title;
        }
        if ((i6 & 128) != 0) {
            str4 = foregroundServiceItem.content;
        }
        if ((i6 & 256) != 0) {
            str5 = foregroundServiceItem.button_text;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str2;
        String str9 = str3;
        int i7 = i5;
        int i8 = i3;
        return foregroundServiceItem.copy(str, i2, i8, i4, i7, str8, str9, str6, str7);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTrigger_type() {
        return this.trigger_type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getImage_type() {
        return this.image_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getImage_url() {
        return this.image_url;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getButton_text() {
        return this.button_text;
    }

    @NotNull
    public final ForegroundServiceItem copy(@Nullable String id, int type, int trigger_type, int style, int image_type, @Nullable String image_url, @Nullable String title, @Nullable String content, @Nullable String button_text) {
        return new ForegroundServiceItem(id, type, trigger_type, style, image_type, image_url, title, content, button_text);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ForegroundServiceItem)) {
            return false;
        }
        ForegroundServiceItem foregroundServiceItem = (ForegroundServiceItem) other;
        return Intrinsics.b(this.id, foregroundServiceItem.id) && this.type == foregroundServiceItem.type && this.trigger_type == foregroundServiceItem.trigger_type && this.style == foregroundServiceItem.style && this.image_type == foregroundServiceItem.image_type && Intrinsics.b(this.image_url, foregroundServiceItem.image_url) && Intrinsics.b(this.title, foregroundServiceItem.title) && Intrinsics.b(this.content, foregroundServiceItem.content) && Intrinsics.b(this.button_text, foregroundServiceItem.button_text);
    }

    @Nullable
    public final String getButton_text() {
        return this.button_text;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    public final int getImage_type() {
        return this.image_type;
    }

    @Nullable
    public final String getImage_url() {
        return this.image_url;
    }

    public final int getStyle() {
        return this.style;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final int getTrigger_type() {
        return this.trigger_type;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.id;
        int iD = ij6.d(this.image_type, ij6.d(this.style, ij6.d(this.trigger_type, ij6.d(this.type, (str == null ? 0 : str.hashCode()) * 31, 31), 31), 31), 31);
        String str2 = this.image_url;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.content;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.button_text;
        return iHashCode3 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.id;
        int i2 = this.type;
        int i3 = this.trigger_type;
        int i4 = this.style;
        int i5 = this.image_type;
        String str2 = this.image_url;
        String str3 = this.title;
        String str4 = this.content;
        String str5 = this.button_text;
        StringBuilder sbL = v10.l(i2, "ForegroundServiceItem(id=", str, ", type=", ", trigger_type=");
        dv9.r(i3, i4, ", style=", ", image_type=", sbL);
        y02.p(i5, ", image_url=", str2, ", title=", sbL);
        dv9.x(sbL, str3, ", content=", str4, ", button_text=");
        return dv9.l(sbL, str5, ")");
    }
}
