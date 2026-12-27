package O3;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.renderscript.R;
import com.luutinhit.launcherios.themestudio.ui.SmoothClipFrameLayout;
import r0.e0;

/* loaded from: classes.dex */
public final class d extends e0 {

    /* renamed from: E, reason: collision with root package name */
    public final SmoothClipFrameLayout f2338E;

    /* renamed from: F, reason: collision with root package name */
    public final ImageView f2339F;

    /* renamed from: G, reason: collision with root package name */
    public final TextView f2340G;

    /* renamed from: H, reason: collision with root package name */
    public final View f2341H;

    /* renamed from: I, reason: collision with root package name */
    public final TextView f2342I;

    /* renamed from: J, reason: collision with root package name */
    public String f2343J;

    public d(View view, float f6, int i6, int i7, int i8, float f7) {
        super(view);
        SmoothClipFrameLayout smoothClipFrameLayout = (SmoothClipFrameLayout) view.findViewById(R.id.pt_card_root);
        this.f2338E = smoothClipFrameLayout;
        this.f2339F = (ImageView) view.findViewById(R.id.pt_card_preview);
        this.f2340G = (TextView) view.findViewById(R.id.pt_card_title);
        this.f2341H = view.findViewById(R.id.pt_card_applied_row);
        TextView textView = (TextView) view.findViewById(R.id.pt_card_status_pill);
        this.f2342I = textView;
        ImageView imageView = (ImageView) view.findViewById(R.id.pt_card_applied_icon);
        smoothClipFrameLayout.setCornerRadiusPx(f6);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i6);
        imageView.setBackground(gradientDrawable);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setCornerRadius(100.0f * f7);
        gradientDrawable2.setColor(i7);
        gradientDrawable2.setStroke(Math.max(1, Math.round(f7 * 0.9f)), i8);
        textView.setBackground(gradientDrawable2);
    }
}
