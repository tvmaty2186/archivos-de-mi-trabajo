package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.aliyun.player.nativeclass.TrackInfo;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import defpackage.goa;
import defpackage.leb;
import defpackage.nw7;
import defpackage.pr9;
import defpackage.y8a;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u000e\u001a\n \t*\u0004\u0018\u00010\b0\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR.\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R0\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/newleaf/app/android/victor/view/TestPlayerView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lleb;", "kotlin.jvm.PlatformType", "a", "Lkotlin/Lazy;", "getMBinding", "()Lleb;", "mBinding", "Lcom/aliyun/player/nativeclass/TrackInfo;", "value", "b", "Lcom/aliyun/player/nativeclass/TrackInfo;", "getCurTrackInfo", "()Lcom/aliyun/player/nativeclass/TrackInfo;", "setCurTrackInfo", "(Lcom/aliyun/player/nativeclass/TrackInfo;)V", "curTrackInfo", "Lkotlin/Function1;", "", "c", "Lkotlin/jvm/functions/Function1;", "getOnClickItem", "()Lkotlin/jvm/functions/Function1;", "setOnClickItem", "(Lkotlin/jvm/functions/Function1;)V", "onClickItem", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TestPlayerView extends FrameLayout {
    public static final /* synthetic */ int d = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy mBinding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public TrackInfo curTrackInfo;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Function1 onClickItem;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestPlayerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.mBinding = kotlin.a.b(new nw7(this, 17));
        ObservableArrayList observableArrayList = new ObservableArrayList();
        getMBinding().r.setLayoutManager(new LinearLayoutManager(context));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(observableArrayList);
        observableListMultiTypeAdapter.register(TrackInfo.class, (ItemViewDelegate) new y8a(context, this));
        getMBinding().r.setAdapter(observableListMultiTypeAdapter);
        goa.n(new pr9(this, 4), getMBinding().q);
    }

    public static String a(TrackInfo trackInfo) {
        return (trackInfo.index == -1 ? "Auto " : "") + trackInfo.getVodDefinition() + " " + trackInfo.videoWidth + "x" + trackInfo.videoHeight;
    }

    private final leb getMBinding() {
        return (leb) this.mBinding.getValue();
    }

    @Nullable
    public final TrackInfo getCurTrackInfo() {
        return this.curTrackInfo;
    }

    @Nullable
    public final Function1<TrackInfo, Unit> getOnClickItem() {
        return this.onClickItem;
    }

    public final void setCurTrackInfo(@Nullable TrackInfo trackInfo) {
        this.curTrackInfo = trackInfo;
        if (trackInfo != null) {
            getMBinding().s.setText(a(trackInfo));
        }
    }

    public final void setOnClickItem(@Nullable Function1<? super TrackInfo, Unit> function1) {
        this.onClickItem = function1;
    }
}
