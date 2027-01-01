package com.newleaf.app.android.victor.bean;

import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.lc8;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 02\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\"\u0010\u001d\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R\"\u0010 \u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0015\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010\u0019R\"\u0010#\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0015\u001a\u0004\b$\u0010\u0017\"\u0004\b%\u0010\u0019R$\u0010&\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0006\u001a\u0004\b'\u0010\b\"\u0004\b(\u0010\nR$\u0010*\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00062"}, d2 = {"Lcom/newleaf/app/android/victor/bean/PurchaseItem;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "<init>", "()V", "", "name", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "text", "getText", "setText", "jump_url", "getJump_url", "setJump_url", RewardPlus.ICON, "getIcon", "", "type", "I", "getType", "()I", "setType", "(I)V", "report_channel", "getReport_channel", "setReport_channel", "use_type", "getUse_type", "setUse_type", "payType", "getPayType", "setPayType", "can_off", "getCan_off", "setCan_off", "button_color", "getButton_color", "setButton_color", "Lcom/newleaf/app/android/victor/bean/PurchaseButtonStyle;", "button_style", "Lcom/newleaf/app/android/victor/bean/PurchaseButtonStyle;", "getButton_style", "()Lcom/newleaf/app/android/victor/bean/PurchaseButtonStyle;", "setButton_style", "(Lcom/newleaf/app/android/victor/bean/PurchaseButtonStyle;)V", "Companion", "lc8", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PurchaseItem extends BaseBean {

    @NotNull
    public static final lc8 Companion = new lc8();
    private static final int NATIVE = 1;
    private static final int WEB_CHECKOUT = 2;
    private static final int WEB_SPECIFIC = 3;

    @Nullable
    private PurchaseButtonStyle button_style;
    private int can_off;
    private int report_channel;
    private int type;
    private int use_type;

    @Nullable
    private String name = "";

    @Nullable
    private String text = "";

    @Nullable
    private String jump_url = "";

    @Nullable
    private final String icon = "";
    private int payType = 1;

    @Nullable
    private String button_color = "";

    @Nullable
    public final String getButton_color() {
        return this.button_color;
    }

    @Nullable
    public final PurchaseButtonStyle getButton_style() {
        return this.button_style;
    }

    public final int getCan_off() {
        return this.can_off;
    }

    @Nullable
    public final String getIcon() {
        return this.icon;
    }

    @Nullable
    public final String getJump_url() {
        return this.jump_url;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final int getPayType() {
        return this.payType;
    }

    public final int getReport_channel() {
        return this.report_channel;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    public final int getType() {
        return this.type;
    }

    public final int getUse_type() {
        return this.use_type;
    }

    public final void setButton_color(@Nullable String str) {
        this.button_color = str;
    }

    public final void setButton_style(@Nullable PurchaseButtonStyle purchaseButtonStyle) {
        this.button_style = purchaseButtonStyle;
    }

    public final void setCan_off(int i2) {
        this.can_off = i2;
    }

    public final void setJump_url(@Nullable String str) {
        this.jump_url = str;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    public final void setPayType(int i2) {
        this.payType = i2;
    }

    public final void setReport_channel(int i2) {
        this.report_channel = i2;
    }

    public final void setText(@Nullable String str) {
        this.text = str;
    }

    public final void setType(int i2) {
        this.type = i2;
    }

    public final void setUse_type(int i2) {
        this.use_type = i2;
    }
}
