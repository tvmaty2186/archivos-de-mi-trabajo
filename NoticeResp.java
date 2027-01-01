package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR.\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/bean/NoticeResp;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "account", "Lcom/newleaf/app/android/victor/bean/Account;", "lists", "Ljava/util/ArrayList;", "Lcom/newleaf/app/android/victor/bean/NoticeDetail;", "Lkotlin/collections/ArrayList;", "<init>", "(Lcom/newleaf/app/android/victor/bean/Account;Ljava/util/ArrayList;)V", "getAccount", "()Lcom/newleaf/app/android/victor/bean/Account;", "setAccount", "(Lcom/newleaf/app/android/victor/bean/Account;)V", "getLists", "()Ljava/util/ArrayList;", "setLists", "(Ljava/util/ArrayList;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NoticeResp extends BaseBean {

    @Nullable
    private Account account;

    @Nullable
    private ArrayList<NoticeDetail> lists;

    public /* synthetic */ NoticeResp(Account account, ArrayList arrayList, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : account, (i2 & 2) != 0 ? null : arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NoticeResp copy$default(NoticeResp noticeResp, Account account, ArrayList arrayList, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            account = noticeResp.account;
        }
        if ((i2 & 2) != 0) {
            arrayList = noticeResp.lists;
        }
        return noticeResp.copy(account, arrayList);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    public final ArrayList<NoticeDetail> component2() {
        return this.lists;
    }

    @NotNull
    public final NoticeResp copy(@Nullable Account account, @Nullable ArrayList<NoticeDetail> lists) {
        return new NoticeResp(account, lists);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoticeResp)) {
            return false;
        }
        NoticeResp noticeResp = (NoticeResp) other;
        return Intrinsics.b(this.account, noticeResp.account) && Intrinsics.b(this.lists, noticeResp.lists);
    }

    @Nullable
    public final Account getAccount() {
        return this.account;
    }

    @Nullable
    public final ArrayList<NoticeDetail> getLists() {
        return this.lists;
    }

    public int hashCode() {
        Account account = this.account;
        int iHashCode = (account == null ? 0 : account.hashCode()) * 31;
        ArrayList<NoticeDetail> arrayList = this.lists;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final void setAccount(@Nullable Account account) {
        this.account = account;
    }

    public final void setLists(@Nullable ArrayList<NoticeDetail> arrayList) {
        this.lists = arrayList;
    }

    @NotNull
    public String toString() {
        return "NoticeResp(account=" + this.account + ", lists=" + this.lists + ")";
    }

    public NoticeResp(@Nullable Account account, @Nullable ArrayList<NoticeDetail> arrayList) {
        this.account = account;
        this.lists = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NoticeResp() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
