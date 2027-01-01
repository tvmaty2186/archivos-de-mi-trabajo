package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.s42;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR$\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010 \u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0006\u001a\u0004\b!\u0010\b\"\u0004\b\"\u0010\nR$\u0010#\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR$\u0010&\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0006\u001a\u0004\b'\u0010\b\"\u0004\b(\u0010\nR$\u0010*\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00101\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u00107\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00102\u001a\u0004\b8\u00104\"\u0004\b9\u00106R$\u0010:\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u00102\u001a\u0004\b;\u00104\"\u0004\b<\u00106R$\u0010=\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010+\u001a\u0004\b>\u0010-\"\u0004\b?\u0010/R$\u0010@\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010+\u001a\u0004\bA\u0010-\"\u0004\bB\u0010/R$\u0010C\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u00102\u001a\u0004\bD\u00104\"\u0004\bE\u00106¨\u0006F"}, d2 = {"Lcom/newleaf/app/android/victor/bean/SimpleBookInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "<init>", "()V", "", "book_id", "Ljava/lang/String;", "getBook_id", "()Ljava/lang/String;", "setBook_id", "(Ljava/lang/String;)V", "t_book_id", "getT_book_id", "setT_book_id", "pop_title", "getPop_title", "setPop_title", "book_pic", "getBook_pic", "setBook_pic", "pop_copywriting", "getPop_copywriting", "setPop_copywriting", "button_title", "getButton_title", "setButton_title", "", "is_collect", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "set_collect", "(Ljava/lang/Integer;)V", "chapter_id", "getChapter_id", "setChapter_id", "book_type", "getBook_type", "setBook_type", "book_name", "getBook_name", "setBook_name", "Ls42;", "deepLinkParams", "Ls42;", "getDeepLinkParams", "()Ls42;", "setDeepLinkParams", "(Ls42;)V", "Lcom/newleaf/app/android/victor/bean/AppLinkDetail;", "clipboardLinkParams", "Lcom/newleaf/app/android/victor/bean/AppLinkDetail;", "getClipboardLinkParams", "()Lcom/newleaf/app/android/victor/bean/AppLinkDetail;", "setClipboardLinkParams", "(Lcom/newleaf/app/android/victor/bean/AppLinkDetail;)V", "customLinkParams", "getCustomLinkParams", "setCustomLinkParams", "googleUacLinkParams", "getGoogleUacLinkParams", "setGoogleUacLinkParams", "applovinParams", "getApplovinParams", "setApplovinParams", "appLinkParams", "getAppLinkParams", "setAppLinkParams", "googleRefferrerParam", "getGoogleRefferrerParam", "setGoogleRefferrerParam", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SimpleBookInfo extends BaseBean {

    @Nullable
    private s42 appLinkParams;

    @Nullable
    private s42 applovinParams;

    @Nullable
    private AppLinkDetail clipboardLinkParams;

    @Nullable
    private AppLinkDetail customLinkParams;

    @Nullable
    private s42 deepLinkParams;

    @Nullable
    private AppLinkDetail googleRefferrerParam;

    @Nullable
    private AppLinkDetail googleUacLinkParams;

    @Nullable
    private String book_id = "";

    @Nullable
    private String t_book_id = "";

    @Nullable
    private String pop_title = "";

    @Nullable
    private String book_pic = "";

    @Nullable
    private String pop_copywriting = "";

    @Nullable
    private String button_title = "";

    @Nullable
    private Integer is_collect = 0;

    @Nullable
    private String chapter_id = "";

    @Nullable
    private Integer book_type = 1;

    @Nullable
    private String book_name = "";

    @Nullable
    public final s42 getAppLinkParams() {
        return this.appLinkParams;
    }

    @Nullable
    public final s42 getApplovinParams() {
        return this.applovinParams;
    }

    @Nullable
    public final String getBook_id() {
        return this.book_id;
    }

    @Nullable
    public final String getBook_name() {
        return this.book_name;
    }

    @Nullable
    public final String getBook_pic() {
        return this.book_pic;
    }

    @Nullable
    public final Integer getBook_type() {
        return this.book_type;
    }

    @Nullable
    public final String getButton_title() {
        return this.button_title;
    }

    @Nullable
    public final String getChapter_id() {
        return this.chapter_id;
    }

    @Nullable
    public final AppLinkDetail getClipboardLinkParams() {
        return this.clipboardLinkParams;
    }

    @Nullable
    public final AppLinkDetail getCustomLinkParams() {
        return this.customLinkParams;
    }

    @Nullable
    public final s42 getDeepLinkParams() {
        return this.deepLinkParams;
    }

    @Nullable
    public final AppLinkDetail getGoogleRefferrerParam() {
        return this.googleRefferrerParam;
    }

    @Nullable
    public final AppLinkDetail getGoogleUacLinkParams() {
        return this.googleUacLinkParams;
    }

    @Nullable
    public final String getPop_copywriting() {
        return this.pop_copywriting;
    }

    @Nullable
    public final String getPop_title() {
        return this.pop_title;
    }

    @Nullable
    public final String getT_book_id() {
        return this.t_book_id;
    }

    @Nullable
    /* JADX INFO: renamed from: is_collect, reason: from getter */
    public final Integer getIs_collect() {
        return this.is_collect;
    }

    public final void setAppLinkParams(@Nullable s42 s42Var) {
        this.appLinkParams = s42Var;
    }

    public final void setApplovinParams(@Nullable s42 s42Var) {
        this.applovinParams = s42Var;
    }

    public final void setBook_id(@Nullable String str) {
        this.book_id = str;
    }

    public final void setBook_name(@Nullable String str) {
        this.book_name = str;
    }

    public final void setBook_pic(@Nullable String str) {
        this.book_pic = str;
    }

    public final void setBook_type(@Nullable Integer num) {
        this.book_type = num;
    }

    public final void setButton_title(@Nullable String str) {
        this.button_title = str;
    }

    public final void setChapter_id(@Nullable String str) {
        this.chapter_id = str;
    }

    public final void setClipboardLinkParams(@Nullable AppLinkDetail appLinkDetail) {
        this.clipboardLinkParams = appLinkDetail;
    }

    public final void setCustomLinkParams(@Nullable AppLinkDetail appLinkDetail) {
        this.customLinkParams = appLinkDetail;
    }

    public final void setDeepLinkParams(@Nullable s42 s42Var) {
        this.deepLinkParams = s42Var;
    }

    public final void setGoogleRefferrerParam(@Nullable AppLinkDetail appLinkDetail) {
        this.googleRefferrerParam = appLinkDetail;
    }

    public final void setGoogleUacLinkParams(@Nullable AppLinkDetail appLinkDetail) {
        this.googleUacLinkParams = appLinkDetail;
    }

    public final void setPop_copywriting(@Nullable String str) {
        this.pop_copywriting = str;
    }

    public final void setPop_title(@Nullable String str) {
        this.pop_title = str;
    }

    public final void setT_book_id(@Nullable String str) {
        this.t_book_id = str;
    }

    public final void set_collect(@Nullable Integer num) {
        this.is_collect = num;
    }
}
