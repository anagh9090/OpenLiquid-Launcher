package z;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.constraintlayout.utils.widget.ImageFilterView;

/* renamed from: z.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2262a extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25140a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageFilterView f25141b;

    public /* synthetic */ C2262a(ImageFilterView imageFilterView, int i6) {
        this.f25140a = i6;
        this.f25141b = imageFilterView;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.f25140a) {
            case 0:
                ImageFilterView imageFilterView = this.f25141b;
                outline.setRoundRect(0, 0, imageFilterView.getWidth(), imageFilterView.getHeight(), (Math.min(r9, r10) * imageFilterView.f5591s) / 2.0f);
                return;
            default:
                ImageFilterView imageFilterView2 = this.f25141b;
                outline.setRoundRect(0, 0, imageFilterView2.getWidth(), imageFilterView2.getHeight(), imageFilterView2.f5592t);
                return;
        }
    }
}
