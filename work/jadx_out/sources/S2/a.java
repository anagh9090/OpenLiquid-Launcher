package S2;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.TabLayout;
import t2.AbstractC2127a;

/* loaded from: classes.dex */
public final class a extends T1.j {

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f3049m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i6) {
        super(10);
        this.f3049m = i6;
    }

    @Override // T1.j
    public final void r(TabLayout tabLayout, View view, View view2, float f6, Drawable drawable) {
        float sin;
        float cos;
        float b2;
        switch (this.f3049m) {
            case 0:
                RectF l2 = T1.j.l(tabLayout, view);
                RectF l5 = T1.j.l(tabLayout, view2);
                if (l2.left < l5.left) {
                    double d6 = (f6 * 3.141592653589793d) / 2.0d;
                    sin = (float) (1.0d - Math.cos(d6));
                    cos = (float) Math.sin(d6);
                } else {
                    double d7 = (f6 * 3.141592653589793d) / 2.0d;
                    sin = (float) Math.sin(d7);
                    cos = (float) (1.0d - Math.cos(d7));
                }
                drawable.setBounds(AbstractC2127a.c((int) l2.left, sin, (int) l5.left), drawable.getBounds().top, AbstractC2127a.c((int) l2.right, cos, (int) l5.right), drawable.getBounds().bottom);
                return;
            default:
                if (f6 >= 0.5f) {
                    view = view2;
                }
                RectF l6 = T1.j.l(tabLayout, view);
                if (f6 < 0.5f) {
                    b2 = AbstractC2127a.b(1.0f, 0.0f, 0.0f, 0.5f, f6);
                } else {
                    b2 = AbstractC2127a.b(0.0f, 1.0f, 0.5f, 1.0f, f6);
                }
                drawable.setBounds((int) l6.left, drawable.getBounds().top, (int) l6.right, drawable.getBounds().bottom);
                drawable.setAlpha((int) (b2 * 255.0f));
                return;
        }
    }
}
