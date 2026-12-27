package h3;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import r0.AbstractC2062Q;

/* loaded from: classes.dex */
public abstract class o extends AbstractC2062Q {

    /* renamed from: a, reason: collision with root package name */
    public int f21689a = 0;

    @Override // r0.AbstractC2062Q
    public final void b(RecyclerView recyclerView, int i6, int i7) {
        int i8 = this.f21689a + i7;
        this.f21689a = i8;
        c(i8);
    }

    public abstract void c(int i6);

    public void d(Rect rect) {
    }
}
