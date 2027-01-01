package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J-\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/newleaf/app/android/victor/bean/DeleteAccoutInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "delete_switch", "", "title", "", "content", "", "<init>", "(ZLjava/lang/String;Ljava/util/List;)V", "getDelete_switch", "()Z", "setDelete_switch", "(Z)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getContent", "()Ljava/util/List;", "setContent", "(Ljava/util/List;)V", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeleteAccoutInfo extends BaseBean {

    @NotNull
    private List<String> content;
    private boolean delete_switch;

    @NotNull
    private String title;

    public DeleteAccoutInfo(boolean z, @NotNull String str, @NotNull List<String> list) {
        str.getClass();
        list.getClass();
        this.delete_switch = z;
        this.title = str;
        this.content = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeleteAccoutInfo copy$default(DeleteAccoutInfo deleteAccoutInfo, boolean z, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = deleteAccoutInfo.delete_switch;
        }
        if ((i2 & 2) != 0) {
            str = deleteAccoutInfo.title;
        }
        if ((i2 & 4) != 0) {
            list = deleteAccoutInfo.content;
        }
        return deleteAccoutInfo.copy(z, str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getDelete_switch() {
        return this.delete_switch;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final List<String> component3() {
        return this.content;
    }

    @NotNull
    public final DeleteAccoutInfo copy(boolean delete_switch, @NotNull String title, @NotNull List<String> content) {
        title.getClass();
        content.getClass();
        return new DeleteAccoutInfo(delete_switch, title, content);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeleteAccoutInfo)) {
            return false;
        }
        DeleteAccoutInfo deleteAccoutInfo = (DeleteAccoutInfo) other;
        return this.delete_switch == deleteAccoutInfo.delete_switch && Intrinsics.b(this.title, deleteAccoutInfo.title) && Intrinsics.b(this.content, deleteAccoutInfo.content);
    }

    @NotNull
    public final List<String> getContent() {
        return this.content;
    }

    public final boolean getDelete_switch() {
        return this.delete_switch;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.content.hashCode() + y02.d(Boolean.hashCode(this.delete_switch) * 31, 31, this.title);
    }

    public final void setContent(@NotNull List<String> list) {
        list.getClass();
        this.content = list;
    }

    public final void setDelete_switch(boolean z) {
        this.delete_switch = z;
    }

    public final void setTitle(@NotNull String str) {
        str.getClass();
        this.title = str;
    }

    @NotNull
    public String toString() {
        boolean z = this.delete_switch;
        String str = this.title;
        List<String> list = this.content;
        StringBuilder sb = new StringBuilder("DeleteAccoutInfo(delete_switch=");
        sb.append(z);
        sb.append(", title=");
        sb.append(str);
        sb.append(", content=");
        return dv9.m(sb, list, ")");
    }
}
