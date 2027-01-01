package com.crazymaple.reelshort.novel.manager;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.js1;
import defpackage.qub;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/crazymaple/reelshort/novel/manager/ThemeColor;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "id", "", "bg_color", "", "text_color", "isSelected", "", "board_bg_type", "<init>", "(ILjava/lang/String;Ljava/lang/String;ZI)V", "getId", "()I", "getBg_color", "()Ljava/lang/String;", "getText_color", "()Z", "setSelected", "(Z)V", "getBoard_bg_type", "setBoard_bg_type", "(I)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "module_novel"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ThemeColor extends BaseBean {

    @NotNull
    private final String bg_color;
    private int board_bg_type;
    private final int id;
    private boolean isSelected;

    @NotNull
    private final String text_color;

    public ThemeColor(int i2, @NotNull String str, @NotNull String str2, boolean z, int i3) {
        str.getClass();
        str2.getClass();
        this.id = i2;
        this.bg_color = str;
        this.text_color = str2;
        this.isSelected = z;
        this.board_bg_type = i3;
    }

    public static /* synthetic */ ThemeColor copy$default(ThemeColor themeColor, int i2, String str, String str2, boolean z, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = themeColor.id;
        }
        if ((i4 & 2) != 0) {
            str = themeColor.bg_color;
        }
        if ((i4 & 4) != 0) {
            str2 = themeColor.text_color;
        }
        if ((i4 & 8) != 0) {
            z = themeColor.isSelected;
        }
        if ((i4 & 16) != 0) {
            i3 = themeColor.board_bg_type;
        }
        int i5 = i3;
        String str3 = str2;
        return themeColor.copy(i2, str, str3, z, i5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBg_color() {
        return this.bg_color;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText_color() {
        return this.text_color;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getBoard_bg_type() {
        return this.board_bg_type;
    }

    @NotNull
    public final ThemeColor copy(int id, @NotNull String bg_color, @NotNull String text_color, boolean isSelected, int board_bg_type) {
        bg_color.getClass();
        text_color.getClass();
        return new ThemeColor(id, bg_color, text_color, isSelected, board_bg_type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThemeColor)) {
            return false;
        }
        ThemeColor themeColor = (ThemeColor) other;
        return this.id == themeColor.id && Intrinsics.b(this.bg_color, themeColor.bg_color) && Intrinsics.b(this.text_color, themeColor.text_color) && this.isSelected == themeColor.isSelected && this.board_bg_type == themeColor.board_bg_type;
    }

    @NotNull
    public final String getBg_color() {
        return this.bg_color;
    }

    public final int getBoard_bg_type() {
        return this.board_bg_type;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getText_color() {
        return this.text_color;
    }

    public int hashCode() {
        return Integer.hashCode(this.board_bg_type) + qub.a(y02.d(y02.d(Integer.hashCode(this.id) * 31, 31, this.bg_color), 31, this.text_color), 31, this.isSelected);
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setBoard_bg_type(int i2) {
        this.board_bg_type = i2;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    @NotNull
    public String toString() {
        int i2 = this.id;
        String str = this.bg_color;
        String str2 = this.text_color;
        boolean z = this.isSelected;
        int i3 = this.board_bg_type;
        StringBuilder sbN = dv9.n(i2, "ThemeColor(id=", ", bg_color=", str, ", text_color=");
        dv9.y(sbN, str2, ", isSelected=", z, ", board_bg_type=");
        return js1.k(sbN, ")", i3);
    }

    public /* synthetic */ ThemeColor(int i2, String str, String str2, boolean z, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, str, str2, (i4 & 8) != 0 ? false : z, (i4 & 16) != 0 ? 0 : i3);
    }
}
