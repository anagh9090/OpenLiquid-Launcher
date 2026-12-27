package O3;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import com.google.android.renderscript.R;
import com.luutinhit.launcherios.themestudio.ui.SmoothClipFrameLayout;
import r0.e0;

/* loaded from: classes.dex */
public final class a extends e0 {

    /* renamed from: E, reason: collision with root package name */
    public final SmoothClipFrameLayout f2310E;

    /* renamed from: F, reason: collision with root package name */
    public final ImageView f2311F;

    /* renamed from: G, reason: collision with root package name */
    public final ImageView f2312G;

    /* renamed from: H, reason: collision with root package name */
    public String f2313H;

    public a(View view, float f6, int i6) {
        super(view);
        SmoothClipFrameLayout smoothClipFrameLayout = (SmoothClipFrameLayout) view.findViewById(R.id.ts_theme_card);
        this.f2310E = smoothClipFrameLayout;
        this.f2311F = (ImageView) view.findViewById(R.id.ts_theme_thumb);
        ImageView imageView = (ImageView) view.findViewById(R.id.ts_theme_check);
        this.f2312G = imageView;
        smoothClipFrameLayout.setCornerRadiusPx(f6);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i6);
        imageView.setBackground(gradientDrawable);
    }
}
