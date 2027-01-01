package com.newleaf.app.android.victor.bean;

import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/bean/PurchaseButtonStyle;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "<init>", "()V", "button_color", "", "getButton_color", "()Ljava/lang/String;", "setButton_color", "(Ljava/lang/String;)V", "text_color", "getText_color", "setText_color", "text", "getText", "setText", RewardPlus.ICON, "getIcon", "setIcon", "left_icon", "getLeft_icon", "setLeft_icon", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PurchaseButtonStyle extends BaseBean {

    @Nullable
    private String button_color = "";

    @Nullable
    private String text_color = "";

    @Nullable
    private String text = "";

    @Nullable
    private String icon = "";

    @Nullable
    private String left_icon = "";

    @Nullable
    public final String getButton_color() {
        return this.button_color;
    }

    @Nullable
    public final String getIcon() {
        return this.icon;
    }

    @Nullable
    public final String getLeft_icon() {
        return this.left_icon;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    @Nullable
    public final String getText_color() {
        return this.text_color;
    }

    public final void setButton_color(@Nullable String str) {
        this.button_color = str;
    }

    public final void setIcon(@Nullable String str) {
        this.icon = str;
    }

    public final void setLeft_icon(@Nullable String str) {
        this.left_icon = str;
    }

    public final void setText(@Nullable String str) {
        this.text = str;
    }

    public final void setText_color(@Nullable String str) {
        this.text_color = str;
    }
}
