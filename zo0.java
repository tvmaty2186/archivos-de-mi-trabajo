package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.mbridge.msdk.config.dynamic.baseview.cusview.FeedBackLinerLayout;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.hall.bean.FilterTagInfo;
import com.newleaf.app.android.victor.hall.bean.SeriesCombineInfo;
import com.newleaf.app.android.victor.hall.discover.widget.DiscoverFlowTagLayout;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.widget.MyListBooksEditView;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.DeleteAccountActivity;
import com.newleaf.app.android.victor.profile.ugcPlayList.a;
import com.newleaf.app.android.victor.profile.ugcPlayList.bean.UgcDraftBook;
import com.newleaf.app.android.victor.profile.ugcPlayList.select.UgcSelectSeriesBookFragment;
import com.newleaf.app.android.victor.search.view.SearchHistoryFlowLayout;
import com.newleaf.app.android.victor.view.BookCoverView;
import com.newleaf.app.android.victor.vip.v2.ResumeSubscriptionModuleView;
import io.adjoe.core.net.k;
import io.bidmachine.nativead.b;
import io.bidmachine.nativead.view.MediaView;
import io.bidmachine.nativead.view.VideoPlayerActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class zo0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zo0(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Uri uri;
        String path;
        MediaPlayer mediaPlayer;
        int i2 = this.a;
        boolean z = false;
        currentPosition = 0;
        int currentPosition = 0;
        int i3 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                Function1 function1 = (Function1) obj2;
                ImageView imageView = (ImageView) obj;
                LinkedHashMap linkedHashMap = BookCoverView.I;
                if (function1 != null) {
                    function1.invoke(imageView);
                }
                break;
            case 1:
                long[] jArr = (long[]) obj2;
                oc ocVar = (oc) obj;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jElapsedRealtime - jArr[0] >= 1000) {
                    jArr[0] = jElapsedRealtime;
                    try {
                        ocVar.run();
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return;
                    }
                    break;
                }
                break;
            case 2:
                DeleteAccountActivity deleteAccountActivity = (DeleteAccountActivity) obj2;
                int i4 = DeleteAccountActivity.H;
                ie2 ie2Var = (ie2) deleteAccountActivity.D();
                boolean z2 = ((ie2) deleteAccountActivity.D()).m;
                ImageView imageView2 = ((j7) obj).q;
                if (z2) {
                    imageView2.setBackgroundResource(R.drawable.check_unselecte);
                } else {
                    imageView2.setBackgroundResource(R.drawable.check_selected2);
                    z = true;
                }
                ie2Var.m = z;
                break;
            case 3:
                DiscoverFlowTagLayout discoverFlowTagLayout = (DiscoverFlowTagLayout) obj2;
                TextView textView = (TextView) obj;
                int i5 = DiscoverFlowTagLayout.f2038i;
                try {
                    int childCount = discoverFlowTagLayout.getChildCount();
                    for (int i6 = 0; i6 < childCount; i6++) {
                        View childAt = discoverFlowTagLayout.getChildAt(i6);
                        if (childAt instanceof TextView) {
                            DiscoverFlowTagLayout.a((TextView) childAt, textView.equals(childAt));
                        }
                    }
                    Object tag = textView.getTag();
                    FilterTagInfo filterTagInfo = tag instanceof FilterTagInfo ? (FilterTagInfo) tag : null;
                    ArrayList arrayList = discoverFlowTagLayout.a;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        while (i3 < size) {
                            Object obj3 = arrayList.get(i3);
                            i3++;
                            FilterTagInfo filterTagInfo2 = (FilterTagInfo) obj3;
                            filterTagInfo2.setSelect(Intrinsics.b(filterTagInfo2, filterTagInfo));
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
                break;
            case 4:
                ((FeedBackLinerLayout) obj2).a((RadioButton) obj, view);
                break;
            case 5:
                MediaView mediaView = (MediaView) obj2;
                TextureView textureView = (TextureView) obj;
                int i7 = MediaView.C;
                lw6 lw6Var = mediaView.nativeMediaData;
                if (lw6Var != null && (uri = ((b) lw6Var).m) != null && (path = uri.getPath()) != null && (mediaPlayer = mediaView.f3227i) != null) {
                    az5.d("Video has been clicked");
                    mediaView.u = true;
                    if (mediaView.e() && mediaPlayer.isPlaying()) {
                        currentPosition = mediaPlayer.getCurrentPosition();
                    }
                    mediaView.f();
                    Context context = textureView.getContext();
                    MediaView mediaView2 = VideoPlayerActivity.e;
                    Context context2 = textureView.getContext();
                    context2.getClass();
                    ew6 ew6Var = mediaView.nativeData;
                    h5c h5cVarB = ew6Var != null ? ew6Var.b() : null;
                    VideoPlayerActivity.e = mediaView;
                    VideoPlayerActivity.f = h5cVarB;
                    Intent intent = new Intent(context2, (Class<?>) VideoPlayerActivity.class);
                    intent.putExtra("io.bidmachine.fileUri", path);
                    intent.putExtra("io.bidmachine.seekTo", currentPosition);
                    Handler handler = rya.a;
                    try {
                        if (!(context instanceof Activity)) {
                            intent.addFlags(268435456);
                        }
                        context.startActivity(intent);
                    } catch (Throwable th2) {
                        az5.i(th2);
                        return;
                    }
                    break;
                }
                break;
            case 6:
                MyListBooksEditView myListBooksEditView = (MyListBooksEditView) obj;
                int i8 = MyListBooksEditView.C;
                if (!((ct6) obj2).f2570h) {
                    myListBooksEditView.r(true);
                }
                break;
            case 7:
                ((i72) obj2).dismiss();
                ((ch0) obj).b();
                break;
            case 8:
                int i9 = ResumeSubscriptionModuleView.d;
                ((Function1) obj2).invoke((SubscriptionCouponInfo) obj);
                break;
            case 9:
                SearchHistoryFlowLayout searchHistoryFlowLayout = (SearchHistoryFlowLayout) obj2;
                AppCompatImageView appCompatImageView = (AppCompatImageView) obj;
                boolean z3 = searchHistoryFlowLayout.expand;
                searchHistoryFlowLayout.expand = !z3;
                appCompatImageView.setRotation(z3 ? 0.0f : 180.0f);
                appCompatImageView.requestLayout();
                break;
            case 10:
                ((k) obj).onClick(view);
                ((po9) obj2).a(1);
                break;
            case 11:
                ((p8a) ((ic0) obj2).k).invoke((v8a) obj);
                break;
            case 12:
                LibraryBookBean libraryBookBean = (LibraryBookBean) obj;
                a aVarW = ((UgcSelectSeriesBookFragment) obj2).w();
                IntRange intRange = cqa.a;
                libraryBookBean.getClass();
                if (!aVarW.q(new UgcDraftBook(libraryBookBean.getBook_id(), libraryBookBean.getBook_pic(), libraryBookBean.getBook_title(), libraryBookBean.getTag_list(), libraryBookBean.getSpecial_desc(), libraryBookBean.getBook_mark(), libraryBookBean.getRead_episode(), libraryBookBean.getChapter_count(), 0, 256, null))) {
                    rea.g(R.string.ugc_select_limit_toast);
                }
                break;
            case 13:
                ((Function1) obj2).invoke((SeriesCombineInfo) obj);
                break;
            default:
                ((p0) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.b) obj2).a).a((String) obj);
                break;
        }
    }
}
