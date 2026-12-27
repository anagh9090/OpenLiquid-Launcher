package I2;

import android.widget.ImageButton;

/* loaded from: classes.dex */
public abstract class G extends ImageButton {

    /* renamed from: k, reason: collision with root package name */
    public int f1556k;

    public final void a(int i6, boolean z5) {
        super.setVisibility(i6);
        if (z5) {
            this.f1556k = i6;
        }
    }

    public final int getUserSetVisibility() {
        return this.f1556k;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i6) {
        a(i6, true);
    }
}
