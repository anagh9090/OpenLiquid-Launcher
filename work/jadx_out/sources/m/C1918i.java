package m;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.renderscript.R;
import l.C1875b;

/* renamed from: m.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1918i extends AppCompatImageView implements InterfaceC1924l {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C1922k f22523n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1918i(C1922k c1922k, Context context) {
        super(context, null, R.attr.actionOverflowButtonStyle);
        this.f22523n = c1922k;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        e5.b.P(this, getContentDescription());
        setOnTouchListener(new C1875b(this, this, 1));
    }

    @Override // m.InterfaceC1924l
    public final boolean b() {
        return false;
    }

    @Override // m.InterfaceC1924l
    public final boolean f() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f22523n.n();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i6, int i7, int i8, int i9) {
        boolean frame = super.setFrame(i6, i7, i8, i9);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int max = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            background.setHotspotBounds(paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
        }
        return frame;
    }
}
