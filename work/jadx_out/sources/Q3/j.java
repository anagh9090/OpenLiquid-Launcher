package Q3;

import android.view.ViewTreeObserver;
import com.luutinhit.launcherios.themestudio.PopularThemesActivity;
import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;
import com.luutinhit.launcherios.themestudio.ui.GlassSurfaceView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements ViewTreeObserver.OnScrollChangedListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2781k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f2782l;

    public /* synthetic */ j(int i6, Object obj) {
        this.f2781k = i6;
        this.f2782l = obj;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        Object obj = this.f2782l;
        switch (this.f2781k) {
            case 0:
                com.bumptech.glide.e.W(((k) obj).f2789c);
                return;
            case 1:
                int i6 = 0;
                while (true) {
                    ArrayList arrayList = ((PopularThemesActivity) obj).f20374I;
                    if (i6 < arrayList.size()) {
                        ((GlassSurfaceView) arrayList.get(i6)).b0();
                        i6++;
                    } else {
                        return;
                    }
                }
            default:
                int i7 = ThemeStudioActivity.f20401L0;
                ((ThemeStudioActivity) obj).R();
                return;
        }
    }
}
