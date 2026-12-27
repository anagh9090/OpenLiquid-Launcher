package r0;

import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class Y {

    /* renamed from: a, reason: collision with root package name */
    public int f23630a;

    /* renamed from: b, reason: collision with root package name */
    public int f23631b;

    /* renamed from: c, reason: collision with root package name */
    public int f23632c;

    /* renamed from: d, reason: collision with root package name */
    public int f23633d;
    public Interpolator e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f23634f;

    public final void a(RecyclerView recyclerView) {
        int i6 = this.f23633d;
        if (i6 >= 0) {
            this.f23633d = -1;
            recyclerView.Y(i6);
            this.f23634f = false;
        } else if (this.f23634f) {
            Interpolator interpolator = this.e;
            if (interpolator != null && this.f23632c < 1) {
                throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
            }
            int i7 = this.f23632c;
            if (i7 >= 1) {
                recyclerView.f6452o0.c(this.f23630a, this.f23631b, i7, interpolator);
                this.f23634f = false;
                return;
            }
            throw new IllegalStateException("Scroll duration must be a positive number");
        }
    }
}
