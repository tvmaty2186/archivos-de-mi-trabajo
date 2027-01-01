package defpackage;

import android.content.Context;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.aliyun.player.nativeclass.TrackInfo;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.view.TestPlayerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class y8a extends QuickMultiTypeViewHolder {
    public final /* synthetic */ TestPlayerView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8a(Context context, TestPlayerView testPlayerView) {
        super((AppCompatActivity) context, 4, R.layout.item_test_player_view);
        this.a = testPlayerView;
        context.getClass();
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, TrackInfo trackInfo) {
        holder.getClass();
        trackInfo.getClass();
        super.onBindViewHolder(holder, trackInfo);
        w7b dataBinding = holder.getDataBinding();
        dataBinding.getClass();
        TextView textView = ((pe5) dataBinding).q;
        textView.setText(TestPlayerView.a(trackInfo));
        goa.n(new vr9(5, this.a, trackInfo), textView);
    }
}
