package defpackage;

import android.graphics.Color;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.common.Direction;
import com.newleaf.app.android.victor.common.vote.Arguments;
import com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment;
import com.newleaf.app.android.victor.common.vote.v2.c;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class oa3 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ EpisodeVoteChannelFragment b;

    public /* synthetic */ oa3(EpisodeVoteChannelFragment episodeVoteChannelFragment, int i2) {
        this.a = i2;
        this.b = episodeVoteChannelFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iArgb;
        int iArgb2;
        e eVarX;
        mr6 mr6Var;
        mr6 mr6Var2;
        String bookId;
        String voteId;
        String voteId2;
        String bookId2;
        int i2 = this.a;
        String str = "";
        int i3 = 1;
        EpisodeVoteChannelFragment episodeVoteChannelFragment = this.b;
        switch (i2) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Lazy lazy = episodeVoteChannelFragment.o;
                if (zBooleanValue) {
                    ((xw5) lazy.getValue()).show();
                } else {
                    ((xw5) lazy.getValue()).dismiss();
                }
                break;
            case 1:
                ((v69) obj).getClass();
                try {
                    if (episodeVoteChannelFragment.getActivity() instanceof MainActivity) {
                        if (episodeVoteChannelFragment.J()) {
                            ImageView imageView = ((oz3) episodeVoteChannelFragment.k()).t;
                            imageView.getClass();
                            goa.u(goa.e(-40.0f), imageView);
                            episodeVoteChannelFragment.l = 437.0f;
                        } else {
                            ImageView imageView2 = ((oz3) episodeVoteChannelFragment.k()).t;
                            imageView2.getClass();
                            goa.u(goa.e(-20.0f), imageView2);
                            episodeVoteChannelFragment.l = 342.0f;
                        }
                    } else if (episodeVoteChannelFragment.J()) {
                        ImageView imageView3 = ((oz3) episodeVoteChannelFragment.k()).t;
                        imageView3.getClass();
                        goa.u(goa.e(-70.0f), imageView3);
                        episodeVoteChannelFragment.l = 437.0f;
                    } else {
                        ImageView imageView4 = ((oz3) episodeVoteChannelFragment.k()).t;
                        imageView4.getClass();
                        goa.u(goa.e(-40.0f), imageView4);
                        episodeVoteChannelFragment.l = 342.0f;
                    }
                    ImageView imageView5 = ((oz3) episodeVoteChannelFragment.k()).t;
                    ViewGroup.LayoutParams layoutParams = ((oz3) episodeVoteChannelFragment.k()).t.getLayoutParams();
                    layoutParams.height = z69.a(episodeVoteChannelFragment.l);
                    imageView5.setLayoutParams(layoutParams);
                    episodeVoteChannelFragment.K();
                    episodeVoteChannelFragment.M();
                    episodeVoteChannelFragment.Q(episodeVoteChannelFragment.m);
                    episodeVoteChannelFragment.R();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case 2:
                ((Integer) obj).getClass();
                ((oz3) episodeVoteChannelFragment.k()).C.post(new qo2(episodeVoteChannelFragment, 10));
                break;
            case 3:
                int iIntValue = ((Integer) obj).intValue();
                try {
                    int i4 = episodeVoteChannelFragment.k;
                    if (iIntValue >= i4 / 3) {
                        iArgb = Color.argb(255, 0, 0, 0);
                    } else {
                        int i5 = iIntValue / (i4 / 3);
                        if (i5 < 0) {
                            i5 = 0;
                        }
                        if (i5 <= 1) {
                            i3 = i5;
                        }
                        iArgb = Color.argb(i3 * 255, 0, 0, 0);
                    }
                    ((oz3) episodeVoteChannelFragment.k()).O.setBackgroundColor(iArgb);
                    if (!(episodeVoteChannelFragment.getActivity() instanceof MainActivity)) {
                        float f = iIntValue;
                        if (f >= 130.0f) {
                            iArgb2 = Color.argb(255, 0, 0, 0);
                        } else {
                            float f2 = f / 130.0f;
                            if (f2 < 0.0f) {
                                f2 = 0.0f;
                            }
                            if (f2 > 1.0f) {
                                f2 = 1.0f;
                            }
                            iArgb2 = Color.argb((int) (f2 * 255.0f), 0, 0, 0);
                        }
                        ((oz3) episodeVoteChannelFragment.k()).D.s.setBackgroundColor(iArgb2);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                break;
            case 4:
                Direction direction = (Direction) obj;
                e eVarX2 = episodeVoteChannelFragment.x();
                if (((eVarX2 == null || (mr6Var2 = eVarX2.w) == null) ? null : (Direction) mr6Var2.getValue()) != direction && (eVarX = episodeVoteChannelFragment.x()) != null && (mr6Var = eVarX.w) != null) {
                    mr6Var.postValue(direction);
                }
                break;
            case 5:
                ((oz3) episodeVoteChannelFragment.k()).z.b();
                break;
            case 6:
                Arguments arguments = (Arguments) obj;
                arguments.setShowViewFullRank(false);
                arguments.setNeedVotePage(1);
                Arguments arguments2 = ((c) episodeVoteChannelFragment.l()).f1943i;
                if (arguments2 == null || (bookId = arguments2.getBookId()) == null) {
                    bookId = "";
                }
                arguments.setBookId(bookId);
                Arguments arguments3 = ((c) episodeVoteChannelFragment.l()).f1943i;
                if (arguments3 != null && (voteId = arguments3.getVoteId()) != null) {
                    str = voteId;
                }
                arguments.setVoteId(str);
                arguments.setCoverClickable(true);
                Arguments arguments4 = ((c) episodeVoteChannelFragment.l()).f1943i;
                arguments.setHall(arguments4 != null ? arguments4.getIsHall() : false);
                break;
            default:
                String str2 = (String) obj;
                Arguments arguments5 = ((c) episodeVoteChannelFragment.l()).f1943i;
                if (arguments5 == null || !arguments5.getIsHall()) {
                    Arguments arguments6 = ((c) episodeVoteChannelFragment.l()).f1943i;
                    if (arguments6 != null) {
                        arguments6.setVoteId(str2);
                    }
                    c cVar = (c) episodeVoteChannelFragment.l();
                    Arguments arguments7 = ((c) episodeVoteChannelFragment.l()).f1943i;
                    if (arguments7 == null || (voteId2 = arguments7.getVoteId()) == null) {
                        voteId2 = "";
                    }
                    Arguments arguments8 = ((c) episodeVoteChannelFragment.l()).f1943i;
                    if (arguments8 != null && (bookId2 = arguments8.getBookId()) != null) {
                        str = bookId2;
                    }
                    Arguments arguments9 = ((c) episodeVoteChannelFragment.l()).f1943i;
                    cVar.m(0, arguments9 != null ? arguments9.getPageType() : 1, voteId2, str);
                } else {
                    ((c) episodeVoteChannelFragment.l()).k(RefreshScene.OTHER, false);
                }
                break;
        }
        return Unit.a;
    }
}
