package defpackage;

import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public interface jn4 {
    /* JADX INFO: renamed from: bookCoverUrl */
    String getBook_pic();

    /* JADX INFO: renamed from: bookCurrentEpisode */
    int getReadEpisode();

    /* JADX INFO: renamed from: bookMarkInfo */
    BookMarkInfo getBook_mark();

    String bookPlayCount();

    String bookTag();

    /* JADX INFO: renamed from: bookTitle */
    String getBook_title();

    /* JADX INFO: renamed from: bookTotalEpisode */
    int getChapter_count();

    boolean loadCoverWithArgb8888();
}
