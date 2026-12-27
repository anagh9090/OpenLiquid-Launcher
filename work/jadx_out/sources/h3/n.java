package h3;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public final class n extends o {

    /* renamed from: b, reason: collision with root package name */
    public final View f21686b;

    /* renamed from: c, reason: collision with root package name */
    public final float f21687c;

    /* renamed from: d, reason: collision with root package name */
    public final float f21688d;

    public n(View view) {
        this.f21686b = view;
        view.setOutlineProvider(ViewOutlineProvider.BOUNDS);
        Resources resources = view.getContext().getResources();
        this.f21687c = resources.getDimension(R.dimen.all_apps_header_max_elevation);
        this.f21688d = resources.getDimension(R.dimen.all_apps_header_scroll_to_elevation);
    }

    @Override // h3.o
    public final void c(int i6) {
        float f6 = this.f21688d;
        float min = this.f21687c * (Math.min(i6, f6) / f6);
        View view = this.f21686b;
        if (Float.compare(view.getElevation(), min) != 0) {
            view.setElevation(min);
        }
    }
}
