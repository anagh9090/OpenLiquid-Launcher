package o3;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import r0.AbstractC2055J;

/* loaded from: classes.dex */
public final class g extends AbstractC2055J {

    /* renamed from: k, reason: collision with root package name */
    public final int f23342k;

    public g(int i6) {
        this.f23342k = i6;
    }

    @Override // r0.AbstractC2055J
    public final void f(Rect rect, View view, RecyclerView recyclerView) {
        int i6 = this.f23342k;
        int i7 = i6 / 2;
        rect.top = i7;
        rect.bottom = i7;
        rect.left = i6;
        rect.right = i6;
    }
}
