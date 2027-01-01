package com.newleaf.app.android.victor.player.dialog;

import android.os.Bundle;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.player.bean.BookDetailSeries;
import com.newleaf.app.android.victor.player.bean.EarlyAccessDescBean;
import defpackage.w7b;
import defpackage.xla;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/player/dialog/BaseCatalogDialog;", "Lw7b;", "B", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseCatalogDialog<B extends w7b> extends BaseBottomDialog<B> {
    public long l;
    public boolean m;
    public BookDetailSeries p;
    public EarlyAccessDescBean t;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2175h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2176i = "";
    public String j = "";
    public String k = "";
    public String n = "";
    public String o = "";
    public List q = EmptyList.INSTANCE;
    public String r = "";
    public List s = new ArrayList();

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public void q() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("t_book_id", "");
            string.getClass();
            this.f2175h = string;
            String string2 = arguments.getString("book_id", "");
            string2.getClass();
            this.f2176i = string2;
            arguments.getInt("update_status", 0);
            arguments.getString("update_time_text", "").getClass();
            String string3 = arguments.getString("book_name", "");
            string3.getClass();
            this.j = string3;
            String string4 = arguments.getString("book_pic", "");
            string4.getClass();
            this.k = string4;
            this.l = arguments.getLong("read_count", 0L);
            this.m = arguments.getBoolean("has_series_book", false);
            String string5 = arguments.getString("series_id", "");
            string5.getClass();
            this.n = string5;
            String string6 = arguments.getString("series_season_name", "");
            string6.getClass();
            this.o = string6;
            Serializable serializable = arguments.getSerializable("book_detail_series");
            this.p = serializable instanceof BookDetailSeries ? (BookDetailSeries) serializable : null;
            Serializable serializable2 = arguments.getSerializable("book_related");
            List list = serializable2 instanceof List ? (List) serializable2 : null;
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            this.q = list;
            String string7 = arguments.getString("chapter_id", "");
            string7.getClass();
            this.r = string7;
            Serializable serializable3 = arguments.getSerializable("early_access_description");
            this.t = serializable3 instanceof EarlyAccessDescBean ? (EarlyAccessDescBean) serializable3 : null;
            Serializable serializable4 = arguments.getSerializable("catalogList");
            serializable4.getClass();
            this.s = xla.b(serializable4);
        }
    }
}
