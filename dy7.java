package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.player.dialog.PlayerMultipleControlView2;
import com.newleaf.app.android.victor.player.statistics.PlayStatisticsFloatContainer;
import com.newleaf.app.android.victor.player.view.CompletePlayRewardView;
import com.newleaf.app.android.victor.player.view.RecommendView;
import com.newleaf.app.android.victor.player.view.UnlockControlHelpView;
import com.newleaf.app.android.victor.player.widgetView.PreviewLayout;
import com.newleaf.app.android.victor.view.KoLevelTagView;
import com.newleaf.app.android.victor.view.RecyclerViewAtPlayer;
import com.newleaf.app.android.victor.view.floatview.WatchTaskFloatContainer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class dy7 extends w7b {
    public final UnlockControlHelpView A;
    public final CompletePlayRewardView B;
    public final KoLevelTagView C;
    public final PlayStatisticsFloatContainer D;
    public final geb E;
    public final geb F;
    public final geb G;
    public final WatchTaskFloatContainer H;
    public final geb I;
    public final geb J;
    public final PreviewLayout K;
    public final geb L;
    public final geb M;
    public final geb N;
    public final geb O;
    public final geb q;
    public final pw4 r;
    public final RelativeLayout s;
    public final PlayerMultipleControlView2 t;
    public final RecommendView u;
    public final FrameLayout v;
    public final RecyclerViewAtPlayer w;
    public final tw4 x;
    public final AppCompatTextView y;
    public final TextView z;

    public dy7(x02 x02Var, View view, geb gebVar, pw4 pw4Var, RelativeLayout relativeLayout, PlayerMultipleControlView2 playerMultipleControlView2, RecommendView recommendView, FrameLayout frameLayout, RecyclerViewAtPlayer recyclerViewAtPlayer, tw4 tw4Var, AppCompatTextView appCompatTextView, TextView textView, UnlockControlHelpView unlockControlHelpView, CompletePlayRewardView completePlayRewardView, KoLevelTagView koLevelTagView, PlayStatisticsFloatContainer playStatisticsFloatContainer, geb gebVar2, geb gebVar3, geb gebVar4, WatchTaskFloatContainer watchTaskFloatContainer, geb gebVar5, geb gebVar6, PreviewLayout previewLayout, geb gebVar7, geb gebVar8, geb gebVar9, geb gebVar10) {
        super(view, 2, x02Var);
        this.q = gebVar;
        this.r = pw4Var;
        this.s = relativeLayout;
        this.t = playerMultipleControlView2;
        this.u = recommendView;
        this.v = frameLayout;
        this.w = recyclerViewAtPlayer;
        this.x = tw4Var;
        this.y = appCompatTextView;
        this.z = textView;
        this.A = unlockControlHelpView;
        this.B = completePlayRewardView;
        this.C = koLevelTagView;
        this.D = playStatisticsFloatContainer;
        this.E = gebVar2;
        this.F = gebVar3;
        this.G = gebVar4;
        this.H = watchTaskFloatContainer;
        this.I = gebVar5;
        this.J = gebVar6;
        this.K = previewLayout;
        this.L = gebVar7;
        this.M = gebVar8;
        this.N = gebVar9;
        this.O = gebVar10;
    }
}
